package com.starcard.module.agent.framework.ebaylisting.core.dto;

import lombok.Data;

import java.util.List;

/**
 * eBay Browse API 商品条目 DTO
 *
 * @author 星卡
 */
@Data
public class EbayListingItemDTO {

    // ========== 基础信息 ==========
    /** 商品 ID */
    private String itemId;
    /** 传统商品 ID */
    private String legacyItemId;
    /** 标题 */
    private String title;
    /** 商品 API 链接 */
    private String itemHref;
    /** 商品网页链接 */
    private String itemWebUrl;
    /** 成色 */
    private String condition;
    /** 成色 ID */
    private String conditionId;
    /** 是否成人商品 */
    private Boolean adultOnly;
    /** 是否有可用优惠券 */
    private Boolean availableCoupons;
    /** 是否 Top Rated Plus */
    private Boolean topRatedBuyingExperience;
    /** 是否优先 listing */
    private Boolean priorityListing;
    /** 商品创建时间 */
    private String itemCreationDate;
    /** 商品原始发布时间 */
    private String itemOriginDate;
    /** 所在市场 ID */
    private String listingMarketplaceId;

    // ========== 分类 ==========
    /** 叶子分类 ID 列表 */
    private List<String> leafCategoryIds;
    /** 分类列表 */
    private List<CategoryDTO> categories;

    // ========== 价格 ==========
    /** 当前价 */
    private String price;
    private String bidPrice;
    private Integer bidCount;
    /** 货币单位 */
    private String currency;
    /** 转换前价格 */
    private String convertedFromValue;
    /** 转换前货币 */
    private String convertedFromCurrency;

    // ========== 图片 ==========
    /** 主图 URL */
    private String imageUrl;
    /** 缩略图 URL 列表 */
    private List<String> thumbnailImages;
    /** 附加图 URL 列表 */
    private List<String> additionalImages;

    // ========== 卖家 ==========
    /** 卖家用户名 */
    private String sellerUsername;
    /** 好评率 */
    private String sellerFeedbackPercentage;
    /** 信用评分 */
    private Integer sellerFeedbackScore;

    // ========== 物流与位置 ==========
    /** 运费类型（FIXED / CALCULATED） */
    private String shippingCostType;
    /** 发货国家 */
    private String itemLocationCountry;
    /** 发货邮编 */
    private String itemLocationPostalCode;

    // ========== 购买选项 ==========
    /** 购买方式（FIXED_PRICE / AUCTION / BEST_OFFER） */
    private List<String> buyingOptions;

    @Data
    public static class CategoryDTO {
        /** 分类 ID */
        private String categoryId;
        /** 分类名称 */
        private String categoryName;
    }

}
