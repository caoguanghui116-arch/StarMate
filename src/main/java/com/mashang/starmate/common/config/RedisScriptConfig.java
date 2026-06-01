package com.mashang.starmate.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.script.DefaultRedisScript;

/**
 * Redis Lua脚本预加载配置
 *
 * @author StarMate
 */
@Configuration
public class RedisScriptConfig {

    @Bean
    public DefaultRedisScript<Long> checkAndReserveSlotScript() {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        script.setLocation(new ClassPathResource("scripts/check_and_reserve_slot.lua"));
        script.setResultType(Long.class);
        return script;
    }
}
