package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 管理端预约列表VO
 * <p>
 * 用于管理端预约管理页面展示所有预约记录列表，包含学员信息、
 * 教练信息、车辆信息、科目信息、地点信息以及预约时间段等完整预约数据。
 * 对应接口：管理端-预约管理-预约列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel("管理端预约列表响应参数")
public class ManagerAppointmentListVo {

    /** 预约状态（已确认/待审核/已完成/已取消） */
    @ApiModelProperty(value = "预约状态")
    private String status;

    /** 预约学员姓名 */
    @ApiModelProperty(value = "学员姓名")
    private String studentName;

    /** 学员手机号码 */
    @ApiModelProperty(value = "手机号码")
    private String phone;

    /** 学员ID */
    @ApiModelProperty(value = "学员id")
    private Long studentId;

    /** 报名创建时间，格式yyyy-MM-dd */
    @ApiModelProperty(value = "报名时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createTime;

    /** 被预约的教练ID */
    @ApiModelProperty(value = "教练id")
    private Long instructorId;

    /** 被预约的教练姓名 */
    @ApiModelProperty(value = "教练姓名")
    private String instructorName;

    /** 教练车辆车牌号 */
    @ApiModelProperty(value = "车牌号")
    private String plateNumber;

    /** 车辆ID */
    @ApiModelProperty(value = "车辆id")
    private Long carId;

    /** 预约科目ID */
    @ApiModelProperty(value = "科目id")
    private Long subjectId;

    /** 预约科目名称 */
    @ApiModelProperty(value = "科目名称")
    private String subjectName;

    /** 科目标签（如倒车入库、侧方停车等） */
    @ApiModelProperty("科目标签")
    private String tag;

    /** 培训地点ID */
    @ApiModelProperty(value = "地点id")
    private Long locationId;

    /** 培训地点名称 */
    @ApiModelProperty(value = "地点名称")
    private String locationName;

    /** 预约时间段的开始时间 */
    @ApiModelProperty(value = "预约开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date startTime;

    /** 预约时间段的结束时间 */
    @ApiModelProperty(value = "预约结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date endTime;

    /** 预约记录唯一标识ID */
    @ApiModelProperty(value = "预约id")
    private Long appointmentId;

}
