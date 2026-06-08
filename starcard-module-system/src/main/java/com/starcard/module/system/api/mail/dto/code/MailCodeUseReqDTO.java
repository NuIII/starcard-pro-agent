package com.starcard.module.system.api.mail.dto.code;


import com.starcard.framework.common.validation.InEnum;
import com.starcard.module.system.enums.mail.MailSceneEnum;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 邮箱验证码的使用 Request DTO
 *
 * @author 梦龙
 */
@Data
public class MailCodeUseReqDTO {

    /**
     * 邮箱
     */
    @NotEmpty(message = "邮箱不能为空")
    private String mail;
    /**
     * 发送场景
     */
    @NotNull(message = "发送场景不能为空")
    @InEnum(MailSceneEnum.class)
    private Integer scene;
    /**
     * 验证码
     */
    @NotEmpty(message = "验证码")
    private String code;
    /**
     * 使用 IP
     */
    @NotEmpty(message = "使用 IP 不能为空")
    private String usedIp;

}
