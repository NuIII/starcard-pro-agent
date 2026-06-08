package com.starcard.module.agent.controller.admin.agentcardextpokemon.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 卡牌宝可梦扩展分页 Request VO")
@Data
public class StarcardAgentCardExtPokemonPageReqVO extends PageParam {

    @Schema(description = "宝可梦名称", example = "星卡")
    private String pokemonName;

    @Schema(description = "卡牌类型（1-Pokemon；2-Trainer；3-Energy）", example = "2")
    private Integer cardType;

    @Schema(description = "扩展包（1-Sword & Shield；2-Scarlet & Violet)")
    private Integer expansion;

    @Schema(description = "扩展包内编号（第几弹）")
    private Integer setNumber;

    @Schema(description = "稀有度")
    private String rarity;

    @Schema(description = "HP值")
    private Integer hp;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}