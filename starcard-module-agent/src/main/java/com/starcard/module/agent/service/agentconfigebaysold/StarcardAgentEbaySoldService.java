package com.starcard.module.agent.service.agentconfigebaysold;

import com.starcard.module.agent.framework.ebaysold.core.dto.EbaySoldSearchRespDTO;

/**
 * eBay Sold 配置 Service 接口
 *
 * @author 星卡
 */
public interface StarcardAgentEbaySoldService {

    /**
     * 搜索 eBay Sold 商品并解析入库
     *
     * @param id     配置编号
     * @param keyword 搜索关键词
     * @return 搜索结果
     */
    EbaySoldSearchRespDTO search(Long id, String keyword);

}
