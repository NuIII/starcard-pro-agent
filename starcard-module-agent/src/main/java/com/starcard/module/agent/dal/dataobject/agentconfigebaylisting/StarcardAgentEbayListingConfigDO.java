package com.starcard.module.agent.dal.dataobject.agentconfigebaylisting;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.starcard.framework.common.util.json.JsonUtils;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;
import com.starcard.framework.tenant.core.aop.TenantIgnore;
import com.starcard.module.agent.framework.ebaylisting.core.client.EbayListingClientConfig;
import lombok.*;

import java.lang.reflect.Field;

/**
 * eBay Listing 配置表
 *
 * @author 星卡
 */
@TableName(value = "starcard_agent_config_ebay_listing", autoResultMap = true)
@KeySequence("starcard_agent_config_ebay_listing_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class StarcardAgentEbayListingConfigDO extends BaseDO {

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
    @TableField(typeHandler = EbayListingClientConfigTypeHandler.class)
    private EbayListingClientConfig config;

    public static class EbayListingClientConfigTypeHandler extends AbstractJsonTypeHandler<Object> {

        public EbayListingClientConfigTypeHandler(Class<?> type) {
            super(type);
        }

        public EbayListingClientConfigTypeHandler(Class<?> type, Field field) {
            super(type, field);
        }

        @Override
        public Object parse(String json) {
            return JsonUtils.parseObjectQuietly(json, new TypeReference<EbayListingClientConfig>() {});
        }

        @Override
        public String toJson(Object obj) {
            return JsonUtils.toJsonString(obj);
        }

    }

}
