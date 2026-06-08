package com.starcard.module.agent.controller.app.agentmessage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ToolCallItem {

    @Schema(description = "工具名称（如 ebay、goldin）")
    private String tool;

    @Schema(description = "调用状态（1-成功 /2-失败）")
    private Integer status;

}
