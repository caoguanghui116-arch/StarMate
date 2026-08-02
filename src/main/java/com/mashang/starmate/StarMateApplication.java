package com.mashang.starmate;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * StarMate驾校管理系统 Spring Boot 启动类
 *
 * <p>该类是整个应用的入口点，负责以下核心职责：
 * <ul>
 *   <li>引导 Spring Boot 应用启动，初始化 IoC 容器</li>
 *   <li>通过注解启用缓存、组件扫描、MyBatis Mapper 扫描等核心功能</li>
 *   <li>是 Spring 上下文配置的根节点，所有自动配置均从此处展开</li>
 * </ul>
 *
 * <h3>各注解作用详解：</h3>
 * <ul>
 *   <li><b>@SpringBootApplication</b>：组合注解，等效于同时标注以下三个注解：
 *     <ul>
 *       <li>@SpringBootConfiguration —— 标识该类为配置类，可定义 @Bean 方法</li>
 *       <li>@EnableAutoConfiguration —— 启用 Spring Boot 自动配置机制，根据 classpath 中的依赖自动配置组件（如数据源、Redis、邮件等）</li>
 *       <li>@ComponentScan —— 默认扫描当前类所在包及其子包下的组件；此处被显式 @ComponentScan 覆盖</li>
 *     </ul>
 *   </li>
 *   <li><b>@EnableCaching</b>：启用 Spring 缓存抽象。配合 @Cacheable、@CacheEvict 等注解使用，默认使用 ConcurrentHashMap 作为缓存存储；
 *       如果引入了 Redis 等缓存中间件，可自动切换为分布式缓存实现</li>
 *   <li><b>@ComponentScan({"com.mashang"})</b>：显式指定组件扫描路径为 com.mashang 包及其所有子包。
 *       扫描范围覆盖了当前项目的 StarMate 模块以及外部依赖中的 com.mashang 公共组件，确保所有 @Component、@Service、
 *       @Controller、@Repository、@Configuration 等注解标注的 Bean 均能被 Spring 容器发现和管理</li>
 *   <li><b>@MapperScan({"com.mashang.starmate.mapper"})</b>：MyBatis-Plus 提供的注解，扫描指定包路径下的所有 Mapper 接口，
 *       自动为其创建代理实现并注册到 Spring 容器中，无需在每个 Mapper 接口上单独标注 @Mapper 注解</li>
 * </ul>
 *
 * <h3>组件扫描范围说明：</h3>
 * <ul>
 *   <li><b>com.mashang.starmate</b> —— 本项目的所有业务组件、控制器、服务、配置等</li>
 *   <li><b>com.mashang（外部）</b> —— 公共基础组件库（如通用工具类、安全工具、基础配置等），位于外部依赖 jar 包中，
 *       通过 com.mashang 包路径被一同纳入 Spring 容器管理</li>
 * </ul>
 *
 * @author StarMate
 */
@EnableCaching           // 启用 Spring 缓存抽象
@SpringBootApplication   // Spring Boot 自动配置 + 组件扫描 + 配置类标识
@ComponentScan({"com.mashang"})                        // 扫描 com.mashang 包下所有组件（含外部依赖的公共组件）
@MapperScan({"com.mashang.starmate.mapper"})// 扫描 MyBatis Mapper 接口并自动注册代理实现
@EnableGlobalMethodSecurity(prePostEnabled = true)//等同于@EnableGlobalMethodSecurity(prePostEnabled = true)
public class StarMateApplication {

    /**
     * 应用主入口方法
     *
     * <p>调用 SpringApplication.run() 启动整个 Spring Boot 应用。该方法执行以下关键步骤：
     * <ol>
     *   <li>创建 SpringApplication 实例，推断应用类型（Servlet/Reactive）</li>
     *   <li>加载 ApplicationContextInitializer 和 ApplicationListener（通过 spring.factories 机制）</li>
     *   <li>准备 Environment 环境变量（读取 application.yml、命令行参数等）</li>
     *   <li>创建并刷新 ApplicationContext（IoC 容器），完成所有 Bean 的实例化和依赖注入</li>
     *   <li>启动内嵌 Web 服务器（默认 Tomcat），监听端口等待请求</li>
     * </ol>
     *
     * @param args 命令行参数，可传递给 Spring Boot 应用（如 --server.port=8080）
     */
    public static void main(String[] args) {
        // 启动 Spring Boot 应用，StarMateApplication.class 作为配置源
        SpringApplication.run(StarMateApplication.class, args);
    }

}
