package com.zhishu.autonomy.ownerCommitteeElection.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElectionDecision;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业委会选举申请Service接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeElectionService extends IService<OwnerCommitteeElection> {


    /**
     * 查询业委会选举申请列表
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 业委会选举申请集合
     */
    List<OwnerCommitteeElection> list(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 查询业委会选举申请
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 业委会选举申请
     */
    OwnerCommitteeElection getByCommitteeElectionId(Long committeeElectionId);

    /**
     * 新增业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    Long add(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 修改业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    int update(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 维护表决结果
     *
     * @param ownerCommitteeElection
     * @return
     */
    int updateByDecisionResult(OwnerCommitteeElection ownerCommitteeElection);

    /**
     * 批量删除业委会选举申请
     *
     * @param ownerApplyIds 需要删除的业委会选举申请主键集合
     * @return 结果
     */
    int deleteByIds(Long[] ownerApplyIds);

    /**
     * 删除业委会选举申请信息
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 结果
     */
    int deleteById(Long committeeElectionId);

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    void submit(SubmitInfoDto dto);

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    void approval(ApprovalInfoDto dto);

    /**
     * 创建表决
     *
     * @param dto
     * @return
     */
    Long decision(OwnerCommitteeElectionDecision dto);

    List<JSONObject> getOwnersData(int year);

    List<JSONObject> getSupervisoryData(int year);
}
