package com.starcard.module.agent.framework.ebaysold.core.dto;

import lombok.Data;

import java.util.List;

/**
 * eBay Sold 搜索结果 DTO
 *
 * @author 星卡
 */
@Data
public class EbaySoldSearchRespDTO {

    /** 商品总数 */
    private Integer total;
    /** 商品条目列表 */
    private List<EbaySoldItemDTO> items;
    /** 原始响应数据 */
    private String rawData;

}
