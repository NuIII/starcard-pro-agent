package com.starcard.module.agent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 会话最终状态枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentSessionStatusEnum {

    SUCCESS(1, "成功"),
    FAILURE(2, "失败"),
    PARTIAL_SUCCESS(3, "部分成功");

    private final Integer status;
    private final String name;

}
