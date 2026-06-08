package com.starcard.module.infra.framework.ocr.core.client.aliyun;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.ocr_api20210707.Client;
import com.aliyun.ocr_api20210707.models.RecognizeGeneralRequest;
import com.aliyun.ocr_api20210707.models.RecognizeGeneralResponse;
import com.aliyun.teaopenapi.models.Config;
import com.starcard.module.infra.framework.ocr.core.client.AbstractOcrClient;
import lombok.extern.slf4j.Slf4j;

import java.io.ByteArrayInputStream;

@Slf4j
public class AliOcrClient extends AbstractOcrClient<AliOcrClientConfig> {

    private Client client;

    public AliOcrClient(Long id, AliOcrClientConfig config) {
        super(id, config);
    }

    @Override
    protected void doInit() {
        try {
            String endpoint = StrUtil.isNotEmpty(config.getEndpoint())
                    ? config.getEndpoint() : "ocr-api.cn-hangzhou.aliyuncs.com";
            Config aliyunConfig = new Config()
                    .setAccessKeyId(config.getAccessKeyId())
                    .setAccessKeySecret(config.getAccessKeySecret())
                    .setEndpoint(endpoint);
            this.client = new Client(aliyunConfig);
        } catch (Exception e) {
            throw new RuntimeException("阿里云 OCR 客户端初始化失败", e);
        }
    }

    @Override
    public String recognize(byte[] imageBytes) {
        try {
            RecognizeGeneralRequest request = new RecognizeGeneralRequest()
                    .setBody(new ByteArrayInputStream(imageBytes));
            RecognizeGeneralResponse response = client.recognizeGeneral(request);
            if (response.getBody() != null && response.getBody().getData() != null) {
                JSONObject body = JSONObject.parseObject(response.getBody().getData());
                return body.getString("content");
            }
            return "";
        } catch (Exception e) {
            log.error("阿里云OCR识别失败, configId={}", getId(), e);
            return "识别异常: " + e.getMessage();
        }
    }

}
