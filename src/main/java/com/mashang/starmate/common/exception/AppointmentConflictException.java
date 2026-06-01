package com.mashang.starmate.common.exception;

import com.mashang.starmate.Exception.BusinessException;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 预约时段冲突异常
 * <p>
 * 当学员选择的教练时间段已被他人预约时，抛出此异常。
 * 继承自 {@link BusinessException}，异常码固定为409（CONFLICT），
 * 消息包含教练姓名和冲突的时间段，方便前端直接展示给用户。
 * </p>
 *
 * <h3>触发场景：</h3>
 * <ul>
 *   <li>学员提交预约时，所选教练在所选时间段已有其他预约</li>
 *   <li>通过Redis Lua脚本检测到时间段冲突后，Java层抛出此异常</li>
 * </ul>
 *
 * <h3>异常消息示例：</h3>
 * <pre>教练 [张教练] 在 09:00 - 10:00 时段已被预约，请选择其他时间段</pre>
 *
 * @author StarMate
 */
public class AppointmentConflictException extends BusinessException {

    /**
     * 构造预约冲突异常
     *
     * @param instructorName 教练姓名，用于提示用户哪位教练的时间段冲突
     * @param startTime      冲突时段的开始时间
     * @param endTime        冲突时段的结束时间
     */
    public AppointmentConflictException(String instructorName, Date startTime, Date endTime) {
        // 异常码使用409（HTTP CONFLICT），表示资源冲突
        // 消息格式化为易于用户理解的文本，只显示时:分
        super(409, String.format("教练 [%s] 在 %s - %s 时段已被预约，请选择其他时间段",
                instructorName,
                new SimpleDateFormat("HH:mm").format(startTime),
                new SimpleDateFormat("HH:mm").format(endTime)));
    }
}
