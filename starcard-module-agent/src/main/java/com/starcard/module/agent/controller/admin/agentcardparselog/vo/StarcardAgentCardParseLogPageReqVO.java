package com.starcard.module.agent.controller.admin.agentcardparselog.vo;

import com.starcard.framework.common.enums.CommonBoolEnum;
import com.starcard.framework.common.validation.InEnum;
import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static com.starcard.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 卡牌解析日志分页 Request VO")
@Data
public class StarcardAgentCardParseLogPageReqVO extends PageParam {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "解析出来的json")
    private String titleJson;

    @Schema(description = "状态 (0-解析正常；1-解析失败)", example = "2")
    private Integer status;

    @Schema(description = "是否处理 (0-未处理；1-已处理)")
    @InEnum(CommonBoolEnum.class)
    private Integer isHandle;

    @Schema(description = "来源平台")
    private String sourcePlatform;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}