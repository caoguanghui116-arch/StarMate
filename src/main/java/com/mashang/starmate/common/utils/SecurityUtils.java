package com.mashang.starmate.common.utils;

/**
 * 安全工具类——当前登录用户信息管理
 * <p>
 * 通过 {@link ThreadLocal} 在每个请求线程中存储当前登录用户的ID和用户名，
 * 供业务代码在任意位置获取当前操作人信息，无需层层传递。
 * </p>
 *
 * <h3>工作原理：</h3>
 * <ol>
 *   <li><b>登录拦截器：</b>用户请求到达时，拦截器解析Token并将用户信息通过
 *       {@link #setUserId} 和 {@link #setUsername} 存入ThreadLocal</li>
 *   <li><b>业务代码：</b>在Service、Controller等任意层通过 {@link #getUserId} 或
 *       {@link #getUsername} 获取当前用户信息</li>
 *   <li><b>请求完成后：</b>拦截器的afterCompletion中调用 {@link #clear} 清除ThreadLocal，
 *       防止内存泄漏</li>
 * </ol>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 在Service中获取当前登录用户
 * Long currentUserId = SecurityUtils.getUserId();
 * String currentUsername = SecurityUtils.getUsername();
 *
 * // 在日志切面中记录操作人
 * log.info("用户 [{}] 执行了 [{}] 操作", SecurityUtils.getUsername(), operation);
 * }</pre>
 *
 * <h3>注意事项：</h3>
 * <ul>
 *   <li>必须在请求线程内调用，异步线程中无法获取（除非手动传递）</li>
 *   <li>请求结束后务必调用clear()，否则可能导致内存泄漏</li>
 *   <li>未登录用户调用get方法返回null</li>
 * </ul>
 *
 * @author StarMate
 */
public class SecurityUtils {

    /**
     * 当前线程的用户ID存储
     * <p>使用ThreadLocal确保线程隔离，每个请求线程拥有独立的用户ID副本。</p>
     */
    private static final ThreadLocal<Long> USER_ID_HOLDER = new ThreadLocal<>();

    /**
     * 当前线程的用户名存储
     * <p>使用ThreadLocal确保线程隔离，每个请求线程拥有独立的用户名副本。</p>
     */
    private static final ThreadLocal<String> USERNAME_HOLDER = new ThreadLocal<>();

    /**
     * 获取当前登录用户的ID
     * <p>从ThreadLocal中获取，同一请求线程内全局可访问。</p>
     *
     * @return 当前用户ID，未登录时返回null
     */
    public static Long getUserId() {
        return USER_ID_HOLDER.get();
    }

    /**
     * 获取当前登录用户名
     * <p>从ThreadLocal中获取，同一请求线程内全局可访问。</p>
     *
     * @return 当前用户名，未登录时返回null
     */
    public static String getUsername() {
        return USERNAME_HOLDER.get();
    }

    /**
     * 设置当前用户ID
     * <p>由登录拦截器在请求进入时调用，将解析后的用户ID存入当前线程的ThreadLocal。</p>
     *
     * @param userId 用户ID，从Token或Session中解析得到
     */
    public static void setUserId(Long userId) {
        USER_ID_HOLDER.set(userId);
    }

    /**
     * 设置当前用户名
     * <p>由登录拦截器在请求进入时调用，将解析后的用户名存入当前线程的ThreadLocal。</p>
     *
     * @param username 用户名，从Token或Session中解析得到
     */
    public static void setUsername(String username) {
        USERNAME_HOLDER.set(username);
    }

    /**
     * 清除当前线程的用户信息
     * <p>在请求完成后（拦截器的afterCompletion或过滤器的finally块）调用，
     * 防止ThreadLocal导致的内存泄漏（特别是在使用线程池的情况下）。</p>
     */
    public static void clear() {
        USER_ID_HOLDER.remove();
        USERNAME_HOLDER.remove();
    }
}
