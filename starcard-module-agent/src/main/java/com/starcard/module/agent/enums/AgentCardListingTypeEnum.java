package com.starcard.module.agent.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 挂卖类型枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardListingTypeEnum {

    AUCTION(1, "auction", "拍卖"),
    FIXED_PRICE(2, "fixed_price", "一口价"),
    BEST_OFFER(3, "best_offer", "最佳报价");

    private final Integer code;
    private final String name;
    private final String showName;

    public static AgentCardListingTypeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (AgentCardListingTypeEnum type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        return null;
    }

    public static AgentCardListingTypeEnum getByName(String name) {
        if (StrUtil.isBlank(name)) {
            return null;
        }
        for (AgentCardListingTypeEnum type : values()) {
            if (StrUtil.equalsIgnoreCase(type.name, name.trim())) {
                return type;
            }
        }
        return null;
    }

    public static String getShowName(String name) {
        if (StrUtil.isBlank(name)) {
            return null;
        }
        for (AgentCardListingTypeEnum type : values()) {
            if (StrUtil.equalsIgnoreCase(type.name, name.trim())) {
                return type.showName;
            }
        }
        return null;
    }
}
