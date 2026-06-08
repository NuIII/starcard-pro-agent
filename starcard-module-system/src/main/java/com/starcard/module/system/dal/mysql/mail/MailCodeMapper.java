package com.starcard.module.system.dal.mysql.mail;


import com.starcard.framework.mybatis.core.mapper.BaseMapperX;
import com.starcard.framework.mybatis.core.query.QueryWrapperX;
import com.starcard.module.system.dal.dataobject.mail.MailCodeDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 邮箱验证码 Mapper
 *
 * @author QiCheng.Wang
 */
@Mapper
public interface MailCodeMapper extends BaseMapperX<MailCodeDO> {

    default MailCodeDO selectLastByMail(String mail, String code, Integer scene) {
        return selectOne(new QueryWrapperX<MailCodeDO>()
                .eq("mail", mail)
                .eqIfPresent("scene", scene)
                .eqIfPresent("code", code)
                .orderByDesc("id")
                .limitN(1));
    }

}