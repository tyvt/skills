package com.zhishu.autonomy.ownerCommitteeCandidateGroup.service.impl;

import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.mapper.OwnerCommitteeCandidateMapper;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroup;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.mapper.OwnerCommitteeCandidateGroupMapper;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.service.OwnerCommitteeCandidateGroupService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 候选业主分组Service业务层处理
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class OwnerCommitteeCandidateGroupServiceImpl implements OwnerCommitteeCandidateGroupService {

    @Resource
    private OwnerCommitteeCandidateGroupMapper ownerCommitteeCandidateGroupMapper;

    @Resource
    private OwnerCommitteeCandidateMapper ownerCommitteeCandidateMapper;

    /**
     * 查询候选业主分组列表
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 候选业主分组
     */
    @Override
    public List<OwnerCommitteeCandidateGroup> list(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {
        ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
        List<OwnerCommitteeCandidateGroup> tMfGroupApplies = ownerCommitteeCandidateGroupMapper.selectCommitteeCandidateGroupList(ownerCommitteeCandidateGroup);
        if (tMfGroupApplies != null && tMfGroupApplies.size() > 0) {
            for (OwnerCommitteeCandidateGroup mfGroupApply : tMfGroupApplies) {
                OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
                ownerCommitteeCandidate.setCommitteeCandidateGroupId(mfGroupApply.getCommitteeCandidateGroupId());
                ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
                List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
                mfGroupApply.setOwnerCommitteeCandidateList(tMfOptionApplies);
                mfGroupApply.setTotalCommitteeCandidateNum(Long.valueOf(tMfOptionApplies.size()));
            }
        }
        return tMfGroupApplies;
    }

    /**
     * 查询候选业主分组
     *
     * @param committeeCandidateGroupId 候选业主分组主键
     * @return 候选业主分组
     */
    @Override
    public OwnerCommitteeCandidateGroup getByCommitteeCandidateGroupId(Long committeeCandidateGroupId) {
        OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup = ownerCommitteeCandidateGroupMapper.selectCommitteeCandidateGroupById(committeeCandidateGroupId);
        OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
        ownerCommitteeCandidate.setCommitteeCandidateGroupId(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
        ownerCommitteeCandidateGroup.setOwnerCommitteeCandidateList(tMfOptionApplies);
        ownerCommitteeCandidateGroup.setTotalCommitteeCandidateNum(Long.valueOf(tMfOptionApplies.size()));
        return ownerCommitteeCandidateGroup;
    }

    /**
     * 新增候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    @Override
    public int add(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {

        ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeCandidateGroup.setCreateUser(SecurityUtils.getUsername());
        ownerCommitteeCandidateGroup.setCreateTime(DateUtils.getNowDate());
        int i = ownerCommitteeCandidateGroupMapper.insertCommitteeCandidateGroup(ownerCommitteeCandidateGroup);
        List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateGroup.getOwnerCommitteeCandidateList();
        if (tMfOptionApplies == null || tMfOptionApplies.size() == 0) {
            throw new ServiceException("请选择业主");
        }
        if (tMfOptionApplies.size() < ownerCommitteeCandidateGroup.getCommitteeCandidateNum()) {
            throw new ServiceException("可选人数不能大于总人数");
        }
        for (OwnerCommitteeCandidate ownerCommitteeCandidate : tMfOptionApplies) {
            ownerCommitteeCandidate.setCommitteeCandidateGroupId(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
            ownerCommitteeCandidateMapper.updateCommitteeCandidate(ownerCommitteeCandidate);
        }
        return i;
    }

    /**
     * 修改候选业主分组
     *
     * @param ownerCommitteeCandidateGroup 候选业主分组
     * @return 结果
     */
    @Override
    public int update(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {
        ownerCommitteeCandidateGroup.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeCandidateGroup.setUpdateTime(DateUtils.getNowDate());
        int i = ownerCommitteeCandidateGroupMapper.updateCommitteeCandidateGroup(ownerCommitteeCandidateGroup);
        ownerCommitteeCandidateMapper.updateGroupIsNull(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
        List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateGroup.getOwnerCommitteeCandidateList();
        if (tMfOptionApplies == null || tMfOptionApplies.size() == 0) {
            throw new ServiceException("请选择业主");
        }
        if (tMfOptionApplies.size() < ownerCommitteeCandidateGroup.getCommitteeCandidateNum()) {
            throw new ServiceException("可选人数不能大于总人数");
        }
        for (OwnerCommitteeCandidate ownerCommitteeCandidate : tMfOptionApplies) {
            ownerCommitteeCandidate.setCommitteeCandidateGroupId(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
            ownerCommitteeCandidateMapper.updateCommitteeCandidate(ownerCommitteeCandidate);
        }
        return i;
    }

    /**
     * 批量删除候选业主分组
     *
     * @param committeeCandidateGroupIds 需要删除的候选业主分组主键
     * @return 结果
     */
    @Override
    public int deleteByIds(Long[] committeeCandidateGroupIds) {
        for (Long committeeCandidateGroupId : committeeCandidateGroupIds) {
            ownerCommitteeCandidateMapper.updateGroupIsNull(committeeCandidateGroupId);
        }
        return ownerCommitteeCandidateGroupMapper.deleteCommitteeCandidateGroupByIds(committeeCandidateGroupIds);
    }

    /**
     * 删除候选业主分组信息
     *
     * @param committeeCandidateGroupId 候选业主分组主键
     * @return 结果
     */
    @Override
    public int deleteById(Long committeeCandidateGroupId) {
        return ownerCommitteeCandidateGroupMapper.deleteCommitteeCandidateGroupById(committeeCandidateGroupId);
    }
}
