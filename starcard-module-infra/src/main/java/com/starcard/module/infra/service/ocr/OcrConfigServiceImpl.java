package com.starcard.module.infra.service.ocr;

import cn.hutool.core.io.resource.ResourceUtil;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.starcard.framework.common.pojo.PageResult;
import com.starcard.module.infra.controller.admin.ocr.vo.OcrConfigPageReqVO;
import com.starcard.module.infra.dal.dataobject.ocr.OcrConfigDO;
import com.starcard.module.infra.dal.mysql.ocr.OcrConfigMapper;
import com.starcard.module.infra.framework.ocr.core.client.OcrClient;
import com.starcard.module.infra.framework.ocr.core.client.OcrClientFactory;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.Objects;

import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.cache.CacheUtils.buildAsyncReloadingCache;
import static com.starcard.module.infra.enums.ErrorCodeConstants.OCR_CONFIG_NOT_EXISTS;

/**
 * OCR 配置 Service 实现
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class OcrConfigServiceImpl implements OcrConfigService {

    private static final Long CACHE_MASTER_ID = 0L;

    @Getter
    private final LoadingCache<Long, OcrClient> clientCache = buildAsyncReloadingCache(Duration.ofSeconds(10L),
            new CacheLoader<Long, OcrClient>() {

                @Override
                public OcrClient load(Long id) {
                    OcrConfigDO config = Objects.equals(CACHE_MASTER_ID, id) ?
                            ocrConfigMapper.selectByMaster() : ocrConfigMapper.selectById(id);
                    if (config != null) {
                        ocrClientFactory.createOrUpdateOcrClient(config.getId(), config.getPlatform(), config.getConfig());
                    }
                    return ocrClientFactory.getOcrClient(null == config ? id : config.getId());
                }

            });

    @Resource
    private OcrClientFactory ocrClientFactory;

    @Resource
    private OcrConfigMapper ocrConfigMapper;

    @Override
    public OcrConfigDO getOcrConfig(Long id) {
        OcrConfigDO config = ocrConfigMapper.selectById(id);
        if (config == null) {
            throw exception(OCR_CONFIG_NOT_EXISTS);
        }
        return config;
    }

    @Override
    public PageResult<OcrConfigDO> getOcrConfigPage(OcrConfigPageReqVO pageReqVO) {
        return ocrConfigMapper.selectPage(pageReqVO);
    }

    @Override
    public String testOcrConfig(Long id) {
        OcrConfigDO config = ocrConfigMapper.selectById(id);
        if (config == null) {
            throw exception(OCR_CONFIG_NOT_EXISTS);
        }
        byte[] content = ResourceUtil.readBytes("file/erweima.jpg");
        OcrClient client = clientCache.getUnchecked(id);
        return client.recognize(content);
    }

    @Override
    public OcrClient getMasterOcrClient() {
        return clientCache.getUnchecked(CACHE_MASTER_ID);
    }

    @Override
    public OcrClient getOcrClient(Long id) {
        return clientCache.getUnchecked(id);
    }

}
