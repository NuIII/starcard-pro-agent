package com.starcard.module.agent.service.agentcardparse;

import com.starcard.framework.common.enums.CommonStatusEnum;
import com.starcard.module.agent.dal.dataobject.agentcardbase.StarcardAgentCardBaseDO;
import com.starcard.module.agent.dal.dataobject.agentcardextpokemon.StarcardAgentCardExtPokemonDO;
import com.starcard.module.agent.dal.dataobject.agentcardextsports.StarcardAgentCardExtSportsDO;
import com.starcard.module.agent.enums.AgentCardCategoryEnum;
import com.starcard.module.agent.service.agentcardbase.StarcardAgentCardBaseService;
import com.starcard.module.agent.service.agentcardextpokemon.StarcardAgentCardExtPokemonService;
import com.starcard.module.agent.service.agentcardextsports.StarcardAgentCardExtSportsService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.starcard.framework.common.enums.CommonBoolEnum;
import com.starcard.module.agent.dal.dataobject.agentcardparselog.StarcardAgentCardParseLogDO;
import com.starcard.module.agent.service.agentcardparselog.StarcardAgentCardParseLogService;
import com.starcard.module.agent.service.cardparse.CardTitleParser;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParseBaseResultDTO;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParsePokemonResultDTO;
import com.starcard.module.agent.service.cardparse.dto.CardTitleParseSportsResultDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.function.BiConsumer;
import java.util.function.Function;

/**
 * eBay 卡牌解析公共辅助类
 * <p>
 * 封装 Listing / Sold 共通的解析入库逻辑：保存 card_base、保存 ext 扩展表、记录解析日志
 *
 * @author 星卡
 */
@Slf4j
@Component
public class AgentCardParseHelper {

    @Resource
    private StarcardAgentCardBaseService cardBaseService;
    @Resource
    private StarcardAgentCardExtSportsService extSportsService;
    @Resource
    private StarcardAgentCardExtPokemonService extPokemonService;
    @Resource
    private CardTitleParser cardTitleParser;
    @Resource
    private StarcardAgentCardParseLogService parseLogService;

    /**
     * 保存或更新卡牌基础主表
     *
     * @param parse    标题解析结果
     * @param title    商品标题（作为 cardName）
     * @param imageUrl 商品图片 URL
     * @return 卡牌基础主 DO；无效或匹配失败返回 null
     */
    public StarcardAgentCardBaseDO saveCardBase(CardTitleParseBaseResultDTO parse, String title, String imageUrl) {
        if (!parse.isValid()) {
            return null;
        }

        return cardBaseService.getOrCreateByUniqueKey(
                new StarcardAgentCardBaseDO()
                        .setCategory(parse.getCategoryCode())
                        .setBrand(parse.getBrandCode())
                        .setSeries(parse.getSeries())
                        .setSetName(parse.getSetName())
                        .setCardNumber(parse.getCardNumber())
                        .setParallelType(parse.getParallelType())
                        .setCardName(title)
                        .setImageProductUrl(imageUrl)
                        .setIsGraded(parse.getIsGraded())
                        .setGrader(parse.getGrader())
                        .setGrade(parse.getGrade())
        );
    }

    /**
     * 根据品类保存扩展表（sports 或 pokemon）
     *
     * @param parse      标题解析结果
     * @param cardBaseId 卡牌基础主表 ID
     */
    public void saveExt(CardTitleParseBaseResultDTO parse, Long cardBaseId) {
        if (AgentCardCategoryEnum.SPORTS.getCode().equals(parse.getCategoryCode())) {
            CardTitleParseSportsResultDTO sportsResult = (CardTitleParseSportsResultDTO) parse;
            extSportsService.insertOrUpdate(
                    new StarcardAgentCardExtSportsDO()
                            .setId(cardBaseId)
                            .setSport(sportsResult.getSport())
                            .setPlayerName(sportsResult.getPlayerName())
                            .setTeam(sportsResult.getTeam())
                            .setYear(sportsResult.getYear())
                            .setRarity(sportsResult.getRarity())
            );
        }
        if (AgentCardCategoryEnum.POKEMON.getCode().equals(parse.getCategoryCode())) {
            CardTitleParsePokemonResultDTO pokemonResult = (CardTitleParsePokemonResultDTO) parse;
            extPokemonService.insertOrUpdate(
                    new StarcardAgentCardExtPokemonDO()
                            .setId(cardBaseId)
                            .setCardType(pokemonResult.getCardType())
                            .setPokemonName(pokemonResult.getPokemonName())
                            .setExpansion(pokemonResult.getExpansion())
                            .setSetNumber(pokemonResult.getSetNumber())
                            .setRarity(pokemonResult.getRarity())
            );
        }
    }

    // ========== 回调方式的模板方法：统一解析流程 ==========

    /**
     * 统一解析入库流程模板
     *
     * @param item       平台原始 item
     * @param titleFn    取标题
     * @param imageUrlFn 取图片 URL
     * @param platform   平台标识
     * @param priceSaver 价格保存回调（item, cardBaseId）
     * @param <T>        item 泛型
     */
    public <T> void processItem(
            T item,
            Function<T, String> titleFn,
            Function<T, String> imageUrlFn,
            String platform,
            BiConsumer<T, StarcardAgentCardBaseDO> priceSaver
    ) {
        String title = titleFn.apply(item);
        String imageUrl = imageUrlFn.apply(item);

        CardTitleParseBaseResultDTO parse = cardTitleParser.parse(title);
        StarcardAgentCardBaseDO cardBase = saveCardBase(parse, title, imageUrl);

        // 统一记录解析日志
        insertParseLog(title, parse, cardBase != null, platform);

        if (cardBase == null) {
            return;
        }

        saveExt(parse, cardBase.getId());
        priceSaver.accept(item, cardBase);
    }

    /**
     * 插入解析日志（异常捕获，不影响主流程）
     */
    private void insertParseLog(String title, CardTitleParseBaseResultDTO parse, boolean success, String platform) {
        try {
            StarcardAgentCardParseLogDO log = new StarcardAgentCardParseLogDO()
                    .setTitle(title)
                    .setTitleJson(JSON.toJSONString(parse, SerializerFeature.WriteMapNullValue))
                    .setStatus(success ? CommonStatusEnum.ENABLE.getStatus() : CommonStatusEnum.DISABLE.getStatus())
                    .setIsHandle(CommonBoolEnum.NO.getCode())
                    .setSourcePlatform(platform);
            parseLogService.insertIgnore(log);
        } catch (Exception e) {
            log.error("[insertParseLog] 日志入库失败, title={}", title, e);
        }
    }

}
