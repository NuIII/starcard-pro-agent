package com.starcard.module.agent.framework.ebaylisting.core.enums;

import cn.hutool.core.util.ArrayUtil;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientConfig;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClient;
import com.starcard.module.agent.framework.ebaylisting.core.client.ebay.EbayListingConfig;
import com.starcard.module.agent.framework.ebaylisting.core.client.ebay.EbayListingClientImpl;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * eBay Listing 平台枚举
 *
 * @author 星卡
 */
@AllArgsConstructor
@Getter
public enum EbayListingEnum {

    EBAY(1, EbayListingClientImpl.class, EbayListingConfig.class),
    ;

    /**
     * 平台编号（与数据库 platform 字段对应）
     */
    private final Integer platform;

    /**
     * 搜索客户端类
     */
    private final Class<? extends EbayListingClient> clientClass;

    /**
     * 配置类
     */
    private final Class<? extends EbayListingClientConfig> configClass;

    public static EbayListingEnum getByPlatform(Integer platform) {
        return ArrayUtil.firstMatch(o -> o.getPlatform().equals(platform), values());
    }

    public static EbayListingEnum getByClientClass(Class<? extends EbayListingClient> clientClass) {
        return ArrayUtil.firstMatch(o -> o.getClientClass() == clientClass, values());
    }

}
