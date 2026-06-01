package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingSubject;
import com.mashang.starmate.domain.vo.student.AllSubjectVo;

import java.util.List;

/**
 * 考试科目服务接口（学员端）
 *
 * <p>业务领域：驾考科目管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询所有未删除的驾考科目列表（科目一、科目二、科目三、科目四）</li>
 *   <li>科目数据使用 Spring Cache 缓存，提高查询性能</li>
 * </ul>
 *
 * @author StarMate
 */
public interface ISubjectService extends IService<DrivingSubject> {

    /**
     * 查询所有未删除的科目列表
     * <p>结果会被缓存（CACHE_SUBJECT），key 为 'all'</p>
     *
     * @return 所有科目的列表
     */
    List<AllSubjectVo> allSubject();
}
