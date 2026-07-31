package com.mashang.starmate.common.config;


import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Knife4j OpenAPI3 文档配置。
 * <p>
 * SpringBoot 3 + Knife4j 4.x 使用 SpringDoc OpenAPI3 生态，
 * 通过 {@link OpenAPI} Bean 配置文档基本信息，无需 @EnableKnife4j 注解。
 */
@Configuration
public class Knife4jConfig {

    /**
     * 配置全局 OpenAPI 信息
     * 作用：
     * 1. 设置文档标题、版本、描述、服务条款、许可证信息
     * 2. 配置全局安全方案 SecurityScheme（JWT Bearer Token）
     * 3. 设置全局接口默认使用 SecurityScheme
     *
     * 注意：
     * - 这里配置后，Knife4j 页面顶部会显示 Authorize 按钮
     * - 但接口请求详情中的 Authentication 请求头，需要额外配置
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("医疗小程序患者端") // 文档标题
                        .version("1.0") // 版本号
                        .description(
                                "基于SpringBoot开发的医疗小程序患者端，旨在为用户提供便捷的在线医疗咨询服务。" +
                                        "项目涵盖首页推荐、医生检索、图文问诊、处方管理、" +
                                        "订单支付、消息通知等功能模块，通过智能化推荐和高效的数据处理，提升患者就医体验和医疗资源利用效率"
                        )
                        .termsOfService("http://doc.xiaominfo.com") // 服务条款 URL
                        .license(new License().name("Apache 2.0").url("http://doc.xiaominfo.com")) // 许可证
                )
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", // 安全方案名称
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP) // HTTP 类型
                                        .scheme("bearer") // Bearer Token
                                        .bearerFormat("JWT") // JWT 格式
                        )
                )
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth")); // 全局接口使用该安全方案
    }

    /**
     * 全局添加 Authentication 请求头参数
     * 作用：
     * 1. 遍历文档中所有接口，为每个 Operation 添加一个 Header 参数
     * 2. 参数名称为 Authentication，类型为 String，必填，用于传递 JWT token
     *
     * 注意：
     * - 这样做可以在接口详情页看到 Authentication 请求头，但不会自动填入值
     * - 和 customOpenAPI 中的 SecurityScheme 配合使用，可让文档顶部 Authorize 与请求头统一
     */
    @Bean
    public GlobalOpenApiCustomizer addAuthenticationHeader() {
        return openApi -> {
            if (openApi.getPaths() != null) {
                openApi.getPaths().forEach((path, pathItem) ->
                        pathItem.readOperations().forEach(operation ->
                                operation.addParametersItem(
                                        new io.swagger.v3.oas.models.parameters.Parameter()
                                                .in("header") // 请求头
                                                .name("Authentication") // 参数名
                                                .description("JWT token") // 描述
                                                .required(true) // 必填
                                                .schema(new io.swagger.v3.oas.models.media.StringSchema()) // 类型 String
                                )
                        )
                );
            }
        };
    }

}
