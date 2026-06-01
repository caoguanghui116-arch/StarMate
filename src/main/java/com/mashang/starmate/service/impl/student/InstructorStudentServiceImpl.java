package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingInstructorStudent;
import com.mashang.starmate.mapper.student.InstructorStudentMapper;
import com.mashang.starmate.service.student.IInstructorStudentService;
import org.springframework.stereotype.Service;

@Service
public class InstructorStudentServiceImpl extends ServiceImpl<InstructorStudentMapper, DrivingInstructorStudent> implements IInstructorStudentService {
}
