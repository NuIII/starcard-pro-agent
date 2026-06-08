package com.starcard.module.infra.framework.ocr.core.client.bailian;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.starcard.module.infra.framework.ocr.core.client.AbstractOcrClient;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;

import java.util.Base64;

@Slf4j
public class BaiLianOcrClient extends AbstractOcrClient<BaiLianOcrClientConfig> {

    public BaiLianOcrClient(Long id, BaiLianOcrClientConfig config) {
        super(id, config);
    }

    @Override
    protected void doInit() {
    }

    @Override
    public String recognize(byte[] imageBytes) {
        try {
            String base64Image = Base64.getEncoder().encodeToString(imageBytes);
            JSONObject body = getEntries(base64Image);

            String endpoint = config.getEndpoint() + "/api/v1/services/aigc/multimodal-generation/generation";
            try (HttpResponse response = HttpRequest.post(endpoint)
                    .header("Authorization", "Bearer " + config.getApiKey())
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(body))
                    .timeout(30000)
                    .execute()) {
                JSONObject result = JSONUtil.parseObj(response.body());
                // 检查是否有错误信息
                if (result.containsKey("code") || result.containsKey("message")) {
                    String errorMsg = result.getStr("code", "") + ": " + result.getStr("message", "");
                    log.error("百炼OCR识别失败, configId={}, error={}", getId(), errorMsg);
                    return errorMsg;
                }
                JSONArray choices = result.getJSONObject("output").getJSONArray("choices");
                if (choices != null && !choices.isEmpty()) {
                    JSONArray resultContent = choices.getJSONObject(0)
                            .getJSONObject("message")
                            .getJSONArray("content");
                    StringBuilder sb = new StringBuilder();
                    for (Object item : resultContent) {
                        JSONObject c = (JSONObject) item;
                        if (c.containsKey("text")) {
                            sb.append(c.getStr("text"));
                        }
                    }
                    return sb.toString();
                }
                return "";
            }
        } catch (Exception e) {
            log.error("百炼OCR识别异常, configId={}", getId(), e);
            return "识别异常: " + e.getMessage();
        }
    }

    private @NonNull JSONObject getEntries(String base64Image) {
        String imageUri = "data:image/jpeg;base64," + base64Image;

        JSONObject body = new JSONObject();
        body.set("model", config.getModelName());

        JSONObject message = new JSONObject();
        message.set("role", "user");

        JSONArray content = new JSONArray();
        JSONObject imgContent = new JSONObject();
        imgContent.set("image", imageUri);
        content.add(imgContent);
        JSONObject txtContent = new JSONObject();
        txtContent.set("text", "请识别图片中的文字");
        content.add(txtContent);
        message.set("content", content);

        JSONObject input = new JSONObject();
        JSONArray messages = new JSONArray();
        messages.add(message);
        input.set("messages", messages);
        body.set("input", input);
        return body;
    }

}
