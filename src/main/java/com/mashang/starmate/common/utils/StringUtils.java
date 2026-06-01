package com.mashang.starmate.common.utils;

import org.springframework.util.AntPathMatcher;

import java.util.*;

/**
 * 字符串工具类
 * <p>
 * 提供常用的字符串、集合、对象判空操作，以及字符串格式转换（驼峰/下划线互转）、
 * 路径匹配、补齐等通用工具方法。全面覆盖了Java开发中的常见字符串处理需求。
 * </p>
 *
 * <h3>功能分类：</h3>
 * <ul>
 *   <li><b>判空操作：</b>isEmpty/isNotEmpty/isNull/isNotNull/hasText/isBlank/isNotBlank —— 覆盖String、Collection、Map、Object、数组</li>
 *   <li><b>命名转换：</b>toUnderScoreCase（驼峰转下划线）、toCamelCase（下划线转驼峰）、convertToCamelCase（大写+下划线转驼峰）</li>
 *   <li><b>字符串操作：</b>trim/substring/padl（左补齐）</li>
 *   <li><b>匹配与包含：</b>inStringIgnoreCase/matches/isMatch/containsAny</li>
 *   <li><b>工具方法：</b>nvl（空值替换）、isArray（类型判断）、cast（类型转换）</li>
 * </ul>
 *
 * @author ruoyi
 */
public class StringUtils
{
    /** 空字符串常量，避免多次创建 "" 对象 */
    private static final String NULLSTR = "";

    /** 下划线分隔符 */
    private static final char SEPARATOR = '_';

    /** 星号通配符 */
    private static final char ASTERISK = '*';

    /**
     * 空值替换（nvl = null value）——获取参数不为空值
     * <p>
     * 如果value不为null则返回value，否则返回默认值defaultValue。
     * 类似于SQL中的NVL函数或Java 8的Optional.orElse()。
     * </p>
     *
     * @param <T>          泛型参数
     * @param value        要判断的值
     * @param defaultValue 当value为null时返回的默认值
     * @return value不为null时返回value，否则返回defaultValue
     */
    public static <T> T nvl(T value, T defaultValue)
    {
        return value != null ? value : defaultValue;
    }

    /**
     * 判断一个Collection是否为空（包含List、Set、Queue）
     * <p>
     * 同时检查是否为null和是否包含任何元素。
     * </p>
     *
     * @param coll 要判断的Collection
     * @return true表示Collection为null或不包含任何元素；false表示至少包含一个元素
     */
    public static boolean isEmpty(Collection<?> coll)
    {
        return isNull(coll) || coll.isEmpty();
    }

    /**
     * 判断一个Collection是否非空（包含List、Set、Queue）
     *
     * @param coll 要判断的Collection
     * @return true表示Collection包含至少一个元素；false表示为null或空集合
     */
    public static boolean isNotEmpty(Collection<?> coll)
    {
        return !isEmpty(coll);
    }

    /**
     * 判断一个对象数组是否为空
     * <p>同时检查是否为null和数组长度是否为0。</p>
     *
     * @param objects 要判断的对象数组
     * @return true表示为null或长度为0的数组；false表示包含至少一个元素
     */
    public static boolean isEmpty(Object[] objects)
    {
        return isNull(objects) || (objects.length == 0);
    }

    /**
     * 判断一个对象数组是否非空
     *
     * @param objects 要判断的对象数组
     * @return true表示数组包含至少一个元素；false表示为null或空数组
     */
    public static boolean isNotEmpty(Object[] objects)
    {
        return !isEmpty(objects);
    }

    /**
     * 判断一个Map是否为空
     * <p>同时检查是否为null和是否包含任何键值对。</p>
     *
     * @param map 要判断的Map
     * @return true表示为null或不包含任何键值对；false表示至少包含一个键值对
     */
    public static boolean isEmpty(Map<?, ?> map)
    {
        return isNull(map) || map.isEmpty();
    }

    /**
     * 判断一个Map是否非空
     *
     * @param map 要判断的Map
     * @return true表示Map包含至少一个键值对；false表示为null或空Map
     */
    public static boolean isNotEmpty(Map<?, ?> map)
    {
        return !isEmpty(map);
    }

    /**
     * 判断一个字符串是否为空串
     * <p>
     * 以下情况均视为空：
     * <ul>
     *   <li>str 为 null</li>
     *   <li>str.trim() 后为 ""（仅包含空白字符也算空）</li>
     * </ul>
     * </p>
     *
     * @param str 待判断的字符串
     * @return true表示为null或trim后为空字符串；false表示包含非空白字符
     */
    public static boolean isEmpty(String str)
    {
        return isNull(str) || NULLSTR.equals(str.trim());
    }

    /**
     * 判断一个字符串是否非空
     * <p>注意：如果字符串仅包含空白字符（如空格、制表符），此方法返回false，
     * 因为trim后为空串，视为空。如需区分空白字符串，请使用 {@link #hasText}。</p>
     *
     * @param str 待判断的字符串
     * @return true表示包含非空白字符；false表示为null或仅包含空白字符
     */
    public static boolean isNotEmpty(String str)
    {
        return !isEmpty(str);
    }

    /**
     * 判断一个对象是否为null
     *
     * @param object 待判断的对象
     * @return true表示对象为null；false表示对象非null
     */
    public static boolean isNull(Object object)
    {
        return object == null;
    }

    /**
     * 判断一个对象是否非null
     *
     * @param object 待判断的对象
     * @return true表示对象非null；false表示对象为null
     */
    public static boolean isNotNull(Object object)
    {
        return !isNull(object);
    }

    /**
     * 判断对象是否非空（Object版本，兼容String/Collection/Map）
     * <p>
     * 这是一个多态判空方法，根据运行时类型采用不同的判空策略：
     * <ul>
     *   <li>null → 返回false</li>
     *   <li>String → trim后长度>0才返回true</li>
     *   <li>Collection → 非空集合返回true</li>
     *   <li>Map → 非空Map返回true</li>
     *   <li>其他类型 → 只要非null就返回true</li>
     * </ul>
     * 常用于MyBatis Plus条件构造器中作为boolean参数，如：
     * {@code .eq(StringUtils.isNotEmpty(name), User::getName, name)}
     * </p>
     *
     * @param obj 待判断的对象
     * @return true表示对象非空；false表示对象为null或对应类型判空为空
     */
    @SuppressWarnings("rawtypes")
    public static boolean isNotEmpty(Object obj)
    {
        if (obj == null) return false;
        if (obj instanceof String) return isNotEmpty((String) obj);
        if (obj instanceof Collection) return !((Collection) obj).isEmpty();
        if (obj instanceof Map) return !((Map) obj).isEmpty();
        return true;
    }

    /**
     * 判断一个对象是否是数组类型（Java基本型别的数组）
     * <p>使用反射检查对象类是否具有数组特性。</p>
     *
     * @param object 待判断的对象
     * @return true表示对象非null且是数组类型；false表示为null或不是数组类型
     */
    public static boolean isArray(Object object)
    {
        return isNotNull(object) && object.getClass().isArray();
    }

    /**
     * 去除字符串首尾空白
     * <p>如果str为null，返回空字符串""而非抛出NPE。</p>
     *
     * @param str 待处理的字符串，可为null
     * @return trim后的字符串，null时返回""
     */
    public static String trim(String str)
    {
        return (str == null ? "" : str.trim());
    }



    /**
     * 截取字符串（从指定位置到末尾）
     * <p>
     * 支持负数索引（-1表示最后一个字符，-2表示倒数第二个，以此类推）。
     * 对null输入返回空字符串，对越界的start做安全处理。
     * </p>
     *
     * @param str   源字符串
     * @param start 起始位置（包含），支持负数索引
     * @return 截取后的子字符串；str为null或start越界时返回""
     */
    public static String substring(final String str, int start)
    {
        if (str == null)
        {
            return NULLSTR;
        }

        // 处理负数索引：转换为从末尾计数的正向索引
        if (start < 0)
        {
            start = str.length() + start;
        }

        // 确保start在有效范围内
        if (start < 0)
        {
            start = 0;
        }
        if (start > str.length())
        {
            return NULLSTR;
        }

        return str.substring(start);
    }

    /**
     * 截取字符串（指定起止位置）
     * <p>
     * 支持负数索引，对null输入和越界情况做安全处理。
     * 当start > end时返回空字符串。
     * </p>
     *
     * @param str   源字符串
     * @param start 起始位置（包含），支持负数索引
     * @param end   结束位置（不包含），支持负数索引
     * @return 截取后的子字符串；str为null或参数异常时返回""
     */
    public static String substring(final String str, int start, int end)
    {
        if (str == null)
        {
            return NULLSTR;
        }

        // 处理负数索引
        if (end < 0)
        {
            end = str.length() + end;
        }
        if (start < 0)
        {
            start = str.length() + start;
        }

        // 边界修正
        if (end > str.length())
        {
            end = str.length();
        }

        if (start > end)
        {
            return NULLSTR;
        }

        if (start < 0)
        {
            start = 0;
        }
        if (end < 0)
        {
            end = 0;
        }

        return str.substring(start, end);
    }

    /**
     * 判断字符串是否包含可显示文本（非null、非空、包含非空白字符）
     * <p>
     * 与 {@link #isEmpty(String)} 的区别在于，此方法还要求至少包含一个非空白字符。
     * 例如 "  " 通过isEmpty检查（不为空串），但不能通过hasText检查。
     * </p>
     *
     * @param str 待判断的字符串
     * @return true表示包含至少一个非空白字符；false表示为null、空串或仅包含空白字符
     */
    public static boolean hasText(String str)
    {
        return (str != null && !str.isEmpty() && containsText(str));
    }

    /**
     * 判断字符串是否不包含空白（非null且至少包含一个非空白字符）
     * <p>等价于hasText，常用作参数校验。</p>
     *
     * @param str 待判断的字符串
     * @return true表示包含至少一个非空白字符；false表示为null或仅包含空白
     */
    public static boolean isNotBlank(String str)
    {
        return str != null && !str.trim().isEmpty();
    }

    /**
     * 判断字符串是否为空白（null或仅包含空白字符）
     * <p>与 {@link #isEmpty(String)} 的区别在于trim后再判断。</p>
     *
     * @param str 待判断的字符串
     * @return true表示为null或仅包含空白字符；false表示包含至少一个非空白字符
     */
    public static boolean isBlank(String str)
    {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 检查CharSequence是否包含至少一个非空白字符
     * <p>供hasText方法内部使用。</p>
     *
     * @param str 待检查的字符序列
     * @return true表示至少包含一个非空白字符
     */
    private static boolean containsText(CharSequence str)
    {
        int strLen = str.length();
        for (int i = 0; i < strLen; i++)
        {
            if (!Character.isWhitespace(str.charAt(i)))
            {
                return true;
            }
        }
        return false;
    }


    /**
     * 判断给定的Collection中是否包含数组array中的任意一个元素
     * <p>
     * 遍历数组元素，只要有一个在Collection中存在即返回true。
     * Collection或数组任意一个为空则返回false。
     * </p>
     *
     * @param collection 给定的集合
     * @param array      给定的字符串数组
     * @return true表示collection中至少包含array中的一个元素
     */
    public static boolean containsAny(Collection<String> collection, String... array)
    {
        if (isEmpty(collection) || isEmpty(array))
        {
            return false;
        }
        else
        {
            for (String str : array)
            {
                if (collection.contains(str))
                {
                    return true;
                }
            }
            return false;
        }
    }



    /**
     * 驼峰命名转下划线命名
     * <p>
     * 转换规则：
     * <ul>
     *   <li>遇到大写字母，在其前插入下划线并将该字母转为小写</li>
     *   <li>连续多个大写字母视为一个整体，在整体前插入下划线（处理如"XMLParser"→"xml_parser"）</li>
     * </ul>
     * </p>
     *
     * <h3>示例：</h3>
     * <pre>
     * "userName" → "user_name"
     * "HelloWorld" → "hello_world"
     * "XMLParser" → "xml_parser"
     * </pre>
     *
     * @param str 驼峰命名字符串
     * @return 下划线命名字符串，全小写；str为null时返回null
     */
    public static String toUnderScoreCase(String str)
    {
        if (str == null)
        {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        // 前置字符是否大写
        boolean preCharIsUpperCase = true;
        // 当前字符是否大写
        boolean curreCharIsUpperCase = true;
        // 下一字符是否大写
        boolean nexteCharIsUpperCase = true;
        for (int i = 0; i < str.length(); i++)
        {
            char c = str.charAt(i);
            if (i > 0)
            {
                preCharIsUpperCase = Character.isUpperCase(str.charAt(i - 1));
            }
            else
            {
                preCharIsUpperCase = false;
            }

            curreCharIsUpperCase = Character.isUpperCase(c);

            if (i < (str.length() - 1))
            {
                nexteCharIsUpperCase = Character.isUpperCase(str.charAt(i + 1));
            }

            // 规则1：当前字符大写 且 前后均为大写，说明是连续大写字母的中间字符，不插入下划线
            if (preCharIsUpperCase && curreCharIsUpperCase && !nexteCharIsUpperCase)
            {
                sb.append(SEPARATOR); // 连续大写结束，插入分隔符
            }
            // 规则2：前一个为小写 且 当前为大写，说明进入了新单词，插入下划线
            else if ((i != 0 && !preCharIsUpperCase) && curreCharIsUpperCase)
            {
                sb.append(SEPARATOR);
            }
            sb.append(Character.toLowerCase(c));
        }

        return sb.toString();
    }

    /**
     * 判断字符串是否在指定的字符串数组中（忽略大小写）
     * <p>
     * 遍历strs数组，使用 equalsIgnoreCase 比较。
     * 会对数组中的每个元素先trim再比较。
     * </p>
     *
     * @param str  验证字符串
     * @param strs 待匹配的字符串数组
     * @return true表示str（忽略大小写）与数组中至少一个元素匹配
     */
    public static boolean inStringIgnoreCase(String str, String... strs)
    {
        if (str != null && strs != null)
        {
            for (String s : strs)
            {
                if (str.equalsIgnoreCase(trim(s)))
                {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 将下划线大写方式命名的字符串转换为驼峰式
     * <p>
     * 处理格式为HELLO_WORLD的字符串，转换为HelloWorld。
     * 每个下划线分隔的单词首字母大写，其余字母小写。
     * </p>
     *
     * <h3>示例：</h3>
     * <pre>
     * "HELLO_WORLD" → "HelloWorld"
     * "USER_NAME" → "UserName"
     * "ID" → "Id"
     * </pre>
     *
     * @param name 转换前的下划线大写方式命名的字符串
     * @return 转换后的驼峰式命名的字符串；null或空串返回""
     */
    public static String convertToCamelCase(String name)
    {
        StringBuilder result = new StringBuilder();
        // 快速检查
        if (name == null || name.isEmpty())
        {
            // 没必要转换
            return "";
        }
        else if (!name.contains("_"))
        {
            // 不含下划线，仅将首字母大写
            return name.substring(0, 1).toUpperCase() + name.substring(1);
        }
        // 用下划线将原始字符串分割为单词数组
        String[] camels = name.split("_");
        for (String camel : camels)
        {
            // 跳过原始字符串中开头、结尾的下划线或双重下划线
            if (camel.isEmpty())
            {
                continue;
            }
            // 每个单词首字母大写，其余小写
            result.append(camel.substring(0, 1).toUpperCase());
            result.append(camel.substring(1).toLowerCase());
        }
        return result.toString();
    }

    /**
     * 下划线命名转驼峰命名（小写版）
     * <p>
     * 与 {@link #convertToCamelCase} 不同，此方法首字母小写，适合Java属性名。
     * </p>
     *
     * <h3>示例：</h3>
     * <pre>
     * "user_name" → "userName"
     * "hello_world" → "helloWorld"
     * </pre>
     *
     * @param s 下划线命名字符串
     * @return 驼峰命名字符串（首字母小写）；null返回null；不含下划线直接返回原串
     */
    public static String toCamelCase(String s)
    {
        if (s == null)
        {
            return null;
        }
        // 不含下划线，无需转换
        if (s.indexOf(SEPARATOR) == -1)
        {
            return s;
        }
        s = s.toLowerCase();
        StringBuilder sb = new StringBuilder(s.length());
        boolean upperCase = false;
        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);

            if (c == SEPARATOR)
            {
                // 遇到下划线，标记下一个字符需要大写
                upperCase = true;
            }
            else if (upperCase)
            {
                // 将下一个字符转为大写
                sb.append(Character.toUpperCase(c));
                upperCase = false;
            }
            else
            {
                // 普通字符直接追加
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 查找指定字符串是否匹配指定字符串列表中的任意一个（Ant路径匹配）
     * <p>
     * 使用Spring的AntPathMatcher进行路径模式匹配，支持通配符：
     * <ul>
     *   <li>{@code ?} —— 匹配单个字符</li>
     *   <li>{@code *} —— 匹配一层路径内的任意字符串（不跨层级）</li>
     *   <li>{@code **} —— 匹配任意层路径</li>
     * </ul>
     * </p>
     *
     * @param str  指定字符串（通常是URL路径）
     * @param strs 路径模式列表
     * @return true表示str匹配列表中至少一个模式
     */
    public static boolean matches(String str, List<String> strs)
    {
        if (isEmpty(str) || isEmpty(strs))
        {
            return false;
        }
        for (String pattern : strs)
        {
            if (isMatch(pattern, str))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断URL是否匹配指定的Ant路径规则
     * <p>
     * 通配符说明：
     * <ul>
     *   <li>{@code ?} —— 表示单个字符</li>
     *   <li>{@code *} —— 表示一层路径内的任意字符串，不可跨层级</li>
     *   <li>{@code **} —— 表示任意层路径，可跨多层级</li>
     * </ul>
     * 使用Spring的AntPathMatcher实现匹配逻辑。
     * </p>
     *
     * <h3>示例：</h3>
     * <pre>
     * isMatch("/api/**", "/api/user/list") → true
     * isMatch("/api/*", "/api/user/list") → false（*不跨层级）
     * </pre>
     *
     * @param pattern 匹配规则（Ant风格路径表达式）
     * @param url     需要匹配的URL路径
     * @return true表示url符合pattern定义的规则
     */
    public static boolean isMatch(String pattern, String url)
    {
        AntPathMatcher matcher = new AntPathMatcher();
        return matcher.match(pattern, url);
    }

    /**
     * 类型转换（强制转换）
     * <p>
     * 泛型类型强转，使用时请确保类型安全。
     * </p>
     *
     * @param <T> 目标类型
     * @param obj 源对象
     * @return 强制转换后的对象
     */
    @SuppressWarnings("unchecked")
    public static <T> T cast(Object obj)
    {
        return (T) obj;
    }

    /**
     * 数字左边补齐0，使之达到指定长度
     * <p>
     * 如果数字转字符串后的长度大于size，则只保留最后size个字符（截断左侧）。
     * 例如：padl(123, 5) 返回 "00123"，padl(123456, 5) 返回 "23456"。
     * </p>
     *
     * @param num  数字对象
     * @param size 目标字符串长度
     * @return 补齐或截断后的定长字符串
     */
    public static final String padl(final Number num, final int size)
    {
        return padl(num.toString(), size, '0');
    }

    /**
     * 字符串左补齐
     * <p>
     * 如果原始字符串s长度大于size，则只保留最后size个字符（截断左侧）。
     * 如果s长度小于等于size，则在左侧用字符c补齐。
     * </p>
     *
     * <h3>示例：</h3>
     * <pre>
     * padl("123", 5, '0') → "00123"
     * padl("123456", 5, '0') → "23456"（截断左侧）
     * padl(null, 3, '0') → "000"
     * </pre>
     *
     * @param s    原始字符串，可为null（null时返回全补齐字符的字符串）
     * @param size 目标字符串长度
     * @param c    用于补齐的字符
     * @return 指定长度的字符串，由原字符串左补齐或截断得到
     */
    public static final String padl(final String s, final int size, final char c)
    {
        final StringBuilder sb = new StringBuilder(size);
        if (s != null)
        {
            final int len = s.length();
            if (s.length() <= size)
            {
                // 长度不足，在左侧补字符c
                for (int i = size - len; i > 0; i--)
                {
                    sb.append(c);
                }
                sb.append(s);
            }
            else
            {
                // 长度超出，保留右侧size个字符
                return s.substring(len - size, len);
            }
        }
        else
        {
            // s为null，返回size个字符c
            for (int i = size; i > 0; i--)
            {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
