package com.starcard.module.agent.dal.mysql.agentcardpricesold;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardpricesold.StarcardAgentCardPriceSoldDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardpricesold.vo.*;

/**
 * 卡牌已售价格 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardPriceSoldMapper extends BaseMapperX<StarcardAgentCardPriceSoldDO> {

    default PageResult<StarcardAgentCardPriceSoldDO> selectPage(StarcardAgentCardPriceSoldPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardPriceSoldDO>()
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getCardBaseId, reqVO.getCardBaseId())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getSource, reqVO.getSource())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getSoldPrice, reqVO.getSoldPrice())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getShippingFee, reqVO.getShippingFee())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getCurrencyOriginal, reqVO.getCurrencyOriginal())
                .betweenIfPresent(StarcardAgentCardPriceSoldDO::getSoldDate, reqVO.getSoldDate())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getGrade, reqVO.getGrade())
                .eqIfPresent(StarcardAgentCardPriceSoldDO::getGrader, reqVO.getGrader())
                .betweenIfPresent(StarcardAgentCardPriceSoldDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardPriceSoldDO::getId));
    }

}