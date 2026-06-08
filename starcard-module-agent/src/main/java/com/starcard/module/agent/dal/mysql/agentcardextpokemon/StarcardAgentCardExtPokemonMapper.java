package com.starcard.module.agent.dal.mysql.agentcardextpokemon;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardextpokemon.StarcardAgentCardExtPokemonDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardextpokemon.vo.*;

/**
 * 卡牌宝可梦扩展 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardExtPokemonMapper extends BaseMapperX<StarcardAgentCardExtPokemonDO> {

    default PageResult<StarcardAgentCardExtPokemonDO> selectPage(StarcardAgentCardExtPokemonPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardExtPokemonDO>()
                .likeIfPresent(StarcardAgentCardExtPokemonDO::getPokemonName, reqVO.getPokemonName())
                .eqIfPresent(StarcardAgentCardExtPokemonDO::getCardType, reqVO.getCardType())
                .eqIfPresent(StarcardAgentCardExtPokemonDO::getExpansion, reqVO.getExpansion())
                .eqIfPresent(StarcardAgentCardExtPokemonDO::getSetNumber, reqVO.getSetNumber())
                .eqIfPresent(StarcardAgentCardExtPokemonDO::getRarity, reqVO.getRarity())
                .eqIfPresent(StarcardAgentCardExtPokemonDO::getHp, reqVO.getHp())
                .betweenIfPresent(StarcardAgentCardExtPokemonDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardExtPokemonDO::getId));
    }

}