package com.starcard.module.agent.framework.ebaysold.config;

import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientFactory;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 电商平台搜索配置类
 *
 * @author 星卡
 */
@Configuration(proxyBeanMethods = false)
public class StarcardEbaySoldAutoConfiguration {

    @Bean
    public EbaySoldClientFactory ebaySoldClientFactory() {
        return new EbaySoldClientFactoryImpl();
    }

}
