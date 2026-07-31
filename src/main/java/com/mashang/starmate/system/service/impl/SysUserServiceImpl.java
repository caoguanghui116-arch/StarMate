package com.mashang.starmate.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.common.utils.JWTUtil;
import com.mashang.starmate.common.utils.RedisUtil;
import com.mashang.starmate.common.vo.AjaxResult;
import com.mashang.starmate.domain.entity.MySysUser;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.common.utils.LoginUser;
import com.mashang.starmate.domain.param.manager.query.LoginUserQuery;
import com.mashang.starmate.mapper.manager.MySysUserMapper;
import com.mashang.starmate.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import java.util.Objects;

/**
 * 系统用户服务实现类
 *
 * <p>实现 {@link ISysUserService} 接口，提供系统用户（管理员）的数据查询功能。
 * 该类位于 system 服务模块的实现层，通过 MyBatis-Plus 的 MySysUserMapper 操作数据库，
 * 并将查询结果从数据库实体 MySysUser 转换为业务领域实体 SysUser 返回给上层调用者。
 *
 * <h3>MySysUser 到 SysUser 的转换原因：</h3>
 * <ol>
 *   <li><b>数据库表与业务模型的解耦</b>：MySysUser 是直接映射数据库表结构的 ORM 实体（通常由 MyBatis-Plus 代码生成器生成），
 *       其字段命名和类型严格对应数据库列的定义；而 SysUser 是面向业务逻辑的领域实体，可以包含额外的计算属性或使用不同的字段命名风格。
 *       通过转换层隔离，当数据库表结构变更（如加字段、改名）时，只需修改 MySysUser 和转换逻辑，不影响上层 Controller/Service 代码</li>
 *   <li><b>安全性 - 敏感字段过滤</b>：MySysUser 可能包含数据库的所有字段（如密码明文、内部标识等），
 *       转换为 SysUser 时可以只复制需要的字段，避免敏感信息意外泄露到前端或日志中</li>
 *   <li><b>数据源适配</b>：MySysUserMapper 属于 manager 模块（mapper.manager），可能是多数据源场景下的特定数据源；
 *       SysUser 作为统一的领域实体，隐藏了底层数据源的具体实现细节</li>
 *   <li><b>遵循分层架构原则</b>：Service 层返回领域实体而非数据库实体，符合 DDD（领域驱动设计）中"应用层/领域层不应依赖基础设施层"的原则</li>
 * </ol>
 *
 * @author StarMate
 */
@Service  // 标识该类为 Spring Service 层组件，被 @ComponentScan 扫描后注册到 IoC 容器
public class SysUserServiceImpl implements ISysUserService {

    /**
     * MySysUser 数据库访问 Mapper
     *
     * <p>由 MyBatis-Plus 的 @MapperScan 自动扫描并创建代理实现，注入到当前 Service 中。
     * 该 Mapper 属于 manager 模块，可能关联特定的数据源（如管理后台数据库）。
     */
    @Autowired
    private MySysUserMapper mySysUserMapper;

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
     * <p>Lambda 表达式（MySysUser::getEmail）提供编译期类型检查，避免手写字符串字段名导致的拼写错误。
     *
     * @param email 用户邮箱地址
     * @return 转换后的 SysUser 领域实体，未找到时返回 null
     */
    @Override
    public SysUser selectUserByEmail(String email) {
        // 构建类型安全的查询条件包装器
        LambdaQueryWrapper<MySysUser> wrapper = new LambdaQueryWrapper<>();
        // 精确匹配邮箱，且未逻辑删除（delFlag = "0"）
        wrapper.eq(MySysUser::getEmail, email)
                .eq(MySysUser::getDelFlag, "0");
        // 执行单条查询
        MySysUser mySysUser = mySysUserMapper.selectOne(wrapper);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(mySysUser);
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
        LambdaQueryWrapper<MySysUser> wrapper = new LambdaQueryWrapper<>();
        // 精确匹配用户名，且未逻辑删除（delFlag = "0"）
        wrapper.eq(MySysUser::getUserName, userName)
                .eq(MySysUser::getDelFlag, "0");
        // 执行单条查询
        MySysUser mySysUser = mySysUserMapper.selectOne(wrapper);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(mySysUser);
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
        MySysUser mySysUser = mySysUserMapper.selectById(userId);
        // 将数据库实体转换为业务领域实体后返回
        return convertToSysUser(mySysUser);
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
     * 将 MySysUser（数据库ORM实体）转换为 SysUser（业务领域实体）
     *
     * <p>使用 Spring BeanUtils.copyProperties 进行同名字段的属性复制。该方法是浅拷贝，
     * 仅复制源对象中与目标对象同名的基本类型和引用类型字段。
     *
     * <p>空值安全处理：当 source 为 null 时直接返回 null，避免 NullPointerException。
     * 调用方在使用返回值时需要自行判空。
     *
     * @param source MySysUser 数据库实体，可能为 null（查询无结果时）
     * @return 转换后的 SysUser 领域实体，source 为 null 时返回 null
     */
    private SysUser convertToSysUser(MySysUser source) {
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
