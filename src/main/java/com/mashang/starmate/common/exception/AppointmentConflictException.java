package com.mashang.starmate.common.exception;

import com.mashang.starmate.Exception.BusinessException;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 预约时段冲突异常
 *
 * @author StarMate
 */
public class AppointmentConflictException extends BusinessException {

    public AppointmentConflictException(String instructorName, Date startTime, Date endTime) {
        super(409, String.format("教练 [%s] 在 %s - %s 时段已被预约，请选择其他时间段",
                instructorName,
                new SimpleDateFormat("HH:mm").format(startTime),
                new SimpleDateFormat("HH:mm").format(endTime)));
    }
}
