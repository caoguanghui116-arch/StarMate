package com.mashang.starmate.common.constant;

/**
 * Redis缓存常量定义
 * <p>
 * 集中管理系统中所有Redis缓存的名称、Key前缀和过期时间（TTL）。
 * 使用常量而非硬编码字符串，便于统一管理和修改。
 * </p>
 *
 * <h3>缓存分类：</h3>
 * <ul>
 *   <li><b>缓存名称（CACHE_*）：</b>用于Spring Cache的 @Cacheable 注解，对应不同的缓存区域</li>
 *   <li><b>Key前缀（KEY_*）：</b>手动操作Redis时的Key命名规范，如 "appointment:slot:123"</li>
 *   <li><b>过期时间（TTL_*）：</b>各类数据的缓存有效期（秒），根据数据变更频率设定</li>
 * </ul>
 *
 * <h3>TTL设计原则：</h3>
 * <ul>
 *   <li>高频变更数据（列表）：较短TTL（10分钟），保证数据及时性</li>
 *   <li>低频变更数据（配置）：较长TTL（2小时），减少数据库查询</li>
 *   <li>关键业务数据（教练详情、排班）：中等TTL（30分钟），平衡性能与一致性</li>
 *   <li>所有缓存添加TTL_JITTER随机抖动，防止缓存雪崩</li>
 * </ul>
 *
 * @author StarMate
 */
public final class CacheConstants {

    /** 私有构造方法，防止实例化常量类 */
    private CacheConstants() {}

    // ==================== 缓存名称 ====================

    /**
     * 教练详情缓存名称
     * <p>用于缓存单个教练的详细信息（个人资料、资质、评分等）。</p>
     */
    public static final String CACHE_INSTRUCTOR = "instructor";

    /**
     * 教练列表缓存名称
     * <p>用于缓存教练列表查询结果，由于列表数据变更频繁，TTL较短。</p>
     */
    public static final String CACHE_INSTRUCTOR_LIST = "instructor_list";

    /**
     * 车辆信息缓存名称
     * <p>用于缓存驾校车辆的基本信息（车牌号、车型、状态等）。</p>
     */
    public static final String CACHE_CAR = "car";

    /**
     * 科目配置缓存名称
     * <p>用于缓存科目信息（科目二、科目三等）的配置数据。</p>
     */
    public static final String CACHE_SUBJECT = "subject";

    /**
     * 场地信息缓存名称
     * <p>用于缓存训练场地的位置、容量等信息。</p>
     */
    public static final String CACHE_LOCATION = "location";

    /**
     * 驾驶证类型配置缓存名称
     * <p>用于缓存驾驶证类型（C1、C2等）的配置数据。</p>
     */
    public static final String CACHE_DRIVER_LICENSE_TYPE = "driver_license_type";

    /**
     * 课程信息缓存名称
     * <p>用于缓存课程设置（课程名称、时长、费用等）信息。</p>
     */
    public static final String CACHE_COURSE = "course";

    /**
     * 教练排班矩阵缓存名称
     * <p>用于缓存教练的时间排班矩阵，是预约系统的核心数据。</p>
     */
    public static final String CACHE_SCHEDULE_MATRIX = "schedule_matrix";

    // ==================== Redis Key前缀 ====================

    /**
     * 教练预约时间槽位Key前缀
     * <p>格式：appointment:slot:{instructorId}</p>
     * <p>用于存储每个教练的预约时间段信息，value为Set类型，存放已预约的时间槽位标识。</p>
     */
    public static final String KEY_APPOINTMENT_SLOT = "appointment:slot:";

    // ==================== TTL（秒） ====================

    /**
     * 教练详情缓存过期时间（秒）：30分钟
     * <p>教练详情数据变更频率中等，30分钟过期平衡了数据一致性和查询性能。</p>
     */
    public static final long TTL_INSTRUCTOR_DETAIL = 30 * 60L;

    /**
     * 教练列表缓存过期时间（秒）：10分钟
     * <p>列表数据可能包含新注册教练或状态变更，10分钟过期保证数据较新。</p>
     */
    public static final long TTL_INSTRUCTOR_LIST = 10 * 60L;

    /**
     * 车辆信息缓存过期时间（秒）：30分钟
     */
    public static final long TTL_CAR = 30 * 60L;

    /**
     * 配置类数据缓存过期时间（秒）：2小时
     * <p>科目、场地、驾照类型、课程等配置数据变更频率很低，设置较长TTL减少数据库压力。</p>
     */
    public static final long TTL_CONFIG = 2 * 60 * 60L;

    /**
     * 教练排班矩阵缓存过期时间（秒）：30分钟
     * <p>排班数据对实时性要求较高，30分钟过期保证数据及时更新。</p>
     */
    public static final long TTL_SCHEDULE_MATRIX = 30 * 60L;

    /**
     * 预约槽位保留过期时间（秒）：2小时
     * <p>用户发起预约后，系统会临时锁定时间段。如果2小时内未完成确认，自动释放该时间段。</p>
     */
    public static final long TTL_SLOT_RESERVE = 2 * 60 * 60L;

    /**
     * 缓存TTL随机抖动范围（秒）：300秒（5分钟）
     * <p>在基础TTL上叠加0~300秒的随机值，使得各缓存项的过期时间错开分布，
     * 防止大量缓存同时过期导致的"缓存雪崩"现象。</p>
     */
    public static final long TTL_JITTER = 300L;
}
