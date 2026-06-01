package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourseAttribute;
import com.mashang.starmate.domain.vo.student.DrivingCourseAttributeVO;

/**
 * 课程属性服务接口（学员端）
 *
 * <p>业务领域：学员端课程学习详情</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询课程详情（含章节、标签、小节、完成状态等完整树形结构）</li>
 *   <li>计算课程学习进度（已完成数/总数、学习总时长、完成百分比）</li>
 *   <li>统计课程学习人数</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingCourseAttributeService extends IService<DrivingCourseAttribute> {

    /**
     * 查询学员端课程详情
     * <p>返回课程完整的树形结构，包含：</p>
     * <ul>
     *   <li>课程基本信息</li>
     *   <li>标签列表（含各标签下的小节列表及完成状态）</li>
     *   <li>进度统计（已完成小节数、总小节数、完成百分比）</li>
     *   <li>学习总时长（格式化为 X小时X分钟）</li>
     *   <li>学习人数统计</li>
     * </ul>
     *
     * @param attributeId 课程属性ID
     * @param userId      用户ID
     * @return 课程详情VO，含完整的学习进度信息
     */
    DrivingCourseAttributeVO selectByCourseId(Long attributeId, Long userId);
}
