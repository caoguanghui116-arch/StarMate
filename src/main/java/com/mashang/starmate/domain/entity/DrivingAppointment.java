package com.mashang.starmate.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾校预约实体类
 * 映射数据库表：driving_appointment（驾校预约表）
 * 用于记录学员预约教练/课程/场地的预约信息
 *
 * @author StarMate
 */
@Data
public class DrivingAppointment {

    /**
     * 预约ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long appointmentId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识被预约的教练
     */
    private Long instructorId;

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识发起预约的学员
     */
    private Long studentId;

    /**
     * 科目ID
     * 关联科目表(driving_subject)，标识预约的培训科目
     * 如：科目一(理论)、科目二(场地)、科目三(路考)、科目四(安全文明)
     */
    private Long subjectId;

    /**
     * 场地ID
     * 关联场地表(driving_location)，标识预约的训练场地
     */
    private Long locationId;

    /**
     * 预约开始时间
     * 必填。学员选择的培训开始时间
     */
    @ApiModelProperty(value = "预约开始时间")
    private Date startTime;

    /**
     * 预约结束时间
     * 必填。学员选择的培训结束时间
     */
    @ApiModelProperty(value = "预约结束时间")
    private Date endTime;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 创建时间
     * 预约记录生成的时间，由系统自动填充
     */
    private Date createTime;

    /**
     * 预约状态
     * 取值范围：0=待确认, 1=已确认, 2=已完成, 3=已取消, 4=已拒绝
     * 默认值：0(待确认)
     */
    private String status;

    /**
     * 审批时间
     * 教练或管理员审批该预约的时间，审批前为空
     */
    private Date approveTime;
}
