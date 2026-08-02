package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.common.utils.JWTUtil;
import com.mashang.starmate.common.utils.LoginUser;
import com.mashang.starmate.common.utils.RedisUtil;
import com.mashang.starmate.common.vo.AjaxResult;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.domain.param.manager.query.LoginUserQuery;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;
import com.mashang.starmate.mapper.manager.SysUserMapper;
import com.mashang.starmate.service.manager.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

    /**
     * 系统用户数据访问层
     */
    @Autowired
    private SysUserMapper mapper;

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

    /**
     * SysUser 数据库访问 Mapper
     *
     * <p>由 MyBatis-Plus 的 @MapperScan 自动扫描并创建代理实现，注入到当前 Service 中。
     * 该 Mapper 属于 manager 模块，可能关联特定的数据源（如管理后台数据库）。
     */
    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private RedisUtil redisUtil;

    /** Spring Security 认证管理器，负责协调认证提供者完成用户身份验证 */
    @Autowired
    private AuthenticationManager authenticationManager;
    /**
     * 根据邮箱查询用户
     *
     * <p>使用 MyBatis-Plus 的 LambdaQueryWrapper 构建类型安全的查询条件：
     * <ol>
     *   <li>按邮箱精确匹配（eq）</li>
     *   <li>过滤逻辑删除记录（delFlag = "0" 表示未删除的有效记录）</li>
     *   <li>selectOne 返回单条记录，若有多条匹配只返回第一条</li>
     *   <li>查询结果为 null 时，convertToSysUser 方法返回 null，上层调用方需判空处理</li>
     * </ol>
     *
     * <p>Lambda 表达式（SysUser::getEmail）提供编译期类型检查，避免手写字符串字段名导致的拼写错误。
     *
     * @param email 用户邮箱地址
     * @return 转换后的 SysUser 领域实体，未找到时返回 null
     */
    @Override
    public SysUser selectUserByEmail(String email) {
        // 构建类型安全的查询条件包装器
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        // 精确匹配邮箱，且未逻辑删除（delFlag = "0"）
        wrapper.eq(SysUser::getEmail, email)
                .eq(SysUser::getDelFlag, "0");
        // 执行单条查询
        SysUser SysUser = sysUserMapper.selectOne(wrapper);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(SysUser);
    }

    /**
     * 根据用户名查询用户
     *
     * <p>与 selectUserByEmail 逻辑一致，区别在于按用户名（userName）字段进行精确匹配。
     *
     * @param userName 用户登录名
     * @return 转换后的 SysUser 领域实体，未找到时返回 null
     */
    @Override
    public SysUser selectUserByUserName(String userName) {
        // 构建类型安全的查询条件包装器
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        // 精确匹配用户名，且未逻辑删除（delFlag = "0"）
        wrapper.eq(SysUser::getUserName, userName)
                .eq(SysUser::getDelFlag, "0");
        // 执行单条查询
        SysUser SysUser = sysUserMapper.selectOne(wrapper);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(SysUser);
    }

    /**
     * 根据用户ID查询用户
     *
     * <p>直接使用 MyBatis-Plus 内置的 selectById 方法按主键查询，效率最高（走主键索引）。
     * 注意：此处未附加 delFlag 过滤，如有需要可在调用方判断 SysUser 的 delFlag 字段。
     *
     * @param userId 用户主键ID
     * @return 转换后的 SysUser 领域实体，未找到时返回 null
     */
    @Override
    public SysUser selectUserById(Long userId) {
        // 按主键直接查询
        SysUser SysUser = sysUserMapper.selectById(userId);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(SysUser);
    }

    @Override
    public AjaxResult login(LoginUserQuery user) {
        // 第1步：构建未认证的 Authentication 令牌
        // UsernamePasswordAuthenticationToken 的两个参数分别为用户名和密码
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());

        // 第2步：委托 AuthenticationManager 执行认证
        // authenticate() 内部调用链：
        //   AuthenticationManager → DaoAuthenticationProvider →
        //     1) UserDetailsServiceImpl.loadUserByUsername() 查用户
        //     2) BCryptPasswordEncoder.matches() 比对密码
        //     3) 认证通过 → 返回已认证的 Authentication
        Authentication authenticate = authenticationManager.authenticate(token);

        // 第2.5步：认证结果校验（理论上 authenticate 失败会直接抛异常，此处为防御性编程）
        if (Objects.isNull(authenticate)) {
            throw new RuntimeException("认证失败");
        }

        // 第3步：从认证主体中获取 LoginUser（包含完整的用户信息和权限列表）
        LoginUser loginUser = (LoginUser) authenticate.getPrincipal();

        // 第4步：签发 JWT 令牌
        // JWT 中包含 userId、username 等字段，由 Gateway 解析并校验
        String jwtToken = JWTUtil.createToken(loginUser.getUser());

        // 第5步：将用户会话信息写入 Redis
        // Key 格式: user:{userId}，Value: LoginUser 的 JSON 序列化内容
        // 用途：
        //   - Gateway 全局过滤器校验每个请求的登录状态
        //   - 支持"踢人下线"功能（管理员删除 Redis 中特定用户的 Key）
        redisUtil.setCacheObject("user:" + loginUser.getUser().getUserId(), loginUser);

        return AjaxResult.success(jwtToken);
    }

    /**
     * 将 SysUser（数据库ORM实体）转换为 SysUser（业务领域实体）
     *
     * <p>使用 Spring BeanUtils.copyProperties 进行同名字段的属性复制。该方法是浅拷贝，
     * 仅复制源对象中与目标对象同名的基本类型和引用类型字段。
     *
     * <p>空值安全处理：当 source 为 null 时直接返回 null，避免 NullPointerException。
     * 调用方在使用返回值时需要自行判空。
     *
     * @param source SysUser 数据库实体，可能为 null（查询无结果时）
     * @return 转换后的 SysUser 领域实体，source 为 null 时返回 null
     */
    private SysUser convertToSysUser(SysUser source) {
        // 空值保护：查询无结果时 Mapper 返回 null，此处直接返回 null 给调用方
        if (source == null) {
            return null;
        }
        // 创建目标领域实体
        SysUser target = new SysUser();
        // 使用 Spring 工具类进行同名字段值的复制（浅拷贝）
        BeanUtils.copyProperties(source, target);
        return target;
    }
}