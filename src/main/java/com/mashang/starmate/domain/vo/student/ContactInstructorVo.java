package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 教练联系方式VO
 * <p>
 * 用于学员端查看和获取分配给自己的教练的联系方式。
 * 学员可借此与教练进行电话沟通。
 * 对应接口：学员端-我的教练-获取教练联系方式。
 * </p>
 *
 * @author StarMate
 */
@Data
public class ContactInstructorVo {
    /** 教练ID */
    @Schema(description = "教练id")
    private Long instructorId;

    /** 教练姓名 */
    @Schema(description = "教练名称")
    private String instructorName;

    /** 教练联系电话 */
    @Schema(description = "教练联系方式")
    private String phone;
}
