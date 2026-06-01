package com.mashang.starmate.mapper.manager;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface NoticeMapper extends BaseMapper<DrivingNotice> {

    List<StudentDataOverviewNoticeDtlVo> allDataOverviewNotice(@RequestParam("studentId") Long studentId);
}
