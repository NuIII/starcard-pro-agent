package com.starcard.module.infra.framework.ocr.core.client.aliyun;

import com.starcard.module.infra.framework.ocr.core.client.OcrClientConfig;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class AliOcrClientConfig implements OcrClientConfig {

    @NotEmpty(message = "accessKeyId 不能为空")
    private String accessKeyId;

    @NotEmpty(message = "accessKeySecret 不能为空")
    private String accessKeySecret;

    private String endpoint;

}
