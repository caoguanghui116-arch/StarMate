package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingAttributeUserid;

/**
 * 学员课程属性关联服务接口
 *
 * <p>业务领域：学员学习记录与课程完成状态管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询学员的课程属性关联信息</li>
 *   <li>统计学员已完成课程数量</li>
 *   <li>获取系统课程总数</li>
 * </ul>
 * <p>该服务支持判断学员是否完成全部课程学习，用于学员状态自动流转（学习中→已完成）</p>
 *
 * @author StarMate
 */
public interface IDrivingAttributeUseridService extends IService<DrivingAttributeUserid> {

    /**
     * 根据小节ID和用户ID查询关联的课程属性ID
     *
     * @param contentId 小节ID
     * @param userId    用户ID
     * @return 关联的课程属性ID，若不存在则返回 null
     */
    Long selectAttributeId(Long contentId, Long userId);

    /**
     * 查询指定学员已完成学习的课程数量
     *
     * @param userId 用户ID
     * @return 已完成课程数
     */
    Long selectFinishedCourse(Long userId);

    /**
     * 查询系统中的课程总数
     *
     * @return 课程总数量
     */
    Long selectCourseTotal();
}
