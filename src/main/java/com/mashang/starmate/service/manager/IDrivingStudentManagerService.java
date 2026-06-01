package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.param.manager.create.DrivingStudentCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingStudentQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingStudentManagerUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo1;

public interface IDrivingStudentManagerService extends IService<DrivingStudent> {

    Page<DrivingStudentListVo1> getList( Page<DrivingStudentListVo1> page);

    Page<DrivingStudentListVo1> selectOne(DrivingStudentQuery drivingStudentQuery,Page<DrivingStudentListVo1> page);

    DrivingStudentListVo insertStudent(DrivingStudentCreate drivingStudentCreate);

    DrivingStudentListVo updateStudent(DrivingStudentManagerUpdate drivingStudentManagerUpdate);

    int deleteById( Long studentId);

}
