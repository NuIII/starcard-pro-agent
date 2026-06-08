package com.starcard.module.member.convert.auth;

import com.starcard.module.member.controller.app.auth.vo.*;
import com.starcard.module.member.controller.app.social.vo.AppSocialUserUnbindReqVO;
import com.starcard.module.member.controller.app.user.vo.AppMemberUserResetPasswordReqVO;
import com.starcard.framework.common.biz.system.oauth2.dto.OAuth2AccessTokenRespDTO;
import com.starcard.module.system.api.sms.dto.code.SmsCodeSendReqDTO;
import com.starcard.module.system.api.sms.dto.code.SmsCodeUseReqDTO;
import com.starcard.module.system.api.sms.dto.code.SmsCodeValidateReqDTO;
import com.starcard.module.system.api.social.dto.SocialUserBindReqDTO;
import com.starcard.module.system.api.social.dto.SocialUserUnbindReqDTO;
import com.starcard.module.system.api.social.dto.SocialWxJsapiSignatureRespDTO;
import com.starcard.module.system.enums.sms.SmsSceneEnum;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthConvert {

    AuthConvert INSTANCE = Mappers.getMapper(AuthConvert.class);

    SocialUserBindReqDTO convert(Long userId, Integer userType, AppAuthSocialLoginReqVO reqVO);
    SocialUserUnbindReqDTO convert(Long userId, Integer userType, AppSocialUserUnbindReqVO reqVO);

    SmsCodeSendReqDTO convert(AppAuthSmsSendReqVO reqVO);
    SmsCodeUseReqDTO convert(AppMemberUserResetPasswordReqVO reqVO, SmsSceneEnum scene, String usedIp);
    SmsCodeUseReqDTO convert(AppAuthSmsLoginReqVO reqVO, Integer scene, String usedIp);

    AppAuthLoginRespVO convert(OAuth2AccessTokenRespDTO bean, String openid);

    SmsCodeValidateReqDTO convert(AppAuthSmsValidateReqVO bean);

    SocialWxJsapiSignatureRespDTO convert(SocialWxJsapiSignatureRespDTO bean);

}
