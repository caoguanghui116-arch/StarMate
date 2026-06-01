package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.MySysUser;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;
import com.mashang.starmate.mapper.manager.MySysUserMapper;
import com.mashang.starmate.service.manager.IMySysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 系统用户管理服务实现
 *
 * <p>实现思路：直接委托 MySysUserMapper 完成数据查询，无额外业务逻辑</p>
 *
 * @author StarMate
 */
@Service
public class MySysUserServiceImpl extends ServiceImpl<MySysUserMapper, MySysUser> implements IMySysUserService {

    /** 系统用户数据访问层 */
    @Autowired
    private MySysUserMapper mapper;

    /**
     * 根据用户ID查询管理员个人资料
     *
     * @param userId 系统用户ID
     * @return 管理员个人资料信息
     */
    @Override
    public ProfileInfoVO selectByuserId(Long userId) {
        return mapper.selectByuserId(userId);
    }
}
