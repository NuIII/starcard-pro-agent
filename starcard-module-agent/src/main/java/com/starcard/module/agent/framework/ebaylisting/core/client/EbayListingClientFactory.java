package com.starcard.module.agent.framework.ebaylisting.core.client;

import com.starcard.module.agent.framework.ebaylisting.core.enums.EbayListingEnum;

/**
 * 电商平台客户端工厂接口
 * <p>
 * 负责管理各平台搜索客户端的创建、缓存和刷新。
 *
 * @author 星卡
 */
public interface EbayListingClientFactory {

    /**
     * 获得平台搜索客户端
     *
     * @param configId 配置编号
     * @return 搜索客户端
     */
    EbayListingClient getClient(Long configId);

    /**
     * 创建或刷新平台搜索客户端
     *
     * @param configId 配置编号
     * @param type     平台类型 {@link EbayListingEnum}
     * @param config   平台配置
     */
    <Config extends EbayListingClientConfig> void createOrUpdateClient(Long configId, EbayListingEnum type, Config config);

}
