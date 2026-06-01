package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.entity.DrivingInstructorStatus;
import com.mashang.starmate.domain.param.manager.create.DrivingInstructorCreate;
import com.mashang.starmate.domain.param.manager.update.DrivingInstructorUpdate;
import com.mashang.starmate.domain.param.manager.update.DrivingScheduleUpdateDTO;
import com.mashang.starmate.domain.vo.manager.DrivingInstructorListVo;
import com.mashang.starmate.domain.vo.manager.DrivingOneInstructorVo;
import com.mashang.starmate.domain.vo.manager.DrivingRatingStudentVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 教练管理服务接口（管理端）
 *
 * <p>业务领域：教练信息管理与排班</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>教练的分页查询、新增、修改</li>
 *   <li>教练排班矩阵的构建与更新（周+时间段二维矩阵）</li>
 *   <li>教练评分信息查询</li>
 *   <li>教练状态统计</li>
 * </ul>
 *
 * <p>排班矩阵说明：</p>
 * <ul>
 *   <li>行（19行）：表示时间段，从 4:00 到 23:00，每小时一个槽位</li>
 *   <li>列（7列）：表示周一至周日</li>
 *   <li>矩阵值：状态标识，-1 表示不可用</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingInstructorService extends IService<DrivingInstructor> {

    /**
     * 分页查询教练列表
     *
     * @param page 分页参数
     * @return 教练列表分页结果
     */
    Page<DrivingInstructorListVo> getList(Page<DrivingInstructorListVo> page);

    /**
     * 根据教练ID查询单个教练详情
     *
     * @param instructorId 教练ID
     * @return 教练详细信息
     */
    DrivingOneInstructorVo getByInstructorId(@RequestParam("instructorId") Long instructorId);

    /**
     * 按教练姓名模糊搜索
     *
     * @param instructorName 教练姓名（支持模糊匹配）
     * @param page 分页参数
     * @return 匹配的教练列表分页结果
     */
    Page<DrivingOneInstructorVo> getByInstructorName(@RequestParam("instructorName") String instructorName, Page<DrivingOneInstructorVo> page);

    /**
     * 新增教练
     * <p>自动生成教练编号（JL+时间戳）、设置入职日期、关联驾照类型等</p>
     *
     * @param drivingInstructorCreate 教练创建参数
     * @return 新增成功后的教练信息
     */
    DrivingInstructorListVo insert(DrivingInstructorCreate drivingInstructorCreate);

    /**
     * 修改教练信息
     *
     * @param drivingInstructorUpdate 教练更新参数（必须包含教练ID）
     * @return 更新后的教练信息
     */
    DrivingInstructorListVo update(DrivingInstructorUpdate drivingInstructorUpdate);

    /**
     * 查询教练的评价信息（含学员信息）
     *
     * @param instructorId 教练ID
     * @param page 分页参数
     * @param timeFilter 时间筛选（all/week/month/quarter）
     * @param scoreLevel 评分等级筛选
     * @return 教练评分及其学员信息的分页结果
     */
    Page<DrivingRatingStudentVO> getRatingByInstructorWithStudentInfo(
            @Param("instructorId") Long instructorId,
            Page<DrivingRatingStudentVO> page, String timeFilter, String scoreLevel);

    /**
     * 构建教练周排班矩阵
     * <p>从数据库查询教练的周排班数据，构建二维数组矩阵</p>
     * <p>行=时间段（19个，4:00-23:00），列=星期（7天，周一至周日）</p>
     *
     * @param instructorId 教练ID
     * @return 19x7 的二维数组，值含义：-1=不可预约, 0=空闲, 1=已预约
     */
    int[][] createScheduleMatrixFromDB(Long instructorId);

    /**
     * 获取所有教练的状态统计信息
     *
     * @return 教练状态统计（在职/休假/离职等各状态数量）
     */
    DrivingInstructorStatus getAllStatus();

    /**
     * 局部更新教练排班
     * <p>支持批量设置指定星期和指定时间段的排班状态</p>
     * <p>采用 UPSERT 策略：有则更新，无则插入</p>
     *
     * @param dto 排班更新参数（含教练ID、星期列表、时间段列表、目标状态）
     */
    void updatePartialSchedule(DrivingScheduleUpdateDTO dto);
}
