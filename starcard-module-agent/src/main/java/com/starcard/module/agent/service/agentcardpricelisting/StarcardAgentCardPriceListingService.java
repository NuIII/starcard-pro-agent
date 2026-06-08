package com.starcard.module.agent.service.agentcardpricelisting;

import java.math.BigDecimal;
import java.util.*;
import jakarta.validation.*;
import com.starcard.module.agent.controller.admin.agentcardpricelisting.vo.*;
import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.pojo.PageParam;

/**
 * 卡牌在售价格 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface StarcardAgentCardPriceListingService {

    /**
     * 获得卡牌在售价格
     *
     * @param id 编号
     * @return 卡牌在售价格
     */
    StarcardAgentCardPriceListingDO getStarcardAgentCardPriceListing(Long id);

    /**
     * 获得卡牌在售价格分页
     *
     * @param pageReqVO 分页查询
     * @return 卡牌在售价格分页
     */
    PageResult<StarcardAgentCardPriceListingRespVO> getStarcardAgentCardPriceListingPage(StarcardAgentCardPriceListingPageReqVO pageReqVO);


    void insert(StarcardAgentCardPriceListingDO starcardAgentCardPriceListingDO);

    /**
     * 根据 cardBaseId 集合批量查询价格信息
     *
     * @param cardBaseIds cardBaseId 集合
     * @return 卡牌在售价格列表
     */
    List<StarcardAgentCardPriceListingDO> listByCardBaseIds(Collection<Long> cardBaseIds);

    /**
     * 根据 listingType 获取有效价格：一口价或可议价取 priceOriginal，拍卖取 currentBid
     *
     * @param price 在售价格 DO
     * @return 有效价格
     */
    BigDecimal getPrice(StarcardAgentCardPriceListingDO price);
}