package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 教练时间与教练详情VO
 * <p>
 * 用于管理端展示某个时间段内可用的教练列表，包含教练基本信息、
 * 擅长科目、评分以及当天已预约人数，方便管理员分配合适的教练。
 * 对应接口：管理端-预约管理-选择时间段后获取可用教练列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCoahTimeAndInstructorDtlVo {
    /** 教练ID */
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /** 教练姓名 */
    @ApiModelProperty(value = "教练名字")
    private String instructorName;

    /** 教练擅长的教学科目 */
    @ApiModelProperty(value = "擅长科目")
    private String goodSubject;

    /** 教练综合评分 */
    @ApiModelProperty(value = "教练评分")
    private Double score;

    /** 该教练当天已被预约的学员人数 */
    @ApiModelProperty(value = "当天已预约人数")
    private String person;
}
