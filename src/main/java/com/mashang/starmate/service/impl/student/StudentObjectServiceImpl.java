package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingStudentObject;
import com.mashang.starmate.mapper.student.StudentObjectMapper;
import com.mashang.starmate.service.student.IStudentObjectService;
import org.springframework.stereotype.Service;

@Service
public class StudentObjectServiceImpl extends ServiceImpl<StudentObjectMapper, DrivingStudentObject> implements IStudentObjectService {
}
