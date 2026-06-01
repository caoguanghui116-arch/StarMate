package com.mashang.starmate.common.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Excel导出字段注解
 * <p>
 * 用于标记实体类中需要导出到Excel的字段，配合 {@link com.mashang.starmate.common.utils.poi.ExcelUtil} 使用。
 * 标注此注解的字段在Excel导出时会被自动识别，根据注解属性生成对应的列头、日期格式和内容转换。
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * public class UserExportVO {
 *     @Excel(name = "用户名")
 *     private String userName;
 *
 *     @Excel(name = "创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
 *     private Date createTime;
 *
 *     @Excel(name = "性别", readConverterExp = "0=男,1=女,2=未知")
 *     private String sex;
 * }
 * }</pre>
 *
 * @author StarMate
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Excel {

    /**
     * 列名称（Excel表头显示的文字）
     * <p>
     * 导出到Excel时作为该列的列头文本。
     * 如果为空字符串，则该字段不会被导出。
     * </p>
     *
     * @return 列名称，默认为空字符串
     */
    String name() default "";

    /**
     * 日期格式
     * <p>
     * 当字段类型为 {@link java.util.Date} 或相关日期类型时，
     * 指定导出到Excel时的日期格式化模式，例如 "yyyy-MM-dd HH:mm:ss"。
     * 为空时使用默认格式。
     * </p>
     *
     * @return 日期格式化字符串，默认为空字符串
     */
    String dateFormat() default "";

    /**
     * 读取内容转换表达式
     * <p>
     * 用于将数据库中存储的编码值转换为可读文字。
     * 格式为："0=男,1=女,2=未知"，编码和文字以等号分隔，多个映射以逗号分隔。
     * 导出时自动将编码值替换为对应的显示文字。
     * </p>
     *
     * @return 转换表达式字符串，默认为空字符串
     */
    String readConverterExp() default "";
}
