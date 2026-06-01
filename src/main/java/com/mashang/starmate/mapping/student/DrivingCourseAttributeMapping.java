package com.mashang.starmate.mapping.student;

import com.mashang.starmate.domain.entity.DrivingCourseAttribute;
import com.mashang.starmate.domain.param.student.create.DrivingCourseAttributeCreate;
import com.mashang.starmate.domain.param.student.update.DrivingCourseAttributeUpdate;
import com.mashang.starmate.domain.vo.student.DrivingCourseStudentListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DrivingCourseAttributeMapping {
    DrivingCourseAttributeMapping INSTANCE = Mappers.getMapper(DrivingCourseAttributeMapping.class);

    List<DrivingCourseStudentListVo> toList(List<DrivingCourseAttribute> drivingCourseAttributes);

    DrivingCourseAttribute toCreate(DrivingCourseAttributeCreate drivingCourseAttributeCreate);

    DrivingCourseAttribute toUpdate(DrivingCourseAttributeUpdate drivingCourseAttributeUpdate);
}
