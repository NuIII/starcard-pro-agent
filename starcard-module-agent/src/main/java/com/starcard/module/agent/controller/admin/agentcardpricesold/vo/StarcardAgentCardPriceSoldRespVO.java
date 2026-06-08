package com.starcard.module.agent.controller.admin.agentcardpricesold.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌已售价格 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardPriceSoldRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27318")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25310")
    @ExcelProperty("基础表id")
    private Long cardBaseId;

    @Schema(description = "数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    @ExcelProperty("数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    private String source;

    private Integer sourceType;
    private String sourceTypeName;


    @Schema(description = "成交价（原始货币）", example = "8354")
    @ExcelProperty("成交价（原始货币）")
    private BigDecimal soldPrice;

    @Schema(description = "运费")
    @ExcelProperty("运费")
    private BigDecimal shippingFee;

    @Schema(description = "币种：USD / IDR / CNY")
    @ExcelProperty("币种：USD / IDR / CNY")
    private String currencyOriginal;

    @Schema(description = "成交日期")
    @ExcelProperty("成交日期")
    private LocalDateTime soldDate;

    @Schema(description = "评级分数：10 / 9.5 / 8")
    @ExcelProperty("评级分数：10 / 9.5 / 8")
    private String grade;

    @Schema(description = "评级机构（1-psa；2-bgs；3-cgc）")
    @ExcelProperty("评级机构（1-psa；2-bgs；3-cgc）")
    private Integer grader;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}