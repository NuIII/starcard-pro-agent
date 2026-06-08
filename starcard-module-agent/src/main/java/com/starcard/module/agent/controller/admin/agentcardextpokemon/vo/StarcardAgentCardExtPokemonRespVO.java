package com.starcard.module.agent.controller.admin.agentcardextpokemon.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌宝可梦扩展 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardExtPokemonRespVO {

    @Schema(description = "id 同基础表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15698")
    @ExcelProperty("id 同基础表id")
    private Long id;

    @Schema(description = "宝可梦名称", example = "星卡")
    @ExcelProperty("宝可梦名称")
    private String pokemonName;

    @Schema(description = "卡牌类型（1-Pokemon；2-Trainer；3-Energy）", example = "2")
    @ExcelProperty("卡牌类型（1-Pokemon；2-Trainer；3-Energy）")
    private Integer cardType;

    @Schema(description = "扩展包（1-Sword & Shield；2-Scarlet & Violet)")
    @ExcelProperty("扩展包（1-Sword & Shield；2-Scarlet & Violet)")
    private Integer expansion;

    @Schema(description = "扩展包内编号（第几弹）")
    @ExcelProperty("扩展包内编号（第几弹）")
    private Integer setNumber;

    @Schema(description = "稀有度")
    @ExcelProperty("稀有度")
    private String rarity;

    @Schema(description = "HP值")
    @ExcelProperty("HP值")
    private Integer hp;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}