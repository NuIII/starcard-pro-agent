package com.starcard.module.system.enums.mail;

import cn.hutool.core.util.ArrayUtil;
import com.starcard.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 用户邮箱验证码发送场景的枚举
 *
 * @author 梦龙
 */
@Getter
@AllArgsConstructor
public enum MailSceneEnum implements ArrayValuable<Integer> {

    MEMBER_LOGIN(1, "user-mail-login", "会员用户 - 邮箱登陆"),
    MEMBER_UPDATE_MOBILE(2, "user-update-mail", "会员用户 - 修改邮箱"),
    MEMBER_UPDATE_PASSWORD(3, "user-update-password", "会员用户 - 修改密码"),
    MEMBER_RESET_PASSWORD(4, "user-reset-password", "会员用户 - 忘记密码"),

    ADMIN_MEMBER_LOGIN(21, "admin-mail-login", "后台用户 - 邮箱登录"),
    ADMIN_MEMBER_REGISTER(22, "admin-mail-register", "后台用户 - 邮箱注册"),
    ADMIN_MEMBER_RESET_PASSWORD(23, "admin-reset-password", "后台用户 - 忘记密码");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(MailSceneEnum::getScene).toArray(Integer[]::new);

    /**
     * 验证场景的编号
     */
    private final Integer scene;
    /**
     * 模版编码
     */
    private final String templateCode;
    /**
     * 描述
     */
    private final String description;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static MailSceneEnum getCodeByScene(Integer scene) {
        return ArrayUtil.firstMatch(sceneEnum -> sceneEnum.getScene().equals(scene),
                values());
    }

}
