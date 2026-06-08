package com.starcard.module.infra.demo.ocr;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import java.awt.Rectangle;
import java.io.File;
import java.util.List;

/**
 * Tess4J (Tesseract for Java) 图片文字识别 Demo
 * <p>
 * 使用前准备（二选一）：
 * <p>
 * 1. 安装 Tesseract OCR 引擎（推荐 macOS / Linux 使用）:
 * - macOS: {@code brew install tesseract}
 * - Ubuntu: {@code sudo apt install tesseract-ocr tesseract-ocr-chi-sim}
 * - Windows: https://github.com/UB-Mannheim/tesseract/wiki
 * <p>
 * 2. 或直接下载训练数据文件到 tessdata 目录:
 * - 下载 eng.traineddata: https://github.com/tesseract-ocr/tessdata/raw/main/eng.traineddata
 * - 下载 chi_sim.traineddata: https://github.com/tesseract-ocr/tessdata/raw/main/chi_sim.traineddata
 * - 将文件放入 {@code starcard-server/src/main/resources/tessdata/} 目录
 */
public class TesseractExample {

    /**
     * tessdata 目录路径（相对于项目根目录）
     */
    private static final String TESSDATA_DIR = "starcard-server/src/main/resources/tessdata";

    public static void main(String[] args) {
        // 设置 JNA 库路径（macOS Homebrew 安装路径）
        System.setProperty("jna.library.path", "/opt/homebrew/lib");

        // 1. 确定测试图片路径（可通过命令行参数传入）
        String imagePath = args.length > 0 ? args[0] : "/Users/qichengwang/Downloads/3241778040524_.pic.jpg";
        File imageFile = new File(imagePath);

        if (!imageFile.exists()) {
            System.err.println("❌ 测试图片不存在: " + imageFile.getAbsolutePath());
            System.err.println("请将测试图片放到: " + imageFile.getAbsolutePath());
            System.err.println("或通过命令行参数指定图片路径:");
            System.err.println("  java " + TesseractExample.class.getName() + " /path/to/your/image.png");
            System.exit(1);
        }

        // 2. 确定 tessdata 目录
        File tessdataDir = new File(TESSDATA_DIR);
        if (!tessdataDir.exists() || !tessdataDir.isDirectory()) {
            System.err.println("❌ tessdata 目录不存在: " + tessdataDir.getAbsolutePath());
            System.err.println("请下载 eng.traineddata 并放到: " + tessdataDir.getAbsolutePath());
            System.err.println("  下载地址: https://github.com/tesseract-ocr/tessdata/raw/main/eng.traineddata");
            System.err.println("");
            System.err.println("（中文支持需额外下载 chi_sim.traineddata: https://github.com/tesseract-ocr/tessdata/raw/main/chi_sim.traineddata）");
            System.exit(1);
        }

        // 3. 初始化 Tesseract
        Tesseract tesseract = new Tesseract();
        tesseract.setDatapath(tessdataDir.getAbsolutePath());
        tesseract.setLanguage("eng"); // 多语言用 + 连接，如 chi_sim+eng+jpn

        // 3.5. 限定识别区域（Tesseract 原生支持，只处理指定矩形区域）
        //     x y width height，如 0 100 300 400
        int x = 0, y = 700, w = 800, h = 400;
        System.out.println("📐 限定识别区域: (" + x + ", " + y + ") " + w + "x" + h);

        try {
            // 5. 执行 OCR 识别
            System.out.println("🔍 正在识别图片: " + imageFile.getAbsolutePath());
            long start = System.currentTimeMillis();
            String result = tesseract.doOCR(imageFile, List.of(new Rectangle(x, y, w, h)));
            long elapsed = System.currentTimeMillis() - start;

            // 5. 输出结果
            System.out.println("✅ 识别完成 (耗时: " + elapsed + "ms)");
            System.out.println("═══════════════════════════════════════");
            System.out.println(result);
            System.out.println("═══════════════════════════════════════");

        } catch (TesseractException e) {
            System.err.println("❌ OCR 识别失败: " + e.getMessage());
            System.err.println("");
            System.err.println("常见问题:");
            System.err.println("  1. 未安装 Tesseract 原生库 → brew install tesseract / apt install tesseract-ocr");
            System.err.println("  2. tessdata 目录缺少对应的 .traineddata 文件");
            System.err.println("  3. 图片格式不支持（支持: TIFF, JPEG, GIF, PNG, BMP）");
            System.exit(1);
        }
    }

}
