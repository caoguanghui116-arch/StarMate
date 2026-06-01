package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingInstructorStudent;
import com.mashang.starmate.mapper.student.InstructorStudentMapper;
import com.mashang.starmate.service.student.IInstructorStudentService;
import org.springframework.stereotype.Service;

/**
 * 教练-学员关系服务实现（学员端）
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 InstructorStudentMapper</p>
 *
 * @author StarMate
 */
@Service
public class InstructorStudentServiceImpl extends ServiceImpl<InstructorStudentMapper, DrivingInstructorStudent> implements IInstructorStudentService {
}
