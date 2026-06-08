package com.starcard.module.agent.dal.mysql.agentcardpricelisting;

import java.util.*;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import org.apache.ibatis.annotations.Mapper;
import com.starcard.module.agent.controller.admin.agentcardpricelisting.vo.*;

/**
 * 卡牌在售价格 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface StarcardAgentCardPriceListingMapper extends BaseMapperX<StarcardAgentCardPriceListingDO> {

    default PageResult<StarcardAgentCardPriceListingDO> selectPage(StarcardAgentCardPriceListingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<StarcardAgentCardPriceListingDO>()
                .eqIfPresent(StarcardAgentCardPriceListingDO::getCardBaseId, reqVO.getCardBaseId())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getSource, reqVO.getSource())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getListingType, reqVO.getListingType())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getPriceOriginal, reqVO.getPriceOriginal())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getCurrencyOriginal, reqVO.getCurrencyOriginal())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getCurrentBid, reqVO.getCurrentBid())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getBidCount, reqVO.getBidCount())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getListingUrl, reqVO.getListingUrl())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getSellerId, reqVO.getSellerId())
                .eqIfPresent(StarcardAgentCardPriceListingDO::getStatus, reqVO.getStatus())
                .betweenIfPresent(StarcardAgentCardPriceListingDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(StarcardAgentCardPriceListingDO::getId));
    }

}