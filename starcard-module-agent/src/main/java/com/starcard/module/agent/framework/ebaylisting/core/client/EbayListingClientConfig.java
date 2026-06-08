package com.starcard.module.agent.framework.ebaylisting.core.client;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * 电商平台客户端配置标记接口
 * <p>
 * 不同平台的客户端需要不同的配置，通过子类来定义。
 * 使用 @JsonTypeInfo 支持 Jackson 多态序列化/反序列化。
 *
 * @author 星卡
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
public interface EbayListingClientConfig {
}
