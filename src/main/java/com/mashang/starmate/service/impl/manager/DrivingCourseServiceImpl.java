package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.common.constant.CacheConstants;
import com.mashang.starmate.domain.entity.DrivingCourse;
import com.mashang.starmate.domain.vo.manager.DrivingCourseDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingCourseListVo;
import com.mashang.starmate.mapper.manager.DrivingCourseMapper;
import com.mashang.starmate.service.manager.IDrivingCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class DrivingCourseServiceImpl extends ServiceImpl<DrivingCourseMapper, DrivingCourse> implements IDrivingCourseService {
    @Autowired
    private DrivingCourseMapper drivingCourseMapper;
    @Override
    @Cacheable(value = CacheConstants.CACHE_COURSE, key = "#courseId", unless = "#result == null")
    public DrivingCourseDtlVo selectByCourseId(Long courseId) {
        return drivingCourseMapper.selectByCourseId(courseId);
    }



    @Override
    public Page<DrivingCourseListVo> query(Page<DrivingCourseListVo> page, QueryWrapper<DrivingCourse> wrapper) {
        return drivingCourseMapper.query(page,wrapper);
    }
}
