package com.starcard.module.agent.controller.app.agentsearch.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import com.starcard.framework.common.pojo.PageParam;

@Schema(description = "管理后台 - agent所需数据（Goldin）分页 Request VO")
@Data
public class AppStarcardAgentDataGoldinPageReqVO extends PageParam {

    @Schema(description = "关键词")
    private String keyword;


}