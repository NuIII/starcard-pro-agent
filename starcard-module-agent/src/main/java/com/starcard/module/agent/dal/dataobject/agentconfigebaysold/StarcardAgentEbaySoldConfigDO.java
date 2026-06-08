package com.starcard.module.agent.dal.dataobject.agentconfigebaysold;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.starcard.framework.common.util.json.JsonUtils;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;
import com.starcard.framework.tenant.core.aop.TenantIgnore;
import com.starcard.module.agent.framework.ebaysold.core.client.EbaySoldClientConfig;
import lombok.*;

import java.lang.reflect.Field;

/**
 * eBay Sold 配置表
 *
 * @author 星卡
 */
@TableName(value = "starcard_agent_config_ebay_sold", autoResultMap = true)
@KeySequence("starcard_agent_config_ebay_sold_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StarcardAgentEbaySoldConfigDO extends BaseDO {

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
     * 平台配置
     */
    @TableField(typeHandler = EbaySoldClientConfigTypeHandler.class)
    private EbaySoldClientConfig config;

    public static class EbaySoldClientConfigTypeHandler extends AbstractJsonTypeHandler<Object> {

        public EbaySoldClientConfigTypeHandler(Class<?> type) {
            super(type);
        }

        public EbaySoldClientConfigTypeHandler(Class<?> type, Field field) {
            super(type, field);
        }

        @Override
        public Object parse(String json) {
            return JsonUtils.parseObjectQuietly(json, new TypeReference<EbaySoldClientConfig>() {});
        }

        @Override
        public String toJson(Object obj) {
            return JsonUtils.toJsonString(obj);
        }

    }

}
