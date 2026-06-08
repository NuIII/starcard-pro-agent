package com.starcard.module.agent.dal.mysql.agentcardextsports;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardextsports.StarcardAgentCardExtSportsDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardextsports.vo.*;

/**
 * 卡牌球星卡扩展 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardExtSportsMapper extends BaseMapperX<StarcardAgentCardExtSportsDO> {

    default PageResult<StarcardAgentCardExtSportsDO> selectPage(StarcardAgentCardExtSportsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardExtSportsDO>()
                .eqIfPresent(StarcardAgentCardExtSportsDO::getSport, reqVO.getSport())
                .likeIfPresent(StarcardAgentCardExtSportsDO::getPlayerName, reqVO.getPlayerName())
                .eqIfPresent(StarcardAgentCardExtSportsDO::getTeam, reqVO.getTeam())
                .eqIfPresent(StarcardAgentCardExtSportsDO::getYear, reqVO.getYear())
                .eqIfPresent(StarcardAgentCardExtSportsDO::getRarity, reqVO.getRarity())
                .betweenIfPresent(StarcardAgentCardExtSportsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardExtSportsDO::getId));
    }

}