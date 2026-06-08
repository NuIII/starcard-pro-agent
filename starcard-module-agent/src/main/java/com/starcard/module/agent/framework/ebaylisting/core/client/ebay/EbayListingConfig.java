package com.starcard.module.agent.framework.ebaylisting.core.client.ebay;

import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientConfig;
import lombok.Data;

/**
 * eBay Listing 客户端配置
 *
 * @author 星卡
 */
@Data
public class EbayListingConfig implements EbayListingClientConfig {

    /** eBay OAuth App ID (Client ID) */
    private String appId;
    /** eBay OAuth Cert ID (Client Secret) */
    private String certId;
    /** 环境：sandbox 或 production，默认 production */
    private String environment = "production";
}
