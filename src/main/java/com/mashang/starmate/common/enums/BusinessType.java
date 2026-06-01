package com.mashang.starmate.common.enums;

/**
 * 业务操作类型枚举
 * <p>
 * 定义系统中所有可能的业务操作类型，主要用于：
 * <ul>
 *   <li>配合 {@link com.mashang.starmate.common.annotation.Log} 注解描述操作类型</li>
 *   <li>操作日志记录中标识用户执行的业务动作</li>
 *   <li>数据审计和操作追溯</li>
 * </ul>
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * @Log(title = "用户管理", businessType = BusinessType.INSERT)
 * public R<Void> addUser(UserDTO dto) { ... }
 *
 * @Log(title = "用户管理", businessType = BusinessType.DELETE)
 * public R<Void> deleteUser(Long id) { ... }
 * }</pre>
 *
 * @author StarMate
 */
public enum BusinessType {

    /**
     * 其它操作类型
     * <p>不属于以下任何明确分类的操作，作为默认值使用。</p>
     */
    OTHER,

    /**
     * 新增操作
     * <p>向系统中添加新的数据记录，如新增用户、新增预约等。</p>
     */
    INSERT,

    /**
     * 修改操作
     * <p>更新已存在的数据记录，如修改用户信息、修改排班等。</p>
     */
    UPDATE,

    /**
     * 删除操作
     * <p>从系统中移除数据记录，如删除用户、取消预约等。</p>
     */
    DELETE,

    /**
     * 导出操作
     * <p>将系统数据导出为文件（如Excel），用于报表或数据备份。</p>
     */
    EXPORT,

    /**
     * 导入操作
     * <p>将外部文件数据批量导入系统，如批量导入学员信息等。</p>
     */
    IMPORT,

    /**
     * 强退操作
     * <p>管理员强制令某个在线用户下线。</p>
     */
    FORCE,

    /**
     * 清空数据操作
     * <p>清空某个业务模块的全部数据，通常用于系统重置或测试环境。</p>
     */
    CLEAN
}
