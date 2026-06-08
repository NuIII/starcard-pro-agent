package com.starcard.module.agent.controller.admin.agentcardbase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌基础主 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardBaseRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11640")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "品类(1-sports_card；2-pokemon_card)")
    @ExcelProperty("品类(1-sports_card；2-pokemon_card)")
    private Integer category;
    private String categoryName;

    @Schema(description = "发行商：（1-Panini; 2-Topps；3-Pokemon Company）")
    @ExcelProperty("发行商：（1-Panini; 2-Topps；3-Pokemon Company）")
    private Integer brand;
    private String brandName;

    @Schema(description = "系列：（1-Prizm；2-Optic；3-Sapphire）")
    @ExcelProperty("系列：（1-Prizm；2-Optic；3-Sapphire）")
    private String series;

    @Schema(description = "发行年份+系列全称，如「2023-24 Prizm」", example = "赵六")
    @ExcelProperty("发行年份+系列全称，如「2023-24 Prizm」")
    private String setName;

    @Schema(description = "图录号")
    @ExcelProperty("图录号")
    private String cardNumber;

    @Schema(description = "平行折射类型：（1-Base；2-Gold；3-Black Diamond；4-Silver）", example = "1")
    @ExcelProperty("平行折射类型：（1-Base；2-Gold；3-Black Diamond；4-Silver）")
    private String parallelType;

    @Schema(description = "卡名", example = "李四")
    @ExcelProperty("卡名")
    private String cardName;

    @Schema(description = "是否已评级")
    @ExcelProperty("是否已评级")
    private Boolean isGraded;

    @Schema(description = "评级机构")
    @ExcelProperty("评级机构")
    private String grader;

    @Schema(description = "评分")
    @ExcelProperty("评分")
    private String grade;

    @Schema(description = "产品图", example = "https://www.starcarder.cn")
    @ExcelProperty("产品图")
    private String imageProductUrl;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "最新价格", example = "11640")
    @ExcelProperty("最新价格")
    private BigDecimal price;

    @Schema(description = "最新来源", example = "1")
    @ExcelProperty("最新来源")
    private String sourceName;

    @Schema(description = "来源方式", example = "1")
    @ExcelProperty("来源方式")
    private String sourceTypeName;

    @Schema(description = "币种", example = "1")
    @ExcelProperty("币种")
    private String currency;



}