package com.starcard.module.agent.controller.admin.agentcardpricelisting.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 卡牌在售价格分页 Request VO")
@Data
public class StarcardAgentCardPriceListingPageReqVO extends PageParam {

    @Schema(description = "基础表id", example = "21877")
    private Long cardBaseId;

    @Schema(description = "数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    private Integer source;

    @Schema(description = "挂卖类型(1-auction；2-fixed_price；3-best_offer) 多个逗号隔开", example = "1")
    private String listingType;

    @Schema(description = "原始货币金额")
    private BigDecimal priceOriginal;

    @Schema(description = "币种：USD / IDR / CNY")
    private String currencyOriginal;

    @Schema(description = "当前最高出价（仅拍卖）", example = "25272")
    private BigDecimal currentBid;

    @Schema(description = "出价次数", example = "27153")
    private Integer bidCount;

    @Schema(description = "挂牌页面", example = "https://www.starcarder.cn")
    private String listingUrl;

    @Schema(description = "卖家标识", example = "11483")
    private String sellerId;

    @Schema(description = "状态 （1-active；2-sold；3-expired；4-cancelled）", example = "1")
    private String status;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}