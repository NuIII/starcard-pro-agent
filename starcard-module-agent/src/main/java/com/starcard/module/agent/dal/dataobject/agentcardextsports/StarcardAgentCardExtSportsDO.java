package com.starcard.module.agent.dal.dataobject.agentcardextsports;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌球星卡扩展 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_ext_sports")
@KeySequence("starcard_agent_card_ext_sports_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardExtSportsDO extends BaseDO {

    /**
     * id 同基础表id
     */
    @TableId
    private Long id;
    /**
     * 运动项目（1-basketball；2-baseball；3-soccer；4-football；5-f1；6-ufc）
     */
    private String sport;
    /**
     * 球员完整名
     */
    private String playerName;
    /**
     * 球队
     */
    private String team;
    /**
     * 发行年份
     */
    private Integer year;
    /**
     * 稀有度
     */
    private String rarity;


}