package com.zhishu.autonomy.ownerCommitteeUser.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUser;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserSaveDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserVo;
import com.zhishu.autonomy.ownerCommitteeUser.mapper.OwnerCommitteeUserMapper;
import com.zhishu.autonomy.ownerCommitteeUser.service.OwnerCommitteeUserService;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersion;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.core.utils.StringUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.datascope.enums.DeptAuthType;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.system.api.common.constant.UserConstants;
import com.zhishu.system.api.common.enums.DeptTypeEnum;
import com.zhishu.system.api.config.RemoteConfigService;
import com.zhishu.system.api.dept.RemoteDeptService;
import com.zhishu.system.api.role.RemoteRoleService;
import com.zhishu.system.api.role.domain.SysRole;
import com.zhishu.system.api.user.RemoteUserService;
import com.zhishu.system.api.user.constant.UserTerminalType;
import com.zhishu.system.api.user.domain.OperableProjectVo;
import com.zhishu.system.api.user.domain.SysUser;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
/**
 * 用户信息Service业务层处理
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Service
public class OwnerCommitteeUserServiceImpl extends ServiceImpl<OwnerCommitteeUserMapper, OwnerCommitteeUser> implements OwnerCommitteeUserService {

    @Autowired
    private RemoteUserService remoteUserService;

    @Autowired
    private OwnerCommitteeVersionService ownerCommitteeVersionService;

    @Autowired
    private RemoteConfigService remoteConfigService;

    @Autowired
    private RemoteRoleService remoteRoleService;

    @Autowired
    private RemoteDeptService remoteDeptService;

    @Value("${OwnerCommitteeUser.role.key:ywh}")
    private String roleKey;
    /**
     * 查询用户信息列表
     *
     * @param queryDto 用户信息查询条件
     * @return 用户信息
     */
    @Override
    public List<OwnerCommitteeUserVo> list(OwnerCommitteeUserDto queryDto) {
        LambdaQueryWrapper<OwnerCommitteeUser> queryWrapper = buildQueryWrapper(queryDto);
        List<OwnerCommitteeUser> list = list(queryWrapper);
        return BeanUtil.copyToList(list, OwnerCommitteeUserVo.class);
    }

    /**
     * 分页查询用户信息列表
     *
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 用户信息查询条件
     * @return 用户信息分页结果
     */
    @Override
    @DataScope
    public IPage<OwnerCommitteeUserVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeUserDto queryDto) {
        Page<OwnerCommitteeUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OwnerCommitteeUser> queryWrapper = buildQueryWrapper(queryDto);
        IPage<OwnerCommitteeUser> userPage = page(page, queryWrapper);
        return userPage.convert(user -> BeanUtil.copyProperties(user, OwnerCommitteeUserVo.class));
    }

    /**
     * 构建查询条件
     *
     * @param queryDto 查询条件
     * @return LambdaQueryWrapper
     */
    private LambdaQueryWrapper<OwnerCommitteeUser> buildQueryWrapper(OwnerCommitteeUserDto queryDto) {
        LambdaQueryWrapper<OwnerCommitteeUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(queryDto.getCommitteeUserId() != null, OwnerCommitteeUser::getCommitteeUserId, queryDto.getCommitteeUserId())
                .like(StringUtils.isNotBlank(queryDto.getCommitteeName()), OwnerCommitteeUser::getCommitteeName, queryDto.getCommitteeName())
                .like(StringUtils.isNotBlank(queryDto.getCommitteeUserName()), OwnerCommitteeUser::getCommitteeUserName, queryDto.getCommitteeUserName())
                .eq(queryDto.getCommitteeVersionId() != null, OwnerCommitteeUser::getCommitteeVersionId, queryDto.getCommitteeVersionId())
                .eq(StringUtils.isNotBlank(queryDto.getBusinessType()), OwnerCommitteeUser::getBusinessType, queryDto.getBusinessType())
                .eq(queryDto.getComplexId() != null, OwnerCommitteeUser::getComplexId, queryDto.getComplexId())
                .like(StringUtils.isNotBlank(queryDto.getComplexName()), OwnerCommitteeUser::getComplexName, queryDto.getComplexName())
                .eq(StringUtils.isNotBlank(queryDto.getSex()), OwnerCommitteeUser::getSex, queryDto.getSex())
                .like(StringUtils.isNotBlank(queryDto.getPhone()), OwnerCommitteeUser::getPhone, queryDto.getPhone())
                .eq(queryDto.getSysUserId() != null, OwnerCommitteeUser::getSysUserId, queryDto.getSysUserId())
                .like(StringUtils.isNotBlank(queryDto.getSysLoginName()), OwnerCommitteeUser::getSysLoginName, queryDto.getSysLoginName())
                .orderByDesc(OwnerCommitteeUser::getCreateTime);
        return queryWrapper;
    }

    /**
     * 查询用户信息
     *
     * @param committeeUserId 用户信息主键
     * @return 用户信息
     */
    @Override
    public OwnerCommitteeUserVo getByCommitteeUserId(Long committeeUserId) {
        OwnerCommitteeUser user = getById(committeeUserId);
        return BeanUtil.copyProperties(user, OwnerCommitteeUserVo.class);
    }

    /**
     * 新增用户信息
     *
     * @param saveDto 用户信息
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long add(OwnerCommitteeUserSaveDto saveDto) {
        OwnerCommitteeUser ownerCommitteeUser = new OwnerCommitteeUser();
        BeanUtils.copyProperties(saveDto, ownerCommitteeUser);
        OwnerCommitteeVersion committeeVersion = ownerCommitteeVersionService.getById(saveDto.getCommitteeVersionId());
        if (committeeVersion == null || committeeVersion.getDeptId() == null) {
            throw new ServiceException("组织信息不存在或信息缺失");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(committeeVersion.getBizState())){
            throw new ServiceException("组织单据未备案");
        }
        if (count(new LambdaQueryWrapper<OwnerCommitteeUser>()
                .eq(OwnerCommitteeUser::getCommitteeVersionId, saveDto.getCommitteeVersionId())
                .eq(OwnerCommitteeUser::getTheState, DataConstants.TheState.VALID)
                .eq(OwnerCommitteeUser::getStatus, DataConstants.TheState.VALID))>0){
            throw new ServiceException("组织已存在有效用户");
        }
        // 保存用户
        SysUser sysUser = new SysUser();
        Long deptId = committeeVersion.getDeptId();
        ownerCommitteeUser.setDeptId(deptId);
        JsonResult<List<Long>> sysDeptR = remoteDeptService.listPidByDeptIdAndType(deptId, DeptTypeEnum.COMMUNITY.getType());
        List<Long> deptIdList = sysDeptR.getCheckedData();
        if(CollUtil.isEmpty(deptIdList)) {
            throw new ServiceException("组织部门信息缺失");
        }
        sysUser.setDeptId(deptIdList.get(0));

        String initialPassword = remoteConfigService.getInitialPassword().getCheckedData();
        sysUser.setPassword(initialPassword);

        JsonResult<SysRole> roleResult = remoteRoleService.getRoleNameByKey(roleKey, SecurityConstants.INNER);
        if (!roleResult.isSuccess() || roleResult.getData() == null) {
            throw new ServiceException("未找到对应的企业管理员角色");
        }
        SysRole sysRole = roleResult.getData();
        sysUser.setRoleIds(new Long[]{sysRole.getRoleId()});
        sysUser.setPhone(saveDto.getPhone());
        sysUser.setStatus(saveDto.getStatus());
        sysUser.setSex(saveDto.getSex());
        sysUser.setNickName(saveDto.getCommitteeUserName());
        sysUser.setTerminalType(UserTerminalType.B);
        sysUser.setDeptAuthType(DeptAuthType.DEPT_AUTH_TYPE_USER.getCode());
        sysUser.setAuthScopeDeptIds(Collections.singletonList(deptId));
        sysUser.setAccountType(UserConstants.ACCOUNT_TYPE_OWNER_COMMITTEE);
        JsonResult<SysUser> result = remoteUserService.addFromOutside(sysUser);
        if (result.isError()) {
            throw new ServiceException("同步添加用户至用户表失败:" + result.getMsg());
        }
        SysUser user = result.getCheckedData();
        ownerCommitteeUser.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeUser.setCreateUser(SecurityUtils.getUsername());
        ownerCommitteeUser.setCreateTime(DateUtils.getNowDate());
        ownerCommitteeUser.setSysUserId(user.getUserId());
        ownerCommitteeUser.setSysLoginName(user.getUserName());
        save(ownerCommitteeUser);
        return ownerCommitteeUser.getCommitteeUserId();
    }

    /**
     * 修改用户信息
     *
     * @param saveDto 用户信息
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long update(OwnerCommitteeUserSaveDto saveDto) {
        if (saveDto.getCommitteeUserId() == null) {
            throw new ServiceException("业委会用户id不能为空");
        }
        if (count(new LambdaQueryWrapper<OwnerCommitteeUser>()
                .eq(OwnerCommitteeUser::getCommitteeVersionId, saveDto.getCommitteeVersionId())
                .eq(OwnerCommitteeUser::getTheState, DataConstants.TheState.VALID)
                .eq(OwnerCommitteeUser::getStatus, DataConstants.TheState.VALID)
                .ne(OwnerCommitteeUser::getCommitteeUserId, saveDto.getCommitteeUserId()))>0){
            throw new ServiceException("组织已存在有效用户");
        }
        OwnerCommitteeUser ownerCommitteeUser = getById(saveDto.getCommitteeUserId());
        if (ownerCommitteeUser == null){
            throw new ServiceException("用户信息不存在");
        }
        SysUser sysUser = new SysUser();
        sysUser.setNickName(saveDto.getCommitteeUserName());
        sysUser.setSex(saveDto.getSex());
        sysUser.setPhone(saveDto.getPhone());
        sysUser.setStatus(saveDto.getStatus());
        sysUser.setUserId(ownerCommitteeUser.getSysUserId());
        JsonResult<SysUser> roleResult = remoteUserService.editUserOutside(sysUser, SecurityConstants.INNER);
        if (!roleResult.isSuccess()) {
            throw new ServiceException("同步修改用户信息至用户表失败:"+roleResult.getMsg());
        }
        LambdaUpdateWrapper<OwnerCommitteeUser> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(OwnerCommitteeUser::getCommitteeUserId, saveDto.getCommitteeUserId())
                .set(OwnerCommitteeUser::getCommitteeUserName, saveDto.getCommitteeUserName())
                .set(OwnerCommitteeUser::getSex, saveDto.getSex())
                .set(OwnerCommitteeUser::getPhone, saveDto.getPhone())
                .set(OwnerCommitteeUser::getStatus, saveDto.getStatus())
                .set(OwnerCommitteeUser::getUpdateTime, DateUtils.getNowDate())
                .set(OwnerCommitteeUser::getUpdateUser, SecurityUtils.getUserId());
        update(updateWrapper);
        return saveDto.getCommitteeUserId();
    }

    /**
     * 批量删除用户信息（逻辑删除）
     *
     * @param committeeUserIds 需要删除的用户信息主键集合
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> committeeUserIds) {
        if (committeeUserIds == null || committeeUserIds.isEmpty()) {
            return false;
        }
        LambdaUpdateWrapper<OwnerCommitteeUser> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.in(OwnerCommitteeUser::getCommitteeUserId, committeeUserIds)
                .set(OwnerCommitteeUser::getTheState, DataConstants.TheState.VALID)
                .set(OwnerCommitteeUser::getUpdateUser, SecurityUtils.getUsername())
                .set(OwnerCommitteeUser::getUpdateTime, DateUtils.getNowDate());
        return update(updateWrapper);
    }

    @Override
    public List<OperableProjectVo> operableProjectList() {
        List<OwnerCommitteeUser> ownerCommitteeUsers = this.list(
                new LambdaQueryWrapper<OwnerCommitteeUser>()
                        .eq(OwnerCommitteeUser::getTheState, DataConstants.TheState.VALID)
                        .eq(OwnerCommitteeUser::getSysUserId, SecurityUtils.getUserId())
        );

        return ownerCommitteeUsers.stream().map(x -> {
            OperableProjectVo operableProjectVo = new OperableProjectVo();
            operableProjectVo.setProjectId(x.getComplexId());
            operableProjectVo.setProjectName(x.getComplexName());
            return operableProjectVo;
        }).collect(Collectors.toList());
    }

    @Override
    public Boolean checkUserUnique(Long committeeVersionId) {
        if (count(new LambdaQueryWrapper<OwnerCommitteeUser>()
                .eq(OwnerCommitteeUser::getCommitteeVersionId, committeeVersionId)
                .eq(OwnerCommitteeUser::getTheState, DataConstants.TheState.VALID)
                .eq(OwnerCommitteeUser::getStatus, DataConstants.TheState.VALID))>0){
            throw new ServiceException("当前组织已有用户，无法新增");
        }
        return true;
    }
}
