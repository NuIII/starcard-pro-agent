package com.starcard.module.agent.framework.psa.core.client.apify;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.starcard.module.agent.framework.psa.core.client.AbstractPsaClient;
import com.starcard.module.agent.framework.psa.core.dto.PsaCardsPopulationRespDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaGradeDistributionDTO;
import com.starcard.module.agent.framework.psa.core.dto.PsaSearchReqDTO;

import java.util.*;

/**
 * Apify PSA Pop Scraper 客户端实现
 * <p>
 * 调用 Apify 的 lulzasaur/psa-pop-scraper actor 查询卡片评级存量数据。
 *
 * @author 星卡
 */
public class ApifyPsaClient extends AbstractPsaClient<ApifyPsaClientConfig> {

    private static final String APIFY_API_BASE_URL =
            "https://api.apify.com/v2/acts/lulzasaur~psa-pop-scraper";

    private static final int DEFAULT_TIMEOUT = 120000;

    public ApifyPsaClient(Long id, ApifyPsaClientConfig config) {
        super(id, config);
    }

    @Override
    protected String doSearch(PsaSearchReqDTO request) {
        String url = APIFY_API_BASE_URL + "/run-sync-get-dataset-items?token=" + config.getApiToken();

        JSONObject body = new JSONObject();
        if (StrUtil.isNotEmpty(request.getSetName())) {
            body.put("setName", request.getSetName());
        }
        if (StrUtil.isNotEmpty(request.getSetUrl())) {
            body.put("setUrl", request.getSetUrl());
        }
        if (StrUtil.isNotEmpty(request.getCertNumber())) {
            body.put("certNumber", request.getCertNumber());
        }

        try (HttpResponse response = HttpRequest.post(url)
                .header("Content-Type", "application/json")
                .body(body.toJSONString())
                .timeout(DEFAULT_TIMEOUT)
                .execute()) {
            return response.body();
        }
    }

    @Override
    protected List<PsaCardsPopulationRespDTO> parseItems(String responseJson) {
         JSONArray arr = parseJsonArray(responseJson);
        if (arr == null || arr.isEmpty()) {
            return Collections.emptyList();
        }

        List<PsaCardsPopulationRespDTO> items = new ArrayList<>();
        for (int i = 0; i < arr.size(); i++) {
            items.add(parseItem(arr.getJSONObject(i)));
        }
        return items;
    }

    @Override
    protected Integer parseTotal(String responseJson) {
        JSONArray arr = parseJsonArray(responseJson);
        return arr != null ? arr.size() : 0;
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

    private PsaCardsPopulationRespDTO parseItem(JSONObject item) {
        PsaCardsPopulationRespDTO dto = new PsaCardsPopulationRespDTO();

        dto.setSpecId(item.getInteger("specID"));
        dto.setCardNumber(item.getString("cardNumber"));
        dto.setSubject(item.getString("subject"));
        dto.setVariety(item.getString("variety"));
        dto.setSetName(item.getString("setName"));
        dto.setYear(item.getString("year"));
        dto.setHalfGradeTotal(item.getInteger("halfGradeTotal"));
        dto.setQualifiedGradeTotal(item.getInteger("qualifiedGradeTotal"));

        JSONObject psaPopJson = item.getJSONObject("psaPop");
        if (psaPopJson != null) {
            PsaGradeDistributionDTO gradeDto = new PsaGradeDistributionDTO();
            gradeDto.setTotal(psaPopJson.getInteger("total"));

            Map<String, Integer> grades = new LinkedHashMap<>();
            for (Map.Entry<String, Object> entry : psaPopJson.entrySet()) {
                if (!"total".equals(entry.getKey()) && entry.getValue() instanceof Integer) {
                    grades.put(entry.getKey(), (Integer) entry.getValue());
                }
            }
            gradeDto.setGrades(grades);
            dto.setPsaPop(gradeDto);
        }

        return dto;
    }

}
