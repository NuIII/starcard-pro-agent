package com.starcard.module.agent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据来源方式枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardSourceTypeEnum {

    API(1, "api", "API调用"),
    CRAWL(2, "crawl", "爬虫");

    private final Integer code;
    private final String name;
    private final String showName;

    AgentCardSourceTypeEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
        this.showName = name;
    }

    public static AgentCardSourceTypeEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (AgentCardSourceTypeEnum type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        return null;
    }

    public static String getNameByCode(Integer code) {
        AgentCardSourceTypeEnum type = getByCode(code);
        return type != null ? type.showName : null;
    }
}
