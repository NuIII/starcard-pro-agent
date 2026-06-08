package com.starcard.module.agent.framework.psa.core.client.apify;

import com.starcard.module.agent.framework.psa.core.client.PsaClientConfig;
import lombok.Data;

/**
 * Apify PSA Pop Scraper 客户端配置
 *
 * @author 星卡
 */
@Data
public class ApifyPsaClientConfig implements PsaClientConfig {

    /**
     * Apify API Token
     */
    private String apiToken;

}
