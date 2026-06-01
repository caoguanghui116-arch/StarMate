package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCoachTimeSchedule;

import java.util.List;

/**
 * 教练时间排班服务接口
 *
 * <p>业务领域：教练可预约时间管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>管理教练的可预约时间段配置</li>
 *   <li>按年月查询教练的可预约时间安排</li>
 * </ul>
 * <p>该服务与预约系统紧密配合，用于判断教练在特定时间段是否可被学员预约</p>
 *
 * @author StarMate
 */
public interface IDrivingCoachTimeScheduleService extends IService<DrivingCoachTimeSchedule> {

    /**
     * 按年月查询教练可预约时间
     * <p>查询指定年月下，当前登录教练的所有可预约时间段记录</p>
     *
     * @param year  年份（如 2026）
     * @param month 月份（如 6）
     * @return 该月可预约时间列表，每个元素表示一个时间段配置
     */
    List<DrivingCoachTimeSchedule> selectCoachTimeByYearAndMonth(Integer year, Integer month);
}
