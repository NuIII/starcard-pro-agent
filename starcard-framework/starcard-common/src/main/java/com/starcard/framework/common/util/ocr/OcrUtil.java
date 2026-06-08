package com.starcard.framework.common.util.ocr;

/**
 * OCR 图片文字识别工具类
 * <p>
 * 基于 Tess4J (Tesseract for Java) 封装，提供图片文字识别能力。
 */
public class OcrUtil {

    /**
     * 识别图片中的文字
     *
     * @param imagePath   图片文件路径
     * @param tessdataDir tessdata 目录路径（包含 .traineddata 语言文件）
     * @return 识别到的文字内容
     */
    public static String recognize(String imagePath, String tessdataDir) {
        // TODO 后续实现
        throw new UnsupportedOperationException("尚未实现");
    }

}
