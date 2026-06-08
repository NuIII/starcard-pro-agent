package com.starcard.module.infra.framework.ocr.core.client;

public interface OcrClient {

    Long getId();

    String recognize(byte[] imageBytes);

}
