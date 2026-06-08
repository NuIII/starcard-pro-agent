package com.starcard.module.system.api.mail.dto.code;


import com.starcard.framework.common.validation.InEnum;
import com.starcard.module.system.enums.mail.MailSceneEnum;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 邮箱验证码的发送 Request DTO
 *
 * @author 梦龙
 */
@Data
public class MailCodeSendReqDTO {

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
     * 发送 IP
     */
    @NotEmpty(message = "发送 IP 不能为空")
    private String createIp;

}
