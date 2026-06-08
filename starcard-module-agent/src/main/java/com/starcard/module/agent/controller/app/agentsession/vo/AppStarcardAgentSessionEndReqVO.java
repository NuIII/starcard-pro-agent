package com.starcard.module.agent.controller.app.agentsession.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 会话记录新增/修改 Request VO")
@Data
public class AppStarcardAgentSessionEndReqVO {


    @Schema(description = "session_id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23986")
    @NotEmpty(message = "session_id不能为空")
    private String sessionId;

}