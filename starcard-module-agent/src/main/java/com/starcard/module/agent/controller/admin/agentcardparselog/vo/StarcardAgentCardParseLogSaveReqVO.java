package com.starcard.module.agent.controller.admin.agentcardparselog.vo;

import com.starcard.framework.common.enums.CommonBoolEnum;
import com.starcard.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 卡牌解析日志新增/修改 Request VO")
@Data
public class StarcardAgentCardParseLogSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23537")
    private Long id;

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

}