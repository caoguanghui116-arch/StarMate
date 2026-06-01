package com.mashang.starmate.common.constant;

/**
 * Redis缓存常量定义
 *
 * @author StarMate
 */
public final class CacheConstants {

    private CacheConstants() {}

    // ==================== 缓存名称 ====================

    /** 教练详情缓存 */
    public static final String CACHE_INSTRUCTOR = "instructor";

    /** 教练列表缓存 */
    public static final String CACHE_INSTRUCTOR_LIST = "instructor_list";

    /** 车辆信息缓存 */
    public static final String CACHE_CAR = "car";

    /** 科目配置缓存 */
    public static final String CACHE_SUBJECT = "subject";

    /** 场地信息缓存 */
    public static final String CACHE_LOCATION = "location";

    /** 驾驶证类型配置缓存 */
    public static final String CACHE_DRIVER_LICENSE_TYPE = "driver_license_type";

    /** 课程信息缓存 */
    public static final String CACHE_COURSE = "course";

    /** 教练排班矩阵缓存 */
    public static final String CACHE_SCHEDULE_MATRIX = "schedule_matrix";

    // ==================== Redis Key前缀 ====================

    /** 教练预约时间槽位：appointment:slot:{instructorId} */
    public static final String KEY_APPOINTMENT_SLOT = "appointment:slot:";

    // ==================== TTL（秒） ====================

    /** 教练详情：30分钟 */
    public static final long TTL_INSTRUCTOR_DETAIL = 30 * 60L;

    /** 教练列表：10分钟 */
    public static final long TTL_INSTRUCTOR_LIST = 10 * 60L;

    /** 车辆信息：30分钟 */
    public static final long TTL_CAR = 30 * 60L;

    /** 配置类数据（科目/场地/驾照类型/课程）：2小时 */
    public static final long TTL_CONFIG = 2 * 60 * 60L;

    /** 教练排班矩阵：30分钟 */
    public static final long TTL_SCHEDULE_MATRIX = 30 * 60L;

    /** 预约槽位保留：2小时（超时自动释放） */
    public static final long TTL_SLOT_RESERVE = 2 * 60 * 60L;

    /** 缓存TTL随机抖动范围（秒），防雪崩 */
    public static final long TTL_JITTER = 300L;
}
