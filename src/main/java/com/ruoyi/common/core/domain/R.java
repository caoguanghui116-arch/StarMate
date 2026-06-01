package com.ruoyi.common.core.domain;

import com.mashang.starmate.common.constant.HttpStatus;

/**
 * 统一响应对象（RuoYi兼容层，泛型版本）
 * 支持 R<T> 泛型返回值，如 R<List<XXX>>、R<XXXVO>
 *
 * @param <T> 响应数据类型
 * @author StarMate
 */
public class R<T> extends AjaxResult {

    private static final long serialVersionUID = 1L;

    public R() {}

    public R(int code, String msg) {
        super(code, msg);
    }

    public R(int code, String msg, T data) {
        super(code, msg, data);
    }

    // ==================== 成功响应 ====================

    /** 成功，无数据 */
    public static <T> R<T> ok() {
        return new R<>(HttpStatus.SUCCESS, "操作成功");
    }

    /** 成功，带数据 */
    public static <T> R<T> ok(T data) {
        return new R<>(HttpStatus.SUCCESS, "操作成功", data);
    }

    /** 成功，自定义消息 */
    public static <T> R<T> ok(String msg) {
        return new R<>(HttpStatus.SUCCESS, msg);
    }

    /** 成功，自定义消息和数据 */
    public static <T> R<T> ok(String msg, T data) {
        return new R<>(HttpStatus.SUCCESS, msg, data);
    }

    // ==================== 失败响应 ====================

    /** 失败，无消息 */
    public static <T> R<T> fail() {
        return new R<>(HttpStatus.ERROR, "操作失败");
    }

    /** 失败，带消息 */
    public static <T> R<T> fail(String msg) {
        return new R<>(HttpStatus.ERROR, msg);
    }

    /** 失败，带错误码和消息 */
    public static <T> R<T> fail(int code, String msg) {
        return new R<>(code, msg);
    }

    /** 失败，带消息和数据 */
    public static <T> R<T> fail(String msg, T data) {
        return new R<>(HttpStatus.ERROR, msg, data);
    }

    // ==================== 链式调用 ====================

    @Override
    @SuppressWarnings("unchecked")
    public R<T> put(String key, Object value) {
        super.put(key, value);
        return this;
    }
}
