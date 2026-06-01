package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.vo.student.DrivingStudentDtlVo;
import org.apache.ibatis.annotations.Param;

/**
 * 学员详情服务接口（学员端）
 *
 * <p>业务领域：学员个人信息查询</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询学员详细信息</li>
 *   <li>查询学员绑定的邮箱地址</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingStudentService extends IService<DrivingStudent> {

    /**
     * 根据学员ID查询学员详情
     *
     * @param studentId 学员ID
     * @return 学员详细信息（含基本资料、头像等）
     */
    DrivingStudentDtlVo selectById(@Param("studentId") Long studentId);

    /**
     * 查询学员绑定的邮箱地址
     *
     * @param userId 用户ID
     * @return 学员的邮箱地址，若未绑定则返回 null
     */
    String selectMail(Long userId);
}
