package com.zhishu.autonomy.ownerCommitteeCandidateGroup.mapper;

import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroup;

import java.util.List;

/**
 * 候选业主分组Mapper接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeCandidateGroupMapper {

    /**
     * 查询候选业主分组
     *
     * @param committeeCandidateGroupId 候选业主分组主键
     * @return 候选业主分组
     */
    public OwnerCommitteeCandidateGroup selectCommitteeCandidateGroupById(Long committeeCandidateGroupId);

    /**
     * 查询候选业主分组列表
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 候选业主分组集合
     */
    public List<OwnerCommitteeCandidateGroup> selectCommitteeCandidateGroupList(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 新增候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    public int insertCommitteeCandidateGroup(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 修改候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    public int updateCommitteeCandidateGroup(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup);

    /**
     * 删除候选业主分组
     *
     * @param committeeCandidateGroupId 候选业主分组主键
     * @return 结果
     */
    public int deleteCommitteeCandidateGroupById(Long committeeCandidateGroupId);

    /**
     * 删除候选业主分组
     *
     * @param committeeElectionId 业主申请主键
     * @return 结果
     */
    public int deleteCommitteeCandidateGroupByCommitteeElectionId(Long committeeElectionId);

    /**
     * 批量删除候选业主分组
     *
     * @param groupApplyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCommitteeCandidateGroupByIds(Long[] groupApplyIds);
}
