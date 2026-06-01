package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourse;
import com.mashang.starmate.domain.vo.manager.DrivingCourseDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingCourseListVo;
import org.apache.ibatis.annotations.Param;

/**
 * 课程管理服务接口
 *
 * <p>业务领域：驾校课程体系管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>课程信息的查询与管理（支持分页和条件筛选）</li>
 *   <li>课程详情查看（含章节、小节等嵌套结构）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingCourseService extends IService<DrivingCourse> {

    /**
     * 查询课程详情
     * <p>返回课程完整信息，包括关联的章节、小节等层级结构</p>
     *
     * @param courseId 课程ID
     * @return 课程详情VO，包含课程基本信息和子内容
     */
    DrivingCourseDtlVo selectByCourseId(@Param("courseId") Long courseId);

    /**
     * 分页查询课程信息
     * <p>支持通过 QueryWrapper 传递动态查询条件，如按科目过滤、按课程名搜索等</p>
     *
     * @param page    分页参数
     * @param wrapper 动态查询条件（由Controller层组装）
     * @return 课程列表分页结果
     */
    Page<DrivingCourseListVo> query(@Param("page") Page<DrivingCourseListVo> page,
                                    @Param(Constants.WRAPPER) QueryWrapper<DrivingCourse> wrapper);
}
