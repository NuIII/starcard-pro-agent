package com.starcard.module.agent.controller.admin.agentcardextsports.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 卡牌球星卡扩展新增/修改 Request VO")
@Data
public class StarcardAgentCardExtSportsSaveReqVO {

    @Schema(description = "id 同基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11596")
    private Long id;

    @Schema(description = "运动项目（1-basketball；2-baseball；3-soccer；4-football；5-f1；6-ufc）")
    private String sport;

    @Schema(description = "球员完整名", example = "星卡")
    private String playerName;

    @Schema(description = "球队")
    private String team;

    @Schema(description = "发行年份")
    private Integer year;

    @Schema(description = "稀有度")
    private String rarity;

}