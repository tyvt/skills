package com.zhishu.autonomy.ownerCommitteeCandidate.service;

import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateElectionDefeatDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateSetAsMemberDto;

import java.util.List;

/**
 * 候选业主Service接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeCandidateService {


    /**
     * 查询候选业主列表
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 候选业主集合
     */
    List<OwnerCommitteeCandidate> list(OwnerCommitteeCandidate ownerCommitteeCandidate);


    List<OwnerCommitteeCandidate> listByIdNumbers(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 根据确认单id查询列表
     * @param candidateConfirmId
     * @return
     */
    List<OwnerCommitteeCandidate> listByCandidateConfirmId(Long candidateConfirmId);

    /**
     * 根据确认单id列表查询列表
     * @param candidateConfirmId
     * @return
     */
    List<OwnerCommitteeCandidate> listByCandidateConfirmIds(List<Long> candidateConfirmId);

    /**
     * 查询未选举成功的候选人列表
     * @param ownerCommitteeElectionId
     * @return
     */
    List<OwnerCommitteeCandidateElectionDefeatDto> listElectionDefeat(Long ownerCommitteeElectionId);

    /**
     * 查询候选业主
     *
     * @param committeeCandidateId 候选业主主键
     * @return 候选业主
     */
    OwnerCommitteeCandidate getByCommitteeCandidateId(Long committeeCandidateId);

    /**
     * 新增候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    int add(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 从候选征集批量新增
     * @param dto
     */
    void addByApply(OwnerCandidateConfirmApplyDto dto);

    /**
     * 修改候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    int update(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 批量删除候选业主
     *
     * @param committeeCandidateIds 需要删除的候选业主主键集合
     * @return 结果
     */
    int deleteByIds(Long[] committeeCandidateIds);

    /**
     * 删除候选业主信息
     *
     * @param committeeCandidateId 候选业主主键
     * @return 结果
     */
    int deleteById(Long committeeCandidateId);

    /**
     * 根据征集确认单删除
     * @param deleteApplyDto
     */
    void deleteByApply(OwnerCandidateConfirmApplyDto deleteApplyDto);

    /**
     * 设置为委员
     * @param ownerCommitteeCandidateSetAsMemberDto
     * @return
     */
    Boolean updatePersonnelTypeById(OwnerCommitteeCandidateSetAsMemberDto ownerCommitteeCandidateSetAsMemberDto);
}
