package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingAttributeUserid;
import com.mashang.starmate.mapper.student.DrivingAttributeUseridMapper;
import com.mashang.starmate.service.student.IDrivingAttributeUseridService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DrivingAttributeUseridServiceImpl extends ServiceImpl<DrivingAttributeUseridMapper, DrivingAttributeUserid> implements IDrivingAttributeUseridService {
   @Autowired
   private DrivingAttributeUseridMapper drivingAttributeUseridMapper;

    @Override
    public Long selectAttributeId(Long contentId, Long userId) {
        return drivingAttributeUseridMapper.selectAttributeId(contentId,userId);
    }

    @Override
    public Long selectFinishedCourse(Long userId) {
        return drivingAttributeUseridMapper.selectFinishedCourse(userId);
    }

    @Override
    public Long selectCourseTotal() {
        return drivingAttributeUseridMapper.selectCourseTotal();
    }
}
