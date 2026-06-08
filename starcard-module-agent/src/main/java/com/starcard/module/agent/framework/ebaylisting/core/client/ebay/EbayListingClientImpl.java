package com.starcard.module.agent.framework.ebaylisting.core.client.ebay;

import cn.hutool.core.util.URLUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.starcard.module.agent.framework.ebaylisting.core.client.AbstractEbayListingClient;
import com.starcard.module.agent.framework.ebaylisting.core.dto.EbayListingItemDTO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * eBay 商品搜索客户端
 * <p>
 * 调用 eBay Browse API 的 /item_summary/search 接口。
 *
 * @author 星卡
 */
public class EbayListingClientImpl extends AbstractEbayListingClient<EbayListingConfig> {

    private static final String PROD_API_BASE_URL = "https://api.ebay.com/buy/browse/v1";
    private static final String PROD_TOKEN_URL = "https://api.ebay.com/identity/v1/oauth2/token";
    private static final String SANDBOX_API_BASE_URL = "https://api.sandbox.ebay.com/buy/browse/v1";
    private static final String SANDBOX_TOKEN_URL = "https://api.sandbox.ebay.com/identity/v1/oauth2/token";

    /**
     * 缓存已获取的 access token
     */
    private String accessToken;

    /**
     * access token 过期时间戳（毫秒）
     */
    private long accessTokenExpireAt;

    public EbayListingClientImpl(Long id, EbayListingConfig config) {
        super(id, config);
    }

    @Override
    protected String doSearch(String keyword) {
        // 1. 确保有 access token
        String token = resolveAccessToken();

        // 2. 发起搜索请求
        String url = getApiBaseUrl() + "/item_summary/search?q=" + URLUtil.encodeQuery(keyword)
                + "&limit=10";
        try (HttpResponse response = HttpRequest.get(url)
                .header("Authorization", "Bearer " + token)
                .header("X-EBAY-C-MARKETPLACE-ID", "EBAY_US")
                .timeout(15000)
                .execute()) {
            return response.body();
        }
    }

    @Override
    protected List<EbayListingItemDTO> parseItems(String responseJson) {
        JSONObject json = JSONObject.parseObject(responseJson);
        JSONArray summaries = json.getJSONArray("itemSummaries");
        if (summaries == null || summaries.isEmpty()) {
            return Collections.emptyList();
        }

        List<EbayListingItemDTO> items = new ArrayList<>();
        for (int i = 0; i < summaries.size(); i++) {
            JSONObject item = summaries.getJSONObject(i);
            EbayListingItemDTO dto = new EbayListingItemDTO();

            // 基础信息
            dto.setItemId(item.getString("itemId"));
            dto.setLegacyItemId(item.getString("legacyItemId"));
            dto.setTitle(item.getString("title"));
            dto.setItemHref(item.getString("itemHref"));
            dto.setItemWebUrl(item.getString("itemWebUrl"));
            dto.setCondition(item.getString("condition"));
            dto.setConditionId(item.getString("conditionId"));
            dto.setAdultOnly(item.getBoolean("adultOnly"));
            dto.setAvailableCoupons(item.getBoolean("availableCoupons"));
            dto.setTopRatedBuyingExperience(item.getBoolean("topRatedBuyingExperience"));
            dto.setPriorityListing(item.getBoolean("priorityListing"));
            dto.setItemCreationDate(item.getString("itemCreationDate"));
            dto.setItemOriginDate(item.getString("itemOriginDate"));
            dto.setListingMarketplaceId(item.getString("listingMarketplaceId"));
            dto.setBidPrice(item.getString("bidPrice"));
            dto.setBidCount(item.getInteger("bidCount"));

            // 分类
            JSONArray leafCatIds = item.getJSONArray("leafCategoryIds");
            if (leafCatIds != null) {
                dto.setLeafCategoryIds(leafCatIds.toJavaList(String.class));
            }
            JSONArray categoriesArr = item.getJSONArray("categories");
            if (categoriesArr != null && !categoriesArr.isEmpty()) {
                List<EbayListingItemDTO.CategoryDTO> categories = new ArrayList<>();
                for (int j = 0; j < categoriesArr.size(); j++) {
                    JSONObject cat = categoriesArr.getJSONObject(j);
                    EbayListingItemDTO.CategoryDTO catDTO = new EbayListingItemDTO.CategoryDTO();
                    catDTO.setCategoryId(cat.getString("categoryId"));
                    catDTO.setCategoryName(cat.getString("categoryName"));
                    categories.add(catDTO);
                }
                dto.setCategories(categories);
            }

            // 价格（嵌套对象）
            JSONObject priceObj = item.getJSONObject("price");
            if (priceObj != null) {
                dto.setPrice(priceObj.getString("value"));
                dto.setCurrency(priceObj.getString("currency"));
                dto.setConvertedFromValue(priceObj.getString("convertedFromValue"));
                dto.setConvertedFromCurrency(priceObj.getString("convertedFromCurrency"));
            }

            // 图片
            JSONObject imageObj = item.getJSONObject("image");
            if (imageObj != null) {
                dto.setImageUrl(imageObj.getString("imageUrl"));
            }
            dto.setThumbnailImages(extractImageUrls(item.getJSONArray("thumbnailImages")));
            dto.setAdditionalImages(extractImageUrls(item.getJSONArray("additionalImages")));

            // 卖家（嵌套对象）
            JSONObject sellerObj = item.getJSONObject("seller");
            if (sellerObj != null) {
                dto.setSellerUsername(sellerObj.getString("username"));
                dto.setSellerFeedbackPercentage(sellerObj.getString("feedbackPercentage"));
                dto.setSellerFeedbackScore(sellerObj.getInteger("feedbackScore"));
            }

            // 物流与位置
            JSONArray shippingArr = item.getJSONArray("shippingOptions");
            if (shippingArr != null && !shippingArr.isEmpty()) {
                dto.setShippingCostType(shippingArr.getJSONObject(0).getString("shippingCostType"));
            }
            JSONObject locationObj = item.getJSONObject("itemLocation");
            if (locationObj != null) {
                dto.setItemLocationCountry(locationObj.getString("country"));
                dto.setItemLocationPostalCode(locationObj.getString("postalCode"));
            }

            // 购买选项
            JSONArray buyingOptions = item.getJSONArray("buyingOptions");
            if (buyingOptions != null) {
                dto.setBuyingOptions(buyingOptions.toJavaList(String.class));
            }

            items.add(dto);
        }
        return items;
    }

    private List<String> extractImageUrls(JSONArray images) {
        if (images == null || images.isEmpty()) {
            return null;
        }
        List<String> urls = new ArrayList<>();
        for (int i = 0; i < images.size(); i++) {
            JSONObject img = images.getJSONObject(i);
            if (img != null) {
                urls.add(img.getString("imageUrl"));
            }
        }
        return urls;
    }

    /**
     * 获取有效的 access token
     */
    private String resolveAccessToken() {
        if (accessToken != null && System.currentTimeMillis() < accessTokenExpireAt) {
            return accessToken;
        }
        return fetchAccessToken();
    }

    /**
     * 通过 OAuth 2.0 Client Credentials 获取 access token
     */
    private synchronized String fetchAccessToken() {
        if (accessToken != null && System.currentTimeMillis() < accessTokenExpireAt) {
            return accessToken;
        }
        String appId = config.getAppId();
        String certId = config.getCertId();
        try (HttpResponse response = HttpRequest.post(getTokenUrl())
                .header("Content-Type", "application/x-www-form-urlencoded")
                .basicAuth(appId, certId)
                .form("grant_type", "client_credentials")
                .form("scope", "https://api.ebay.com/oauth/api_scope")
                .timeout(10000)
                .execute()) {
            JSONObject json = JSONObject.parseObject(response.body());
            this.accessToken = json.getString("access_token");
            // 提前 60 秒过期，避免边界请求失败
            int expiresIn = json.getIntValue("expires_in");
            this.accessTokenExpireAt = System.currentTimeMillis() + (expiresIn - 60) * 1000L;
            return accessToken;
        }
    }

    private String getApiBaseUrl() {
        return "sandbox".equals(config.getEnvironment()) ? SANDBOX_API_BASE_URL : PROD_API_BASE_URL;
    }

    private String getTokenUrl() {
        return "sandbox".equals(config.getEnvironment()) ? SANDBOX_TOKEN_URL : PROD_TOKEN_URL;
    }

}
