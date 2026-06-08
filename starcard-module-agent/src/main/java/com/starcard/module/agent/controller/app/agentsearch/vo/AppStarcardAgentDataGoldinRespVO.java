package com.starcard.module.agent.controller.app.agentsearch.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "APP - agent所需数据（Goldin） Response VO")
@Data
@ExcelIgnoreUnannotated
public class AppStarcardAgentDataGoldinRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "25210")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "拍卖唯一ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "26273")
    @ExcelProperty("拍卖唯一ID")
    private String auctionId;

    @Schema(description = "拍卖类型 Elite/Weekly/Thematic/空", example = "1")
    @ExcelProperty("拍卖类型 Elite/Weekly/Thematic/空")
    private String auctionType;

    @Schema(description = "买家佣金比例")
    @ExcelProperty("买家佣金比例")
    private Integer buyerPremium;

    @Schema(description = "公司ID", example = "10083")
    @ExcelProperty("公司ID")
    private String companyId;

    @Schema(description = "当前价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "4664")
    @ExcelProperty("当前价格")
    private BigDecimal currentPrice;

    @Schema(description = "总金额 计算（100+buyerPremium）/100 * currentPrice", requiredMode = Schema.RequiredMode.REQUIRED, example = "4664")
    @ExcelProperty("总金额")
    private BigDecimal totalPrice;

    @Schema(description = "结束时间 UTC")
    @ExcelProperty("结束时间 UTC")
    private LocalDateTime endTimestamp;

    @Schema(description = "批次ID", example = "8042")
    @ExcelProperty("批次ID")
    private String lotId;

    @Schema(description = "批次号")
    @ExcelProperty("批次号")
    private Integer lotNumber;

    @Schema(description = "meta_slug")
    @ExcelProperty("meta_slug")
    private String metaSlug;

    @Schema(description = "最低出价", example = "25474")
    @ExcelProperty("最低出价")
    private BigDecimal minBidPrice;

    @Schema(description = "出价次数")
    @ExcelProperty("出价次数")
    private Integer numberOfBids;

    @Schema(description = "主图名称", example = "李四")
    @ExcelProperty("主图名称")
    private String primaryImageName;

    @Schema(description = "保留价")
    @ExcelProperty("保留价")
    private BigDecimal reserveAmount;

    @Schema(description = "开始时间 UTC")
    @ExcelProperty("开始时间 UTC")
    private LocalDateTime startTimestamp;

    @Schema(description = "状态 Completed_Sold 等", example = "2")
    @ExcelProperty("状态 Completed_Sold 等")
    private String status;

    @Schema(description = "拍品标题")
    @ExcelProperty("拍品标题")
    private String title;

    @Schema(description = "回参数据json")
    @ExcelProperty("回参数据json")
    private String responseData;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}