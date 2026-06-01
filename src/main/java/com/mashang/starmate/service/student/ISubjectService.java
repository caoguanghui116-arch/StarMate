package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingSubject;
import com.mashang.starmate.domain.vo.student.AllSubjectVo;

import java.util.List;

public interface ISubjectService extends IService<DrivingSubject> {

    List<AllSubjectVo> allSubject();
}
