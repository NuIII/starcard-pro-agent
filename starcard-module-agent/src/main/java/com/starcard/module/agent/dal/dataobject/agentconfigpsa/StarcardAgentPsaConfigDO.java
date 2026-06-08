package com.starcard.module.agent.dal.dataobject.agentconfigpsa;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.starcard.framework.common.util.json.JsonUtils;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;
import com.starcard.framework.tenant.core.aop.TenantIgnore;
import com.starcard.module.agent.framework.psa.core.client.PsaClientConfig;
import com.starcard.module.agent.framework.psa.core.client.apify.ApifyPsaClientConfig;
import com.starcard.module.agent.framework.psa.core.enums.PsaPlatformEnum;
import lombok.*;

import java.lang.reflect.Field;

/**
 * PSA 配置表
 *
 * @author 星卡
 */
@TableName(value = "starcard_agent_config_psa", autoResultMap = true)
@KeySequence("starcard_agent_config_psa_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StarcardAgentPsaConfigDO extends BaseDO {

    /**
     * 配置编号，数据库自增
     */
    private Long id;
    /**
     * 配置名
     */
    private String name;
    /**
     * 平台
     *
     * 枚举 {@link PsaPlatformEnum}
     */
    private Integer platform;
    /**
     * 备注
     */
    private String remark;
    /**
     * 是否为主配置
     */
    private Boolean master;

    /**
     * PSA 客户端配置
     */
    @TableField(typeHandler = PsaClientConfigTypeHandler.class)
    private PsaClientConfig config;

    public static class PsaClientConfigTypeHandler extends AbstractJsonTypeHandler<Object> {

        public PsaClientConfigTypeHandler(Class<?> type) {
            super(type);
        }

        public PsaClientConfigTypeHandler(Class<?> type, Field field) {
            super(type, field);
        }

        @Override
        public Object parse(String json) {
            PsaClientConfig config = JsonUtils.parseObjectQuietly(json, new TypeReference<>() {
            });
            if (config != null) {
                return config;
            }

            // 兼容老版本的包路径
            String className = JsonUtils.parseObject(json, "@class", String.class);
            className = cn.hutool.core.util.StrUtil.subAfter(className, ".", true);
            switch (className) {
                case "ApifyPsaClientConfig":
                    return JsonUtils.parseObject2(json, ApifyPsaClientConfig.class);
                default:
                    throw new IllegalArgumentException("未知的 PsaClientConfig 类型：" + json);
            }
        }

        @Override
        public String toJson(Object obj) {
            return JsonUtils.toJsonString(obj);
        }

    }

}
