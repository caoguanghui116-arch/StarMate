package com.mashang.starmate.mapper.manager;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.vo.student.AllInstructorListVo;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface InstructorMapper extends BaseMapper<DrivingInstructor> {

    AllInstructorListVo myInstructor(Long instructorId);

    List<AllInstructorListVo> allnstructorList();

    /**
     * 查询时间段内可预约教练
     */
    List<DrivingInstructor> selectAvailabelInstructor(
            @Param("startTime") Date startTime,
            @Param("endTime") Date endTime
    );
}
