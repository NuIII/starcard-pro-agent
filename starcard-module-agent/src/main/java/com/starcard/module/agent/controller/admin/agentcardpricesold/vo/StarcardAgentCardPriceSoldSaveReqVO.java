package com.starcard.module.agent.controller.admin.agentcardpricesold.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 卡牌已售价格新增/修改 Request VO")
@Data
public class StarcardAgentCardPriceSoldSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "27318")
    private Long id;

    @Schema(description = "基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25310")
    @NotNull(message = "基础表id不能为空")
    private Long cardBaseId;

    @Schema(description = "数据来源（1-ebay_sold；2-goldin；3-cardhobby；4-psa_pop；5-tokopedia；6-shopee；7-panini；8-whatnot；9-shoucang）")
    private Integer source;

    @Schema(description = "成交价（原始货币）", example = "8354")
    private BigDecimal soldPrice;

    @Schema(description = "运费")
    private BigDecimal shippingFee;

    @Schema(description = "币种：USD / IDR / CNY")
    private String currencyOriginal;

    @Schema(description = "成交日期")
    private LocalDateTime soldDate;

    @Schema(description = "评级分数：10 / 9.5 / 8")
    private String grade;

    @Schema(description = "评级机构（1-psa；2-bgs；3-cgc）")
    private Integer grader;

}