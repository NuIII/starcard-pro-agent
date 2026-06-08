package com.starcard.module.agent.service.agentmessage;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.module.agent.controller.admin.agentmessage.vo.StarcardAgentMessagePageReqVO;
import com.starcard.module.agent.controller.app.agentmessage.vo.AppStarcardAgentMessageSaveReqVO;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import com.starcard.module.agent.dal.mysql.agentmessage.StarcardAgentMessageMapper;
import com.starcard.module.agent.service.agentsession.StarcardAgentSessionService;
import com.starcard.module.member.api.user.MemberUserApi;
import com.starcard.module.member.dal.dataobject.user.MemberUserDO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.web.core.util.WebFrameworkUtils.getTerminal;
import static com.starcard.module.agent.enums.ErrorCodeConstants.STARCARD_AGENT_MESSAGE_NOT_EXISTS;

/**
 * 会话消息 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class StarcardAgentMessageServiceImpl implements StarcardAgentMessageService {

    @Resource
    private StarcardAgentMessageMapper starcardAgentMessageMapper;

    @Resource
    private StarcardAgentSessionService starcardAgentSessionService;

    @Resource
    private MemberUserApi memberUserApi;

    @Override
    public Long createStarcardAgentMessage(AppStarcardAgentMessageSaveReqVO createReqVO) {
        // 1. 获取用户 ID（不存在则自动注册）
        MemberUserDO userDO = memberUserApi.getUserByMobile(createReqVO.getUserPhone(), createReqVO.getAreaCode(), getTerminal());

        // 2. 转为 DO 并设置 userId
        StarcardAgentMessageDO starcardAgentMessage = BeanUtils.toBean(createReqVO, StarcardAgentMessageDO.class);
        starcardAgentMessage.setUserId(userDO.getId());
        starcardAgentMessage.setUserNickname(userDO.getNickname());

        // sceneType / contentType：List<String> → 逗号分隔 String
        if (createReqVO.getSceneTypeList() != null) {
            starcardAgentMessage.setSceneType(StrUtil.join(StrUtil.COMMA, createReqVO.getSceneTypeList()));
        }
        if (createReqVO.getContentTypeList() != null) {
            starcardAgentMessage.setContentType(StrUtil.join(StrUtil.COMMA, createReqVO.getContentTypeList()));
        }

        // toolCalls 类型转换：List<ToolCallItem> → JSON String
        if (createReqVO.getToolCallList() != null) {
            starcardAgentMessage.setToolCalls(JSONUtil.toJsonStr(createReqVO.getToolCallList()));
        }

        // 3. 插入消息
        starcardAgentMessageMapper.insert(starcardAgentMessage);

        // 4. 同步 session
        starcardAgentSessionService.syncSessionOnMessage(starcardAgentMessage);

        // 5. 返回
        return starcardAgentMessage.getId();
    }


    private void validateStarcardAgentMessageExists(Long id) {
        if (starcardAgentMessageMapper.selectById(id) == null) {
            throw exception(STARCARD_AGENT_MESSAGE_NOT_EXISTS);
        }
    }

    @Override
    public StarcardAgentMessageDO getStarcardAgentMessage(Long id) {
        return starcardAgentMessageMapper.selectById(id);
    }

    @Override
    public PageResult<StarcardAgentMessageDO> getStarcardAgentMessagePage(StarcardAgentMessagePageReqVO pageReqVO) {
        return starcardAgentMessageMapper.selectPage(pageReqVO);
    }

}
