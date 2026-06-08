package com.starcard.module.agent.dal.dataobject.agentcardextpokemon;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌宝可梦扩展 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_ext_pokemon")
@KeySequence("starcard_agent_card_ext_pokemon_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardExtPokemonDO extends BaseDO {

    /**
     * id 同基础表id
     */
    @TableId
    private Long id;
    /**
     * 宝可梦名称
     */
    private String pokemonName;
    /**
     * 卡牌类型。如 Pokemon、Trainer、Energy
     */
    private String cardType;
    /**
     * 扩展包。如 Sword & Shield、Scarlet & Violet
     */
    private String expansion;
    /**
     * 扩展包内编号（第几弹）
     */
    private Integer setNumber;
    /**
     * 稀有度
     */
    private String rarity;
    /**
     * HP值
     */
    private Integer hp;


}