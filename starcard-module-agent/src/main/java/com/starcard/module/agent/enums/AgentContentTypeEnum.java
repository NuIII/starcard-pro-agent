package com.starcard.module.agent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 内容类型枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentContentTypeEnum {

    TEXT(1, "文字"),
    IMAGE(2, "图片"),
    SYSTEM_REPLY(3, "系统回复"),
    MIXED(99, "mixed");

    private final Integer type;
    private final String name;

}
