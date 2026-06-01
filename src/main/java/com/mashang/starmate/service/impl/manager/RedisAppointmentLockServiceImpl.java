package com.mashang.starmate.service.impl.manager;

import com.mashang.starmate.common.constant.CacheConstants;
import com.mashang.starmate.service.manager.IRedisAppointmentLockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * Redis预约槽位原子锁定——基于Lua脚本实现
 *
 * @author StarMate
 */
@Slf4j
@Service
public class RedisAppointmentLockServiceImpl implements IRedisAppointmentLockService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private DefaultRedisScript<Long> checkAndReserveSlotScript;

    @Override
    public boolean tryReserveSlot(Long instructorId, Date startTime, Date endTime, Long studentId) {
        String slotKey = CacheConstants.KEY_APPOINTMENT_SLOT + instructorId;
        String slotMember = startTime.getTime() + "-" + endTime.getTime();
        String ttl = String.valueOf(CacheConstants.TTL_SLOT_RESERVE);

        try {
            Long result = redisTemplate.execute(
                    checkAndReserveSlotScript,
                    List.of(slotKey),
                    slotMember, ttl);

            if (result != null && result == 1L) {
                log.debug("预约槽位预留成功 instructorId={} slot={} studentId={}",
                        instructorId, slotMember, studentId);
                return true;
            }
            if (result != null && result == 0L) {
                log.warn("预约槽位冲突 instructorId={} slot={} studentId={}",
                        instructorId, slotMember, studentId);
                return false;
            }
        } catch (Exception e) {
            log.error("Redis执行Lua脚本异常，降级放行 instructorId={} slot={}", instructorId, slotMember, e);
            return true;
        }
        return true;
    }

    @Override
    public void releaseSlot(Long instructorId, Date startTime, Date endTime) {
        String slotKey = CacheConstants.KEY_APPOINTMENT_SLOT + instructorId;
        String slotMember = startTime.getTime() + "-" + endTime.getTime();

        try {
            redisTemplate.opsForSet().remove(slotKey, slotMember);
            log.debug("预约槽位已释放 instructorId={} slot={}", instructorId, slotMember);
        } catch (Exception e) {
            log.error("释放预约槽位失败 instructorId={} slot={}", instructorId, slotMember, e);
        }
    }
}
