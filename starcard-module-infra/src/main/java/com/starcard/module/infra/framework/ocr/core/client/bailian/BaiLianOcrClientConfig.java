package com.starcard.module.infra.framework.ocr.core.client.bailian;

import com.starcard.module.infra.framework.ocr.core.client.OcrClientConfig;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Data
public class BaiLianOcrClientConfig implements OcrClientConfig {

    @NotEmpty(message = "apiKey 不能为空")
    private String apiKey;

    private String modelName = "qwen-vl-ocr";

    private String endpoint = "https://dashscope-intl.aliyuncs.com";

}
