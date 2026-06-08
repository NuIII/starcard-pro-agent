package com.starcard.module.system.service.mail;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import com.starcard.framework.common.util.collection.CollectionUtils;
import com.starcard.module.system.api.mail.dto.code.MailCodeSendReqDTO;
import com.starcard.module.system.api.mail.dto.code.MailCodeUseReqDTO;
import com.starcard.module.system.api.mail.dto.code.MailCodeValidateReqDTO;
import com.starcard.module.system.dal.dataobject.mail.MailCodeDO;
import com.starcard.module.system.dal.mysql.mail.MailCodeMapper;
import com.starcard.module.system.enums.mail.MailSceneEnum;
import com.starcard.module.system.framework.mail.config.MailCodeProperties;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

import static cn.hutool.core.util.RandomUtil.randomInt;
import static com.starcard.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.starcard.framework.common.util.date.DateUtils.isToday;
import static com.starcard.module.system.enums.ErrorCodeConstants.*;

/**
 * 邮箱验证码 Service 实现类
 *
 * @author QiCheng.Wang
 */
@Service
@Validated
public class MailCodeServiceImpl implements MailCodeService {

    @Resource
    private MailCodeMapper mailCodeMapper;

    @Resource
    private MailCodeProperties mailCodeProperties;

    @Resource
    private MailSendService mailSendService;

    @Override
    public void sendMailToAdmin(MailCodeSendReqDTO reqDTO) {
        MailSceneEnum sceneEnum = MailSceneEnum.getCodeByScene(reqDTO.getScene());
        Assert.notNull(sceneEnum, "验证码场景({}) 查找不到配置", reqDTO.getScene());
        // 创建验证码
        String code = createMailCode(reqDTO.getMail(), reqDTO.getScene(), reqDTO.getCreateIp());
        // 发送验证码
        mailSendService.sendSingleMailToAdmin(
                null,
                CollectionUtils.singleton(reqDTO.getMail()),
                null,
                null,
                sceneEnum.getTemplateCode(),
                MapUtil.of("code", code)
        );
    }

    private String createMailCode(String mail, Integer scene, String ip) {
        // 校验是否可以发送验证码，不用筛选场景
        MailCodeDO lastMailCode = mailCodeMapper.selectLastByMail(mail, null, null);
        if (lastMailCode != null) {
            if (LocalDateTimeUtil.between(lastMailCode.getCreateTime(), LocalDateTime.now()).toMillis()
                    < mailCodeProperties.getSendFrequency().toMillis()) { // 发送过于频繁
                throw exception(MAIL_CODE_SEND_TOO_FAST);
            }
            if (isToday(lastMailCode.getCreateTime()) && // 必须是今天，才能计算超过当天的上限
                    lastMailCode.getTodayIndex() >= mailCodeProperties.getSendMaximumQuantityPerDay()) { // 超过当天发送的上限。
                throw exception(MAIL_CODE_EXCEED_SEND_MAXIMUM_QUANTITY_PER_DAY);
            }
            // TODO 芋艿：提升，每个 IP 每天可发送数量
            // TODO 芋艿：提升，每个 IP 每小时可发送数量
        }

        // 创建验证码记录
        String code = String.format("%0" + mailCodeProperties.getEndCode().toString().length() + "d",
                randomInt(mailCodeProperties.getBeginCode(), mailCodeProperties.getEndCode() + 1));
        MailCodeDO newMailCode =
                MailCodeDO.builder()
                        .mail(mail)
                        .code(code)
                        .scene(scene)
                        .todayIndex(lastMailCode != null && isToday(lastMailCode.getCreateTime()) ? lastMailCode.getTodayIndex() + 1 : 1)
                        .createIp(ip)
                        .used(false)
                        .build();
        mailCodeMapper.insert(newMailCode);
        return code;
    }

    @Override
    public void useMailCode(MailCodeUseReqDTO reqDTO) {
        // 检测验证码是否有效
        MailCodeDO lastMailCode = doValidateMailCode(reqDTO.getMail(), reqDTO.getCode(), reqDTO.getScene());
        // 使用验证码
        mailCodeMapper.updateById(MailCodeDO.builder().id(lastMailCode.getId())
                .used(true).usedTime(LocalDateTime.now()).usedIp(reqDTO.getUsedIp()).build());
    }

    @Override
    public void validateMailCode(MailCodeValidateReqDTO reqDTO) {
        doValidateMailCode(reqDTO.getMail(), reqDTO.getCode(), reqDTO.getScene());
    }

    private MailCodeDO doValidateMailCode(String mail, String code, Integer scene) {
        // 校验验证码
        MailCodeDO lastMailCode = mailCodeMapper.selectLastByMail(mail, code, scene);
        // 若验证码不存在，抛出异常
        if (lastMailCode == null) {
            throw exception(MAIL_CODE_NOT_FOUND);
        }
        // 超过时间
        if (LocalDateTimeUtil.between(lastMailCode.getCreateTime(), LocalDateTime.now()).toMillis()
                >= mailCodeProperties.getExpireTimes().toMillis()) { // 验证码已过期
            throw exception(MAIL_CODE_EXPIRED);
        }
        // 判断验证码是否已被使用
        if (Boolean.TRUE.equals(lastMailCode.getUsed())) {
            throw exception(MAIL_CODE_USED);
        }
        return lastMailCode;
    }

}