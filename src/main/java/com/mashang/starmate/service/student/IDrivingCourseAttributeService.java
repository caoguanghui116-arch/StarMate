package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourseAttribute;
import com.mashang.starmate.domain.vo.student.DrivingCourseAttributeVO;

public interface IDrivingCourseAttributeService extends IService<DrivingCourseAttribute> {

    //查询学习端课程详情
    DrivingCourseAttributeVO selectByCourseId(Long attributeId,Long userId);
}
