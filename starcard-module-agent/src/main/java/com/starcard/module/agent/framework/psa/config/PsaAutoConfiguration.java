package com.starcard.module.agent.framework.psa.config;

import com.starcard.module.agent.framework.psa.core.client.PsaClientFactory;
import com.starcard.module.agent.framework.psa.core.client.PsaClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * PSA 客户端自动配置
 *
 * @author 星卡
 */
@Configuration(proxyBeanMethods = false)
public class PsaAutoConfiguration {

    @Bean
    public PsaClientFactory psaClientFactory() {
        return new PsaClientFactoryImpl();
    }

}
