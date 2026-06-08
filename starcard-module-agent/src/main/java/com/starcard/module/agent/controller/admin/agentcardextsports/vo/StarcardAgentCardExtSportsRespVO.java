package com.starcard.module.agent.controller.admin.agentcardextsports.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌球星卡扩展 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardExtSportsRespVO {

    @Schema(description = "id 同基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11596")
    @ExcelProperty("id 同基础表id")
    private Long id;

    @Schema(description = "运动项目（1-basketball；2-baseball；3-soccer；4-football；5-f1；6-ufc）")
    @ExcelProperty("运动项目（1-basketball；2-baseball；3-soccer；4-football；5-f1；6-ufc）")
    private String sport;

    @Schema(description = "球员完整名", example = "星卡")
    @ExcelProperty("球员完整名")
    private String playerName;

    @Schema(description = "球队")
    @ExcelProperty("球队")
    private String team;

    @Schema(description = "发行年份")
    @ExcelProperty("发行年份")
    private Integer year;

    @Schema(description = "稀有度")
    @ExcelProperty("稀有度")
    private String rarity;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}