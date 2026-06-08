package com.starcard.module.agent.framework.psa.core.dto;

import lombok.Data;

/**
 * PSA 卡片存量报告 DTO
 *
 * @author 星卡
 */
@Data
public class PsaCardsPopulationRespDTO {

    /**
     * Spec ID
     */
    private Integer specId;

    /**
     * 卡片编号（在该系列中的编号）
     */
    private String cardNumber;

    /**
     * 卡片名称
     */
    private String subject;

    /**
     * 变体/平行
     */
    private String variety;

    /**
     * 系列名称
     */
    private String setName;

    /**
     * 年份
     */
    private String year;

    /**
     * 等级分布
     */
    private PsaGradeDistributionDTO psaPop;

    /**
     * 半级数量总计
     */
    private Integer halfGradeTotal;

    /**
     * 合格级数量总计
     */
    private Integer qualifiedGradeTotal;

}
