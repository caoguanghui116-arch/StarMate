package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 所有教练信息列表VO
 * <p>
 * 用于学员端展示驾校所有教练的简要信息列表，学员可浏览教练并选择预约。
 * 仅包含教练核心展示信息（姓名、经验、擅长科目、头像）。
 * 对应接口：学员端-教练查询-获取所有教练列表。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel("所有教练信息响应参数")
public class AllInstructorListVo {

    /** 教练ID */
    @ApiModelProperty("教练id")
    private Long instructorId;

    /** 教练姓名 */
    @ApiModelProperty("教练名称")
    private String instructorName;

    /** 教练的教学经验年限 */
    @ApiModelProperty("教学经验")
    private String teachingYears;

    /** 教练擅长的教学科目 */
    @ApiModelProperty("擅长科目")
    private String goodSubject;

    /** 教练头像URL */
    @ApiModelProperty("教练头像")
    private String photo;

}
