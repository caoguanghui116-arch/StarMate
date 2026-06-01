package com.ruoyi.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 操作日志注解（RuoYi兼容层）
 *
 * @author StarMate
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Log {

    /** 模块标题 */
    String title() default "";

    /** 业务类型 */
    com.ruoyi.common.enums.BusinessType businessType() default com.ruoyi.common.enums.BusinessType.OTHER;
}
