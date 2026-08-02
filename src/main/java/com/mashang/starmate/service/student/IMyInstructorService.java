package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.vo.student.MyInstructor;
import com.mashang.starmate.domain.vo.student.MyInstructorVo;

/**
 * 我的教练服务接口（学员端）
 *
 * <p>业务领域：学员端查看自己的教练信息及教练排班</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>学员查看自己的专属教练信息</li>
 *   <li>构建教练周排班矩阵（19个时间段 x 7天）</li>
 * </ul>
 *
 * <p>排班矩阵说明：行=时间段（4:00-23:00共19个），列=星期（周一至周日共7天），值表示状态</p>
 *
 * @author StarMate
 */
public interface IMyInstructorService extends IService<MyInstructor> {

    /**
     * 根据学员ID查询对应教练信息
     *
     * @param studentId 学员ID
     * @return 教练信息VO
     */
    MyInstructorVo selectMyInstructorById(Long studentId);

    /**
     * 根据学员ID构建教练的周排班矩阵
     * <p>通过学员找到其关联的教练，再查询该教练的周排班数据</p>
     *
     * @param studentId 学员ID
     * @return 19x7 的二维排班矩阵数组
     */
    int[][] createScheduleMatrixFromDB(Long studentId);
}
