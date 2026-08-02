package com.mashang.starmate.common.vo;


import com.mashang.starmate.common.constant.HttpStatus;
import com.mashang.starmate.common.utils.StringUtils;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Objects;

/**
 * 统一Ajax响应对象
 * <p>
 * 继承自 {@link HashMap}，提供流式、语义化的成功/错误响应构建方法。
 * 用于前后端分离架构下的REST API统一响应格式封装。
 * </p>
 *
 * <h3>响应数据结构：</h3>
 * <pre>{@code
 * {
 *   "code": 200,        // 状态码，参考HttpStatus常量
 *   "msg": "操作成功",   // 提示信息
 *   "data": {...}       // 数据对象（可选）
 * }
 * }</pre>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 成功响应（无数据）
 * return AjaxResult.success();
 *
 * // 成功响应（带数据）
 * return AjaxResult.success(user);
 *
 * // 成功响应（自定义消息+数据）
 * return AjaxResult.success("登录成功", tokenInfo);
 *
 * // 错误响应
 * return AjaxResult.error("用户名或密码错误");
 *
 * // 自定义错误码
 * return AjaxResult.error(HttpStatus.UNAUTHORIZED, "请先登录");
 *
 * // 警告响应
 * return AjaxResult.warn("部分数据加载失败");
 *
 * // 链式调用添加额外字段
 * return AjaxResult.success().put("redirect", "/home");
 * }</pre>
 *
 * @author ruoyi
 */


public class AjaxResult<T> extends HashMap<String, Object>
{
    private static final long serialVersionUID = 1L;

    /** JSON中的状态码Key */
    public static final String CODE_TAG = "code";

    /** JSON中的消息Key */
    public static final String MSG_TAG = "msg";

    /** JSON中的数据Key */
    public static final String DATA_TAG = "data";

    /**
     * 初始化一个空的AjaxResult对象
     * <p>用于后续通过链式put方法添加字段。</p>
     */
    public AjaxResult()
    {
    }

    /**
     * 初始化AjaxResult（仅状态码和消息）
     *
     * @param code 状态码，参见 {@link HttpStatus}
     * @param msg  返回消息
     */
    public AjaxResult(int code, String msg)
    {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    /**
     * 初始化AjaxResult（状态码+消息+数据）
     * <p>仅当data不为null时才将data加入响应体。</p>
     *
     * @param code 状态码，参见 {@link HttpStatus}
     * @param msg  返回消息
     * @param data 数据对象，可为null（null时不写入响应体）
     */
    public AjaxResult(int code, String msg, Object data)
    {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
        // 仅当data不为null时才写入，避免返回 "data": null
        if (StringUtils.isNotNull(data))
        {
            super.put(DATA_TAG, data);
        }
    }

    /**
     * 返回成功消息（无数据）
     * <p>code=200, msg="操作成功"</p>
     *
     * @return 成功AjaxResult
     */
    public static AjaxResult success()
    {
        return AjaxResult.success("操作成功");
    }

    /**
     * 返回成功消息（带数据）
     * <p>code=200, msg="操作成功", data=传入的数据对象</p>
     *
     * @param data 返回的数据对象
     * @return 成功AjaxResult
     */
    public static AjaxResult success(Object data)
    {
        return AjaxResult.success("操作成功", data);
    }

    /**
     * 返回成功消息（自定义消息，无数据）
     *
     * @param msg 自定义成功提示信息
     * @return 成功AjaxResult
     */
    public static AjaxResult success(String msg)
    {
        return AjaxResult.success(msg, null);
    }

    /**
     * 返回成功消息（自定义消息+数据）
     *
     * @param msg  自定义成功提示信息
     * @param data 返回的数据对象，可为null
     * @return 成功AjaxResult
     */
    public static AjaxResult success(String msg, Object data)
    {
        return new AjaxResult(HttpStatus.SUCCESS, msg, data);
    }

    /**
     * 返回警告消息（自定义消息，无数据）
     * <p>code=601(WARN)，表示操作完成但存在警告。</p>
     *
     * @param msg 警告提示信息
     * @return 警告AjaxResult
     */
    public static AjaxResult warn(String msg)
    {
        return AjaxResult.warn(msg, null);
    }

    /**
     * 返回警告消息（自定义消息+数据）
     * <p>code=601(WARN)</p>
     *
     * @param msg  警告提示信息
     * @param data 返回的数据对象，可为null
     * @return 警告AjaxResult
     */
    public static AjaxResult warn(String msg, Object data)
    {
        return new AjaxResult(HttpStatus.WARN, msg, data);
    }

    /**
     * 返回错误消息（默认消息"操作失败"）
     * <p>code=500(ERROR)</p>
     *
     * @return 错误AjaxResult
     */
    public static AjaxResult error()
    {
        return AjaxResult.error("操作失败");
    }

    /**
     * 返回错误消息（自定义消息，无数据）
     * <p>code=500(ERROR)</p>
     *
     * @param msg 错误提示信息
     * @return 错误AjaxResult
     */
    public static AjaxResult error(String msg)
    {
        return AjaxResult.error(msg, null);
    }

    /**
     * 返回错误消息（自定义消息+数据）
     * <p>code=500(ERROR)</p>
     *
     * @param msg  错误提示信息
     * @param data 返回的数据对象，可为null
     * @return 错误AjaxResult
     */
    public static AjaxResult error(String msg, Object data)
    {
        return new AjaxResult(HttpStatus.ERROR, msg, data);
    }

    /**
     * 返回错误消息（自定义状态码+消息）
     * <p>使用自定义状态码而非默认的500。常用于需要具体错误码的场景，
     * 如401（未授权）、403（无权限）等。</p>
     *
     * @param code 自定义错误状态码
     * @param msg  错误提示信息
     * @return 错误AjaxResult
     */
    public static AjaxResult error(int code, String msg)
    {
        return new AjaxResult(code, msg, null);
    }

    /**
     * 覆盖HashMap.put，返回AjaxResult自身以支持链式调用
     * <p>
     * 可以在构建响应后继续添加自定义字段：
     * <pre>{@code
     * return AjaxResult.success(user)
     *         .put("token", token)
     *         .put("refreshToken", refreshToken);
     * }</pre>
     * </p>
     *
     * @param key   键名
     * @param value 键值
     * @return 当前AjaxResult实例，支持链式调用
     */
    @Override
    public AjaxResult put(String key, Object value)
    {
        super.put(key, value);
        return this;
    }

    /**
     * 授权失败的返回结果
     *
     * @param msg  成功信息
     * @param data 返回的值
     * @param <T>  返回值的泛型
     * @return 返回AjaxResult对象
     */
    public static <T> AjaxResult<T> forbidden(String msg, T data) {
        return new AjaxResult<T>(403, msg, data);
    }

    /**
     * 401 未认证 / token失效
     */
    public static <T> AjaxResult<T> unAuth(String msg, T data) {
        return new AjaxResult<>(401, msg, data);
    }

    // 重载：不带data
    public static <T> AjaxResult<T> unAuth(String msg) {
        return new AjaxResult<>(401, msg, null);
    }
}
