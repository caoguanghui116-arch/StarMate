package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.param.manager.create.DrivingStudentCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingStudentQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingStudentManagerUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo1;

/**
 * 学员管理服务接口（管理端）
 *
 * <p>业务领域：学员信息管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>学员的分页查询、条件搜索</li>
 *   <li>学员新增（自动生成用户ID、关联教练和科目）</li>
 *   <li>学员信息修改（含教练-学员关系表更新）</li>
 *   <li>学员删除（逻辑删除，设置 del_flag）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingStudentManagerService extends IService<DrivingStudent> {

    /**
     * 分页查询所有学员列表
     *
     * @param page 分页参数
     * @return 学员列表分页结果（含驾照类型、教练关联信息）
     */
    Page<DrivingStudentListVo1> getList(Page<DrivingStudentListVo1> page);

    /**
     * 按条件搜索学员
     *
     * @param drivingStudentQuery 搜索条件（学员姓名、手机号等）
     * @param page 分页参数
     * @return 匹配的学员列表分页结果
     */
    Page<DrivingStudentListVo1> selectOne(DrivingStudentQuery drivingStudentQuery, Page<DrivingStudentListVo1> page);

    /**
     * 新增学员
     * <p>自动生成 userId（100000+studentId）、关联教练和科目</p>
     *
     * @param drivingStudentCreate 学员创建参数
     * @return 新增成功的学员信息
     */
    DrivingStudentListVo insertStudent(DrivingStudentCreate drivingStudentCreate);

    /**
     * 修改学员信息
     * <p>同步更新教练-学员关系表</p>
     *
     * @param drivingStudentManagerUpdate 学员更新参数
     * @return 更新后的学员信息
     */
    DrivingStudentListVo updateStudent(DrivingStudentManagerUpdate drivingStudentManagerUpdate);

    /**
     * 逻辑删除学员
     * <p>设置学员表 del_flag=2，同时删除关联的教练-学员关系</p>
     *
     * @param studentId 学员ID
     * @return 1 表示删除成功
     */
    int deleteById(Long studentId);
}
