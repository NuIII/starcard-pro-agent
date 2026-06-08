package com.starcard.module.agent.service.agentconfigebaysold;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.starcard.framework.common.util.cache.CacheUtils;
import com.starcard.module.agent.dal.dataobject.agentconfigebaysold.StarcardAgentEbaySoldConfigDO;
import com.starcard.module.agent.dal.mysql.agentconfigebaysold.StarcardAgentEbaySoldConfigMapper;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientFactory;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClient;
import com.starcard.module.agent.framework.ebaysold.core.enums.EbaySoldEnum;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.Objects;

/**
 * eBay Sold 配置 Service 实现类
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class StarcardAgentEbaySoldConfigServiceImpl implements StarcardAgentEbaySoldConfigService {

    private static final Long CACHE_MASTER_ID = 0L;

    /**
     * {@link EbaySoldClient} 缓存，通过它异步刷新 factory
     */
    @Getter
    private final LoadingCache<Long, EbaySoldClient> clientCache = CacheUtils.buildAsyncReloadingCache(
            Duration.ofSeconds(10L),
            new CacheLoader<>() {

                @Override
                public EbaySoldClient load(Long id) {
                    StarcardAgentEbaySoldConfigDO config = Objects.equals(CACHE_MASTER_ID, id)
                            ? ebaySoldConfigMapper.selectByMaster()
                            : ebaySoldConfigMapper.selectById(id);
                    if (config != null && config.getConfig() != null) {
                        ebaySoldClientFactory.createOrUpdateClient(
                                config.getId(), EbaySoldEnum.EBAY_SOLD, config.getConfig());
                    }
                    return ebaySoldClientFactory.getClient(null == config ? id : config.getId());
                }

            });

    @Resource
    private EbaySoldClientFactory ebaySoldClientFactory;

    @Resource
    private StarcardAgentEbaySoldConfigMapper ebaySoldConfigMapper;

    @Override
    public StarcardAgentEbaySoldConfigDO getEbaySoldConfig(Long id) {
        return ebaySoldConfigMapper.selectById(id);
    }

    @Override
    public StarcardAgentEbaySoldConfigDO getMasterEbaySoldConfig() {
        return ebaySoldConfigMapper.selectByMaster();
    }

    @Override
    public EbaySoldClient getEbaySoldClient(Long id) {
        return clientCache.getUnchecked(id);
    }

    @Override
    public EbaySoldClient getMasterEbaySoldClient() {
        return clientCache.getUnchecked(CACHE_MASTER_ID);
    }

}
