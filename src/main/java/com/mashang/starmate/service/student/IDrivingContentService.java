package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingContent;
import com.mashang.starmate.domain.param.student.create.DrivingContentCreate;
import com.mashang.starmate.domain.vo.student.DrivingCourseAndContentVo;
import org.apache.ibatis.annotations.Param;

/**
 * 学习内容服务接口（学员端）
 *
 * <p>业务领域：学习小节内容管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>新增学习小节（完成学习后触发课程完结记录清理和学员状态更新）</li>
 *   <li>查询小节详情（含上一节/下一节ID，支持连续学习导航）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingContentService extends IService<DrivingContent> {

    /**
     * 新增学习小节
     * <p>新增前校验小节名称唯一性，新增后自动删除对应的课程完结记录并更新学员状态</p>
     *
     * @param create 小节创建参数（名称、所属标签ID等）
     * @return 影响行数
     */
    int insertContent(DrivingContentCreate create);

    /**
     * 查询小节详情及上/下节关联信息
     * <p>支持学员端连续学习导航：当前节内容 + 上一节ID + 下一节ID</p>
     *
     * @param contentId 小节ID
     * @return 小节详情（含上一节/下一节导航信息）
     */
    DrivingCourseAndContentVo selectContentWithPrevNext(@Param("contentId") Long contentId);
}
