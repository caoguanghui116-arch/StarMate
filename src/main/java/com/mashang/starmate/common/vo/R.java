package com.mashang.starmate.common.vo;

import com.mashang.starmate.common.constant.HttpStatus;

/**
 * 统一响应对象（泛型版本）
 * <p>
 * 继承自 {@link AjaxResult}，添加泛型支持 {@code R<T>}，使返回值类型更加明确。
 * 推荐在需要类型安全的场景使用R而非AjaxResult，如 {@code R<List<UserVO>>}。
 * </p>
 *
 * <h3>与AjaxResult的区别：</h3>
 * <ul>
 *   <li><b>AjaxResult：</b>非泛型，data为Object类型，使用时需要类型转换</li>
 *   <li><b>R&lt;T&gt;：</b>泛型版本，data为T类型，编译期类型检查，IDE自动补全</li>
 * </ul>
 *
 * <h3>响应数据结构：（与AjaxResult一致）</h3>
 * <pre>{@code
 * {
 *   "code": 200,
 *   "msg": "操作成功",
 *   "data": { ... }   // 类型为T
 * }
 * }</pre>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 返回单个对象
 * @GetMapping("/{id}")
 * public R<UserVO> getById(@PathVariable Long id) {
 *     UserVO vo = userService.getById(id);
 *     return R.ok(vo);  // 泛型自动推断为R<UserVO>
 * }
 *
 * // 返回列表（推荐使用泛型）
 * @GetMapping("/list")
 * public R<List<UserVO>> list(PageQuery query) {
 *     List<UserVO> list = userService.list(query);
 *     return R.ok(list);  // 泛型自动推断为R<List<UserVO>>
 * }
 *
 * // 失败响应
 * return R.fail("用户名已存在");
 *
 * // 链式调用添加额外字段
 * return R.ok(user).put("token", token);
 * }</pre>
 *
 * @param <T> 响应数据的类型，使前端/调用方能明确知道data字段的具体类型
 * @author StarMate
 */
public class R<T> extends AjaxResult {

    private static final long serialVersionUID = 1L;

    /** 无参构造函数 */
    public R() {}

    /**
     * 构造R对象（状态码+消息）
     *
     * @param code 状态码
     * @param msg  消息
     */
    public R(int code, String msg) {
        super(code, msg);
    }

    /**
     * 构造R对象（状态码+消息+数据）
     *
     * @param code 状态码
     * @param msg  消息
     * @param data 泛型数据
     */
    public R(int code, String msg, T data) {
        super(code, msg, data);
    }

    // ==================== 成功响应 ====================

    /**
     * 成功响应（无数据）
     * <p>code=200, msg="操作成功"</p>
     *
     * @param <T> 泛型参数
     * @return 成功的R对象
     */
    public static <T> R<T> ok() {
        return new R<>(HttpStatus.SUCCESS, "操作成功");
    }

    /**
     * 成功响应（带数据）
     * <p>code=200, msg="操作成功"</p>
     *
     * @param <T>  泛型参数，由传入的data自动推断
     * @param data 返回的数据
     * @return 成功的R对象
     */
    public static <T> R<T> ok(T data) {
        return new R<>(HttpStatus.SUCCESS, "操作成功", data);
    }

    /**
     * 成功响应（自定义消息，无数据）
     * <p>code=200</p>
     *
     * @param <T> 泛型参数
     * @param msg 自定义成功消息
     * @return 成功的R对象
     */
    public static <T> R<T> ok(String msg) {
        return new R<>(HttpStatus.SUCCESS, msg);
    }

    /**
     * 成功响应（自定义消息+数据）
     * <p>code=200</p>
     *
     * @param <T>  泛型参数
     * @param msg  自定义成功消息
     * @param data 返回的数据
     * @return 成功的R对象
     */
    public static <T> R<T> ok(String msg, T data) {
        return new R<>(HttpStatus.SUCCESS, msg, data);
    }

    // ==================== 失败响应 ====================

    /**
     * 失败响应（默认消息"操作失败"）
     * <p>code=500(ERROR)</p>
     *
     * @param <T> 泛型参数
     * @return 失败的R对象
     */
    public static <T> R<T> fail() {
        return new R<>(HttpStatus.ERROR, "操作失败");
    }

    /**
     * 失败响应（自定义消息）
     * <p>code=500(ERROR)</p>
     *
     * @param <T> 泛型参数
     * @param msg 自定义失败消息
     * @return 失败的R对象
     */
    public static <T> R<T> fail(String msg) {
        return new R<>(HttpStatus.ERROR, msg);
    }

    /**
     * 失败响应（自定义错误码+消息）
     * <p>用于需要具体错误码的场景，如401（未登录）、403（无权限）。</p>
     *
     * @param <T>  泛型参数
     * @param code 自定义错误码
     * @param msg  自定义失败消息
     * @return 失败的R对象
     */
    public static <T> R<T> fail(int code, String msg) {
        return new R<>(code, msg);
    }

    /**
     * 失败响应（自定义消息+数据）
     * <p>code=500(ERROR)，附带错误相关的数据。</p>
     *
     * @param <T>  泛型参数
     * @param msg  自定义失败消息
     * @param data 错误相关数据（如校验失败的字段列表）
     * @return 失败的R对象
     */
    public static <T> R<T> fail(String msg, T data) {
        return new R<>(HttpStatus.ERROR, msg, data);
    }

    // ==================== 链式调用 ====================

    /**
     * 覆盖父类put方法，返回R自身以支持链式调用
     * <p>
     * 使用示例：
     * <pre>{@code
     * return R.ok(user)
     *         .put("token", token)
     *         .put("roles", roleList);
     * }</pre>
     * </p>
     *
     * @param key   键名
     * @param value 键值
     * @return 当前R实例，支持链式调用
     */
    @Override
    @SuppressWarnings("unchecked")
    public R<T> put(String key, Object value) {
        super.put(key, value);
        return this;
    }
}
