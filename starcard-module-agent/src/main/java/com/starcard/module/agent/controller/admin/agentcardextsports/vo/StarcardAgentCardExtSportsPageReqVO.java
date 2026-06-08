package com.starcard.module.agent.controller.admin.agentcardextsports.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 卡牌球星卡扩展分页 Request VO")
@Data
public class StarcardAgentCardExtSportsPageReqVO extends PageParam {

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

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}