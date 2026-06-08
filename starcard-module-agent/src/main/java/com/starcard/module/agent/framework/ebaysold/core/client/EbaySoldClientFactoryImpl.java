package com.starcard.module.agent.framework.ebaysold.core.client;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReflectUtil;
import com.starcard.module.agent.framework.ebaysold.core.enums.EbaySoldEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 电商平台客户端工厂实现
 *
 * @author 星卡
 */
@Slf4j
public class EbaySoldClientFactoryImpl implements EbaySoldClientFactory {

    /**
     * 搜索客户端 Map
     * key：配置编号
     */
    private final ConcurrentMap<Long, AbstractEbaySoldClient<?>> clients = new ConcurrentHashMap<>();

    @Override
    public EbaySoldClient getClient(Long configId) {
        AbstractEbaySoldClient<?> client = clients.get(configId);
        if (client == null) {
            log.error("[getClient][配置编号({}) 找不到客户端]", configId);
        }
        return client;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <Config extends EbaySoldClientConfig> void createOrUpdateClient(
            Long configId, EbaySoldEnum type, Config config) {
        AbstractEbaySoldClient<Config> client = (AbstractEbaySoldClient<Config>) clients.get(configId);
        if (client == null) {
            client = this.createClient(configId, type, config);
            client.init();
            clients.put(configId, client);
        } else {
            client.refresh(config);
        }
    }

    @SuppressWarnings("unchecked")
    private <Config extends EbaySoldClientConfig> AbstractEbaySoldClient<Config> createClient(
            Long configId, EbaySoldEnum type, Config config) {
        Assert.notNull(type, "平台类型不能为空");
        return (AbstractEbaySoldClient<Config>) ReflectUtil.newInstance(
                type.getClientClass(), configId, config);
    }

}
