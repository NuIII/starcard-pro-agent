package com.starcard.module.infra.controller.admin.ocr.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

@Data
public class OcrConfigSaveReqVO {

    @Schema(description = "配置编号", example = "1024")
    private Long id;

    @Schema(description = "配置名", requiredMode = Schema.RequiredMode.REQUIRED, example = "阿里云 OCR")
    @NotNull(message = "配置名不能为空")
    private String name;

    @Schema(description = "平台", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "平台不能为空")
    private Integer platform;

    @Schema(description = "备注", example = "生产环境")
    private String remark;

    @Schema(description = "配置")
    @NotNull(message = "配置不能为空")
    private Map<String, Object> config;

}
