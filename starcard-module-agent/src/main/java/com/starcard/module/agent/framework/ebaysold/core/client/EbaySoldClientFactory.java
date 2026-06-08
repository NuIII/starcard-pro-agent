package com.starcard.module.agent.framework.ebaysold.core.client;

import com.starcard.module.agent.framework.ebaysold.core.enums.EbaySoldEnum;

/**
 * 电商平台客户端工厂接口
 * <p>
 * 负责管理各平台搜索客户端的创建、缓存和刷新。
 *
 * @author 星卡
 */
public interface EbaySoldClientFactory {

    /**
     * 获得平台搜索客户端
     *
     * @param configId 配置编号
     * @return 搜索客户端
     */
    EbaySoldClient getClient(Long configId);

    /**
     * 创建或刷新平台搜索客户端
     *
     * @param configId 配置编号
     * @param type     平台类型 {@link EbaySoldEnum}
     * @param config   平台配置
     */
    <Config extends EbaySoldClientConfig> void createOrUpdateClient(Long configId, EbaySoldEnum type, Config config);

}
