package com.starcard.module.agent.service.agentsession;

import java.util.*;

import com.starcard.module.agent.controller.app.agentsession.vo.AppStarcardAgentSessionEndReqVO;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentsession.vo.*;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import com.starcard.module.agent.dal.dataobject.agentsession.StarcardAgentSessionDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 会话记录 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentSessionService {

    /**
     * 创建会话记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer endStarcardAgentSession(@Valid AppStarcardAgentSessionEndReqVO createReqVO);

    /**
     * 获得会话记录
     *
     * @param id 编号
     * @return 会话记录
     */
    StarcardAgentSessionDO getStarcardAgentSession(Long id);

    /**
     * 获得会话记录分页
     *
     * @param pageReqVO 分页查询
     * @return 会话记录分页
     */
    PageResult<StarcardAgentSessionRespVO> getStarcardAgentSessionPage(StarcardAgentSessionPageReqVO pageReqVO);

    // ========== 供消息模块调用的业务方法 ==========

    /**
     * 同步 session：不存在则创建，存在则消息数 +1
     *
     * @param message 消息 DO（用于提取 sessionId、userId、sceneType、contentType、content 等字段）
     */
    void syncSessionOnMessage(StarcardAgentMessageDO message);

}