package com.mashang.starmate.Exception;

/**
 * 业务异常类
 *
 * <p>自定义运行时异常，用于在 Service 层或业务逻辑代码中抛出可预见的业务逻辑异常。
 * 该类位于根包的 Exception 目录下，是整个系统统一的业务异常类型。
 *
 * <h3>在系统中的作用：</h3>
 * <ul>
 *   <li><b>异常分类</b>：将业务逻辑错误（如"用户名已存在"、"订单状态不允许修改"等）与系统异常
 *       （如 NullPointerException、数据库连接失败等）区分开来，便于全局异常处理器精确捕获和处理</li>
 *   <li><b>统一错误码</b>：通过 code 字段携带业务错误码，前端可根据错误码展示不同的提示或跳转不同页面</li>
 *   <li><b>全局异常处理</b>：可配合 @ControllerAdvice 全局异常处理器，统一拦截 BusinessException，
 *       提取 code 和 message 构建标准的 AjaxResult 错误响应返回给前端</li>
 *   <li><b>运行时不强制捕获</b>：继承自 RuntimeException，不强制调用方使用 try-catch 或 throws 声明，
 *       符合 Spring 事务管理中对 RuntimeException 自动回滚的默认行为</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * // 抛出带自定义错误码的业务异常
 * throw new BusinessException(4001, "该邮箱已被注册");
 *
 * // 抛出默认500错误码的业务异常
 * throw new BusinessException("用户不存在");
 *
 * // 包装底层异常并抛出（保留异常链）
 * try { ... } catch (IOException e) {
 *     throw new BusinessException("文件上传失败", e);
 * }
 * </pre>
 *
 * <h3>与Spring事务的关系：</h3>
 * <p>Spring 的声明式事务（@Transactional）默认只对 RuntimeException 及其子类进行回滚。
 * BusinessException 继承了 RuntimeException，因此抛出 BusinessException 时会自动触发事务回滚，
 * 无需额外配置 rollbackFor 属性。
 *
 * <h3>序列化版本号说明：</h3>
 * <p>serialVersionUID = 1L 用于确保反序列化时类版本的兼容性。在分布式系统（如 RPC 调用、消息队列）
 * 中，异常对象可能被序列化传输，设置固定的 serialVersionUID 可避免因类结构变更导致的
 * InvalidClassException。
 *
 * @author StarMate
 */
public class BusinessException extends RuntimeException {

    /**
     * 序列化版本唯一标识符
     *
     * <p>设置为固定值 1L，避免 JVM 自动计算导致的跨版本不一致问题。
     * 当异常对象需要在网络间传输时（如 RPC、MQ），该字段保证序列化兼容性。
     */
    private static final long serialVersionUID = 1L;

    /**
     * 业务错误码
     *
     * <p>用于标识具体的业务错误类型，便于前端根据错误码执行不同处理逻辑。
     * 默认值为 500，表示通用的服务器内部业务错误。
     *
     * <p>建议的错误码分段规范：
     * <ul>
     *   <li>1xxx —— 用户相关错误（登录失败、权限不足等）</li>
     *   <li>2xxx —— 数据校验错误（参数非法、数据不存在等）</li>
     *   <li>3xxx —— 业务规则错误（状态不允许操作、余额不足等）</li>
     *   <li>4xxx —— 第三方服务错误（短信发送失败、支付异常等）</li>
     *   <li>500  —— 默认通用错误（未指定具体错误码时使用）</li>
     * </ul>
     */
    private int code;

    /**
     * 构造一个默认错误码（500）的业务异常
     *
     * <p>适用于不需要区分错误码的简单业务场景。
     * 错误码默认为 500，与 HTTP 500 Internal Server Error 语义一致，
     * 表示服务端在处理请求时发生了业务逻辑层面的错误。
     *
     * @param message 错误提示信息，应清晰描述错误原因，便于前端直接展示给用户或写入日志
     */
    public BusinessException(String message) {
        // 调用 RuntimeException 的构造方法设置异常消息
        super(message);
        // 默认错误码 500，表示通用业务错误
        this.code = 500;
    }

    /**
     * 构造一个指定错误码的业务异常
     *
     * <p>适用于需要前端根据错误码进行差异化处理的业务场景。
     * 例如：code=1001 表示"用户不存在"，code=1002 表示"密码错误"，
     * 前端可据此展示不同的UI提示或跳转逻辑。
     *
     * @param code    业务错误码，建议使用4位数字（如 1001、2003）
     * @param message 错误提示信息
     */
    public BusinessException(int code, String message) {
        // 调用 RuntimeException 的构造方法设置异常消息
        super(message);
        // 设置指定的业务错误码
        this.code = code;
    }

    /**
     * 构造一个包装底层异常的业务异常（默认错误码 500）
     *
     * <p>适用于捕获底层技术异常（如 IOException、SQLException）后，
     * 将其包装为业务异常向上层抛出的场景。通过传入 cause 参数保留完整的异常链，
     * 便于日志追溯和问题排查。
     *
     * <p>使用示例：
     * <pre>
     * try {
     *     fileService.upload(file);
     * } catch (IOException e) {
     *     throw new BusinessException("文件上传失败，请重试", e);
     * }
     * </pre>
     *
     * @param message 面向用户的错误提示信息
     * @param cause   原始的底层异常对象，用于异常链追溯和日志记录
     */
    public BusinessException(String message, Throwable cause) {
        // 调用 RuntimeException 的构造方法，设置异常消息和原始异常（cause）
        super(message, cause);
        // 默认错误码 500
        this.code = 500;
    }

    /**
     * 获取业务错误码
     *
     * <p>供全局异常处理器（@ControllerAdvice）或日志框架调用，
     * 以便在 HTTP 响应或日志中携带结构化的错误码信息。
     *
     * @return 业务错误码（int 类型），默认值为 500
     */
    public int getCode() {
        return code;
    }
}
