package com.starcard.module.agent.controller.admin.agentcardpricelisting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌在售价格 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardPriceListingRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "28925")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21877")
    @ExcelProperty("基础表id")
    private Long cardBaseId;

    @Schema(description = "数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    @ExcelProperty("数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    private String source;

    private Integer sourceType;
    private String sourceTypeName;

    @Schema(description = "挂卖类型(1-auction；2-fixed_price；3-best_offer) 多个逗号隔开", example = "1")
    @ExcelProperty("挂卖类型(1-auction；2-fixed_price；3-best_offer) 多个逗号隔开")
    private String listingType;
    private List<String> listingTypeList;

    private BigDecimal price;

    @Schema(description = "原始货币金额")
    @ExcelProperty("原始货币金额")
    private BigDecimal priceOriginal;

    @Schema(description = "币种：USD / IDR / CNY")
    @ExcelProperty("币种：USD / IDR / CNY")
    private String currencyOriginal;

    @Schema(description = "当前最高出价（仅拍卖）", example = "25272")
    @ExcelProperty("当前最高出价（仅拍卖）")
    private BigDecimal currentBid;

    @Schema(description = "出价次数", example = "27153")
    @ExcelProperty("出价次数")
    private Integer bidCount;

    @Schema(description = "挂牌页面", example = "https://www.starcarder.cn")
    @ExcelProperty("挂牌页面")
    private String listingUrl;

    @Schema(description = "卖家标识", example = "11483")
    @ExcelProperty("卖家标识")
    private String sellerId;

    @Schema(description = "状态 （1-active；2-sold；3-expired；4-cancelled）", example = "1")
    @ExcelProperty("状态 （1-active；2-sold；3-expired；4-cancelled）")
    private String status;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}