package com.mashang.starmate.domain.vo.manager;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 学习资料VO
 * <p>
 * 用于管理端课程管理中展示课程关联的学习资料信息。
 * 在课程列表的DrivingCourseListVo中作为子属性使用。
 * 对应接口：管理端-课程管理-课程列表（学习资料子属性）。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingLearningMaterialsVo {

    /** 学习资料ID（主键自增） */
    @TableId(type = IdType.AUTO)
    private Long materialsId;

    /** 学习资料名称 */
    private String materialsName;
}
