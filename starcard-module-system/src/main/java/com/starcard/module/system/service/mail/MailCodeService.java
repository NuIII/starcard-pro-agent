package com.starcard.module.system.service.mail;


import com.starcard.module.system.api.mail.dto.code.MailCodeSendReqDTO;
import com.starcard.module.system.api.mail.dto.code.MailCodeUseReqDTO;
import com.starcard.module.system.api.mail.dto.code.MailCodeValidateReqDTO;
import jakarta.validation.Valid;

/**
 * 邮箱验证码 Service 接口
 *
 * @author QiCheng.Wang
 */
public interface MailCodeService {

    /**
     * 创建邮箱验证码，并进行发送
     *
     * @param reqDTO 发送请求
     */
    void sendMailToAdmin(@Valid MailCodeSendReqDTO reqDTO);

    /**
     * 验证邮箱验证码，并进行使用
     * 如果正确，则将验证码标记成已使用
     * 如果错误，则抛出 {@link ServiceException} 异常
     *
     * @param reqDTO 使用请求
     */
    void useMailCode(@Valid MailCodeUseReqDTO reqDTO);

    /**
     * 检查验证码是否有效
     *
     * @param reqDTO 校验请求
     */
    void validateMailCode(@Valid MailCodeValidateReqDTO reqDTO);

}