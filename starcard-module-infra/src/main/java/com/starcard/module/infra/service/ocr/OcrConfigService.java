package com.starcard.module.infra.service.ocr;

import com.starcard.framework.common.pojo.PageResult;
import com.starcard.module.infra.controller.admin.ocr.vo.OcrConfigPageReqVO;
import com.starcard.module.infra.dal.dataobject.ocr.OcrConfigDO;
import com.starcard.module.infra.framework.ocr.core.client.OcrClient;

/**
 * OCR 配置 Service 接口
 *
 * @author 星卡
 */
public interface OcrConfigService {

    OcrConfigDO getOcrConfig(Long id);

    PageResult<OcrConfigDO> getOcrConfigPage(OcrConfigPageReqVO pageReqVO);

    String testOcrConfig(Long id);

    OcrClient getMasterOcrClient();

    OcrClient getOcrClient(Long id);

}
