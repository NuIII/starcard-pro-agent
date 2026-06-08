package com.starcard.module.agent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 发送者角色枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentMessageRoleEnum {

    USER(1, "用户"),
    ASSISTANT(2, "AI助手");

    private final Integer role;
    private final String name;

}
