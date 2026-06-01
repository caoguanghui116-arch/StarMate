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
 * Redis配置——序列化与缓存管理器
 *
 * @author StarMate
 */
@Configuration
public class RedisConfig extends CachingConfigurerSupport {

    private static final Random RANDOM = new Random();

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        ObjectMapper mapper = buildObjectMapper();

        Jackson2JsonRedisSerializer<Object> valueSerializer =
                new Jackson2JsonRedisSerializer<>(Object.class);
        valueSerializer.setObjectMapper(mapper);

        template.setKeySerializer(StringRedisSerializer.UTF_8);
        template.setHashKeySerializer(StringRedisSerializer.UTF_8);
        template.setValueSerializer(valueSerializer);
        template.setHashValueSerializer(valueSerializer);
        template.afterPropertiesSet();
        return template;
    }

    @Bean
    public CacheManager cacheManager(RedisConnectionFactory factory) {
        ObjectMapper mapper = buildObjectMapper();
        Jackson2JsonRedisSerializer<Object> serializer =
                new Jackson2JsonRedisSerializer<>(Object.class);
        serializer.setObjectMapper(mapper);

        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .serializeKeysWith(RedisSerializationContext.SerializationPair
                        .fromSerializer(StringRedisSerializer.UTF_8))
                .serializeValuesWith(RedisSerializationContext.SerializationPair
                        .fromSerializer(serializer))
                .disableCachingNullValues();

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

    private ObjectMapper buildObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        mapper.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.activateDefaultTyping(
                LaissezFaireSubTypeValidator.instance,
                ObjectMapper.DefaultTyping.NON_FINAL,
                JsonTypeInfo.As.PROPERTY);
        return mapper;
    }

    private Duration randomTtl(long baseSeconds) {
        long jitter = RANDOM.nextLong(CacheConstants.TTL_JITTER);
        return Duration.ofSeconds(baseSeconds + jitter);
    }
}
