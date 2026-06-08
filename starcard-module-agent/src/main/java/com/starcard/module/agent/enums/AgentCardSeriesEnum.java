package com.starcard.module.agent.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * 卡牌系列枚举
 * <p>
 * 系列编码规则：brandCode * 100 + 序号，如 Panini(10) 的 Prizm = 1001
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardSeriesEnum {

    // ========== Panini (brandCode = 10) ==========
    PRIZM(1001, Arrays.asList("Prizm"), 10),
    OPTIC(1002, Arrays.asList("Optic"), 10),
    SELECT(1003, Arrays.asList("Select"), 10),
    HOOPS(1004, Arrays.asList("Hoops"), 10),
    MOSAIC(1005, Arrays.asList("Mosaic"), 10),
    DONRUSS(1006, Arrays.asList("Donruss"), 10),
    CERTIFIED(1007, Arrays.asList("Certified"), 10),
    REVOLUTION(1008, Arrays.asList("Revolution"), 10),
    SPECTRA(1009, Arrays.asList("Spectra"), 10),
    ORIGINS(1010, Arrays.asList("Origins"), 10),
    COURT_KINGS(1011, Arrays.asList("Court Kings"), 10),
    FLUX(1012, Arrays.asList("Flux"), 10),
    IMPECCABLE(1013, Arrays.asList("Impeccable"), 10),
    NATIONAL_TREASURES(1014, Arrays.asList("National Treasures"), 10),
    NOIR(1015, Arrays.asList("Noir"), 10),
    ONE_AND_ONE(1016, Arrays.asList("One and One"), 10),

    // ========== Topps (brandCode = 11) ==========
    CHROME(1101, Arrays.asList("Chrome"), 11),
    SAPPHIRE(1102, Arrays.asList("Sapphire"), 11),
    FINEST(1103, Arrays.asList("Finest"), 11),
    BOWMAN(1104, Arrays.asList("Bowman"), 11),
    BOWMAN_CHROME(1105, Arrays.asList("Bowman Chrome"), 11),
    COSMIC_CHROME(1106, Arrays.asList("Cosmic Chrome"), 11),
    MUSEUM_COLLECTION(1107, Arrays.asList("Museum Collection"), 11),
    STADIUM_CLUB(1108, Arrays.asList("Stadium Club"), 11),
    UPDATE_SERIES(1109, Arrays.asList("Update Series"), 11),
    TOPPS_HOOPS(1110, Arrays.asList("Hoops"), 11),
    SIGNATURE_CLASS(1111, Arrays.asList("Signature Class"), 11),
    ROYALTY(1112, Arrays.asList("Royalty"), 11),
    MERCURY(1113, Arrays.asList("Mercury"), 11),
    MOTIF(1114, Arrays.asList("Motif"), 11),
    THREE(1115, Arrays.asList("Three"), 11),

    // ========== Skybox (brandCode = 12) ==========
    DOMINION(1201, Arrays.asList("Dominion"), 12),
    METAL_UNIVERSE(1202, Arrays.asList("Metal Universe"), 12),
    SKYBOX_PREMIUM(1203, Arrays.asList("Skybox Premium"), 12),
    E_X(1204, Arrays.asList("E-X"), 12),
    E_XL(1205, Arrays.asList("E-XL"), 12),
    FLAIR_SHOWCASE(1206, Arrays.asList("Flair Showcase"), 12),

    // ========== Fleer (brandCode = 13) ==========
    ULTRA(1301, Arrays.asList("Ultra"), 13),
    FLEER_TRADITION(1302, Arrays.asList("Fleer Tradition"), 13),
    FLAIR(1303, Arrays.asList("Flair"), 13),
    E_X_FLEER(1304, Arrays.asList("E-X"), 13),

    // ========== Upper Deck (brandCode = 14) ==========
    SP_AUTHENTIC(1401, Arrays.asList("SP Authentic"), 14),
    SP_GAME_USED(1402, Arrays.asList("SP Game Used"), 14),
    O_PEE_CHEE(1403, Arrays.asList("O-Pee-Chee(OPC)"), 14),
    ULTIMATE_COLLECTION(1404, Arrays.asList("Ultimate Collection"), 14),
    SPX(1405, Arrays.asList("SPx"), 14),
    UPPER_DECK_HOOPS(1406, Arrays.asList("Hoops"), 14),


    // ========== Pokemon Company (brandCode = 20) ==========
    SCARLET_VIOLET(2001, Arrays.asList("Scarlet & Violet"), 20),
    SWORD_SHIELD(2002, Arrays.asList("Sword & Shield"), 20),
    SUN_MOON(2003, Arrays.asList("Sun & Moon"), 20),
    XY(2004, Arrays.asList("XY"), 20),
    BLACK_WHITE(2005, Arrays.asList("Black & White"), 20),
    HEARTGOLD_SOULSILVER(2006, Arrays.asList("HeartGold & SoulSilver"), 20),
    PLATINUM(2007, Arrays.asList("Platinum"), 20),
    DIAMOND_PEARL(2008, Arrays.asList("Diamond & Pearl"), 20),
    EX_SERIES(2009, Arrays.asList("EX Series"), 20),
    E_CARD(2010, Arrays.asList("e-Card"), 20),
    NEO(2011, Arrays.asList("Neo"), 20),
    GYM(2012, Arrays.asList("Gym"), 20),
    TEAM_ROCKET(2013, Arrays.asList("Team Rocket"), 20),
    FOSSIL(2014, Arrays.asList("Fossil"), 20),
    JUNGLE(2015, Arrays.asList("Jungle"), 20),
    BASE_SET(2016, Arrays.asList("Base Set"), 20),
    DESTINED_RIVALS(2017, Arrays.asList("Destined Rivals"), 20),
    ;

    private final Integer code;
    private final List<String> name;
    private final Integer brandCode;

    /**
     * 根据名称获取 code，去掉空格后忽略大小写比对
     * <p>
     * 支持多别名匹配
     *
     * @param name 系列名称
     * @return 系列编码，未匹配返回 null
     */
    public static Integer getCodeByName(String name) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> {
                            String aliasNorm = StrUtil.removeAll(alias, " ");
                            return StrUtil.containsIgnoreCase(normalized, aliasNorm);
                        }))
                .map(AgentCardSeriesEnum::getCode)
                .findFirst()
                .orElse(null);
    }

    /**
     * 根据名称获取系列枚举，去掉空格后忽略大小写比对
     * <p>
     * 支持多别名匹配
     *
     * @param name 系列名称
     * @return 系列枚举，未匹配返回 null
     */
    public static AgentCardSeriesEnum getByName(String name) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> {
                            String aliasNorm = StrUtil.removeAll(alias, " ");
                            return StrUtil.containsIgnoreCase(normalized, aliasNorm);
                        }))
                .findFirst()
                .orElse(null);
    }

}
