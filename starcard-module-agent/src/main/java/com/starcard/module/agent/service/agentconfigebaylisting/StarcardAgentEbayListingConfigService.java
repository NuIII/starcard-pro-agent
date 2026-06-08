package com.starcard.module.agent.service.agentconfigebaylisting;

import com.starcard.module.agent.dal.dataobject.agentconfigebaylisting.StarcardAgentEbayListingConfigDO;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClient;

/**
 * eBay Listing 配置 Service 接口
 *
 * @author 星卡
 */
public interface StarcardAgentEbayListingConfigService {

    /**
     * 获得 eBay Listing 配置
     *
     * @param id 配置编号
     * @return 配置
     */
    StarcardAgentEbayListingConfigDO getEbayListingConfig(Long id);

    /**
     * 获得主 eBay Listing 配置
     *
     * @return 配置
     */
    StarcardAgentEbayListingConfigDO getMasterEbayListingConfig();

    /**
     * 获得指定编号的搜索客户端
     *
     * @param id 配置编号
     * @return 搜索客户端
     */
    EbayListingClient getEbayListingClient(Long id);

    /**
     * 获得主搜索客户端
     *
     * @return 搜索客户端
     */
    EbayListingClient getMasterEbayListingClient();

}
