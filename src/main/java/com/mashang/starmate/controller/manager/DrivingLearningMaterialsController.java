
package com.mashang.starmate.controller.manager;

import com.mashang.starmate.service.manager.IDrivingLearningMaterialsService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端--学习资料管理控制器
 * <p>
 * 负责驾校管理后台的学习资料（教材、视频等多媒体资源）的维护管理。
 * 当前为骨架类，具体API接口待后续开发迭代中补充。
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@RequestMapping("/drivingLearningMaterials")
public class DrivingLearningMaterialsController {

    /**
     * 学习资料服务（用于后续学习资料CRUD操作的业务逻辑注入）
     */
    @Autowired
    private IDrivingLearningMaterialsService drivingLearningMaterialsService;

}
