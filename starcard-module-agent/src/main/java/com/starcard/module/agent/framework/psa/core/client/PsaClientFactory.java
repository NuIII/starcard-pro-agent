package com.starcard.module.agent.framework.psa.core.client;

import com.starcard.module.agent.framework.psa.core.enums.PsaPlatformEnum;

/**
 * PSA 客户端工厂接口
 *
 * @author 星卡
 */
public interface PsaClientFactory {

    /**
     * 获得指定编号的客户端
     */
    PsaClient getPsaClient(Long configId);

    /**
     * 创建或更新客户端
     *
     * @param configId 配置编号
     * @param type     数据来源类型
     * @param config   客户端配置
     */
    <Config extends PsaClientConfig> void createOrUpdatePsaClient(
            Long configId, PsaPlatformEnum type, Config config);

}
