package com.mashang.starmate.common.annotation;

import com.mashang.starmate.common.enums.BusinessType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 操作日志注解
 * <p>
 * 标注在Controller层的方法上，用于自动记录用户操作日志。
 * 通过AOP切面拦截带有此注解的方法，将模块标题、业务类型、操作人等信息写入日志表。
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * @Log(title = "用户管理", businessType = BusinessType.INSERT)
 * @PostMapping("/add")
 * public R<Void> add(@RequestBody UserAddDTO dto) {
 *     // 业务逻辑...
 * }
 * }</pre>
 *
 * <h3>AOP处理流程：</h3>
 * <ol>
 *   <li>切面拦截带有@Log注解的方法</li>
 *   <li>获取当前登录用户信息</li>
 *   <li>记录请求URL、IP、方法参数</li>
 *   <li>将日志信息异步写入数据库</li>
 * </ol>
 *
 * @author StarMate
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Log {

    /**
     * 模块标题
     * <p>
     * 描述当前操作所属的业务模块，如"用户管理"、"角色管理"、"预约管理"等。
     * 用于日志分类和后续检索。
     * </p>
     *
     * @return 模块标题字符串，默认为空字符串
     */
    String title() default "";

    /**
     * 业务操作类型
     * <p>
     * 标识具体操作类型，如新增、修改、删除、导出、导入等。
     * 使用 {@link BusinessType} 枚举值，默认为 {@link BusinessType#OTHER}。
     * </p>
     *
     * @return 业务类型枚举值
     */
    BusinessType businessType() default BusinessType.OTHER;
}
