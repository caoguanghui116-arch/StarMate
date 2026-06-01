package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.common.constant.CacheConstants;
import com.mashang.starmate.domain.entity.DrivingSubject;
import com.mashang.starmate.domain.vo.student.AllSubjectVo;
import com.mashang.starmate.mapper.manager.SubjectMapper;
import com.mashang.starmate.mapping.student.SubjectMapping;
import com.mashang.starmate.service.student.ISubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl extends ServiceImpl<SubjectMapper, DrivingSubject> implements ISubjectService {

    @Autowired
    private SubjectMapper subjectMapper;

    @Override
    @Cacheable(value = CacheConstants.CACHE_SUBJECT, key = "'all'", unless = "#result == null || #result.isEmpty()")
    public List<AllSubjectVo> allSubject() {

        LambdaQueryWrapper<DrivingSubject> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(DrivingSubject::getDelFlag,"0");
        List<DrivingSubject> drivingSubjects = subjectMapper.selectList(wrapper);

        return SubjectMapping.INSTANCE.toDtl(drivingSubjects);
    }
}
