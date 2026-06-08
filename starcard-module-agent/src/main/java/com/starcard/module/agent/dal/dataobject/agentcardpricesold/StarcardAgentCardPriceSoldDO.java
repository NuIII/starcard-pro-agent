package com.starcard.module.agent.dal.dataobject.agentcardpricesold;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌已售价格 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_price_sold")
@KeySequence("starcard_agent_card_price_sold_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardPriceSoldDO extends BaseDO {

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
     * 成交价（原始货币）
     */
    private BigDecimal soldPrice;
    /**
     * 运费
     */
    private BigDecimal shippingFee;
    /**
     * 币种：USD / IDR / CNY
     */
    private String currencyOriginal;
    /**
     * 成交日期
     */
    private LocalDateTime soldDate;
    /**
     * 评级分数：10 / 9.5 / 8
     */
    private String grade;
    /**
     * 评级机构（1-psa；2-bgs；3-cgc）
     */
    private String grader;


}