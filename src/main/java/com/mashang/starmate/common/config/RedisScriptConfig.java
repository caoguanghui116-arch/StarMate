package com.mashang.starmate.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.script.DefaultRedisScript;

/**
 * Redis Lua脚本预加载配置
 * <p>
 * 在应用启动时将Lua脚本加载为Spring Bean，后续使用时直接注入即可，
 * 避免每次执行时重复从磁盘读取和解析脚本，提高执行效率。
 * </p>
 *
 * <h3>为什么使用Lua脚本：</h3>
 * <p>
 * Redis执行Lua脚本具有<b>原子性</b>——脚本中的所有命令要么全部执行，要么全不执行，
 * 期间不会被其他客户端的命令打断。这对于"先检查再操作"的预约场景至关重要：
 * 检查时间段是否空闲和预约该时间段必须在同一个原子操作中完成，否则可能出现并发冲突。
 * </p>
 *
 * <h3>脚本位置：</h3>
 * <p>
 * Lua脚本文件存放在 {@code classpath:scripts/} 目录下，例如：
 * <ul>
 *   <li>check_and_reserve_slot.lua —— 检查并预约教练时间段</li>
 * </ul>
 * </p>
 *
 * <h3>使用方式：</h3>
 * <pre>{@code
 * @Autowired
 * private DefaultRedisScript<Long> checkAndReserveSlotScript;
 *
 * // 执行脚本
 * Long result = redisTemplate.execute(checkAndReserveSlotScript, keys, args...);
 * }</pre>
 *
 * @author StarMate
 */
@Configuration
public class RedisScriptConfig {

    /**
     * 加载"检查并预约时间段"的Lua脚本
     * <p>
     * 该脚本负责原子性地完成以下操作：
     * <ol>
     *   <li>检查指定教练在指定时间段是否已被预约</li>
     *   <li>如果空闲，则将其标记为已预约</li>
     *   <li>返回操作结果（成功/冲突）</li>
     * </ol>
     * </p>
     *
     * @return 包装了check_and_reserve_slot.lua的DefaultRedisScript，返回类型为Long
     */
    @Bean
    public DefaultRedisScript<Long> checkAndReserveSlotScript() {
        DefaultRedisScript<Long> script = new DefaultRedisScript<>();
        // 从classpath加载Lua脚本文件
        script.setLocation(new ClassPathResource("scripts/check_and_reserve_slot.lua"));
        // 声明脚本返回值类型为Long（用于表示预约结果状态码）
        script.setResultType(Long.class);
        return script;
    }
}
