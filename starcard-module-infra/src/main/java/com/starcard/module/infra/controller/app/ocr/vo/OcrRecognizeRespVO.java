package com.starcard.module.infra.controller.app.ocr.vo;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class OcrRecognizeRespVO {
    private String text;
    private String fileUrl;
}
