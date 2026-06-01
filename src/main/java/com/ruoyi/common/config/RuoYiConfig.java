package com.ruoyi.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 若依系统配置（RuoYi兼容层）
 *
 * @author StarMate
 */
@Data
@Component
@ConfigurationProperties(prefix = "ruoyi")
public class RuoYiConfig {

    /** 项目名称 */
    private String name = "StarMate";

    /** 版本号 */
    private String version = "1.0.0";

    /** 版权年份 */
    private String copyrightYear = "2024";

    /** 文件上传路径 */
    private String profile;

    /** 获取地址开关 */
    private boolean addressEnabled;

    /** 验证码类型 */
    private String captchaType;

    /** 域名 */
    private String domain;
}
