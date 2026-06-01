package com.mashang.starmate.mapper.manager;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.domain.entity.CoachWeeklySchedule;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.entity.DrivingInstructorStatus;
import com.mashang.starmate.domain.vo.manager.DrivingInstructorListVo;
import com.mashang.starmate.domain.vo.manager.DrivingOneInstructorVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface DrivingInstructorMapper extends BaseMapper<DrivingInstructor> {
    Page<DrivingInstructorListVo> getList(Page<DrivingInstructorListVo> page);

    DrivingOneInstructorVo getByInstructorId(@Param("instructorId") Long instructorId);
    Page<DrivingOneInstructorVo> getByInstructorName(@Param("instructorName") String instructorName,Page<DrivingOneInstructorVo> page);

    List<Map<String,Object>> findWeeklyScheduleByInstructorId(@Param("instructorId")Long instructorId);
    DrivingInstructorStatus getAllStatus();


    int batchUpsert(@Param("list") List<CoachWeeklySchedule> schedules);

}
