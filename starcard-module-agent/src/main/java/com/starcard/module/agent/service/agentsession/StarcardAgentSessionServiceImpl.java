package com.starcard.module.agent.service.agentsession;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.module.agent.controller.admin.agentsession.vo.StarcardAgentSessionPageReqVO;
import com.starcard.module.agent.controller.admin.agentsession.vo.StarcardAgentSessionRespVO;
import com.starcard.module.agent.controller.app.agentsession.vo.AppStarcardAgentSessionEndReqVO;
import com.starcard.module.agent.controller.app.agentmessage.vo.ToolCallItem;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import com.starcard.module.agent.dal.dataobject.agentsession.StarcardAgentSessionDO;
import com.starcard.module.agent.dal.mysql.agentmessage.StarcardAgentMessageMapper;
import com.starcard.module.agent.dal.mysql.agentsession.StarcardAgentSessionMapper;
import com.starcard.module.agent.enums.AgentMessageRoleEnum;
import com.starcard.module.agent.enums.AgentSessionStatusEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.web.core.util.WebFrameworkUtils.getTerminal;
import static com.starcard.module.agent.enums.ErrorCodeConstants.STARCARD_AGENT_SESSION_NOT_EXISTS;

/**
 * 会话记录 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Slf4j
@Service
@Validated
public class StarcardAgentSessionServiceImpl implements StarcardAgentSessionService {

    @Resource
    private StarcardAgentSessionMapper starcardAgentSessionMapper;

    @Resource
    private StarcardAgentMessageMapper starcardAgentMessageMapper;

    private void validateStarcardAgentSessionExists(Long id) {
        if (starcardAgentSessionMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_SESSION_NOT_EXISTS);
        }
    }

    @Override
    public Integer endStarcardAgentSession(AppStarcardAgentSessionEndReqVO createReqVO) {
        // 1. 查出该 session 所有消息
        List<StarcardAgentMessageDO> allMessages = starcardAgentMessageMapper
                .selectListBySessionId(createReqVO.getSessionId());

        // 2. 按 userId 分组
        Map<Long, List<StarcardAgentMessageDO>> messagesByUser = allMessages.stream()
                .filter(m -> m.getUserId() != null)
                .collect(Collectors.groupingBy(StarcardAgentMessageDO::getUserId));

        // 3. 批量查出该 session 下所有 session 记录，转成 userId → session 的 Map
        Map<Long, StarcardAgentSessionDO> sessionMap = starcardAgentSessionMapper
                .selectListBySessionId(createReqVO.getSessionId())
                .stream()
                .collect(Collectors.toMap(StarcardAgentSessionDO::getUserId, s -> s));

        LocalDateTime now = LocalDateTime.now();
        // 4. 为每个用户更新各自的 session 记录
        for (Map.Entry<Long, List<StarcardAgentMessageDO>> entry : messagesByUser.entrySet()) {
            Long userId = entry.getKey();
            List<StarcardAgentMessageDO> userMessages = entry.getValue();

            StarcardAgentSessionDO session = sessionMap.get(userId);
            if (session == null) {
                continue;
            }

            // 归并所有 message 中的 sceneType，去重
            Set<String> messageSceneTypeSet = new LinkedHashSet<>();
            Set<String> allSceneTypeSet = new LinkedHashSet<>();
            for (StarcardAgentMessageDO msg : userMessages) {
                if (StrUtil.isBlank(msg.getSceneType())) {
                    continue;
                }
                messageSceneTypeSet.add(StrUtil.trim(msg.getSceneType()));
                allSceneTypeSet.addAll(StrUtil.split(msg.getSceneType(), StrUtil.COMMA));
            }
            session.setSceneType(StrUtil.join(StrUtil.COMMA, allSceneTypeSet));
            session.setSceneChanged(messageSceneTypeSet.size() > 1);

            // tool_calls：汇总该用户消息中的 tool_calls JSON
            session.setToolCalls(aggregateToolCalls(userMessages));

            // status：根据 tool_calls 判定
            session.setStatus(determineStatus(session.getToolCalls()));

            // message_count：该用户的发送消息数
            session.setMessageCount(CollUtil.size(userMessages));

            // last_response_summary：该用户消息后的最后一条 AI 回复
            String userLastResponse = userMessages.stream()
                    .filter(m -> Objects.equals(m.getRole(), AgentMessageRoleEnum.ASSISTANT.getRole()))
                    .max(Comparator.comparing(StarcardAgentMessageDO::getMessageTime,
                            Comparator.nullsLast(Comparator.naturalOrder())))
                    .map(StarcardAgentMessageDO::getContentShort)
                    .orElse(null);
            session.setLastResponseSummary(userLastResponse);

            // session_end_time：当前时间
            session.setSessionEndTime(now);
        }
        starcardAgentSessionMapper.updateBatch(sessionMap.values());

        return CollUtil.size(allMessages);
    }

    /**
     * 汇总消息中的 tool_calls JSON，合并为一个 JSONArray
     */
    private String aggregateToolCalls(List<StarcardAgentMessageDO> messages) {
        JSONArray result = new JSONArray();
        for (StarcardAgentMessageDO msg : messages) {
            if (StrUtil.isNotBlank(msg.getToolCalls())) {
                try {
                    Object parsed = JSONUtil.parse(msg.getToolCalls());
                    if (parsed instanceof JSONArray) {
                        result.addAll((JSONArray) parsed);
                    } else {
                        result.add(parsed);
                    }
                } catch (Exception e) {
                    result.add(msg.getToolCalls());
                }
            }
        }
        return result.isEmpty() ? null : result.toJSONString(0);
    }

    /**
     * 根据 tool_calls 判定会话最终状态
     * <p>
     * JSON 格式：[{"tool":"ebay","status":1}, {"tool":"goldin","status":2}]
     */
    private Integer determineStatus(String toolCallsJson) {
        if (toolCallsJson == null) {
            return AgentSessionStatusEnum.SUCCESS.getStatus();
        }
        try {
            JSONArray array = JSONUtil.parseArray(toolCallsJson);
            boolean hasSuccess = false;
            boolean hasFail = false;
            for (Object item : array) {
                if (item instanceof JSONObject) {
                    Integer status = ((JSONObject) item).getInt("status");
                    if (AgentSessionStatusEnum.SUCCESS.getStatus().equals(status)) {
                        hasSuccess = true;
                    } else if (AgentSessionStatusEnum.FAILURE.getStatus().equals(status)) {
                        hasFail = true;
                    }
                }
            }
            if (hasSuccess && hasFail) {
                return AgentSessionStatusEnum.PARTIAL_SUCCESS.getStatus();
            } else if (hasFail) {
                return AgentSessionStatusEnum.FAILURE.getStatus();
            }
            return AgentSessionStatusEnum.SUCCESS.getStatus();
        } catch (Exception e) {
            log.error("determineStatus error", e);
        }
        return AgentSessionStatusEnum.SUCCESS.getStatus();
    }

    @Override
    public StarcardAgentSessionDO getStarcardAgentSession(Long id) {
        return starcardAgentSessionMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentSessionRespVO> getStarcardAgentSessionPage(StarcardAgentSessionPageReqVO pageReqVO) {
        PageResult<StarcardAgentSessionDO> page = starcardAgentSessionMapper.selectPage(pageReqVO);
        PageResult<StarcardAgentSessionRespVO> result = BeanUtils.toBean(page, StarcardAgentSessionRespVO.class);
        //循环赋值
        for (StarcardAgentSessionRespVO vo : result.getList()) {
            vo.setSceneTypeList(StrUtil.split(vo.getSceneType(), StrUtil.COMMA));
            vo.setFirstMessageTypeList(StrUtil.split(vo.getFirstMessageType(), StrUtil.COMMA));
            // 把 toolCalls 转成 List
            if (StrUtil.isNotBlank(vo.getToolCalls())) {
                vo.setToolCallList(JSONUtil.toList(vo.getToolCalls(), ToolCallItem.class));
            }
        }
        return result;
    }

    // ========== 供消息模块调用的业务方法 ==========

    @Override
    public void syncSessionOnMessage(StarcardAgentMessageDO message) {
        StarcardAgentSessionDO session = starcardAgentSessionMapper.selectBySessionIdAndUserId(message.getSessionId(), message.getUserId());
        if (session == null) {
            StarcardAgentSessionDO newSession = StarcardAgentSessionDO.builder()
                    .sessionId(message.getSessionId())
                    .userId(message.getUserId())
                    .userNickname(message.getUserNickname())
                    .sceneType(message.getSceneType())
                    .firstMessage(message.getContent())
                    .firstMessageType(message.getContentType())
                    .messageCount(1)
                    .clientPlatform(getTerminal())
                    .sessionStartTime(message.getMessageTime())
                    .groupId(message.getGroupId())
                    .build();
            starcardAgentSessionMapper.insert(newSession);
        } else {
            starcardAgentSessionMapper.updateMessageCountBySessionIdAndUserId(
                    message.getSessionId(), message.getUserId());
        }
    }

}
