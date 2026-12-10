package com.zhishu.autonomy.ownerCommitteeCandidate.mapper;

import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 候选业主Mapper接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeCandidateMapper {

    /**
     * 查询候选业主
     *
     * @param committeeCandidateId 候选业主主键
     * @return 候选业主
     */
    OwnerCommitteeCandidate selectCommitteeCandidateById(Long committeeCandidateId);

    /**
     * 查询候选业主列表
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 候选业主集合
     */
    List<OwnerCommitteeCandidate> selectCommitteeCandidateList(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 查询候选业主列表
     *
     * @param candidateConfirmId 候选业主
     * @return 候选业主集合
     */
    List<OwnerCommitteeCandidate> selectListByCandidateConfirmId(Long candidateConfirmId);

    /**
     * 查询候选业主列表
     *
     * @param candidateConfirmIds 候选业主
     * @return 候选业主集合
     */
    List<OwnerCommitteeCandidate> selectListByCandidateConfirmIds(List<Long> candidateConfirmIds);

    /**
     * 查询候选业主列表
     *
     * @param candidateConfirmId 候选确认
     * @return 候选业主集合
     */
    List<OwnerCommitteeCandidate> selectByCandidateConfirmId(@Param("confirmId") Long candidateConfirmId);

    /**
     * 新增候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    int insertCommitteeCandidate(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 新增候选业主
     *
     * @param list 候选业主
     * @return 结果
     */
    int batchInsertCommitteeCandidate(List<OwnerCommitteeCandidate> list);

    /**
     * 新增候选业主
     *
     * @param list 候选业主
     * @return 结果
     */
    int batchUpdateCommitteeCandidate(List<OwnerCommitteeCandidate> list);

    /**
     * 修改候选业主
     *
     * @param ownerCommitteeCandidate 候选业主
     * @return 结果
     */
    int updateCommitteeCandidate(OwnerCommitteeCandidate ownerCommitteeCandidate);

    /**
     * 删除候选业主
     *
     * @param committeeCandidateId 候选业主主键
     * @return 结果
     */
    int deleteCommitteeCandidateById(Long committeeCandidateId);

    /**
     * 删除候选业主
     *
     * @param committeeElectionId 业主申请主键
     * @return 结果
     */
    int deleteCommitteeCandidateByCommitteeElectionId(Long committeeElectionId);

    /**
     * 批量删除候选业主
     *
     * @param optionApplyIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCommitteeCandidateByIds(Long[] optionApplyIds);


    /**
     * 修改选项的分组为空
     *
     * @param committeeCandidateGroupId
     * @return
     */
    int updateGroupIsNull(Long committeeCandidateGroupId);

    /**
     * 过滤同一身份证只能添加一个候选业主
     *
     * @param ownerCommitteeCandidate
     * @return
     */
    int selectCountByCommitteeCandidate(OwnerCommitteeCandidate ownerCommitteeCandidate);


    int updateOptionByCommitteeCandidateId(OwnerCommitteeCandidate ownerCommitteeCandidate);

    int deleteByCandidateConfirmIdAndApplyIds(@Param("candidateConfirmId") Long candidateConfirmId, @Param("candidateApplyIds") List<Long> candidateApplyIds);
}
