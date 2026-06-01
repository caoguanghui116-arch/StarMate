package com.mashang.starmate.mapping.student;

import com.mashang.starmate.domain.entity.DrivingContent;
import com.mashang.starmate.domain.param.student.create.DrivingContentCreate;
import com.mashang.starmate.domain.param.student.update.DrivingContentUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface DrivingContentMapping {
    DrivingContentMapping INSTANCE = Mappers.getMapper(DrivingContentMapping.class);

    DrivingContent toCreate(DrivingContentCreate drivingContentCreate);

    DrivingContent toUpdate(DrivingContentUpdate drivingContentUpdate);
}
