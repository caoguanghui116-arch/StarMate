package com.ruoyi.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Excel导出字段注解（RuoYi兼容层）
 *
 * @author StarMate
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Excel {

    /** 列名称 */
    String name() default "";

    /** 日期格式 */
    String dateFormat() default "";

    /** 读取内容转换表达式 */
    String readConverterExp() default "";
}
