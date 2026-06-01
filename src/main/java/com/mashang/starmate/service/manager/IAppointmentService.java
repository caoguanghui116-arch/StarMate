package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingAppointment;
import com.mashang.starmate.domain.param.manager.create.CreateStudentAppointment;
import com.mashang.starmate.domain.param.manager.query.ManagerAppointmentQuery;
import com.mashang.starmate.domain.param.student.create.AddRating;
import com.mashang.starmate.domain.vo.manager.ManagerAppointmentListVo;
import com.mashang.starmate.domain.vo.student.*;
import com.mashang.starmate.service.impl.student.AppointmentPeakVO;
import com.mashang.starmate.common.page.PageQuery;

import java.util.Date;
import java.util.List;

/**
 * 预约管理服务接口
 *
 * <p>业务领域：驾校预约全流程管理（核心业务服务）</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li><b>学员端：</b>提交预约、查看我的预约、取消预约、联系教练、评价教练</li>
 *   <li><b>管理端：</b>预约审批（通过/拒绝）、各状态预约数量统计、分页查询、详情查看</li>
 *   <li><b>AI智能：</b>预约高峰预测、低峰时段推荐、教练智能推荐、运营分析建议</li>
 *   <li><b>数据统计：</b>本周预约高峰时段分析、昨日/今日待处理预约数量</li>
 * </ul>
 *
 * <p>预约状态流转说明：</p>
 * <pre>
 *   学员提交预约 → status=1（待审核）
 *   管理员审批通过 → status=0（已确认）
 *   预约完成 → status=2（已完成）
 *   学员取消/管理员拒绝 → 删除记录或标记删除
 * </pre>
 *
 * <p>关键业务规则：</p>
 * <ul>
 *   <li>预约时间冲突检测：通过 Redis Lua 脚本原子性校验同一教练同一时段是否已被占用</li>
 *   <li>时间合法性校验：预约必须整点、时长至少1小时、在教练可预约时间范围内</li>
 *   <li>教练在职校验：预约前需确认教练状态为在职</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IAppointmentService extends IService<DrivingAppointment> {

    /**
     * 统计昨日待处理的预约数量
     * <p>查询昨天 00:00:00 到今日 00:00:00 创建且状态为”1”（待审核）的预约</p>
     *
     * @return 昨日待处理预约总数
     */
    int countYesterdayStatusOne();

    /**
     * 统计今日所有待处理预约
     * <p>查询状态为”1”（待审核）的所有预约</p>
     *
     * @return 今日待处理预约总数
     */
    int countOnDayStatusOne();

    /**
     * 学员端提交预约
     *
     * <p>预约流程（含多重校验）：</p>
     * <ol>
     *   <li>教练在职状态校验</li>
     *   <li>预约时间是否在教练可预约时间范围内</li>
     *   <li>是否命中教练不可预约时间段</li>
     *   <li>时长校验（至少1小时）</li>
     *   <li>整点校验（开始/结束时间必须为整点）</li>
     *   <li>Redis原子锁校验（该教练该时段是否已被占用）</li>
     *   <li>通过后插入预约记录，状态设为”1”（待审核）</li>
     * </ol>
     *
     * @param createStudentAppointment 预约创建参数（含教练ID、科目ID、场地ID、起止时间等）
     * @return 预约成功后的详细信息
     * @throws RuntimeException 当教练不在职、时间不合理、时段冲突时抛出
     */
    StudentAppointmentVo createAppointment(CreateStudentAppointment createStudentAppointment);

    /**
     * 获取当前登录学员的所有预约列表
     *
     * @param status 预约状态筛选（可选，null 或空字符串表示全部）
     * @return 该学员的预约列表（含教练、车辆、场地、科目等信息）
     */
    List<MyAppointmentDtlVo> myAllAppointment(String status);

    /**
     * 获取教练联系方式
     * <p>根据预约ID查询关联教练的手机号等联系方式</p>
     *
     * @param appointmentId 预约ID
     * @return 教练联系信息（姓名、手机号）
     * @throws RuntimeException 当预约不存在时抛出
     */
    ContactInstructorVo getContactInstructor(Long appointmentId);

    /**
     * 取消预约
     * <p>已完成状态的预约不可取消；取消同时释放 Redis 预约槽位锁</p>
     *
     * @param appointmentId 预约ID
     * @return 影响行数（1=成功）
     * @throws RuntimeException 当预约已完成后取消失败时抛出
     */
    int deleteAppointment(Long appointmentId);

    /**
     * 学员对教练进行评分
     * <p>仅允许对已完成状态（status=2）的预约进行评分</p>
     *
     * @param addRating 评分参数（含预约ID、评分、评价内容）
     * @return 影响行数
     * @throws RuntimeException 当预约不存在或未完成时抛出
     */
    int createRating(AddRating addRating);

    /**
     * 管理端：统计待审核预约数量
     * <p>状态为”1”（待审核）的预约总数</p>
     *
     * @return 待审核预约数量
     */
    int awaitingApproval();

    /**
     * 管理端：统计已确认预约数量
     * <p>状态为”0”（已确认）的预约总数</p>
     *
     * @return 已确认预约数量
     */
    int confirmApproval();

    /**
     * 管理端：统计今天完成的预约数量
     * <p>状态为”2”（已完成）且审批时间在今天的预约</p>
     *
     * @return 今天完成预约数量
     */
    int completedTodayApproval();

    /**
     * 管理端：统计已取消的预约数量
     *
     * @return 已取消预约数量
     */
    int cancelApproval();

    /**
     * 查询本周预约高峰时间段
     *
     * <p>业务说明：</p>
     * <ol>
     *   <li>以当前系统时间为基准，统计”本周（周一至周日）”内的预约数据</li>
     *   <li>统计所有且未删除的预约记录</li>
     *   <li>按【星期 + 时间段】维度进行分组统计</li>
     *   <li>返回预约数量最多的时间段，供前端展示预约高峰</li>
     * </ol>
     *
     * <p>返回结果说明：</p>
     * <ul>
     *   <li>week：周几（如：周一、周二）</li>
     *   <li>timeRange：预约时间段（如：09:00-11:00）</li>
     *   <li>count：该时间段内的预约次数</li>
     * </ul>
     *
     * @return 本周预约高峰时间段列表（按预约次数降序排列）
     */
    List<AppointmentPeakVO> getWeeklyAppointmentPeaks();

    /**
     * 管理端分页查询所有预约
     * <p>支持按状态、学员姓名、手机号、教练姓名、科目名称等条件筛选</p>
     *
     * @param pageQuery              分页参数
     * @param managerAppointmentQuery 查询条件
     * @return 预约列表分页结果
     */
    Page<ManagerAppointmentListVo> page(PageQuery pageQuery, ManagerAppointmentQuery managerAppointmentQuery);

    /**
     * 管理端查询预约详情
     *
     * @param appointmentId 预约ID
     * @return 预约详细信息（含学员、教练、科目、场地等关联数据）
     */
    ManagerAppointmentListVo appointmentDtl(Long appointmentId);

    /**
     * 管理员审批通过预约
     * <p>将预约状态从”1”（待审核）改为”0”（已确认）</p>
     *
     * @param appointmentId 预约ID
     * @return 影响行数
     * @throws RuntimeException 当预约不存在或已审批时抛出
     */
    int updateStatus(Long appointmentId);

    /**
     * 管理员拒绝预约
     * <p>将预约标记为删除状态（del_flag=2），不物理删除</p>
     *
     * @param appointmentId 预约ID
     * @return 影响行数
     * @throws RuntimeException 当预约不存在或已审批时抛出
     */
    int managerDeleteAppointment(Long appointmentId);

    /**
     * AI 预测下周预约高峰
     *
     * <p>基于本周真实数据，通过百炼AI模型预测下周各时间段的预约量</p>
     * <p>Prompt 策略：</p>
     * <ul>
     *   <li>提供本周真实统计的 JSON 数据</li>
     *   <li>要求AI仅微调 count 值（幅度不超过±20%）</li>
     *   <li>不允许新增或删除时间段</li>
     *   <li>只返回 JSON 数组</li>
     * </ul>
     *
     * @return 预测的下周预约高峰时间段列表
     */
    List<AppointmentPeakVO> getNextWeeklyAppointmentPeaks();

    /**
     * AI 智能运营分析建议
     *
     * <p>基于本周预约数据，调用百炼AI生成自然语言的运营建议</p>
     * <p>建议聚焦：高峰/低峰时段分析、排班优化、价格策略等</p>
     *
     * @return AI 生成的运营分析建议文本（自然语言）
     */
    String smartAnalysis();

    /**
     * AI 智能生成低峰时段推荐
     *
     * <p>流程：</p>
     * <ol>
     *   <li>生成指定日期当天所有 2 小时时段（09:00-19:00，共5个时段）</li>
     *   <li>统计每个时段的预约数量作为 AI 判断依据数据</li>
     *   <li>构造 Prompt，要求 AI 从中选择 2~3 个预约最少的低峰时段</li>
     *   <li>将 AI 返回的时间段文本映射回真实的 Date 时间对象</li>
     * </ol>
     *
     * @param date 目标日期
     * @return AI 推荐的低峰预约时间段列表
     */
    List<TimeSlotVO> aiRecommendLowPeakTimeSlots(Date date);

    /**
     * AI 低峰时段推荐最优教练
     *
     * <p>遍历 AI 推荐的多个低峰时段，对每个时段：</p>
     * <ol>
     *   <li>查询该时段可预约的教练（SQL 已按评分降序 + LIMIT 1）</li>
     *   <li>保留评分最高的”时段+教练”组合作为最终推荐</li>
     * </ol>
     *
     * @param timeSlot 低峰时间段列表（通常由 aiRecommendLowPeakTimeSlots 返回）
     * @return 最优推荐结果（教练+时段+日期），可能为 null（无可预约教练）
     */
    AiInstructorRecommendVO recommendInstructor(List<TimeSlotVO> timeSlot);
}
