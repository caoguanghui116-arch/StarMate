package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingSection;
import com.mashang.starmate.domain.param.manager.create.DrivingSectionCreate;
import com.mashang.starmate.domain.param.manager.update.DrivingSectionUpdate;

/**
 * 小节管理服务接口
 *
 * <p>业务领域：课程小节管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>管理课程体系中的小节内容（章节下的最小学习单元）</li>
 *   <li>支持小节的增删改查操作</li>
 *   <li>新增/修改时自动校验同章节下小节名称的唯一性</li>
 * </ul>
 * <p>课程层级结构：课程(Course) -> 章节(Chapter) -> 小节(Section)</p>
 *
 * @author StarMate
 */
public interface IDrivingSectionService extends IService<DrivingSection> {

    /**
     * 修改小节信息
     * <p>修改时会校验同章节下是否存在同名其他小节，避免名称冲突</p>
     *
     * @param drivingSectionUpdate 小节更新参数（包含小节ID、名称等）
     * @return 影响行数
     */
    int updateSection(DrivingSectionUpdate drivingSectionUpdate);

    /**
     * 新增小节
     * <p>新增时会校验同章节下是否已存在同名小节，确保唯一性</p>
     *
     * @param drivingSectionCreate 小节创建参数（包含小节名称、所属章节ID等）
     * @return 影响行数
     */
    int insertSection(DrivingSectionCreate drivingSectionCreate);
}
