package com.mashang.starmate.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * StarMate系统配置类
 * <p>
 * 用于读取Spring Boot配置文件（如application.yml）中以 {@code starmate} 为前缀的所有配置项。
 * 通过 {@link ConfigurationProperties} 注解实现配置属性的自动绑定，支持类型安全的配置管理。
 * </p>
 *
 * <h3>配置示例（application.yml）：</h3>
 * <pre>{@code
 * starmate:
 *   name: 星空驾校管理系统
 *   version: 1.0.0
 *   copyrightYear: 2024
 *   profile: /data/upload/starmate/
 *   addressEnabled: true
 *   captchaType: math
 *   domain: https://www.example.com
 * }</pre>
 *
 * <h3>注入使用：</h3>
 * <pre>{@code
 * @Autowired
 * private StarMateConfig starMateConfig;
 *
 * public void someMethod() {
 *     String projectName = starMateConfig.getName();
 *     String uploadPath = starMateConfig.getProfile();
 * }
 * }</pre>
 *
 * @author StarMate
 */
@Data
@Component
@ConfigurationProperties(prefix = "starmate")
public class StarMateConfig {

    /**
     * 项目名称
     * <p>显示在页面标题、系统日志等位置的系统名称标识，默认为"StarMate"。</p>
     */
    private String name = "StarMate";

    /**
     * 系统版本号
     * <p>用于前端展示和API版本标识，遵循语义化版本规范，默认为"1.0.0"。</p>
     */
    private String version = "1.0.0";

    /**
     * 版权年份
     * <p>显示在页面页脚位置的版权信息年份，默认为"2024"。</p>
     */
    private String copyrightYear = "2024";

    /**
     * 文件上传根路径
     * <p>用户上传文件（如头像、附件等）在服务器磁盘上的存储根目录。
     * 如果未配置，则文件无法上传到服务器文件系统。</p>
     */
    private String profile;

    /**
     * 获取地址开关
     * <p>控制是否启用IP地址解析功能（如解析登录用户的归属地）。
     * true=启用，false=禁用。</p>
     */
    private boolean addressEnabled;

    /**
     * 验证码类型
     * <p>登录时使用的验证码类型，可选值包括：
     * <ul>
     *   <li>"math" —— 数学计算验证码</li>
     *   <li>"char" —— 字符验证码</li>
     * </ul>
     * </p>
     */
    private String captchaType;

    /**
     * 系统域名
     * <p>系统的完整访问域名，用于生成绝对路径URL，如邮件中的链接、文件访问URL等。</p>
     */
    private String domain;
}
