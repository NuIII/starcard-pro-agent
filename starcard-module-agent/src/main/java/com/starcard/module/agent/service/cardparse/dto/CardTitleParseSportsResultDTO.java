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
public class CardTitleParseSportsResultDTO extends CardTitleParseBaseResultDTO {

    /** 运动项目（1-basketball；2-baseball；3-soccer；4-football；5-f1；6-ufc） */
    private String sport;
    /** 球员名称 */
    private String playerName;
    /** 球队名称 */
    private String team;
    /** 年份 */
    private Integer year;
    /** 稀有度 */
    private String rarity;

}
