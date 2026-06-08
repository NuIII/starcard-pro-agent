package com.starcard.module.infra.framework.ocr.core.client;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReflectUtil;
import com.starcard.module.infra.framework.ocr.core.enums.OcrPlatformEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Slf4j
public class OcrClientFactoryImpl implements OcrClientFactory {

    private final ConcurrentMap<Long, AbstractOcrClient<?>> clients = new ConcurrentHashMap<>();

    @Override
    public OcrClient getOcrClient(Long configId) {
        AbstractOcrClient<?> client = clients.get(configId);
        if (client == null) {
            log.error("[getOcrClient][配置编号({}) 找不到客户端]", configId);
        }
        return client;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <Config extends OcrClientConfig> void createOrUpdateOcrClient(Long configId, Integer platform, Config config) {
        AbstractOcrClient<Config> client = (AbstractOcrClient<Config>) clients.get(configId);
        if (client == null) {
            client = this.createOcrClient(configId, platform, config);
            client.init();
            clients.put(client.getId(), client);
        } else {
            client.refresh(config);
        }
    }

    @SuppressWarnings("unchecked")
    private <Config extends OcrClientConfig> AbstractOcrClient<Config> createOcrClient(
            Long configId, Integer platform, Config config) {
        OcrPlatformEnum platformEnum = OcrPlatformEnum.getByPlatform(platform);
        Assert.notNull(platformEnum, String.format("OCR 平台(%s) 为空", platform));
        return (AbstractOcrClient<Config>) ReflectUtil.newInstance(platformEnum.getClientClass(), configId, config);
    }

}
