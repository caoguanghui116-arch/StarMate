package com.mashang.starmate.domain.param.manager.create;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 学员预约创建参数DTO
 * 用于：管理端/学员端 - 创建预约接口
 * 学员选择教练、科目、场地和时间段发起预约
 * 所有字段均为必填
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "学员参加预约参数")
public class CreateStudentAppointment {

    /**
     * 科目ID
     * 必填。关联科目表(driving_subject)
     * 如：1=科目一(理论), 2=科目二(场地), 3=科目三(路考), 4=科目四(安全文明)
     * 校验：@NotNull — 不能为空
     */
    @ApiModelProperty(value = "科目id", required = true)
    @NotNull(message = "科目id不能为空")
    private Long subjectId;

    /**
     * 教练ID
     * 必填。关联教练表(driving_instructor)，指定预约的教练
     * 校验：@NotNull — 不能为空
     */
    @ApiModelProperty(value = "教练id")
    @NotNull(message = "教练id不能为空")
    private Long instructorId;

    /**
     * 预约开始时间
     * 必填。学员选择的培训开始时间
     * 格式：yyyy-MM-dd HH:mm（如：2024-01-15 09:00）
     * @JsonFormat：JSON序列化格式，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @ApiModelProperty(value = "预约开始时间(yyyy-MM-dd HH:mm)")
    @NotNull(message = "预约开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date startTime;

    /**
     * 预约结束时间
     * 必填。学员选择的培训结束时间
     * 格式：yyyy-MM-dd HH:mm（如：2024-01-15 11:00）
     * @JsonFormat：JSON序列化格式，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @ApiModelProperty(value = "预约结束时间")
    @NotNull(message = "预约结束时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date endTime;

    /**
     * 场地ID
     * 必填。关联场地表(driving_location)，指定训练场地
     * 校验：@NotNull — 不能为空
     */
    @ApiModelProperty(value = "场地id")
    @NotNull(message = "场地id不能为空")
    private Long locationId;
}
