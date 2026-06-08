package com.starcard.module.infra.service.ocr;

import com.starcard.module.infra.framework.ocr.core.client.OcrClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * OCR 业务 Service 实现
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class OcrServiceImpl implements OcrService {

    @Resource
    private OcrConfigService ocrConfigService;

    @Override
    public String recognize(byte[] imageBytes) {
        OcrClient client = ocrConfigService.getMasterOcrClient();
        if (client == null) {
            log.error("[recognize][OCR 客户端未配置]");
            return null;
        }
        return client.recognize(imageBytes);
    }

}
