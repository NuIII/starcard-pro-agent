package com.starcard.module.infra.controller.admin.ocr;

import com.starcard.framework.common.pojo.CommonResult;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.framework.common.util.object.BeanUtils;
import com.starcard.module.infra.controller.admin.ocr.vo.OcrConfigPageReqVO;
import com.starcard.module.infra.controller.admin.ocr.vo.OcrConfigRespVO;
import com.starcard.module.infra.dal.dataobject.ocr.OcrConfigDO;
import com.starcard.module.infra.service.ocr.OcrConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static com.starcard.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - OCR 配置")
@RestController
@RequestMapping("/infra/ocr-config")
@Validated
public class OcrConfigController {

    @Resource
    private OcrConfigService ocrConfigService;

    @GetMapping("/get")
    @Operation(summary = "获得 OCR 配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('infra:ocr-config:query')")
    public CommonResult<OcrConfigRespVO> getOcrConfig(@RequestParam("id") Long id) {
        OcrConfigDO config = ocrConfigService.getOcrConfig(id);
        return success(BeanUtils.toBean(config, OcrConfigRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得 OCR 配置分页")
    @PreAuthorize("@ss.hasPermission('infra:ocr-config:query')")
    public CommonResult<PageResult<OcrConfigRespVO>> getOcrConfigPage(@Valid OcrConfigPageReqVO pageVO) {
        PageResult<OcrConfigDO> pageResult = ocrConfigService.getOcrConfigPage(pageVO);
        return success(BeanUtils.toBean(pageResult, OcrConfigRespVO.class));
    }

    @GetMapping("/test")
    @Operation(summary = "测试 OCR 配置")
    @PreAuthorize("@ss.hasPermission('infra:ocr-config:query')")
    public CommonResult<String> testOcrConfig(@RequestParam("id") Long id) {
        String text = ocrConfigService.testOcrConfig(id);
        return success(text);
    }

}
