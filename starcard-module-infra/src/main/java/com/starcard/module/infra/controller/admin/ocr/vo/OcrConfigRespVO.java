package com.starcard.module.infra.controller.admin.ocr.vo;

import com.starcard.module.infra.framework.ocr.core.client.OcrClientConfig;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OcrConfigRespVO {

    @Schema(description = "配置编号", example = "1024")
    private Long id;

    @Schema(description = "配置名", example = "阿里云 OCR")
    private String name;

    @Schema(description = "平台", example = "1")
    private Integer platform;

    @Schema(description = "备注", example = "生产环境")
    private String remark;

    @Schema(description = "是否主配置")
    private Boolean master;

    @Schema(description = "配置")
    private OcrClientConfig config;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
