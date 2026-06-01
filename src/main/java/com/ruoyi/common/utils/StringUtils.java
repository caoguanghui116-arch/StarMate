package com.ruoyi.common.utils;

import java.util.Collection;
import java.util.Map;

/**
 * 字符串工具类（RuoYi兼容层）
 * 提供字符串空值判断、集合空值判断等通用方法
 *
 * @author StarMate
 */
public class StringUtils {

    private static final String NULLSTR = "";

    // ==================== 对象空值判断 ====================

    /** 判断对象是否为空 */
    public static boolean isNull(Object object) {
        return object == null;
    }

    /** 判断对象是否非空 */
    public static boolean isNotNull(Object object) {
        return object != null;
    }

    // ==================== 字符串空值判断 ====================

    /** 判断字符串是否为空 */
    public static boolean isEmpty(String str) {
        return str == null || NULLSTR.equals(str.trim());
    }

    /** 判断字符串是否非空 */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 判断对象是否非空（Object版本，兼容Collections.singleton()等调用）
     * 用于MyBatis Plus条件构造器的boolean参数
     */
    @SuppressWarnings("rawtypes")
    public static boolean isNotEmpty(Object obj) {
        if (obj == null) return false;
        if (obj instanceof String) return isNotEmpty((String) obj);
        if (obj instanceof Collection) return !((Collection) obj).isEmpty();
        if (obj instanceof Map) return !((Map) obj).isEmpty();
        return true;
    }

    /** 判断字符串是否不包含空白字符 */
    public static boolean isNotBlank(String str) {
        return str != null && !str.trim().isEmpty();
    }

    /** 判断字符串是否包含可见字符 */
    public static boolean hasText(String str) {
        if (str == null || str.isEmpty()) return false;
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) return true;
        }
        return false;
    }

    /** 判断字符串是否为空白（null或仅包含空白字符） */
    public static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    /** 去除字符串两端空格 */
    public static String trim(String str) {
        return str == null ? "" : str.trim();
    }
}
