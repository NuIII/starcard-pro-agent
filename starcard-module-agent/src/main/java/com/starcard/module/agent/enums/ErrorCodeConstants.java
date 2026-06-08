package com.starcard.module.agent.enums;

import com.starcard.framework.common.exception.ErrorCode;

/**
 * agent 错误码枚举类
 *
 * agent 系统，使用 1-005-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 会话模块 1-005-000-000 ==========
    ErrorCode STARCARD_AGENT_SESSION_NOT_EXISTS = new ErrorCode(1_005_000_000, "会话记录不存在");
    ErrorCode STARCARD_AGENT_MESSAGE_NOT_EXISTS = new ErrorCode(1_005_000_001, "会话消息不存在");
    ErrorCode STARCARD_DATA_SOURCE_STATUS_NOT_EXISTS = new ErrorCode(1_005_000_002, "数据源状态不存在");
    ErrorCode STARCARD_AGENT_DATA_GOLDIN_NOT_EXISTS = new ErrorCode(1_005_000_003, "agent所需数据（Goldin）不存在");

    // ========== 卡牌模块 1-005-001-000 ==========
    ErrorCode STARCARD_AGENT_CARD_BASE_NOT_EXISTS = new ErrorCode(1_005_001_000, "卡牌基础主不存在");
    ErrorCode STARCARD_AGENT_CARD_EXT_SPORTS_NOT_EXISTS = new ErrorCode(1_005_001_001, "卡牌球星卡扩展不存在");
    ErrorCode STARCARD_AGENT_CARD_EXT_POKEMON_NOT_EXISTS = new ErrorCode(1_005_001_002, "卡牌宝可梦扩展不存在");
    ErrorCode STARCARD_AGENT_CARD_PRICE_LISTING_NOT_EXISTS = new ErrorCode(1_005_001_003, "卡牌在售价格不存在");
    ErrorCode STARCARD_AGENT_CARD_PRICE_SOLD_NOT_EXISTS = new ErrorCode(1_005_001_004, "卡牌已售价格不存在");
    ErrorCode STARCARD_AGENT_CARD_PARSE_LOG_NOT_EXISTS = new ErrorCode(1_005_001_005, "卡牌解析日志不存在");
}
