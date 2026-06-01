package com.mashang.starmate.mapping.student;

import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.param.student.update.DrivingStudentUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DrivingStudentMapping {
    DrivingStudentMapping INSTANCE =Mappers.getMapper(DrivingStudentMapping.class);

    //修改个人信息
    DrivingStudent toUpdtae(DrivingStudentUpdate drivingStudentUpdate);

}
