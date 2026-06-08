package com.starcard.module.agent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 场景类型枚举
 *
 * @author QiCheng.Wang
 */
@Getter
@AllArgsConstructor
public enum AgentSceneTypeEnum {

    REJECT(0, "拒答"),
    APPRAISE_SELL(1, "估价挂卖"),
    FIND_CARD_BUY(2, "找卡求购"),
    RECENT_TRADE_PRICE(3, "最近成交价"),
    PSA_POP(4, "PSA POP 查询"),
    BLIND_BOX_CHECKLIST(5, "盲盒 Check List"),
    TEAM_PLATFORM(6, "组队平台"),
    MIXED(99, "多场景混合");

    private final Integer type;
    private final String name;

}
