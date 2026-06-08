package com.starcard.module.agent.framework.psa.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.starcard.module.agent.framework.psa.core.client.PsaClient;
import com.starcard.module.agent.framework.psa.core.client.PsaClientConfig;
import com.starcard.module.agent.framework.psa.core.client.apify.ApifyPsaClient;
import com.starcard.module.agent.framework.psa.core.client.apify.ApifyPsaClientConfig;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * PSA 平台枚举
 * <p>
 * 映射平台类型到对应的客户端类与配置类，新增平台只需在此添加枚举值。
 *
 * @author 星卡
 */
@AllArgsConstructor
@Getter
public enum PsaPlatformEnum {

    APIFY(1, ApifyPsaClient.class, ApifyPsaClientConfig.class),
    ;

    /**
     * 平台编号（与数据库 platform 字段对应）
     */
    private final Integer platform;

    /**
     * 客户端类
     */
    private final Class<? extends PsaClient> clientClass;

    /**
     * 配置类
     */
    private final Class<? extends PsaClientConfig> configClass;

    public static PsaPlatformEnum getByPlatform(Integer platform) {
        return ArrayUtil.firstMatch(o -> o.getPlatform().equals(platform), values());
    }

    public static PsaPlatformEnum getByClientClass(Class<? extends PsaClient> clientClass) {
        return ArrayUtil.firstMatch(o -> o.getClientClass() == clientClass, values());
    }

}
