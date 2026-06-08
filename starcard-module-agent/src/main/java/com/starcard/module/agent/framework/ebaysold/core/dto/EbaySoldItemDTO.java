package com.starcard.module.agent.framework.ebaysold.core.dto;

import lombok.Data;

/**
 * eBay Sold 商品条目 DTO
 *
 * @author 星卡
 */
@Data
public class EbaySoldItemDTO {

    /** 商品标题 */
    private String title;
    /** 成交价格 */
    private String soldPrice;
    /** 成交货币单位 */
    private String soldCurrency;
    /** 运费 */
    private String shippingPrice;
    /** 运费货币单位 */
    private String shippingCurrency;
    /** 总价格（含运费） */
    private String totalPrice;
    /** 拍卖结束时间 */
    private String endedAt;
    /** 商品 ID */
    private String itemId;
    /** 商品链接 */
    private String url;
    /** 搜索关键词 */
    private String keyword;
    /** 分类 ID */
    private String categoryId;
    /** 分类名称 */
    private String category;
    /** 运费类型（如 paid） */
    private String shippingType;
    /** 成色 */
    private String condition;
    /** 成色 ID */
    private Integer conditionId;
    /** 卖家用户名 */
    private String sellerUsername;
    /** 卖家好评率 */
    private Double sellerPositivePercent;
    /** 卖家反馈率 */
    private Double sellerFeedbackPercent;
    /** 卖家信用评分 */
    private Integer sellerFeedbackScore;
    /** 抓取时间 */
    private String scrapedAt;
    /** 更新时间 */
    private String updatedAt;

}
