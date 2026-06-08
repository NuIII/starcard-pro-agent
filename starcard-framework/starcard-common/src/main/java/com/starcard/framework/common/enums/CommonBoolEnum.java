package com.starcard.framework.common.enums;

import cn.hutool.core.util.ObjUtil;
import com.starcard.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 通用布尔枚举
 *
 * <p>用于替代散落的 1/0 布尔字段，如：
 * <ul>
 *   <li>是否处理 (0-否；1-是)</li>
 *   <li>是否删除 (0-否；1-是)</li>
 *   <li>是否启用 (0-否；1-是)</li>
 * </ul>
 *
 * @author 星卡
 */
@Getter
@AllArgsConstructor
public enum CommonBoolEnum implements ArrayValuable<Integer> {

    YES(1, "是"),
    NO(0, "否");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(CommonBoolEnum::getCode).toArray(Integer[]::new);

    /**
     * 编码
     */
    private final Integer code;
    /**
     * 名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    public static boolean isYes(Integer code) {
        return ObjUtil.equal(YES.code, code);
    }

    public static boolean isNo(Integer code) {
        return ObjUtil.equal(NO.code, code);
    }

}
