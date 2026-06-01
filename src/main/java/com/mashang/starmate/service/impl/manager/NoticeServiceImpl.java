package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;
import com.mashang.starmate.mapper.manager.NoticeMapper;
import com.mashang.starmate.service.manager.INoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 公告通知服务实现
 *
 * <p>实现思路：直接委托 NoticeMapper 完成数据查询，无额外业务逻辑</p>
 *
 * @author StarMate
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeMapper, DrivingNotice> implements INoticeService {

    /** 公告通知数据访问层，执行数据库查询操作 */
    @Autowired
    private NoticeMapper noticeMapper;

    /**
     * 查询指定学员的数据概览通知列表
     *
     * @param studentId 学员ID
     * @return 该学员可见的通知公告列表
     */
    @Override
    public List<StudentDataOverviewNoticeDtlVo> allDataOverviewNotice(Long studentId) {
        return noticeMapper.allDataOverviewNotice(studentId);
    }
}
