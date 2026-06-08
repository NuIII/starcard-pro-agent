package com.starcard.module.agent.service.agentconfigebaysold;

import com.starcard.module.agent.dal.dataobject.agentconfigebaysold.StarcardAgentEbaySoldConfigDO;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClient;

/**
 * eBay Sold 配置 Service 接口
 *
 * @author 星卡
 */
public interface StarcardAgentEbaySoldConfigService {

    /**
     * 获得 eBay Sold 配置
     *
     * @param id 配置编号
     * @return 配置
     */
    StarcardAgentEbaySoldConfigDO getEbaySoldConfig(Long id);

    /**
     * 获得主 eBay Sold 配置
     *
     * @return 配置
     */
    StarcardAgentEbaySoldConfigDO getMasterEbaySoldConfig();

    /**
     * 获得指定编号的搜索客户端
     *
     * @param id 配置编号
     * @return 搜索客户端
     */
    EbaySoldClient getEbaySoldClient(Long id);

    /**
     * 获得主搜索客户端
     *
     * @return 搜索客户端
     */
    EbaySoldClient getMasterEbaySoldClient();

}
