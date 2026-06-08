package com.starcard.module.agent.service.agentmessage;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.module.agent.controller.admin.agentmessage.vo.StarcardAgentMessagePageReqVO;
import com.starcard.module.agent.controller.app.agentmessage.vo.AppStarcardAgentMessageSaveReqVO;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import jakarta.validation.Valid;

/**
 * 会话消息 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentMessageService {

    /**
     * 创建会话消息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createStarcardAgentMessage(@Valid AppStarcardAgentMessageSaveReqVO createReqVO);

    /**
     * 获得会话消息
     *
     * @param id 编号
     * @return 会话消息
     */
    StarcardAgentMessageDO getStarcardAgentMessage(Long id);

    /**
     * 获得会话消息分页
     *
     * @param pageReqVO 分页查询
     * @return 会话消息分页
     */
    PageResult<StarcardAgentMessageDO> getStarcardAgentMessagePage(StarcardAgentMessagePageReqVO pageReqVO);

}