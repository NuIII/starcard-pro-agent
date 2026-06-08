package com.starcard.module.agent.framework.ebaysold.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientConfig;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClient;
import com.starcard.module.agent.framework.ebaysold.core.client.ebaysold.EbaySoldConfig;
import com.starcard.module.agent.framework.ebaysold.core.client.ebaysold.EbaySoldClientImpl;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * eBay Sold 平台枚举
 *
 * @author 星卡
 */
@AllArgsConstructor
@Getter
public enum EbaySoldEnum {

    EBAY_SOLD(1, EbaySoldClientImpl.class, EbaySoldConfig.class),
    ;

    /**
     * 平台编号（与数据库 platform 字段对应）
     */
    private final Integer platform;

    /**
     * 搜索客户端类
     */
    private final Class<? extends EbaySoldClient> clientClass;

    /**
     * 配置类
     */
    private final Class<? extends EbaySoldClientConfig> configClass;

    public static EbaySoldEnum getByPlatform(Integer platform) {
        return ArrayUtil.firstMatch(o -> o.getPlatform().equals(platform), values());
    }

    public static EbaySoldEnum getByClientClass(Class<? extends EbaySoldClient> clientClass) {
        return ArrayUtil.firstMatch(o -> o.getClientClass() == clientClass, values());
    }

}
