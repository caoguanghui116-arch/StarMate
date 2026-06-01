package com.mashang.starmate.service.manager;

import java.util.Date;

/**
 * 基于Redis的预约槽位原子锁定服务
 *
 * @author StarMate
 */
public interface IRedisAppointmentLockService {

    /**
     * 原子性预约时间槽（check-and-reserve）
     *
     * @param instructorId 教练ID
     * @param startTime    预约开始时间
     * @param endTime      预约结束时间
     * @param studentId    学员ID（用于审计）
     * @return true=预留成功, false=时段已被占用
     */
    boolean tryReserveSlot(Long instructorId, Date startTime, Date endTime, Long studentId);

    /**
     * 释放预约时间槽（取消预约时调用）
     *
     * @param instructorId 教练ID
     * @param startTime    预约开始时间
     * @param endTime      预约结束时间
     */
    void releaseSlot(Long instructorId, Date startTime, Date endTime);
}
