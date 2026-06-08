package com.starcard.module.infra.framework.ocr.core.client;

import com.starcard.module.infra.framework.ocr.core.enums.OcrPlatformEnum;

public interface OcrClientFactory {

    OcrClient getOcrClient(Long configId);

    <Config extends OcrClientConfig> void createOrUpdateOcrClient(Long configId, Integer platform, Config config);

}
