package com.mashang.starmate.common.utils;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * MyBatis Plus字段自动填充处理器
 * <p>
 * 实现 {@link MetaObjectHandler} 接口，在数据插入和更新时自动填充指定字段值，
 * 无需在业务代码中手动设置创建时间和更新时间。
 * </p>
 *
 * <h3>自动填充的字段：</h3>
 * <ul>
 *   <li><b>createTime：</b>数据首次插入时自动设置为当前时间</li>
 *   <li><b>updateTime：</b>数据插入和每次更新时自动设置为当前时间</li>
 * </ul>
 *
 * <h3>配合使用的注解：</h3>
 * <p>
 * 实体类中的字段需使用 {@code @TableField(fill = FieldFill.INSERT)} 或
 * {@code @TableField(fill = FieldFill.INSERT_UPDATE)} 标注，
 * 才能触发自动填充。
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * public class BaseEntity {
 *     @TableField(fill = FieldFill.INSERT)
 *     private Date createTime;
 *
 *     @TableField(fill = FieldFill.INSERT_UPDATE)
 *     private Date updateTime;
 * }
 * }</pre>
 *
 * @author StarMate
 */
@Component
public class FieldHandler implements MetaObjectHandler {

    /**
     * 插入数据时的字段填充策略
     * <p>
     * 当执行插入操作时，MyBatis Plus会自动调用此方法。
     * 同时填充createTime和updateTime为当前时间。
     * </p>
     *
     * @param metaObject MyBatis反射工具对象，用于访问实体的属性值
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        // 插入时，创建时间和更新时间均为当前时间
        this.setFieldValByName("createTime", new Date(), metaObject);
        this.setFieldValByName("updateTime", new Date(), metaObject);


    }

    /**
     * 更新数据时的字段填充策略
     * <p>
     * 当执行更新操作时，MyBatis Plus会自动调用此方法。
     * 仅更新updateTime为当前时间，createTime保持不变。
     * 如果原实体中已有updateTime值，仍然会用当前时间覆盖。
     * </p>
     *
     * @param metaObject MyBatis反射工具对象
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        // 更新时，仅更新updateTime字段
        this.setFieldValByName("updateTime", new Date(), metaObject);
    }


}
