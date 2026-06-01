package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourse;
import com.mashang.starmate.domain.vo.manager.DrivingCourseDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingCourseListVo;
import org.apache.ibatis.annotations.Param;

public interface IDrivingCourseService extends IService<DrivingCourse> {
    //查询课程详情
    DrivingCourseDtlVo selectByCourseId(@Param("courseId")Long courseId);

    //分页查询课程信息·
    Page<DrivingCourseListVo> query(@Param("page") Page<DrivingCourseListVo> page,
                                    @Param(Constants.WRAPPER) QueryWrapper<DrivingCourse> wrapper);
}
