package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourseRecord;
import com.mashang.starmate.domain.param.student.update.DrivingCourseRecordQuery;

/**
 * 课程学习记录服务接口（学员端）
 *
 * <p>业务领域：学员课程学习进度管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>更新学员观看小节的学习时长（finishedHours）</li>
 *   <li>自动判断小节是否完成（观看时间 >= 小节时长时标记为已完成）</li>
 *   <li>检测课程全部完成后自动标记学员整体学习状态</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingCourseRecordService extends IService<DrivingCourseRecord> {

    /**
     * 更新课程学习记录
     *
     * <p>核心逻辑：</p>
     * <ol>
     *   <li>查是否存在该用户对该小节的学习记录，不存在则提示"请先学习"</li>
     *   <li>更新已观看时长</li>
     *   <li>比较观看时长与小节总时长，判断是否完成（>=则状态=0已完成，否则=1学习中）</li>
     *   <li>检查是否所有小节都已完成，若是则插入课程完结表（DrivingAttributeUserid）</li>
     *   <li>判断该学员是否完成全部课程学习，若是则更新学员状态为"1"（已完成培训）</li>
     * </ol>
     *
     * @param drivingCourseRecordQuery 学习记录更新参数（含小节ID、当前观看时间等）
     * @return 影响行数
     */
    int updateRecord(DrivingCourseRecordQuery drivingCourseRecordQuery);
}
