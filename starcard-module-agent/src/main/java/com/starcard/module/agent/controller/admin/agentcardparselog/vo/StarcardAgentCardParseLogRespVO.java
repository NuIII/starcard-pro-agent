package com.starcard.module.agent.controller.admin.agentcardparselog.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import cn.idev.excel.annotation.*;

@Schema(description = "管理后台 - 卡牌解析日志 Response VO")
@Data
@ExcelIgnoreUnannotated
public class StarcardAgentCardParseLogRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "23537")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "解析出来的json")
    @ExcelProperty("解析出来的json")
    private String titleJson;

    @Schema(description = "状态 (0-解析正常；1-解析失败)", example = "2")
    @ExcelProperty("状态 (0-解析正常；1-解析失败)")
    private Integer status;

    @Schema(description = "是否处理 (0-未处理；1-已处理)")
    @ExcelProperty("是否处理 (0-未处理；1-已处理)")
    private Integer isHandle;

    @Schema(description = "来源平台")
    @ExcelProperty("来源平台")
    private String sourcePlatform;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}