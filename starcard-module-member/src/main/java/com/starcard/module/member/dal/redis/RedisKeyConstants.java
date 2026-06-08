package com.starcard.module.member.dal.redis;

/**
 * Member Redis Key 枚举类
 *
 * @author 星卡
 */
public interface RedisKeyConstants {

    /**
     * 会员用户（区号+手机号）的缓存
     * <p>
     * KEY 格式：member_user_by_mobile:{areaCode}_{mobile}
     * VALUE 数据类型：String 用户信息
     */
    String MEMBER_USER_BY_MOBILE = "member_user_by_mobile";

}
