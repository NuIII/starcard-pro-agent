package com.starcard.module.agent.framework.ebaylisting.core.client;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReflectUtil;
import com.starcard.module.agent.framework.ebaylisting.core.enums.EbayListingEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 电商平台客户端工厂实现
 *
 * @author 星卡
 */
@Slf4j
public class EbayListingClientFactoryImpl implements EbayListingClientFactory {

    /**
     * 搜索客户端 Map
     * key：配置编号
     */
    private final ConcurrentMap<Long, AbstractEbayListingClient<?>> clients = new ConcurrentHashMap<>();

    @Override
    public EbayListingClient getClient(Long configId) {
        AbstractEbayListingClient<?> client = clients.get(configId);
        if (client == null) {
            log.error("[getClient][配置编号({}) 找不到客户端]", configId);
        }
        return client;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <Config extends EbayListingClientConfig> void createOrUpdateClient(
            Long configId, EbayListingEnum type, Config config) {
        AbstractEbayListingClient<Config> client = (AbstractEbayListingClient<Config>) clients.get(configId);
        if (client == null) {
            client = this.createClient(configId, type, config);
            client.init();
            clients.put(configId, client);
        } else {
            client.refresh(config);
        }
    }

    @SuppressWarnings("unchecked")
    private <Config extends EbayListingClientConfig> AbstractEbayListingClient<Config> createClient(
            Long configId, EbayListingEnum type, Config config) {
        Assert.notNull(type, "平台类型不能为空");
        return (AbstractEbayListingClient<Config>) ReflectUtil.newInstance(
                type.getClientClass(), configId, config);
    }

}
