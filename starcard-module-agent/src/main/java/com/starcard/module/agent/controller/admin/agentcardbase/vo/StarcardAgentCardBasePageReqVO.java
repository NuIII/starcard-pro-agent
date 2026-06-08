package com.starcard.module.agent.controller.admin.agentcardbase.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 卡牌基础主分页 Request VO")
@Data
public class StarcardAgentCardBasePageReqVO extends PageParam {

    @Schema(description = "编号", example = "13261")
    private Long id;

    @Schema(description = "品类(1-sports_card；2-pokemon_card)")
    private Integer category;

    @Schema(description = "发行商：（1-Panini; 2-Topps；3-Pokemon Company）")
    private Integer brand;

    @Schema(description = "系列：（1-Prizm；2-Optic；3-Sapphire）")
    private String series;

    @Schema(description = "发行年份+系列全称，如「2023-24 Prizm」", example = "赵六")
    private String setName;

    @Schema(description = "图录号")
    private String cardNumber;

    @Schema(description = "平行折射类型：（1-Base；2-Gold；3-Black Diamond；4-Silver）", example = "1")
    private String parallelType;

    @Schema(description = "卡名", example = "李四")
    private String cardName;

    @Schema(description = "平行折射卡所属的基础卡id", example = "13261")
    private Long parentId;

    @Schema(description = "是否已评级")
    private Boolean isGraded;

    @Schema(description = "评级机构")
    private String grader;

    @Schema(description = "评分")
    private String grade;

    @Schema(description = "产品图", example = "https://www.starcarder.cn")
    private String imageProductUrl;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}