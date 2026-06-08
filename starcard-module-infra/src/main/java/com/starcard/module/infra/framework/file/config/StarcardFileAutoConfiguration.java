package com.starcard.module.infra.framework.file.config;

import com.starcard.module.infra.framework.file.core.client.FileClientFactory;
import com.starcard.module.infra.framework.file.core.client.FileClientFactoryImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 文件配置类
 *
 * @author 星卡
 */
@Configuration(proxyBeanMethods = false)
public class StarcardFileAutoConfiguration {

    @Bean
    public FileClientFactory fileClientFactory() {
        return new FileClientFactoryImpl();
    }

}
