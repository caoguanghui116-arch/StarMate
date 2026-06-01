package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.vo.student.AllInstructorListVo;

import java.util.List;

/**
 * 教练信息查询服务接口（学员端使用）
 *
 * <p>业务领域：学员查看教练信息</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询所有在职教练列表，供学员选择</li>
 *   <li>查询当前登录学员的专属教练信息（按科目区分：科目二/科目三）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IInstructorService extends IService<DrivingInstructor> {

    /**
     * 查询所有在职教练列表
     * <p>返回所有状态为在职的教练信息，供学员端教练选择页面展示</p>
     *
     * @return 在职教练列表
     */
    List<AllInstructorListVo> allnstructorList();

    /**
     * 查询当前登录学员的科目二教练
     * <p>根据学员ID和科目ID（科目二）从教练-学员关系表中查询</p>
     *
     * @return 学员的科目二教练信息
     */
    AllInstructorListVo myInstructor();

    /**
     * 查询当前登录学员的科目三教练
     * <p>根据学员ID和科目ID（科目三）从教练-学员关系表中查询</p>
     *
     * @return 学员的科目三教练信息
     */
    AllInstructorListVo myThreeInstructor();
}
