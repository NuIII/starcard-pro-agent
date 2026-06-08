package com.starcard.module.agent.dal.dataobject.agentcardpricelisting;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌在售价格 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_price_listing")
@KeySequence("starcard_agent_card_price_listing_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardPriceListingDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 基础表id
     */
    private Long cardBaseId;
    /**
     * 数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）
     */
    private String source;
    /**
     * 数据来源方式
     */
    private Integer sourceType;
    /**
     * 挂卖类型(1-auction；2-fixed_price；3-best_offer) 多个逗号隔开
     */
    private String listingType;
    /**
     * 原始货币金额
     */
    private BigDecimal priceOriginal;
    /**
     * 币种：USD / IDR / CNY
     */
    private String currencyOriginal;
    /**
     * 当前最高出价（仅拍卖）
     */
    private BigDecimal currentBid;
    /**
     * 出价次数
     */
    private Integer bidCount;
    /**
     * 挂牌页面
     */
    private String listingUrl;
    /**
     * 卖家标识
     */
    private String sellerId;
    /**
     * 状态 （1-active；2-sold；3-expired；4-cancelled）
     */
    private String status;


}