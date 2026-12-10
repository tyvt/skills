package com.zhishu.autonomy.ownerCommitteeCandidateGroup.service;

import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroup;

import java.util.List;

/**
 * 候选业主分组Service接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeCandidateGroupService {

    /**
     * 查询候选业主分组列表
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 候选业主分组集合
     */
    List<OwnerCommitteeCandidateGroup> list(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 查询候选业主分组
     *
     * @param groupApplyId 候选业主分组主键
     * @return 候选业主分组
     */
    OwnerCommitteeCandidateGroup getByCommitteeCandidateGroupId(Long groupApplyId);

    /**
     * 新增候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    int add(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 修改候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    int update(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 批量删除候选业主分组
     *
     * @param committeeCandidateGroupIds 需要删除的候选业主分组主键集合
     * @return 结果
     */
    int deleteByIds(Long[] committeeCandidateGroupIds);

    /**
     * 删除候选业主分组信息
     *
     * @param committeeCandidateGroupId 候选业主分组主键
     * @return 结果
     */
    int deleteById(Long committeeCandidateGroupId);
}
