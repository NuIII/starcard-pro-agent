package com.starcard.module.agent.framework.psa.core.dto;

import lombok.Data;

import java.util.List;

/**
 * PSA 查询结果 DTO
 *
 * @author 星卡
 */
@Data
public class PsaSearchRespDTO {

    /**
     * 结果总数
     */
    private Integer total;

    /**
     * 卡片存量列表
     */
    private List<PsaCardsPopulationRespDTO> items;

    /**
     * 原始响应报文（JSON 字符串）
     */
    private String rawData;

}
