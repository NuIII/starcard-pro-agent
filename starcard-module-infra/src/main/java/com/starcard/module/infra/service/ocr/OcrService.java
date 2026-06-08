package com.starcard.module.infra.service.ocr;

/**
 * OCR 业务 Service 接口
 *
 * @author 星卡
 */
public interface OcrService {

    /**
     * 识别图片文字
     */
    String recognize(byte[] imageBytes);

}
