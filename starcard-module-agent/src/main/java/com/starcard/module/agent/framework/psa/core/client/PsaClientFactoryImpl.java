package com.starcard.module.agent.framework.psa.core.client;

import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ReflectUtil;
import com.starcard.module.agent.framework.psa.core.enums.PsaPlatformEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * PSA 客户端工厂实现
 * <p>
 * 通过反射 + 枚举注册表创建客户端实例，新增数据源无需修改工厂逻辑。
 *
 * @author 星卡
 */
@Slf4j
public class PsaClientFactoryImpl implements PsaClientFactory {

    private final ConcurrentMap<Long, AbstractPsaClient<?>> clients = new ConcurrentHashMap<>();

    @Override
    public PsaClient getPsaClient(Long configId) {
        AbstractPsaClient<?> client = clients.get(configId);
        if (client == null) {
            log.error("[getPsaClient][配置({}) 对应的客户端不存在]", configId);
        }
        return client;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <Config extends PsaClientConfig> void createOrUpdatePsaClient(
            Long configId, PsaPlatformEnum type, Config config) {
        AbstractPsaClient<Config> client = (AbstractPsaClient<Config>) clients.get(configId);
        if (client == null) {
            client = this.createPsaClient(configId, type, config);
            client.init();
            clients.put(configId, client);
        } else {
            client.refresh(config);
        }
    }

    @SuppressWarnings("unchecked")
    private <Config extends PsaClientConfig> AbstractPsaClient<Config> createPsaClient(
            Long configId, PsaPlatformEnum type, Config config) {
        Assert.notNull(type, "平台类型不能为空");
        return (AbstractPsaClient<Config>) ReflectUtil.newInstance(
                type.getClientClass(), configId, config);
    }

}
