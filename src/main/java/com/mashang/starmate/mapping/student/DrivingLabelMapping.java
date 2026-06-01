package com.mashang.starmate.mapping.student;

import com.mashang.starmate.domain.entity.DrivingLabel;
import com.mashang.starmate.domain.param.student.create.DrivingLabelCreate;
import com.mashang.starmate.domain.param.student.update.DrivingLabelUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DrivingLabelMapping {
    DrivingLabelMapping INSTANCE = Mappers.getMapper(DrivingLabelMapping.class);

    DrivingLabel toCreate(DrivingLabelCreate drivingLabelCreate);

    DrivingLabel toUpdate(DrivingLabelUpdate drivingLabelUpdate);
}
