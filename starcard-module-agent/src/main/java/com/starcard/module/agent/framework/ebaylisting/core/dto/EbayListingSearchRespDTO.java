package com.starcard.module.agent.framework.ebaylisting.core.dto;

import lombok.Data;

import java.util.List;

/**
 * eBay Browse API 商品搜索结果 DTO
 *
 * @author 星卡
 */
@Data
public class EbayListingSearchRespDTO {

    /** 请求 URL */
    private String href;
    /** 商品总数 */
    private Integer total;
    /** 下一页 URL */
    private String next;
    /** 每页数量 */
    private Integer limit;
    /** 偏移量 */
    private Integer offset;
    /** 商品列表 */
    private List<EbayListingItemDTO> itemSummaries;
    /** 原始响应报文 */
    private String rawData;

}
