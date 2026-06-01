package com.mashang.starmate.common.constant;

/**
 * HTTP返回状态码常量
 * <p>
 * 定义系统内部使用的状态码，涵盖了HTTP标准状态码和自定义业务状态码。
 * 这些状态码用于统一API响应格式中的 {@code code} 字段，前端根据状态码判断请求结果并进行相应处理。
 * </p>
 *
 * <h3>状态码分类：</h3>
 * <ul>
 *   <li><b>2xx：</b>成功类状态码（200-206）—— 操作成功</li>
 *   <li><b>3xx：</b>重定向类状态码（301-304）—— 资源位置变更</li>
 *   <li><b>4xx：</b>客户端错误类状态码（400-415）—— 请求参数或权限问题</li>
 *   <li><b>5xx：</b>服务端错误类状态码（500-501）—— 服务器内部错误</li>
 *   <li><b>6xx：</b>自定义业务状态码（601）—— 业务警告</li>
 * </ul>
 *
 * @author ruoyi
 */
public class HttpStatus
{
    /**
     * 操作成功（200）
     * <p>表示请求已成功处理，是最常见的成功响应状态码。</p>
     */
    public static final int SUCCESS = 200;

    /**
     * 对象创建成功（201）
     * <p>表示资源已成功创建，通常用于POST请求新增数据后的响应。</p>
     */
    public static final int CREATED = 201;

    /**
     * 请求已被接受（202）
     * <p>表示请求已被接收但尚未处理完成，适用于异步处理场景。</p>
     */
    public static final int ACCEPTED = 202;

    /**
     * 操作执行成功但无返回数据（204）
     * <p>表示请求处理成功，但响应体中没有数据返回。常用于DELETE操作。</p>
     */
    public static final int NO_CONTENT = 204;

    /**
     * 资源已被永久移除（301）
     * <p>表示请求的资源已被永久移动到新的URL。</p>
     */
    public static final int MOVED_PERM = 301;

    /**
     * 重定向（303）
     * <p>表示客户端应使用GET方式访问另一个URL获取资源。</p>
     */
    public static final int SEE_OTHER = 303;

    /**
     * 资源未被修改（304）
     * <p>表示资源自上次请求后未发生变化，客户端可继续使用缓存。</p>
     */
    public static final int NOT_MODIFIED = 304;

    /**
     * 参数列表错误（400）
     * <p>表示请求参数缺失、格式不正确或校验失败。</p>
     */
    public static final int BAD_REQUEST = 400;

    /**
     * 未授权（401）
     * <p>表示用户未登录或登录凭证已过期，需要重新登录。</p>
     */
    public static final int UNAUTHORIZED = 401;

    /**
     * 访问受限/授权过期（403）
     * <p>表示用户已登录但无权访问该资源，如权限不足。</p>
     */
    public static final int FORBIDDEN = 403;

    /**
     * 资源或服务未找到（404）
     * <p>表示请求的资源不存在，或接口路径错误。</p>
     */
    public static final int NOT_FOUND = 404;

    /**
     * 不允许的HTTP方法（405）
     * <p>表示请求方法不被允许，如对GET接口发送POST请求。</p>
     */
    public static final int BAD_METHOD = 405;

    /**
     * 资源冲突/资源被锁（409）
     * <p>表示请求与当前资源状态冲突，如预约时间段已被他人占用。</p>
     */
    public static final int CONFLICT = 409;

    /**
     * 不支持的数据媒体类型（415）
     * <p>表示Content-Type不被支持，如需要JSON却发送了XML。</p>
     */
    public static final int UNSUPPORTED_TYPE = 415;

    /**
     * 系统内部错误（500）
     * <p>表示服务器内部发生了未预期的异常，是通用服务器错误状态码。</p>
     */
    public static final int ERROR = 500;

    /**
     * 接口未实现（501）
     * <p>表示该接口功能尚未实现。</p>
     */
    public static final int NOT_IMPLEMENTED = 501;

    /**
     * 系统警告消息（601）
     * <p>自定义业务状态码，表示操作完成但存在需要注意的警告信息。
     * 操作本身是成功的，但可能有一些非致命性问题需要用户关注。</p>
     */
    public static final int WARN = 601;
}
