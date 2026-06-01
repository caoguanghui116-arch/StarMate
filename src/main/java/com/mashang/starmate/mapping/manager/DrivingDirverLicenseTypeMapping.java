package com.mashang.starmate.mapping.manager;

import com.mashang.starmate.domain.entity.DrivingDriverLicenseType;
import com.mashang.starmate.domain.param.manager.create.DrivingDriverLicenseTypeCreate;
import com.mashang.starmate.domain.param.manager.update.DrivingDriverLicenseTypeUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingDriverLicenseTypeDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingDriverLicenseTypeListVo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface DrivingDirverLicenseTypeMapping {

    DrivingDirverLicenseTypeMapping INSTANCE = Mappers.getMapper(DrivingDirverLicenseTypeMapping.class);

    DrivingDriverLicenseTypeListVo toListVo(DrivingDriverLicenseType entity);

    //分页查询驾照类型
    List<DrivingDriverLicenseTypeListVo> toListVo(List<DrivingDriverLicenseType> drivingDriverLicenseTypes);

    //新增驾照类型
    DrivingDriverLicenseType toCreate (DrivingDriverLicenseTypeCreate drivingDriverLicenseTypeCreate);

    //修改驾照类型
    DrivingDriverLicenseType toupdate(DrivingDriverLicenseTypeUpdate drivingDriverLicenseTypeUpdate);

    //查询驾照详情
    DrivingDriverLicenseTypeDtlVo toDtl(DrivingDriverLicenseType drivingDriverLicenseType);

}
