package com.starcard.module.infra.controller.app.ocr;

import cn.hutool.core.io.IoUtil;
import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.module.infra.controller.app.ocr.vo.OcrRecognizeRespVO;
import com.starcard.module.infra.service.file.FileService;
import com.starcard.module.infra.service.ocr.OcrService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import static com.starcard.framework.common.pojo.CommonResult.success;

@Tag(name = "APP - OCR 图片识别")
@RestController
@RequestMapping("/infra/ocr")
@Validated
public class OcrController {

    @Resource
    private OcrService ocrService;
    @Resource
    private FileService fileService;


    @PermitAll
    @PostMapping("/recognize")
    @Operation(summary = "识别图片文字")
    public CommonResult<OcrRecognizeRespVO> recognize(@RequestParam("file") MultipartFile file) throws IOException {
        byte[] bytes = IoUtil.readBytes(file.getInputStream());
        String text = ocrService.recognize(bytes);
        String fileUrl = fileService.createFile(bytes, file.getOriginalFilename(), null, file.getContentType());
        return success(new OcrRecognizeRespVO().setText(text).setFileUrl(fileUrl));

    }

}
