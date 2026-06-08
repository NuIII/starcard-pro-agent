package com.starcard.module.agent.dal.mysql.agentcardparselog;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardparselog.StarcardAgentCardParseLogDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardparselog.vo.*;

/**
 * 卡牌解析日志 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardParseLogMapper extends BaseMapperX<StarcardAgentCardParseLogDO> {

    default PageResult<StarcardAgentCardParseLogDO> selectPage(StarcardAgentCardParseLogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardParseLogDO>()
                .eqIfPresent(StarcardAgentCardParseLogDO::getTitle, reqVO.getTitle())
                .eqIfPresent(StarcardAgentCardParseLogDO::getTitleJson, reqVO.getTitleJson())
                .eqIfPresent(StarcardAgentCardParseLogDO::getStatus, reqVO.getStatus())
                .eqIfPresent(StarcardAgentCardParseLogDO::getIsHandle, reqVO.getIsHandle())
                .likeIfPresent(StarcardAgentCardParseLogDO::getSourcePlatform, reqVO.getSourcePlatform())
                .betweenIfPresent(StarcardAgentCardParseLogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardParseLogDO::getStatus)
                .orderByAsc(StarcardAgentCardParseLogDO::getIsHandle)
                .orderByDesc(StarcardAgentCardParseLogDO::getId));
    }

    void insertIgnore(StarcardAgentCardParseLogDO log);

}