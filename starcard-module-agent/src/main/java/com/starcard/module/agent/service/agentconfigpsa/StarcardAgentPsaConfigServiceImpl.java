package com.starcard.module.agent.service.agentconfigpsa;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.starcard.framework.common.util.cache.CacheUtils;
import com.starcard.module.agent.dal.dataobject.agentconfigpsa.StarcardAgentPsaConfigDO;
import com.starcard.module.agent.dal.mysql.agentconfigpsa.StarcardAgentPsaConfigMapper;
import com.starcard.module.agent.framework.psa.core.client.PsaClient;
import com.starcard.module.agent.framework.psa.core.client.PsaClientFactory;
import com.starcard.module.agent.framework.psa.core.enums.PsaPlatformEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.Objects;

/**
 * PSA 配置 Service 实现
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class StarcardAgentPsaConfigServiceImpl implements StarcardAgentPsaConfigService {

    private static final Long CACHE_MASTER_ID = 0L;

    private final LoadingCache<Long, PsaClient> clientCache = CacheUtils.buildAsyncReloadingCache(
            Duration.ofSeconds(10L),
            new CacheLoader<>() {

                @Override
                public PsaClient load(Long id) {
                    StarcardAgentPsaConfigDO config = Objects.equals(CACHE_MASTER_ID, id)
                            ? psaConfigMapper.selectByMaster()
                            : psaConfigMapper.selectById(id);
                    if (config != null) {
                        PsaPlatformEnum platformEnum = PsaPlatformEnum.getByPlatform(config.getPlatform());
                        if (platformEnum != null) {
                            psaClientFactory.createOrUpdatePsaClient(
                                    config.getId(), platformEnum, config.getConfig());
                        }
                    }
                    return psaClientFactory.getPsaClient(null == config ? id : config.getId());
                }

            });

    @Resource
    private PsaClientFactory psaClientFactory;

    @Resource
    private StarcardAgentPsaConfigMapper psaConfigMapper;

    @Override
    public PsaClient getPsaClient(Long id) {
        return clientCache.getUnchecked(id);
    }

    @Override
    public PsaClient getMasterPsaClient() {
        return clientCache.getUnchecked(CACHE_MASTER_ID);
    }

}
