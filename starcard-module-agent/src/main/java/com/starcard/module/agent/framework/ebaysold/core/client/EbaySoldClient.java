package com.starcard.module.agent.framework.ebaysold.core.client;

import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldSearchRespDTO;

/**
 * 电商平台搜索客户端接口
 * <p>
 * 所有电商平台（eBay、Amazon、AliExpress 等）的搜索功能，都实现该接口。
 *
 * @author 星卡
 */
public interface EbaySoldClient {

    /**
     * 搜索商品
     *
     * @param keyword 搜索关键词
     * @return 搜索结果
     */
    EbaySoldSearchRespDTO search(String keyword);

}
