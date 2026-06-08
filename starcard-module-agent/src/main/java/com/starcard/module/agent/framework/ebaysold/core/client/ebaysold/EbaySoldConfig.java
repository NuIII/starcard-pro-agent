package com.starcard.module.agent.framework.ebaysold.core.client.ebaysold;

import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientConfig;
import lombok.Data;

/**
 * eBay Sold Listings 配置（Apify）
 *
 * @author 星卡
 */
@Data
public class EbaySoldConfig implements EbaySoldClientConfig {

    /**
     * Apify API Token
     */
    private String apiToken;

}
