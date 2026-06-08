package com.starcard.module.system.framework.mail.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 邮箱配置类
 *
 * @author 梦龙
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(MailCodeProperties.class)
public class MailConfiguration {


}
