package com.starcard.module.agent.enums;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

/**
 * 卡牌平行卡/特殊版本类型枚举
 *
 * <p>编码规则：
 * <ul>
 *   <li>1000~1099：球星卡 — 通用/基础/材质/签字/实物/1of1/大比例</li>
 *   <li>1100~1199：球星卡 — Topps 系</li>
 *   <li>1200~1299：球星卡 — Panini 系</li>
 *   <li>1300~1399：球星卡 — Donruss / Upper Deck / Fleer / Skybox / 其他</li>
 *   <li>2000~2099：宝可梦 — 基础/Holo/平行闪/工艺</li>
 *   <li>2100~2199：宝可梦 — 稀有度/全图/特殊</li>
 *   <li>2200~2299：宝可梦 — 卡框/力量类型</li>
 *   <li>2300~2399：宝可梦 — 老系列机制</li>
 * </ul>
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentCardParallelTypeEnum {

    // ========== 球星卡 Sports Cards ==========

    // --- 通用 / 基础 / 材质 / 签字 / 实物 / 1of1 / 大比例 (1000~1099) ---
    BASE_SPORTS(1000, Arrays.asList("Base")),
    GOLD(1001, Arrays.asList("Gold")),
    SILVER(1002, Arrays.asList("Silver")),
    RED(1003, Arrays.asList("Red")),
    BLUE(1004, Arrays.asList("Blue")),
    GREEN(1005, Arrays.asList("Green")),
    ORANGE(1006, Arrays.asList("Orange")),
    PURPLE(1007, Arrays.asList("Purple")),
    BLACK(1008, Arrays.asList("Black")),
    BLACK_DIAMOND(1009, Arrays.asList("Black Diamond")),
    NUMBERED(1010, Arrays.asList("Numbered")),
    ONE_OF_ONE(1011, Arrays.asList("One of One", "1of1", "1/1")),
    AUTO(1012, Arrays.asList("Auto", "Autograph")),
    PATCH(1013, Arrays.asList("Patch", "Jersey", "Relic")),
    RPA(1014, Arrays.asList("RPA", "Rookie Patch Auto")),
    SP(1015, Arrays.asList("SP", "Short Print")),
    SSP(1016, Arrays.asList("SSP", "Super Short Print")),
    CASE_HIT(1017, Arrays.asList("Case Hit")),
    VARIATION(1018, Arrays.asList("Variation", "Image Variation")),
    PRINTING_PLATE(1019, Arrays.asList("Printing Plate")),
    FOTL(1020, Arrays.asList("FOTL", "First Off The Line")),
    CLEAR_ACETATE(1021, Arrays.asList("Clear", "Acetate")),
    BOOKLET(1022, Arrays.asList("Booklet")),
    LOGOMAN(1023, Arrays.asList("Logoman")),
    LAUNDRY_TAG(1024, Arrays.asList("Laundry Tag")),
    SHIELD(1025, Arrays.asList("Shield")),
    INSCRIPTION(1026, Arrays.asList("Inscription")),
    CUT_SIGNATURE(1027, Arrays.asList("Cut Signature")),
    ON_CARD_AUTO(1028, Arrays.asList("On Card Auto")),
    STICKER_AUTO(1029, Arrays.asList("Sticker Auto")),
    HARD_SIGNED(1030, Arrays.asList("Hard Signed")),
    MEMORABILIA(1031, Arrays.asList("Memorabilia")),
    PLATINUM(1032, Arrays.asList("Platinum")),
    EMERALD(1033, Arrays.asList("Emerald")),
    SAPPHIRE(1034, Arrays.asList("Sapphire")),
    RUBY(1035, Arrays.asList("Ruby")),
    DIAMOND(1036, Arrays.asList("Diamond")),
    BRONZE(1037, Arrays.asList("Bronze")),
    TITANIUM(1038, Arrays.asList("Titanium")),
    CRYSTAL(1039, Arrays.asList("Crystal")),
    CANVAS(1040, Arrays.asList("Canvas")),
    WOOD(1041, Arrays.asList("Wood")),
    LEATHER(1042, Arrays.asList("Leather")),
    SILK(1043, Arrays.asList("Silk")),
    DENIM(1044, Arrays.asList("Denim")),
    CORK(1045, Arrays.asList("Cork")),
    YOUNG_GUNS(1046, Arrays.asList("Young Guns")),
    FUTURE_WATCH(1047, Arrays.asList("Future Watch")),
    FIRST_BOWMAN(1048, Arrays.asList("1st Bowman")),
    HOF(1049, Arrays.asList("HOF", "Hall of Fame")),
    ALL_STAR(1050, Arrays.asList("All Star", "All-Star")),
    NEXT_DAY(1051, Arrays.asList("Next Day")),
    DEBUT(1052, Arrays.asList("Debut")),
    NICKNAME(1053, Arrays.asList("Nickname")),
    BLANK_BACK(1054, Arrays.asList("Blank Back")),
    RETRO(1055, Arrays.asList("Retro")),
    COMMEMORATIVE(1056, Arrays.asList("Commemorative")),
    BOX_TOPPER(1057, Arrays.asList("Box Topper")),
    DUAL(1058, Arrays.asList("Dual")),
    TRIPLE(1059, Arrays.asList("Triple")),
    QUAD(1060, Arrays.asList("Quad")),

    // --- Topps 系 (1100~1199) ---
    REFRACTOR(1100, Arrays.asList("Refractor")),
    GOLD_REFRACTOR(1101, Arrays.asList("Gold Refractor")),
    BLUE_REFRACTOR(1102, Arrays.asList("Blue Refractor")),
    RED_REFRACTOR(1103, Arrays.asList("Red Refractor")),
    ORANGE_REFRACTOR(1104, Arrays.asList("Orange Refractor")),
    PURPLE_REFRACTOR(1105, Arrays.asList("Purple Refractor")),
    GREEN_REFRACTOR(1106, Arrays.asList("Green Refractor")),
    BLACK_REFRACTOR(1107, Arrays.asList("Black Refractor")),
    X_REFRACTOR(1108, Arrays.asList("X-Refractor", "XRefractor")),
    ATOMIC_REFRACTOR(1109, Arrays.asList("Atomic Refractor")),
    WAVE_REFRACTOR(1110, Arrays.asList("Wave Refractor")),
    SPECKLE_REFRACTOR(1111, Arrays.asList("Speckle Refractor")),
    SUPER_FRACTOR(1112, Arrays.asList("SuperFractor", "Super Fractor")),
    SEPIA_REFRACTOR(1113, Arrays.asList("Sepia Refractor")),
    PRISM_REFRACTOR(1114, Arrays.asList("Prism Refractor")),
    MINI_DIAMOND_REFRACTOR(1115, Arrays.asList("Mini Diamond Refractor")),
    NEGATIVE_REFRACTOR(1116, Arrays.asList("Negative Refractor")),
    MAGMA_REFRACTOR(1117, Arrays.asList("Magma Refractor")),
    SPARKLE(1118, Arrays.asList("Sparkle")),
    RED_SPARKLE(1119, Arrays.asList("Red Sparkle")),
    BLUE_SPARKLE(1120, Arrays.asList("Blue Sparkle")),
    FINEST(1121, Arrays.asList("Finest")),
    FINEST_REFRACTOR(1122, Arrays.asList("Finest Refractor")),
    MEGA_BOX(1123, Arrays.asList("Mega Box")),
    BLASTER_EXCLUSIVE(1124, Arrays.asList("Blaster Exclusive")),
    HOBBY_EXCLUSIVE(1125, Arrays.asList("Hobby Exclusive")),
    FATHERS_DAY(1126, Arrays.asList("Father's Day")),
    MOTHERS_DAY(1127, Arrays.asList("Mother's Day")),
    MEMORIAL_DAY(1128, Arrays.asList("Memorial Day")),
    INDEPENDENCE_DAY(1129, Arrays.asList("Independence Day")),
    ALL_STAR_GAME(1130, Arrays.asList("All Star Game", "All-Star Game")),
    PINK(1131, Arrays.asList("Pink")),
    YELLOW(1132, Arrays.asList("Yellow")),
    TEAL(1133, Arrays.asList("Teal")),
    AQUA(1134, Arrays.asList("Aqua")),
    LAVA(1135, Arrays.asList("Lava")),
    RED_LAVA(1136, Arrays.asList("Red Lava")),
    BLUE_LAVA(1137, Arrays.asList("Blue Lava")),
    GREEN_LAVA(1138, Arrays.asList("Green Lava")),
    ORANGE_LAVA(1139, Arrays.asList("Orange Lava")),
    PURPLE_LAVA(1140, Arrays.asList("Purple Lava")),

    // --- Panini 系 (1200~1299) ---
    SILVER_PRIZM(1200, Arrays.asList("Silver Prizm")),
    RED_PRIZM(1201, Arrays.asList("Red Prizm")),
    BLUE_PRIZM(1202, Arrays.asList("Blue Prizm")),
    GREEN_PRIZM(1203, Arrays.asList("Green Prizm")),
    PURPLE_PRIZM(1204, Arrays.asList("Purple Prizm")),
    GOLD_PRIZM(1205, Arrays.asList("Gold Prizm")),
    ORANGE_PRIZM(1206, Arrays.asList("Orange Prizm")),
    PINK_PRIZM(1207, Arrays.asList("Pink Prizm")),
    BLACK_PRIZM(1208, Arrays.asList("Black Prizm")),
    WHITE_PRIZM(1209, Arrays.asList("White Prizm")),
    CRACKED_ICE(1210, Arrays.asList("Cracked Ice")),
    WAVE(1211, Arrays.asList("Wave")),
    SCOPE(1212, Arrays.asList("Scope")),
    MOJO(1213, Arrays.asList("Mojo")),
    SHIMMER(1214, Arrays.asList("Shimmer")),
    WHITE_SPARKLE(1215, Arrays.asList("White Sparkle")),
    DISCO(1216, Arrays.asList("Disco")),
    CHOICE(1217, Arrays.asList("Choice")),
    FAST_BREAK(1218, Arrays.asList("Fast Break")),
    TIGER_STRIPE(1219, Arrays.asList("Tiger Stripe")),
    ZEBRA(1220, Arrays.asList("Zebra")),
    SNAKESKIN(1221, Arrays.asList("Snakeskin")),
    STARS(1222, Arrays.asList("Stars")),
    EXPLOSION(1223, Arrays.asList("Explosion")),
    KALEIDOSCOPE(1224, Arrays.asList("Kaleidoscope")),
    REACTIVE_BLUE(1225, Arrays.asList("Reactive Blue")),
    REACTIVE_GREEN(1226, Arrays.asList("Reactive Green")),
    REACTIVE_ORANGE(1227, Arrays.asList("Reactive Orange")),
    REACTIVE_RED(1228, Arrays.asList("Reactive Red")),
    REACTIVE_YELLOW(1229, Arrays.asList("Reactive Yellow")),
    GENESIS(1230, Arrays.asList("Genesis")),
    STAINED_GLASS(1231, Arrays.asList("Stained Glass")),
    COPPER(1232, Arrays.asList("Copper")),
    TIE_DYE(1233, Arrays.asList("Tie-Dye", "TieDye")),
    ELEPHANT(1234, Arrays.asList("Elephant")),
    PEACOCK(1235, Arrays.asList("Peacock")),
    LASER(1236, Arrays.asList("Laser")),
    HONEYCOMB(1237, Arrays.asList("Honeycomb")),
    VINYL(1238, Arrays.asList("Vinyl")),
    GOLD_VINYL(1239, Arrays.asList("Gold Vinyl")),
    NEBULA(1240, Arrays.asList("Nebula")),
    COLOR_BLAST(1241, Arrays.asList("Color Blast")),
    KABOOM(1242, Arrays.asList("Kaboom")),
    DOWNTOWN(1243, Arrays.asList("Downtown")),
    NET_MARVELS(1244, Arrays.asList("Net Marvels")),
    PHENOMENON(1245, Arrays.asList("Phenomenon")),
    COURTSIDE(1246, Arrays.asList("Courtside")),
    CONCOURSE(1247, Arrays.asList("Concourse")),
    PREMIER_LEVEL(1248, Arrays.asList("Premier Level")),
    FIELD_LEVEL(1249, Arrays.asList("Field Level")),
    ASIA_EXCLUSIVE(1250, Arrays.asList("Asia Exclusive")),
    PANDORA(1251, Arrays.asList("Pandora")),

    // --- Donruss / Upper Deck / Fleer / Skybox / 其他 (1300~1399) ---
    STAT_LINE(1300, Arrays.asList("Stat Line")),
    STAT_LINE_SEASON(1301, Arrays.asList("Stat Line Season")),
    STAT_LINE_CAREER(1302, Arrays.asList("Stat Line Career")),
    PRESS_PROOF(1303, Arrays.asList("Press Proof")),
    ELITE_SERIES(1304, Arrays.asList("Elite Series")),
    PMG(1305, Arrays.asList("PMG", "Precious Metal Gems")),
    PMG_RED(1306, Arrays.asList("PMG Red", "Red PMG")),
    PMG_GREEN(1307, Arrays.asList("PMG Green", "Green PMG")),
    PMG_BLUE(1308, Arrays.asList("PMG Blue", "Blue PMG")),
    STAR_RUBIES(1309, Arrays.asList("Star Rubies")),
    AQUEOUS_TEST(1310, Arrays.asList("Aqueous Test")),
    PROOF(1311, Arrays.asList("Proof")),
    SAMPLE(1312, Arrays.asList("Sample")),
    TEST_ISSUE(1313, Arrays.asList("Test Issue")),

    // ========== 宝可梦 Pokemon Cards ==========

    // --- 基础 / Holo / 平行闪 / 工艺 (2000~2099) ---
    BASE_POKEMON(2000, Arrays.asList("Base", "Non-Holo", "NonHolo", "NonFoil", "Standard")),
    HOLO(2001, Arrays.asList("Holo")),
    HOLO_RARE(2002, Arrays.asList("Holo Rare")),
    PARALLEL(2003, Arrays.asList("Parallel")),
    REVERSE_HOLO(2004, Arrays.asList("Reverse Holo", "Reverse Foil")),
    FULL_ART(2005, Arrays.asList("Full Art")),
    TEXTURED(2006, Arrays.asList("Textured")),
    COSMOS_HOLO(2007, Arrays.asList("Cosmos Holo")),
    CRACKED_ICE_HOLO(2008, Arrays.asList("Cracked Ice Holo")),
    SEQUIN_HOLO(2009, Arrays.asList("Sequin Holo")),
    MIRROR_HOLO(2010, Arrays.asList("Mirror Holo")),
    JUMBO(2011, Arrays.asList("Jumbo")),
    PROMO(2012, Arrays.asList("Promo")),

    // --- 稀有度 / 全图 / 特殊 (2100~2199) ---
    RAINBOW(2100, Arrays.asList("Rainbow", "HR")),
    GOLD_RARE(2101, Arrays.asList("Gold Rare", "UR")),
    CHARACTER_RARE(2102, Arrays.asList("Character Rare", "CHR")),
    ART_RARE(2103, Arrays.asList("Art Rare", "AR")),
    SECRET_RARE(2104, Arrays.asList("Secret Rare")),
    SHINY(2105, Arrays.asList("Shiny")),
    TRAINER_GALLERY(2106, Arrays.asList("Trainer Gallery", "TG")),
    DOUBLE_RARE(2107, Arrays.asList("Double Rare", "RR")),
    ILLUSTRATION_RARE(2108, Arrays.asList("Illustration Rare", "IR")),
    SPECIAL_ILLUSTRATION_RARE(2109, Arrays.asList("Special Illustration Rare", "SIR")),
    SPECIAL_RARE(2110, Arrays.asList("Special Rare", "SR")),
    ACE_SPEC(2111, Arrays.asList("ACE SPEC")),
    ANCIENT(2112, Arrays.asList("Ancient")),
    FUTURE(2113, Arrays.asList("Future")),

    // --- 卡框 / 力量类型 (2200~2299) ---
    V(2200, Arrays.asList("V")),
    VMAX(2201, Arrays.asList("VMAX")),
    VSTAR(2202, Arrays.asList("VSTAR")),
    V_UNION(2203, Arrays.asList("V-UNION", "VUNION")),
    GX(2204, Arrays.asList("GX")),
    EX(2205, Arrays.asList("EX")),
    TAG_TEAM(2206, Arrays.asList("Tag Team")),
    AMAZING_RARE(2207, Arrays.asList("Amazing Rare")),
    RADIANT(2208, Arrays.asList("Radiant")),
    PRISM_STAR(2209, Arrays.asList("Prism Star")),
    BREAK_(2210, Arrays.asList("BREAK")),
    MEGA(2211, Arrays.asList("Mega")),

    // --- 老系列机制 (2300~2399) ---
    GOLD_STAR(2300, Arrays.asList("Gold Star")),
    SHINING(2301, Arrays.asList("Shining")),
    CRYSTAL_TYPE(2302, Arrays.asList("Crystal Type", "Crystal")),
    DELTA_SPECIES(2303, Arrays.asList("Delta Species", "Delta")),
    ANCIENT_TRAIT(2304, Arrays.asList("Ancient Trait")),
    RADIANT_COLLECTION(2305, Arrays.asList("Radiant Collection", "RC")),
    LV_X(2306, Arrays.asList("LV.X", "LVX")),
    PRIME(2307, Arrays.asList("Prime")),
    LEGEND(2308, Arrays.asList("Legend")),
    BABY(2309, Arrays.asList("Baby")),
    BASIC(2310, Arrays.asList("Basic")),
    STAGE_1(2311, Arrays.asList("Stage 1")),
    STAGE_2(2312, Arrays.asList("Stage 2")),
    OWNER(2313, Arrays.asList("Owner's", "Owner")),
    TEAM_ROCKET(2314, Arrays.asList("Team Rocket's", "Team Rocket")),
    TEAM_AQUA(2315, Arrays.asList("Team Aqua's", "Team Aqua")),
    TEAM_MAGMA(2316, Arrays.asList("Team Magma's", "Team Magma")),
    TEAM_GALACTIC(2317, Arrays.asList("Team Galactic's", "Team Galactic")),
    TEAM_PLASMA(2318, Arrays.asList("Team Plasma's", "Team Plasma"));

    private final Integer code;
    private final List<String> name;

    /**
     * 根据名称获取 code，去掉空格后忽略大小写比对
     * <p>
     * 支持多别名匹配。注意：由于比对时已去除空格，别名无需额外提供无空格版本。
     *
     * @param name 平行卡类型名称
     * @return 类型编码，未匹配返回 null
     */
    public static Integer getCodeByName(String name) {
        return getCodeByName(name, null);
    }

    /**
     * 根据名称和品类获取 code，去掉空格后忽略大小写比对
     * <p>
     * 会根据 category 自动过滤对应编码段。例如 category=1 时只匹配 1000~1999（球星卡），
     * category=2 时只匹配 2000~2999（宝可梦）。
     *
     * @param name     平行卡类型名称
     * @param category 品类编码（如 1=球星卡，2=宝可梦），传 null 表示不限制
     * @return 类型编码，未匹配返回 null
     */
    public static Integer getCodeByName(String name, Integer category) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> category == null || e.getCode() / 1000 == category)
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> StrUtil.equalsIgnoreCase(StrUtil.removeAll(alias, " "), normalized)))
                .map(AgentCardParallelTypeEnum::getCode)
                .findFirst()
                .orElse(null);
    }

    /**
     * 根据名称获取枚举，去掉空格后忽略大小写比对
     * <p>
     * 支持多别名匹配。注意：由于比对时已去除空格，别名无需额外提供无空格版本。
     *
     * @param name 平行卡类型名称
     * @return 类型枚举，未匹配返回 null
     */
    public static AgentCardParallelTypeEnum getByName(String name) {
        return getByName(name, null);
    }

    /**
     * 根据名称和品类获取枚举，去掉空格后忽略大小写比对
     * <p>
     * 会根据 category 自动过滤对应编码段。例如 category=1 时只匹配 1000~1999（球星卡），
     * category=2 时只匹配 2000~2999（宝可梦）。
     *
     * @param name     平行卡类型名称
     * @param category 品类编码（如 1=球星卡，2=宝可梦），传 null 表示不限制
     * @return 类型枚举，未匹配返回 null
     */
    public static AgentCardParallelTypeEnum getByName(String name, Integer category) {
        String normalized = StrUtil.removeAll(name, " ");
        return Arrays.stream(values())
                .filter(e -> category == null || e.getCode() / 1000 == category)
                .filter(e -> e.getName().stream()
                        .anyMatch(alias -> StrUtil.equalsIgnoreCase(StrUtil.removeAll(alias, " "), normalized)))
                .findFirst()
                .orElse(null);
    }

}
