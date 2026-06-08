package com.starcard.module.agent.framework.psa.core.client;

import com.starcard.module.agent.framework.psa.core.dto.PsaCardsPopulationRespDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchReqDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchRespDTO;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * PSA 客户端抽象基类
 * <p>
 * 使用模板方法模式，定义 search 流程骨架，子类只需实现 doSearch/parseItems/parseTotal。
 *
 * @author 星卡
 */
@Slf4j
public abstract class AbstractPsaClient<Config extends PsaClientConfig> implements PsaClient {

    private final Long id;
    protected Config config;
    private Config originalConfig;

    public AbstractPsaClient(Long id, Config config) {
        this.id = id;
        this.config = config;
        this.originalConfig = config;
    }

    /**
     * 初始化客户端（子类可重写 doInit 实现自定义初始化逻辑）
     */
    public final void init() {
        doInit();
        log.debug("[init][客户端({}) 初始化完成]", config);
    }

    protected void doInit() {
    }

    /**
     * 刷新配置
     */
    public final void refresh(Config config) {
        if (config.equals(this.originalConfig)) {
            return;
        }
        log.info("[refresh][客户端({}) 配置发生变化，执行刷新]", config);
        this.config = config;
        this.originalConfig = config;
        this.init();
    }

    public Long getId() {
        return id;
    }

    @Override
    public PsaSearchRespDTO search(PsaSearchReqDTO request) {
        String responseJson = doSearch(request);
        List<PsaCardsPopulationRespDTO> items = parseItems(responseJson);
        Integer total = parseTotal(responseJson);
        PsaSearchRespDTO resp = new PsaSearchRespDTO();
        resp.setTotal(total);
        resp.setItems(items);
        resp.setRawData(responseJson);
        return resp;
    }

    /**
     * 执行 HTTP 请求，返回原始 JSON 字符串
     */
    protected abstract String doSearch(PsaSearchReqDTO request);

    /**
     * 解析结果列表
     */
    protected abstract List<PsaCardsPopulationRespDTO> parseItems(String responseJson);

    /**
     * 解析结果总数
     */
    protected abstract Integer parseTotal(String responseJson);

}
