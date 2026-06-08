package com.starcard.module.infra.framework.ocr.core.client;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class AbstractOcrClient<Config extends OcrClientConfig> implements OcrClient {

    private final Long id;

    protected Config config;

    private Config originalConfig;

    public AbstractOcrClient(Long id, Config config) {
        this.id = id;
        this.config = config;
        this.originalConfig = config;
    }

    public final void init() {
        doInit();
        log.debug("[init][配置({}) 初始化完成]", config);
    }

    protected abstract void doInit();

    public final void refresh(Config config) {
        if (config.equals(this.originalConfig)) {
            return;
        }
        log.info("[refresh][配置({})发生变化，重新初始化]", config);
        this.config = config;
        this.originalConfig = config;
        this.init();
    }

    @Override
    public Long getId() {
        return id;
    }

}
