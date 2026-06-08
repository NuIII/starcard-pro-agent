package com.starcard.module.agent.dal.dataobject.agentcardbase;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;

/**
 * 卡牌基础主 DO
 *
 * @author QiCheng.Wang
 */
@TableName("starcard_agent_card_base")
@KeySequence("starcard_agent_card_base_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StarcardAgentCardBaseDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 品类(1-sports_card；2-pokemon_card)
     */
    private Integer category;
    /**
     * 发行商：（1-Panini; 2-Topps；3-Pokemon Company）
     */
    private Integer brand;
    /**
     * 系列名称（如 Prizm、Optic、Sapphire）
     */
    private String series;
    /**
     * 发行年份+系列全称，如「2023-24 Prizm」
     */
    private String setName;
    /**
     * 图录号
     */
    private String cardNumber;
    /**
     * 平行折射类型名称（如 Base、Gold、Black Diamond、Silver）
     */
    private String parallelType;
    /**
     * 卡名
     */
    private String cardName;
    /**
     * 平行折射卡所属的基础卡id
     */
    private Long parentId;
    /**
     * 是否已评级
     */
    private Boolean isGraded;
    /**
     * 评级机构
     */
    private String grader;
    /**
     * 评分
     */
    private String grade;
    /**
     * 产品图
     */
    private String imageProductUrl;


}