package com.mashang.starmate.common.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mashang.starmate.common.constant.CacheConstants;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurerSupport;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;

/**
 * Redis配置类——序列化与缓存管理器
 * <p>
 * 本配置类负责两项核心工作：
 * <ol>
 *   <li><b>RedisTemplate序列化配置：</b>定义Key和Value的序列化方式。
 *       Key统一使用String序列化，Value使用Jackson2Json序列化，确保数据在Redis中以JSON格式存储且可读。</li>
 *   <li><b>CacheManager缓存管理器：</b>基于Spring Cache抽象，为各业务缓存区配置不同的过期时间（TTL），
 *       并加入随机抖动防止缓存雪崩。</li>
 * </ol>
 * </p>
 *
 * <h3>缓存雪崩防护机制：</h3>
 * <p>
 * 通过 {@link #randomTtl(long)} 方法为每个缓存项的基础TTL加上随机偏移量（0~300秒），
 * 避免大量缓存同时过期导致数据库压力激增。这种"TTL抖动"是业界常见的缓存雪崩预防策略。
 * </p>
 *
 * <h3>Jackson序列化配置要点：</h3>
 * <ul>
 *   <li>注册 JavaTimeModule，支持Java 8时间类型（LocalDateTime等）的序列化</li>
 *   <li>禁用将日期序列化为时间戳（WRITE_DATES_AS_TIMESTAMPS = false），改用可读字符串格式</li>
 *   <li>设置时区为GMT+8（北京时间）</li>
 *   <li>忽略JSON中未知属性（FAIL_ON_UNKNOWN_PROPERTIES = false），提高反序列化兼容性</li>
 *   <li>启用默认类型记录（activateDefaultTyping），反序列化时能正确还原子类型</li>
 * </ul>
 *
 * @author StarMate
 */
@Configuration
public class RedisConfig extends CachingConfigurerSupport {

    /** 随机数生成器，用于TTL抖动计算 */
    private static final Random RANDOM = new Random();

    /**
     * 配置RedisTemplate，定义Key和Value的序列化方式
     * <p>
     * Key/HashKey使用StringRedisSerializer（UTF-8编码），
     * Value/HashValue使用Jackson2JsonRedisSerializer（JSON格式），
     * 确保数据在Redis中以可读的JSON格式存储。
     * </p>
     *
     * @param factory Redis连接工厂，由Spring Boot自动注入
     * @return 配置完成的RedisTemplate实例
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // 构建统一的ObjectMapper，确保与CacheManager使用相同的序列化规则
        ObjectMapper mapper = buildObjectMapper();

        // Jackson2Json序列化器：将Java对象序列化为JSON字符串存储到Redis
        Jackson2JsonRedisSerializer<Object> valueSerializer =
                new Jackson2JsonRedisSerializer<>(Object.class);
        valueSerializer.setObjectMapper(mapper);

        // Key和HashKey使用字符串序列化，保证键名可读
        template.setKeySerializer(StringRedisSerializer.UTF_8);
        template.setHashKeySerializer(StringRedisSerializer.UTF_8);
        // Value和HashValue使用JSON序列化
        template.setValueSerializer(valueSerializer);
        template.setHashValueSerializer(valueSerializer);
        template.afterPropertiesSet();
        return template;
    }

    /**
     * 配置Spring Cache管理器
     * <p>
     * 为不同的业务缓存区（教练、车辆、科目、场地、驾照类型、课程、排班矩阵）分别设置不同的TTL。
     * 每个缓存区使用默认配置作为基础，仅覆盖过期时间。所有缓存均禁用null值缓存。
     * </p>
     *
     * <h3>各缓存区TTL一览：</h3>
     * <ul>
     *   <li>教练详情缓存：30分钟 + 随机抖动</li>
     *   <li>教练列表缓存：10分钟 + 随机抖动</li>
     *   <li>车辆信息缓存：30分钟 + 随机抖动</li>
     *   <li>配置类数据（科目/场地/驾照类型/课程）：2小时 + 随机抖动</li>
     *   <li>排班矩阵缓存：30分钟 + 随机抖动</li>
     * </ul>
     *
     * @param factory Redis连接工厂
     * @return RedisCacheManager实例，管理所有缓存区域
     */
    @Bean
    public CacheManager cacheManager(RedisConnectionFactory factory) {
        ObjectMapper mapper = buildObjectMapper();
        Jackson2JsonRedisSerializer<Object> serializer =
                new Jackson2JsonRedisSerializer<>(Object.class);
        serializer.setObjectMapper(mapper);

        // 默认缓存配置：10分钟过期，序列化方式与RedisTemplate保持一致
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .serializeKeysWith(RedisSerializationContext.SerializationPair
                        .fromSerializer(StringRedisSerializer.UTF_8))
                .serializeValuesWith(RedisSerializationContext.SerializationPair
                        .fromSerializer(serializer))
                .disableCachingNullValues(); // 不缓存null值，避免缓存穿透

        // 为各业务缓存区配置不同的TTL（均添加随机抖动防雪崩）
        Map<String, RedisCacheConfiguration> cacheConfigs = new HashMap<>();
        cacheConfigs.put(CacheConstants.CACHE_INSTRUCTOR,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_INSTRUCTOR_DETAIL)));
        cacheConfigs.put(CacheConstants.CACHE_INSTRUCTOR_LIST,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_INSTRUCTOR_LIST)));
        cacheConfigs.put(CacheConstants.CACHE_CAR,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_CAR)));
        cacheConfigs.put(CacheConstants.CACHE_SUBJECT,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_CONFIG)));
        cacheConfigs.put(CacheConstants.CACHE_LOCATION,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_CONFIG)));
        cacheConfigs.put(CacheConstants.CACHE_DRIVER_LICENSE_TYPE,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_CONFIG)));
        cacheConfigs.put(CacheConstants.CACHE_COURSE,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_CONFIG)));
        cacheConfigs.put(CacheConstants.CACHE_SCHEDULE_MATRIX,
                defaultConfig.entryTtl(randomTtl(CacheConstants.TTL_SCHEDULE_MATRIX)));

        return RedisCacheManager.builder(factory)
                .cacheDefaults(defaultConfig)
                .withInitialCacheConfigurations(cacheConfigs)
                .build();
    }

    /**
     * 构建统一配置的ObjectMapper
     * <p>
     * 该方法供RedisTemplate和CacheManager共用，确保两者使用相同的序列化规则。
     * </p>
     *
     * @return 配置完成的ObjectMapper实例
     */
    private ObjectMapper buildObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // 注册Java 8时间模块，支持LocalDate、LocalDateTime等类型的序列化
        mapper.registerModule(new JavaTimeModule());
        // 日期不以时间戳形式输出，而是以可读字符串形式（如 "2024-01-15 10:30:00"）
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // 设置统一的日期格式
        mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        // 设置时区为东八区（北京时间）
        mapper.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        // 反序列化时忽略JSON中存在但Java类中不存在的字段，提高兼容性
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        // 启用默认类型，反序列化时根据@class属性还原正确的子类型
        mapper.activateDefaultTyping(
                LaissezFaireSubTypeValidator.instance,
                ObjectMapper.DefaultTyping.NON_FINAL,
                JsonTypeInfo.As.PROPERTY);
        return mapper;
    }

    /**
     * 计算带随机抖动的TTL
     * <p>
     * 在基础TTL之上叠加0~TTL_JITTER秒的随机值，使各缓存项的过期时间错开，
     * 避免大量缓存同时过期导致"缓存雪崩"。
     * </p>
     *
     * @param baseSeconds 基础TTL（秒）
     * @return 带抖动的Duration，范围为 [baseSeconds, baseSeconds + TTL_JITTER] 秒
     */
    private Duration randomTtl(long baseSeconds) {
        long jitter = RANDOM.nextLong(CacheConstants.TTL_JITTER);
        return Duration.ofSeconds(baseSeconds + jitter);
    }
}
