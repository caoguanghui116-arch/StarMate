package com.mashang.starmate.mapping.manager;

import com.mashang.starmate.domain.entity.DrivingCoachTimeSchedule;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.param.manager.delete.DrivingCoachTimeScheduleDelete;
import com.mashang.starmate.domain.param.manager.query.DrivingCoachTimeScheduleCreate;
import com.mashang.starmate.domain.vo.manager.DrivingCoachTimeScheduleVo;
import com.mashang.starmate.domain.vo.manager.DrivingCoahTimeAndInstructorDtlVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DrivingCoachTimeScheduleMapping {

    DrivingCoachTimeScheduleMapping INSTANCE= Mappers.getMapper(DrivingCoachTimeScheduleMapping.class);

    // ① 单对象
    DrivingCoachTimeScheduleVo toVo(DrivingCoachTimeSchedule entity);

    List<DrivingCoachTimeScheduleVo> toListVo(List<DrivingCoachTimeSchedule> drivingCoachTimeSchedules);

    List<DrivingCoachTimeSchedule> toCreate(List<DrivingCoachTimeScheduleCreate> drivingCoachTimeScheduleCreates);

    List<DrivingCoachTimeSchedule> toDelete(List<DrivingCoachTimeScheduleDelete> DrivingCoachTimeScheduleDelete);

    DrivingCoahTimeAndInstructorDtlVo dtlVo(DrivingInstructor drivingInstructor);

    // ① DTO -> 实体（新增用）
    DrivingCoachTimeSchedule toEntity(DrivingCoachTimeScheduleCreate dto);

}
