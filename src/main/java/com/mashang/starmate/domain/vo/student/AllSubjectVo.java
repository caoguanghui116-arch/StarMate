package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 全部科目列表VO
 * <p>
 * 用于学员端预约页面展示所有可选科目的下拉列表数据。
 * 每个科目包含ID、名称和标签信息。
 * 对应接口：学员端-预约模块-获取科目列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AllSubjectVo {

    /** 科目唯一标识ID */
    @Schema(description = "科目id")
  private Long subjectId;

    /** 科目名称（如科目二、科目三） */
    @Schema(description = "科目名称")
  private String subjectName;

    /** 科目标签（如倒车入库、侧方停车等具体训练项目） */
    @Schema(description = "科目标签")
  private String tag;

}
