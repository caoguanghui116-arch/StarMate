package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.MyInstructor;
import com.mashang.starmate.domain.vo.student.MyInstructorVo;

public interface IMyInstructorService extends IService<MyInstructor> {
    MyInstructorVo selectMyInstructorById( Long studentId);
    int[][] createScheduleMatrixFromDB(Long studentId);


}
