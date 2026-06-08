package com.starcard.module.agent.framework.psa.core.dto;

import lombok.Data;

import java.util.Map;

/**
 * PSA 等级分布
 *
 * @author 星卡
 */
@Data
public class PsaGradeDistributionDTO {

    /**
     * 总评级数量
     */
    private Integer total;

    /**
     * 各等级存量，key 为等级名称（如 grade10、grade9、grade8_5、auth 等），value 为数量
     */
    private Map<String, Integer> grades;

}
