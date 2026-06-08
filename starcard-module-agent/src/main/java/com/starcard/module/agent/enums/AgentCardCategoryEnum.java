package com.starcard.module.agent.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 内容类型枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardCategoryEnum {

    SPORTS(1, "sports", "球星卡"),
    POKEMON(2, "pokemon", "宝可梦");

    private final Integer code;
    private final String name;
    private final String showName;

    //根据名称获取code,忽略大小写
    public static Integer getCodeByName(String name) {
        for (AgentCardCategoryEnum type : AgentCardCategoryEnum.values()) {
            if (StrUtil.equalsIgnoreCase(type.name, name)) {
                return type.code;
            }
        }
        return null;
    }


    public static String getShowNameByName(Integer code) {
        for (AgentCardCategoryEnum type : AgentCardCategoryEnum.values()) {
            if (type.code.equals(code)) {
                return type.showName;
            }
        }
        return null;
    }




}
