package com.starcard.module.agent.service.cardparse;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.starcard.framework.common.util.cache.CacheUtils;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParseBaseResultDTO;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParsePokemonResultDTO;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParseSportsResultDTO;
import com.starcard.module.ai.dal.dataobject.model.AiModelDO;
import com.starcard.module.ai.enums.model.AiModelTypeEnum;
import com.starcard.module.ai.service.model.AiModelService;
import com.starcard.module.ai.util.AiUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * 卡牌标题解析器
 * <p>
 * 使用 LLM 从 eBay 商品标题中提取卡牌结构化信息。
 * 根据品类自动返回对应的 DTO：球星卡 → {@link CardTitleParseSportsResultDTO}，宝可梦 → {@link CardTitleParsePokemonResultDTO}
 *
 * @author 星卡
 */
@Slf4j
@Service
public class CardTitleParser {

    @Resource
    private AiModelService aiModelService;

    /**
     * ChatModel 缓存，key 为模型类型（如 CHAT=1），10 秒异步刷新
     */
    private final LoadingCache<Integer, ChatModel> chatModelCache = CacheUtils.buildAsyncReloadingCache(
            Duration.ofSeconds(10L),
            new CacheLoader<>() {

                @Override
                public ChatModel load(Integer type) {
                    AiModelDO defaultModel = aiModelService.getRequiredDefaultModel(type);
                    return aiModelService.getChatModel(defaultModel.getId());
                }

            });

    /**
     * System Prompt：定义提取规则和字段含义
     */
    private static final String SYSTEM_PROMPT = """
            你是一个专业的 TCG（集换式卡牌）收藏专家，擅长从 eBay 商品标题中识别卡牌的结构化元数据。

            请从用户提供的标题中，提取以下字段，并以纯 JSON 格式返回（不要 markdown 代码块，不要任何解释文字）。

            通用字段（所有卡牌都必须提取）：
            {
              "category": "卡牌品类大类。只能是以下两种之一：sports（球星卡）、pokemon（宝可梦卡）。根据标题中的球员/选手/宝可梦名称判断。",
              "brand": "品牌/厂商。如 Topps、Panini、Skybox、Upper Deck、Fleer、Pokemon 等。注意：Ultra 是 Fleer 的系列，brand 应为 Fleer；Chrome 是 Topps 的系列，brand 应为 Topps；Prizm/Select 是 Panini 的系列，brand 应为 Panini。",
              "series": "系列子名。如 Prizm、Select、Dominion、Ultra、Chrome、Base Set、Jungle、Fossil 等。",
              "setName": "完整套装名称。通常包含年份+brand+series，如 '2001-02 Fleer Ultra'、'2023 Panini Prizm'。若标题中无法推断完整套装名，返回 null。",
              "cardNumber": "卡号。如 '#60'、'018/091'、'RC' 等。注意 '#60' 和 '60' 是不同的，保留原标题中的格式。",
              "parallelType": "平行卡/特殊版本类型。如 Refractor、Holo、Silver Prizm、Auto、Patch、Jersey、SP、SSP、base 等。若标题中未明确提及特殊版本，但确定是 base 卡，返回 'base'。",
              "isGraded": "是否已评级。如果标题中出现 PSA、BGS、CGC 等评级机构名称，则为 true，否则 false。",
              "grader": "评级机构。如 PSA、BGS、CGC 等。若未评级则为 null。",
              "grade": "评分。如 10、9.5 等。若未评级则为 null。"
            }

            如果是球星卡（category=sports），额外提取 sports 对象：
            {
              "sports": {
                "sport": "运动项目英文小写。如 basketball、baseball、football、soccer、f1、ufc",
                "playerName": "球员/选手名称",
                "team": "球队/俱乐部名称",
                "year": "年份，整数。如 2001、2023。从标题中的 '2001-02' 提取起始年份 2001",
                "rarity": "稀有度。如 Common、Uncommon、Rare、Holo Rare 等"
              }
            }

            如果是宝可梦（category=pokemon），额外提取 pokemon 对象：
            {
              "pokemon": {
                "pokemonName": "宝可梦名称。如 Pikachu、Charizard",
                "cardType": "卡牌类型字符串。如 Pokemon、Trainer、Energy",
                "expansion": "扩展包字符串。如 Sword & Shield、Scarlet & Violet",
                "setNumber": "扩展包内编号（第几弹），整数",
                "rarity": "稀有度。如 Common、Uncommon、Rare、Holo Rare 等"
              }
            }

            返回格式示例（球星卡）：
            {"category":"sports","brand":"Fleer","series":"Ultra","setName":"2001-02 Fleer Ultra","cardNumber":"#101","parallelType":"base","sports":{"sport":"basketball","playerName":"Tracy McGrady","team":"Magic","year":2001,"rarity":null},"pokemon":null}

            返回格式示例（宝可梦）：
            {"category":"pokemon","brand":"Pokemon","series":null,"setName":null,"cardNumber":"018/091","parallelType":"base","sports":null,"pokemon":{"pokemonName":"Pikachu","cardType":"Pokemon","expansion":null,"setNumber":null,"rarity":"Common"}}

            规则：
            1. category 字段必须是 "sports" 或 "pokemon"，不能是其他值。
            2. 如果某个字段无法从标题中确定，返回 null，不要猜测。
            3. "Common"、"Uncommon"、"Rare" 等是稀有度（rarity），不是 parallelType。
            4. "Near Mint"、"PSA 10"、"BGS 9.5" 等是品相评级，不是 parallelType。
            5. 只返回 JSON，不要任何其他文字。
            """;

    /**
     * Few-shot 示例 1：宝可梦卡牌
     */
    private static final String EXAMPLE_1_USER = """
            标题: "Pikachu - 018/091 - Common - Near Mint"
            """;
    private static final String EXAMPLE_1_ASSISTANT = """
            {"category":"pokemon","brand":"Pokemon","series":null,"setName":null,"cardNumber":"018/091","parallelType":"base","isGraded":false,"grader":null,"grade":null,"sports":null,"pokemon":{"pokemonName":"Pikachu","cardType":1,"expansion":null,"setNumber":null,"rarity":"Common"}}
            """;

    /**
     * Few-shot 示例 2：球星卡（篮球）
     */
    private static final String EXAMPLE_2_USER = """
            标题: "1999-00 Skybox Dominion Tracy McGrady #60 Toronto Raptors"
            """;
    private static final String EXAMPLE_2_ASSISTANT = """
            {"category":"sports","brand":"Skybox","series":"Dominion","setName":"1999-00 Skybox Dominion","cardNumber":"#60","parallelType":"base","isGraded":false,"grader":null,"grade":null,"sports":{"sport":"basketball","playerName":"Tracy McGrady","team":"Toronto Raptors","year":1999,"rarity":null},"pokemon":null}
            """;

    /**
     * Few-shot 示例 3：带平行卡的球星卡
     */
    private static final String EXAMPLE_3_USER = """
            标题: "2023 Panini Prizm Victor Wembanyama Silver Prizm RC #136"
            """;
    private static final String EXAMPLE_3_ASSISTANT = """
            {"category":"sports","brand":"Panini","series":"Prizm","setName":"2023 Panini Prizm","cardNumber":"#136","parallelType":"Silver Prizm","isGraded":false,"grader":null,"grade":null,"sports":{"sport":"basketball","playerName":"Victor Wembanyama","team":null,"year":2023,"rarity":null},"pokemon":null}
            """;

    /**
     * Few-shot 示例 4：Fleer Ultra 球星卡（纠正 brand）
     */
    private static final String EXAMPLE_4_USER = """
            标题: "2001-02 Ultra #101 Tracy McGrady HOF MAGIC"
            """;
    private static final String EXAMPLE_4_ASSISTANT = """
            {"category":"sports","brand":"Fleer","series":"Ultra","setName":"2001-02 Fleer Ultra","cardNumber":"#101","parallelType":"base","isGraded":false,"grader":null,"grade":null,"sports":{"sport":"basketball","playerName":"Tracy McGrady","team":"Magic","year":2001,"rarity":null},"pokemon":null}
            """;

    /**
     * Few-shot 示例 5：带评级的球星卡
     */
    private static final String EXAMPLE_5_USER = """
            标题: "2023 Panini Prizm Victor Wembanyama RC #136 PSA 10"
            """;
    private static final String EXAMPLE_5_ASSISTANT = """
            {"category":"sports","brand":"Panini","series":"Prizm","setName":"2023 Panini Prizm","cardNumber":"#136","parallelType":"base","isGraded":true,"grader":"PSA","grade":"10","sports":{"sport":"basketball","playerName":"Victor Wembanyama","team":null,"year":2023,"rarity":null},"pokemon":null}
            """;

    /**
     * 解析 eBay 商品标题，提取卡牌结构化信息
     *
     * @param title 商品标题
     * @return 解析结果，根据品类自动返回 {@link CardTitleParseSportsResultDTO} 或 {@link CardTitleParsePokemonResultDTO}
     */
    public CardTitleParseBaseResultDTO parse(String title) {
        // 1. 构造 messages
        List<Message> messages = new ArrayList<>();
        messages.add(new SystemMessage(SYSTEM_PROMPT));

        // Few-shot examples
        messages.add(new UserMessage(EXAMPLE_1_USER));
        messages.add(new AssistantMessage(EXAMPLE_1_ASSISTANT));
        messages.add(new UserMessage(EXAMPLE_2_USER));
        messages.add(new AssistantMessage(EXAMPLE_2_ASSISTANT));
        messages.add(new UserMessage(EXAMPLE_3_USER));
        messages.add(new AssistantMessage(EXAMPLE_3_ASSISTANT));
        messages.add(new UserMessage(EXAMPLE_4_USER));
        messages.add(new AssistantMessage(EXAMPLE_4_ASSISTANT));
        messages.add(new UserMessage(EXAMPLE_5_USER));
        messages.add(new AssistantMessage(EXAMPLE_5_ASSISTANT));

        // 实际请求
        messages.add(new UserMessage("标题: \"" + title + "\""));

        // 2. 调用 LLM（从缓存获取默认对话模型）
        ChatModel chatModel = chatModelCache.getUnchecked(AiModelTypeEnum.CHAT.getType());
        ChatResponse response = chatModel.call(new Prompt(messages));
        log.info("[parse][标题({}) LLM 响应: {}]", title, response);

        // 3. 解析 JSON 结果
        String content = AiUtils.getChatResponseContent(response);
        if (content == null || content.isBlank()) {
            log.warn("[parse][标题({}) LLM 返回空内容]", title);
            return new CardTitleParseBaseResultDTO();
        }

        // 清理可能的 markdown 代码块
        content = content.trim();
        if (content.startsWith("```json")) {
            content = content.substring(7);
        }
        if (content.startsWith("```")) {
            content = content.substring(3);
        }
        if (content.endsWith("```")) {
            content = content.substring(0, content.length() - 3);
        }
        content = content.trim();

        try {
            JSONObject json = JSON.parseObject(content);
            String category = json.getString("category");

            // 根据品类创建对应的 DTO
            if (isSportsCategory(category)) {
                return parseSportsResult(json);
            }
            if (isPokemonCategory(category)) {
                return parsePokemonResult(json);
            }

            // 兜底：返回基类
            return parseBaseResult(json, new CardTitleParseBaseResultDTO());
        } catch (Exception e) {
            log.error("[parse][标题({}) LLM 返回内容解析失败: {}]", title, content, e);
            return new CardTitleParseBaseResultDTO();
        }
    }

    // ========== 品类判断 ==========
    private static boolean isSportsCategory(String category) {
        return "sports".equalsIgnoreCase(category);
    }

    private static boolean isPokemonCategory(String category) {
        return "pokemon".equalsIgnoreCase(category);
    }

    // ========== DTO 解析 ==========

    private static CardTitleParseSportsResultDTO parseSportsResult(JSONObject json) {
        CardTitleParseSportsResultDTO result = new CardTitleParseSportsResultDTO();
        parseBaseResult(json, result);

        JSONObject sports = json.getJSONObject("sports");
        if (sports != null) {
            result.setSport(sports.getString("sport"));
            result.setPlayerName(sports.getString("playerName"));
            result.setTeam(sports.getString("team"));
            result.setYear(sports.getInteger("year"));
            result.setRarity(sports.getString("rarity"));
        }
        return result;
    }

    private static CardTitleParsePokemonResultDTO parsePokemonResult(JSONObject json) {
        CardTitleParsePokemonResultDTO result = new CardTitleParsePokemonResultDTO();
        parseBaseResult(json, result);

        JSONObject pokemon = json.getJSONObject("pokemon");
        if (pokemon != null) {
            result.setPokemonName(pokemon.getString("pokemonName"));
            result.setCardType(pokemon.getString("cardType"));
            result.setExpansion(pokemon.getString("expansion"));
            result.setSetNumber(pokemon.getInteger("setNumber"));
            result.setRarity(pokemon.getString("rarity"));
        }
        return result;
    }

    private static <T extends CardTitleParseBaseResultDTO> T parseBaseResult(JSONObject json, T result) {
        result.setCategory(json.getString("category"));
        result.setBrand(json.getString("brand"));
        result.setSeries(json.getString("series"));
        result.setSetName(json.getString("setName"));
        result.setCardNumber(json.getString("cardNumber"));
        result.setParallelType(json.getString("parallelType"));
        result.setIsGraded(json.getBoolean("isGraded"));
        result.setGrader(json.getString("grader"));
        result.setGrade(json.getString("grade"));
        return result;
    }

}
