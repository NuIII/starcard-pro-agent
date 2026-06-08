package com.starcard.module.agent.dal.mysql.agentcardbase;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardbase.StarcardAgentCardBaseDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardbase.vo.*;

/**
 * 卡牌基础主 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardBaseMapper extends BaseMapperX<StarcardAgentCardBaseDO> {

    default StarcardAgentCardBaseDO selectByUniqueKey(Integer category, Integer brand, String series,
                                                      String setName, String cardNumber, String parallelType) {
        return selectOne(
                new LambdaQueryWrapperX<StarcardAgentCardBaseDO>()
                        .eq(StarcardAgentCardBaseDO::getCategory, category)
                        .eq(StarcardAgentCardBaseDO::getBrand, brand)
                        .apply("LOWER(REPLACE(series, ' ', '')) = LOWER(REPLACE({0}, ' ', ''))", series)
                        .apply("LOWER(REPLACE(set_name, ' ', '')) = LOWER(REPLACE({0}, ' ', ''))", setName)
                        .apply("LOWER(REPLACE(card_number, ' ', '')) = LOWER(REPLACE({0}, ' ', ''))", cardNumber)
                        .apply("LOWER(REPLACE(parallel_type, ' ', '')) = LOWER(REPLACE({0}, ' ', ''))", parallelType)
                        .last("limit 1")
        );
    }

    default PageResult<StarcardAgentCardBaseDO> selectPage(StarcardAgentCardBasePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardBaseDO>()
                .eqIfPresent(StarcardAgentCardBaseDO::getCategory, reqVO.getCategory())
                .eqIfPresent(StarcardAgentCardBaseDO::getBrand, reqVO.getBrand())
                .likeIfPresent(StarcardAgentCardBaseDO::getSeries, reqVO.getSeries())
                .likeIfPresent(StarcardAgentCardBaseDO::getSetName, reqVO.getSetName())
                .likeIfPresent(StarcardAgentCardBaseDO::getCardNumber, reqVO.getCardNumber())
                .likeIfPresent(StarcardAgentCardBaseDO::getParallelType, reqVO.getParallelType())
                .likeIfPresent(StarcardAgentCardBaseDO::getCardName, reqVO.getCardName())
                .eqIfPresent(StarcardAgentCardBaseDO::getParentId, reqVO.getParentId())
                .eqIfPresent(StarcardAgentCardBaseDO::getIsGraded, reqVO.getIsGraded())
                .likeIfPresent(StarcardAgentCardBaseDO::getGrader, reqVO.getGrader())
                .likeIfPresent(StarcardAgentCardBaseDO::getGrade, reqVO.getGrade())
                .eqIfPresent(StarcardAgentCardBaseDO::getImageProductUrl, reqVO.getImageProductUrl())
                .betweenIfPresent(StarcardAgentCardBaseDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardBaseDO::getId));
    }

}