package com.starcard.module.agent.framework.ebaysold.core.client.ebaysold;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.starcard.module.agent.framework.ebaysold.core.client.AbstractEbaySoldClient;
import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldItemDTO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * eBay Sold Listings 搜索客户端（Apify）
 * <p>
 * 调用 Apify 的 eBay Sold Listings actor 获取已售商品数据。
 *
 * @author 星卡
 */
public class EbaySoldClientImpl extends AbstractEbaySoldClient<EbaySoldConfig> {

    private static final String APIFY_API_BASE_URL =
            "https://api.apify.com/v2/acts/caffein.dev~ebay-sold-listings";

    private static final int DEFAULT_TIMEOUT = 60000;

    public EbaySoldClientImpl(Long id, EbaySoldConfig config) {
        super(id, config);
    }

    @Override
    protected String doSearch(String keyword) {
        String url = APIFY_API_BASE_URL + "/run-sync-get-dataset-items?token=" + config.getApiToken();

        JSONObject body = new JSONObject();
        List<String> keywords = new ArrayList<>();
        keywords.add(keyword);
        body.put("keywords", keywords);
        body.put("count", 10);
        try (HttpResponse response = HttpRequest.post(url)
                .header("Content-Type", "application/json")
                .body(body.toJSONString())
                .timeout(DEFAULT_TIMEOUT)
                .execute()) {
            return response.body();
        }
    }

    @Override
    protected Integer parseTotal(String responseJson) {
        JSONArray arr = parseJsonArray(responseJson);
        return arr != null ? arr.size() : 0;
    }

    @Override
    protected List<EbaySoldItemDTO> parseItems(String responseJson) {
        JSONArray arr = parseJsonArray(responseJson);
        if (arr == null || arr.isEmpty()) {
            return Collections.emptyList();
        }

        List<EbaySoldItemDTO> items = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            JSONObject item = arr.getJSONObject(i);
            EbaySoldItemDTO dto = new EbaySoldItemDTO();

            dto.setTitle(item.getString("title"));
            dto.setSoldPrice(item.getString("soldPrice"));
            dto.setSoldCurrency(item.getString("soldCurrency"));
            dto.setShippingPrice(item.getString("shippingPrice"));
            dto.setShippingCurrency(item.getString("shippingCurrency"));
            dto.setTotalPrice(item.getString("totalPrice"));
            dto.setEndedAt(item.getString("endedAt"));
            dto.setItemId(item.getString("itemId"));
            dto.setUrl(item.getString("url"));
            dto.setKeyword(item.getString("keyword"));
            dto.setCategoryId(item.getString("categoryId"));
            dto.setCategory(item.getString("category"));
            dto.setShippingType(item.getString("shippingType"));
            dto.setCondition(item.getString("condition"));
            dto.setConditionId(item.getInteger("conditionId"));
            dto.setSellerUsername(item.getString("sellerUsername"));
            dto.setSellerPositivePercent(item.getDouble("sellerPositivePercent"));
            dto.setSellerFeedbackPercent(item.getDouble("sellerFeedbackPercent"));
            dto.setSellerFeedbackScore(item.getInteger("sellerFeedbackScore"));
            dto.setScrapedAt(item.getString("scrapedAt"));
            dto.setUpdatedAt(item.getString("updatedAt"));

            items.add(dto);
        }
        return items;
    }

    /**
     * 安全解析 JSON 数组，如果不是数组（如错误响应）则返回 null
     */
    private JSONArray parseJsonArray(String responseJson) {
        try {
            return JSONArray.parseArray(responseJson);
        } catch (Exception e) {
            return null;
        }
    }

}
