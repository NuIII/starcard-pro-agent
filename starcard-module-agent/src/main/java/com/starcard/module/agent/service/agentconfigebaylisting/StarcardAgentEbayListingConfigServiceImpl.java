package com.starcard.module.agent.service.agentconfigebaylisting;

import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.starcard.framework.common.util.cache.CacheUtils;
import com.starcard.module.agent.dal.dataobject.agentconfigebaylisting.StarcardAgentEbayListingConfigDO;
import com.starcard.module.agent.dal.mysql.agentconfigebaylisting.StarcardAgentEbayListingConfigMapper;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientFactory;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClient;
import com.starcard.module.agent.framework.ebaylisting.core.enums.EbayListingEnum;
import jakarta.annotation.Resource;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.Objects;

/**
 * eBay Listing 配置 Service 实现类
 *
 * @author 星卡
 */
@Service
@Validated
@Slf4j
public class StarcardAgentEbayListingConfigServiceImpl implements StarcardAgentEbayListingConfigService {

    private static final Long CACHE_MASTER_ID = 0L;

    /**
     * {@link EbayListingClient} 缓存，通过它异步刷新 factory
     */
    @Getter
    private final LoadingCache<Long, EbayListingClient> clientCache = CacheUtils.buildAsyncReloadingCache(
            Duration.ofSeconds(10L),
            new CacheLoader<>() {

                @Override
                public EbayListingClient load(Long id) {
                    StarcardAgentEbayListingConfigDO config = Objects.equals(CACHE_MASTER_ID, id)
                            ? ebayListingConfigMapper.selectByMaster()
                            : ebayListingConfigMapper.selectById(id);
                    if (config != null && config.getConfig() != null) {
                        ebayListingClientFactory.createOrUpdateClient(
                                config.getId(), EbayListingEnum.EBAY, config.getConfig());
                    }
                    return ebayListingClientFactory.getClient(null == config ? id : config.getId());
                }

            });

    @Resource
    private EbayListingClientFactory ebayListingClientFactory;

    @Resource
    private StarcardAgentEbayListingConfigMapper ebayListingConfigMapper;

    @Override
    public StarcardAgentEbayListingConfigDO getEbayListingConfig(Long id) {
        return ebayListingConfigMapper.selectById(id);
    }

    @Override
    public StarcardAgentEbayListingConfigDO getMasterEbayListingConfig() {
        return ebayListingConfigMapper.selectByMaster();
    }

    @Override
    public EbayListingClient getEbayListingClient(Long id) {
        return clientCache.getUnchecked(id);
    }

    @Override
    public EbayListingClient getMasterEbayListingClient() {
        return clientCache.getUnchecked(CACHE_MASTER_ID);
    }

}
