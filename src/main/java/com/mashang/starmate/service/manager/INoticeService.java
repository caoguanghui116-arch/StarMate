package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;

import java.util.List;

public interface INoticeService extends IService<DrivingNotice> {

    List<StudentDataOverviewNoticeDtlVo> allDataOverviewNotice(Long studentId);

}
