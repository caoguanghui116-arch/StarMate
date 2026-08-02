package com.mashang.starmate.mapper.student;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.starmate.domain.vo.student.MyInstructor;
import com.mashang.starmate.domain.vo.student.MyInstructorVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface MyInstructorMapper extends BaseMapper<MyInstructor> {
    MyInstructorVo selectMyInstructorById(@Param("studentId") Long studentId);
    List<Map<String,Object>> findWeeklyScheduleByStudentId(@Param("studentId")Long studentId);


}
