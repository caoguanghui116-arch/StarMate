package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.vo.student.DrivingStudentDtlVo;
import org.apache.ibatis.annotations.Param;

public interface IDrivingStudentService extends IService<DrivingStudent> {
    DrivingStudentDtlVo selectById(@Param("studentId") Long studentId);

    //查询学生对应邮箱
    String selectMail(Long userId);

    //修改头像
//    String updateAvatar(Long studentId, MultipartFile file) throws IOException;
}
