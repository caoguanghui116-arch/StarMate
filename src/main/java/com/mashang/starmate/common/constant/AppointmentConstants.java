package com.mashang.starmate.common.constant;

/**
 * 预约状态常量
 * <p>
 * 定义学员预约流程中各个阶段的状态编码。
 * 这些常量用于数据库存储和代码逻辑判断，避免硬编码魔法值。
 * </p>
 *
 * <h3>状态流转说明：</h3>
 * <pre>
 * 学员提交预约 → 待处理(0)
 *                   ↓ 教练确认
 *              已通过(1)
 *                   ↓ 开始上课
 *              进行中(2)
 *                   ↓ 课程结束
 *              已完成(2) → 归档
 *
 * 任意非完成状态 → 已取消(3)
 * </pre>
 *
 * @author StarMate
 */
public class AppointmentConstants {

    /**
     * 待处理状态（值为"0"）
     * <p>学员提交预约申请后、教练确认前的初始状态。</p>
     */
    public static final String PROCESSED_STATUS = "0";

    /**
     * 已通过/已确认状态（值为"1"）
     * <p>教练确认接受该预约，等待课程开始。</p>
     */
    public static final String NO_PROCESSED_STATUS = "1";

    /**
     * 已完成/进行中状态（值为"2"）
     * <p>课程正在进行中或已正常结束。</p>
     */
    public static final String ON_PROCESSED_STATUS = "2";

    /**
     * 已取消状态（值为"3"）
     * <p>学员或教练主动取消预约，或系统超时自动取消。</p>
     */
    public static final String CANCELLED_STATUS = "3";
}
