package com.starcard.module.agent.framework.ebaylisting.config;

import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientFactory;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 电商平台搜索配置类
 *
 * @author 星卡
 */
@Configuration(proxyBeanMethods = false)
public class StarcardEbayListingAutoConfiguration {

    @Bean
    public EbayListingClientFactory ebayListingClientFactory() {
        return new EbayListingClientFactoryImpl();
    }

}
