package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewDtlVo;

/**
 * 学员统计服务接口（学员端/管理端通用）
 *
 * <p>业务领域：学员数据统计与概览</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>按月度维度统计学员数量（上月、当月）</li>
 *   <li>查询在学/活跃学员数量</li>
 *   <li>查询学员个人信息概览</li>
 *   <li>根据用户ID反查学员ID</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IStudentService extends IService<DrivingStudent> {

    /**
     * 统计上个月新注册学员总数
     * <p>查询 create_time 在上个月范围内（上月1日 00:00:00 至 本月1日 00:00:00）的学员数量</p>
     *
     * @return 上月新学员总数
     */
    int lastMonthStudentMount();

    /**
     * 统计上个月在学学员数量
     * <p>上个月范围内注册且状态为"1"（在学）的学员</p>
     *
     * @return 上月在学学员数
     */
    int countLastMonthActiveStudent();

    /**
     * 统计当月在学学员数量
     * <p>当前所有状态为"1"（在学）的学员</p>
     *
     * @return 当月在学学员数
     */
    int countOnMonthActiveStudent();

    /**
     * 根据学员ID查询学员的个人信息概览
     *
     * @param studentId 学员ID
     * @return 学员数据概览信息
     */
    StudentDataOverviewDtlVo student(Long studentId);

    /**
     * 根据用户ID查询对应的学员ID
     *
     * @param userId 系统用户ID
     * @return 学员ID，若不存在则返回 null
     */
    Long getStudentIdByUserId(Long userId);
}
