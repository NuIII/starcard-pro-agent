package com.starcard.module.agent.service.agentconfigebaylisting;

import com.starcard.module.agent.dal.dataobject.agentcardpricelisting.StarcardAgentCardPriceListingDO;
import com.starcard.module.agent.dal.dataobject.agentconfigebaylisting.StarcardAgentEbayListingConfigDO;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClient;
import com.starcard.module.agent.framework.ebaylisting.core.dto.EbayListingSearchRespDTO;

/**
 * eBay Listing 配置 Service 接口
 *
 * @author 星卡
 */
public interface StarcardAgentEbayListingService {


    EbayListingSearchRespDTO search(Long id, String keyword);

}
