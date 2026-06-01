package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.apache.ibatis.type.Alias;

/**
 * 系统角色实体类
 * 映射数据库表：sys_role（系统角色表）
 * MyBatis注解：@Alias("MashangSysRole") — 指定MyBatis XML中的别名
 * MyBatis Plus注解：@TableName("sys_role") — 显式指定映射的数据库表名
 * 用于管理系统的角色信息，包括角色名称、权限字符、排序等
 *
 * @author StarMate
 */
@Alias("MashangSysRole")
@Data
@TableName("sys_role")
public class MashangSysRole {

    /**
     * 角色ID（主键）
     * MyBatis Plus注解：@TableId(value = "role_id", type = IdType.AUTO)
     *   — 映射数据库主键字段为role_id
     *   — 主键自增策略
     */
    @TableId(value = "role_id", type = IdType.AUTO)
    private long roleId;

    /**
     * 角色名称
     * 必填。角色的显示名称，如"超级管理员"、"教练"、"学员"
     */
    private String roleName;

    /**
     * 角色权限字符串
     * 必填。角色的权限标识，如"admin"、"instructor"、"student"
     * 用于Shiro/Spring Security等安全框架的权限判断
     */
    private String roleKey;

    /**
     * 角色排序
     * 角色在列表中的显示顺序，数值越小越靠前
     */
    private long roleSort;

    /**
     * 数据范围
     * 角色的数据权限范围
     * 取值范围：1=全部数据权限, 2=自定义数据权限, 3=本部门数据权限,
     *             4=本部门及以下数据权限, 5=仅本人数据权限
     */
    private String dataScope;

    /**
     * 菜单树选择项是否关联显示
     * 取值范围：0=父子不关联, 1=父子关联
     */
    private long menuCheckStrictly;

    /**
     * 部门树选择项是否关联显示
     * 取值范围：0=父子不关联, 1=父子关联
     */
    private long deptCheckStrictly;

    /**
     * 角色状态
     * 取值范围：0=正常（可用）, 1=停用（禁用）
     * 默认值：0
     */
    private String status;

    /**
     * 删除标志
     * 取值范围：0=存在（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 创建者
     * 创建该角色的用户名
     */
    private String createBy;

    /**
     * 创建时间
     * 角色创建的时间（java.sql.Timestamp类型，精确到毫秒）
     */
    private java.sql.Timestamp createTime;

    /**
     * 更新者
     * 最后更新该角色信息的用户名
     */
    private String updateBy;

    /**
     * 更新时间
     * 角色信息最后更新的时间
     */
    private java.sql.Timestamp updateTime;

    /**
     * 备注
     * 角色的补充说明信息
     */
    private String remark;
}
