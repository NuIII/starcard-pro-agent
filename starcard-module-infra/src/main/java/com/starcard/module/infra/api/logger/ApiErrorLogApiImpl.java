package com.starcard.module.infra.api.logger;

import com.starcard.framework.common.biz.infra.logger.ApiErrorLogCommonApi;
import com.starcard.framework.common.biz.infra.logger.dto.ApiErrorLogCreateReqDTO;
import com.starcard.module.infra.service.logger.ApiErrorLogService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.Resource;

/**
 * API 访问日志的 API 接口
 *
 * @author 星卡
 */
@Service
@Validated
public class ApiErrorLogApiImpl implements ApiErrorLogCommonApi {

    @Resource
    private ApiErrorLogService apiErrorLogService;

    @Override
    public void createApiErrorLog(ApiErrorLogCreateReqDTO createDTO) {
        apiErrorLogService.createApiErrorLog(createDTO);
    }

}
