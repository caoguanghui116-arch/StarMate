package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;
import com.mashang.starmate.mapper.manager.NoticeMapper;
import com.mashang.starmate.service.manager.INoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, DrivingNotice> implements INoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<StudentDataOverviewNoticeDtlVo> allDataOverviewNotice(Long studentId) {

        return noticeMapper.allDataOverviewNotice(studentId);
    }
}
