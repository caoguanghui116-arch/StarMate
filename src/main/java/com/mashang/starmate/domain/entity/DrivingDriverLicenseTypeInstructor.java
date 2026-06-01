package com.mashang.starmate.domain.entity;

import lombok.Data;

/**
 * 驾照类型与教练关联实体类
 * 映射数据库表：driving_driver_license_type_instructor（驾照类型教练关联表）
 * 用于管理教练可以教学的驾照类型
 * 一个教练可以教学多种驾照类型（如同时教C1和C2）
 * 一种驾照类型也可以由多个教练教学
 *
 * @author StarMate
 */
@Data
public class DrivingDriverLicenseTypeInstructor {

    /**
     * 驾照类型ID
     * 关联驾照类型表(driving_driver_license_type)，标识驾照类型
     * 如：C1(小型汽车手动挡)、C2(小型汽车自动挡)、B2(大型货车)等
     */
    private Long driverLicenseId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识教练
     */
    private Long instructorId;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
