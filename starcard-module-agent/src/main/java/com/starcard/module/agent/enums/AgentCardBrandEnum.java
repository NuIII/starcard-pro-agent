package com.starcard.module.agent.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * 卡牌品牌（发行商）枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardBrandEnum {

    // 球星卡（1x）
    PANINI(10, Arrays.asList("Panini", "帕尼尼")),
    TOPPS(11, Arrays.asList("Topps", "托普斯")),
    SKYBOX(12, Arrays.asList("Skybox")),
    FLEER(13, Arrays.asList("Fleer")),
    UPPER_DECK(14, Arrays.asList("Upper Deck", "UD")),

    // 宝可梦（2x）
    POKEMON_COMPANY(20, Arrays.asList("Pokemon Company", "Pokemon", "宝可梦"));

    private final Integer code;
    private final List<String> name;

    /**
     * 根据名称获取 code，去掉空格后忽略大小写比对
     * <p>
     * 支持多别名匹配，如 "帕尼尼"、"Panini" 都能匹配到 PANINI(10)
     *
     * @param name 品牌名称
     * @return 品牌编码，未匹配返回 null
     */
    public static Integer getCodeByName(String name) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> StrUtil.equalsIgnoreCase(StrUtil.removeAll(alias, " "), normalized)))
                .map(AgentCardBrandEnum::getCode)
                .findFirst()
                .orElse(null);
    }

    /**
     * 根据名称获取枚举，去掉空格后忽略大小写比对
     *
     * @param name 品牌名称
     * @return 品牌枚举，未匹配返回 null
     */
    public static AgentCardBrandEnum getByName(String name) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> StrUtil.equalsIgnoreCase(StrUtil.removeAll(alias, " "), normalized)))
                .findFirst()
                .orElse(null);
    }

    /**
     * 根据 code 获取第一个名称
     *
     * @param code 品牌编码
     * @return 第一个品牌名称，未匹配返回 null
     */
    public static String getFirstNameByCode(Integer code) {
        return Arrays.stream(values())
                .filter(e -> e.getCode().equals(code))
                .findFirst()
                .map(e -> e.getName().get(0))
                .orElse(null);
    }

}
