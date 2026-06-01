
package com.mashang.starmate.controller.student;

import com.mashang.starmate.service.student.IDrivingAttributeUseridService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学员端--课程属性与用户关联控制器
 * <p>
 * 负责管理学习课程（资料）与学员用户的关联关系，如学习进度、学习状态等。
 * 当前为骨架类，具体API接口待后续开发迭代中补充。
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@RequestMapping("/drivingAttributeUserid")
public class DrivingAttributeUseridController {

    /**
     * 课程属性用户关联服务（用于后续关联关系的业务逻辑注入）
     */
    @Autowired
    private IDrivingAttributeUseridService drivingAttributeUseridService;

}
