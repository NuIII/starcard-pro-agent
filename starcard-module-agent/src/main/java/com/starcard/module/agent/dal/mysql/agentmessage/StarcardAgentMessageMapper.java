package com.starcard.module.agent.dal.mysql.agentmessage;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentmessage.StarcardAgentMessageDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentmessage.vo.*;

/**
 * 会话消息 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentMessageMapper extends BaseMapperX<StarcardAgentMessageDO> {

    default PageResult<StarcardAgentMessageDO> selectPage(StarcardAgentMessagePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentMessageDO>()
                .eqIfPresent(StarcardAgentMessageDO::getSessionId, reqVO.getSessionId())
                .eqIfPresent(StarcardAgentMessageDO::getUserId, reqVO.getUserId())
                .orderByAsc(StarcardAgentMessageDO::getId));
    }

    default List<StarcardAgentMessageDO> selectListBySessionId(String sessionId) {
        return selectList(StarcardAgentMessageDO::getSessionId, sessionId);
    }

}