package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingSection;
import com.mashang.starmate.domain.param.manager.create.DrivingSectionCreate;
import com.mashang.starmate.domain.param.manager.update.DrivingSectionUpdate;

public interface IDrivingSectionService extends IService<DrivingSection> {

    //修改小节
    int updateSection(DrivingSectionUpdate drivingSectionUpdate);

    //新增小节
    int insertSection (DrivingSectionCreate drivingSectionCreate);
}
