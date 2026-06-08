package com.starcard.module.agent.service.cardparse.dto;

import lombok.Data;

/**
 * 卡牌标题解析结果 DTO
 * <p>
 * 从 eBay 商品标题中提取的 6 个核心字段
 *
 * @author 星卡
 */
@Data
public class CardTitleParsePokemonResultDTO extends CardTitleParseBaseResultDTO {

    /** 宝可梦名称 */
    private String pokemonName;
    /** 卡牌类型。如 Pokemon、Trainer、Energy */
    private String cardType;
    /** 扩展包。如 Sword & Shield、Scarlet & Violet */
    private String expansion;
    /** 扩展包内编号（第几弹） */
    private Integer setNumber;
    /** 稀有度 */
    private String rarity;

}
