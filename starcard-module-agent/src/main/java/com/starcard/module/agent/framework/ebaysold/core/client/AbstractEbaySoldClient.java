package com.starcard.module.agent.framework.ebaysold.core.client;

import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldItemDTO;
import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldSearchRespDTO;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 电商平台搜索客户端的抽象类
 * <p>
 * 提供模板方法，子类只需实现平台特定的 HTTP 请求与解析逻辑。
 * 继承 {@link } 的模式，支持配置管理和运行时刷新。
 *
 * @author 星卡
 */
@Slf4j
public abstract class AbstractEbaySoldClient<Config extends EbaySoldClientConfig>
        implements EbaySoldClient {

    /**
     * 配置编号
     */
    private final Long id;

    /**
     * 平台配置
     */
    protected Config config;

    /**
     * 原始的平台配置，用于判断配置是否变更
     */
    private Config originalConfig;

    public AbstractEbaySoldClient(Long id, Config config) {
        this.id = id;
        this.config = config;
        this.originalConfig = config;
    }

    /**
     * 初始化
     */
    public final void init() {
        doInit();
        log.debug("[init][配置({}) 初始化完成]", config);
    }

    /**
     * 自定义初始化，子类可在此创建 SDK 客户端或校验配置
     */
    protected void doInit() {
    }

    /**
     * 刷新配置
     *
     * @param config 新配置
     */
    public final void refresh(Config config) {
        if (config.equals(this.originalConfig)) {
            return;
        }
        log.info("[refresh][配置({}) 发生变化，重新初始化]", config);
        this.config = config;
        this.originalConfig = config;
        this.init();
    }

    public Long getId() {
        return id;
    }

    @Override
    public EbaySoldSearchRespDTO search(String keyword) {
        // 1. 发送 HTTP 请求
        String responseJson = doSearch(keyword);

        // 2. 解析返回结果
        List<EbaySoldItemDTO> items = parseItems(responseJson);
        Integer total = parseTotal(responseJson);

        // 3. 组装返回
        EbaySoldSearchRespDTO resp = new EbaySoldSearchRespDTO();
        resp.setTotal(total);
        resp.setItems(items);
        resp.setRawData(responseJson);
        return resp;
    }

    /**
     * 发送搜索请求并返回原始 JSON
     *
     * @param keyword 搜索关键词
     * @return 接口返回的原始 JSON
     */
    protected abstract String doSearch(String keyword);

    /**
     * 解析商品总数
     *
     * @param responseJson 原始 JSON
     * @return 商品总数
     */
    protected abstract Integer parseTotal(String responseJson);

    /**
     * 解析商品列表
     *
     * @param responseJson 原始 JSON
     * @return 商品条目列表
     */
    protected abstract List<EbaySoldItemDTO> parseItems(String responseJson);

}
