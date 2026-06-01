package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourseRecord;
import com.mashang.starmate.domain.param.student.update.DrivingCourseRecordQuery;

public interface IDrivingCourseRecordService extends IService<DrivingCourseRecord> {
//    //新增记录表
//    void insertRecord(Long attributeId, Long userId);

    //更新记录表
    int updateRecord( DrivingCourseRecordQuery drivingCourseRecordQuery);


}
