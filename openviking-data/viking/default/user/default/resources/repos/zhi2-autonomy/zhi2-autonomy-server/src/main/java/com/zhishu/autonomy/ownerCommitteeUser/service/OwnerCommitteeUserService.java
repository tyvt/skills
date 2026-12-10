package com.zhishu.autonomy.ownerCommitteeUser.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUser;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserSaveDto;
import com.zhishu.autonomy.ownerCommitteeUser.domain.OwnerCommitteeUserVo;
import com.zhishu.system.api.user.domain.OperableProjectVo;

import java.util.List;

/**
 * 用户信息Service接口
 *
 * @author zhishu
 * @date 2022-03-16
 */
public interface OwnerCommitteeUserService extends IService<OwnerCommitteeUser> {

    /**
     * 查询用户信息列表
     *
     * @param queryDto 用户信息查询条件
     * @return 用户信息集合
     */
    List<OwnerCommitteeUserVo> list(OwnerCommitteeUserDto queryDto);

    /**
     * 分页查询用户信息列表
     *
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 用户信息查询条件
     * @return 用户信息分页结果
     */
    IPage<OwnerCommitteeUserVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeUserDto queryDto);

    /**
     * 查询用户信息
     *
     * @param committeeUserId 用户信息主键
     * @return 用户信息
     */
    OwnerCommitteeUserVo getByCommitteeUserId(Long committeeUserId);

    /**
     * 新增用户信息
     *
     * @param ownerCommitteeUser 用户信息
     * @return 结果
     */
    Long add(OwnerCommitteeUserSaveDto ownerCommitteeUser);


    /**
     * 修改用户信息
     *
     * @param ownerCommitteeUser 用户信息
     * @return 结果
     */
    Long update(OwnerCommitteeUserSaveDto ownerCommitteeUser);

    /**
     * 批量删除用户信息
     *
     * @param committeeUserIds 需要删除的用户信息主键集合
     * @return 结果
     */
    Boolean deleteByIds(List<Long> committeeUserIds);


    List<OperableProjectVo> operableProjectList();

    Boolean checkUserUnique(Long committeeVersionId);
}
