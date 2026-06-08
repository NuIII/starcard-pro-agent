package com.starcard.module.agent.dal.dataobject.agentdatagoldin;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * agent所需数据（Goldin） DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_data_goldin")
@KeySequence("starcard_agent_data_goldin_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentDataGoldinDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 拍卖唯一ID
     */
    private String auctionId;
    /**
     * 拍卖类型 Elite/Weekly/Thematic/空
     */
    private String auctionType;
    /**
     * 买家佣金比例
     */
    private Integer buyerPremium;
    /**
     * 公司ID
     */
    private String companyId;
    /**
     * 当前价格
     */
    private BigDecimal currentPrice;
    /**
     * 结束时间 UTC
     */
    private LocalDateTime endTimestamp;
    /**
     * 批次ID
     */
    private String lotId;
    /**
     * 批次号
     */
    private Integer lotNumber;
    /**
     * meta_slug
     */
    private String metaSlug;
    /**
     * 最低出价
     */
    private BigDecimal minBidPrice;
    /**
     * 出价次数
     */
    private Integer numberOfBids;
    /**
     * 主图名称
     */
    private String primaryImageName;
    /**
     * 保留价
     */
    private BigDecimal reserveAmount;
    /**
     * 开始时间 UTC
     */
    private LocalDateTime startTimestamp;
    /**
     * 状态 Completed_Sold 等
     */
    private String status;
    /**
     * 拍品标题
     */
    private String title;
    /**
     * 回参数据json
     */
    private String responseData;


}