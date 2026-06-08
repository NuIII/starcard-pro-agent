package com.starcard.module.infra.framework.ocr.config;

import com.starcard.module.infra.framework.ocr.core.client.OcrClientFactory;
import com.starcard.module.infra.framework.ocr.core.client.OcrClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class StarcardOcrAutoConfiguration {

    @Bean
    public OcrClientFactory ocrClientFactory() {
        return new OcrClientFactoryImpl();
    }

}
