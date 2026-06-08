package com.starcard.module.infra.framework.ocr.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.starcard.module.infra.framework.ocr.core.client.OcrClient;
import com.starcard.module.infra.framework.ocr.core.client.OcrClientConfig;
import com.starcard.module.infra.framework.ocr.core.client.aliyun.AliOcrClient;
import com.starcard.module.infra.framework.ocr.core.client.aliyun.AliOcrClientConfig;
import com.starcard.module.infra.framework.ocr.core.client.bailian.BaiLianOcrClient;
import com.starcard.module.infra.framework.ocr.core.client.bailian.BaiLianOcrClientConfig;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum OcrPlatformEnum {

    ALIYUN(1, AliOcrClientConfig.class, AliOcrClient.class),
    BAILIAN(2, BaiLianOcrClientConfig.class, BaiLianOcrClient.class),
    ;

    private final Integer platform;

    private final Class<? extends OcrClientConfig> configClass;

    private final Class<? extends OcrClient> clientClass;

    public static OcrPlatformEnum getByPlatform(Integer platform) {
        return ArrayUtil.firstMatch(o -> o.getPlatform().equals(platform), values());
    }

}
