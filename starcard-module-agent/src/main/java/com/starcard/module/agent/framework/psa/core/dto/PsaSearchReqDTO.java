package com.starcard.module.agent.framework.psa.core.dto;

import lombok.Data;

/**
 * PSA 查询请求 DTO
 *
 * @author 星卡
 */
@Data
public class PsaSearchReqDTO {

    /**
     * 系列名称（如 Surging Sparks）
     */
    private String setName;

    /**
     * PSA 系列页面 URL
     */
    private String setUrl;

    /**
     * PSA 证书编号
     */
    private String certNumber;

}
