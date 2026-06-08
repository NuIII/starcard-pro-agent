package com.starcard.framework.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 文档地址
 *
 * @author 星卡
 */
@Getter
@AllArgsConstructor
public enum DocumentEnum {

    REDIS_INSTALL("https://gitee.com/zhijiantianya/starcard-pro/issues/I4VCSJ", "Redis 安装文档"),
    TENANT("https://doc.starcarder.cn", "SaaS 多租户文档");

    private final String url;
    private final String memo;

}
