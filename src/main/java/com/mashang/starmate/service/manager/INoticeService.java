package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;

import java.util.List;

/**
 * 公告通知服务接口
 *
 * <p>业务领域：系统通知公告管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>管理驾校内部的公告通知信息</li>
 *   <li>为学员数据概览页面提供通知数据</li>
 * </ul>
 *
 * @author StarMate
 */
public interface INoticeService extends IService<DrivingNotice> {

    /**
     * 查询指定学员的数据概览通知列表
     * <p>用于学员端首页展示与学员相关的通知公告</p>
     *
     * @param studentId 学员ID
     * @return 该学员可见的通知公告列表
     */
    List<StudentDataOverviewNoticeDtlVo> allDataOverviewNotice(Long studentId);

}
