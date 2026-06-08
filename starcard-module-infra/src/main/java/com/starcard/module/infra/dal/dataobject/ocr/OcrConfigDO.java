package com.starcard.module.infra.dal.dataobject.ocr;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.AbstractJsonTypeHandler;
import com.fasterxml.jackson.core.type.TypeReference;
import com.starcard.framework.common.util.json.JsonUtils;
import com.starcard.framework.mybatis.core.dataobject.BaseDO;
import com.starcard.framework.tenant.core.aop.TenantIgnore;
import com.starcard.module.infra.framework.ocr.core.client.OcrClientConfig;
import com.starcard.module.infra.framework.ocr.core.client.aliyun.AliOcrClientConfig;
import com.starcard.module.infra.framework.ocr.core.client.bailian.BaiLianOcrClientConfig;
import lombok.*;

import java.lang.reflect.Field;

@TableName(value = "infra_ocr_config", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TenantIgnore
public class OcrConfigDO extends BaseDO {

    private Long id;
    private String name;
    private Integer platform;
    private String remark;
    private Boolean master;

    @TableField(typeHandler = OcrClientConfigTypeHandler.class)
    private OcrClientConfig config;

    public static class OcrClientConfigTypeHandler extends AbstractJsonTypeHandler<Object> {

        public OcrClientConfigTypeHandler(Class<?> type) {
            super(type);
        }

        public OcrClientConfigTypeHandler(Class<?> type, Field field) {
            super(type, field);
        }

        @Override
        public Object parse(String json) {
            OcrClientConfig config = JsonUtils.parseObjectQuietly(json, new TypeReference<>() {});
            if (config != null) {
                return config;
            }
            // 兼容老版本的包路径
            String className = JsonUtils.parseObject(json, "@class", String.class);
            className = StrUtil.subAfter(className, ".", true);
            if ("AliOcrClientConfig".equals(className)) {
                return JsonUtils.parseObject2(json, AliOcrClientConfig.class);
            }
            if ("BaiLianOcrClientConfig".equals(className)) {
                return JsonUtils.parseObject2(json, BaiLianOcrClientConfig.class);
            }
            throw new IllegalArgumentException("未知的 OcrClientConfig 类型：" + json);
        }

        @Override
        public String toJson(Object obj) {
            return JsonUtils.toJsonString(obj);
        }

    }

}
