package com.starcard.module.agent.framework.ebaylisting.core.client;

import com.starcard.module.agent.framework.ebaylisting.core.dto.EbayListingSearchRespDTO;

/**
 * 电商平台搜索客户端接口
 * <p>
 * 所有电商平台（eBay、Amazon、AliExpress 等）的搜索功能，都实现该接口。
 *
 * @author 星卡
 */
public interface EbayListingClient {

    /**
     * 搜索商品
     *
     * @param keyword 搜索关键词
     * @return 搜索结果
     */
    EbayListingSearchRespDTO search(String keyword);

}
