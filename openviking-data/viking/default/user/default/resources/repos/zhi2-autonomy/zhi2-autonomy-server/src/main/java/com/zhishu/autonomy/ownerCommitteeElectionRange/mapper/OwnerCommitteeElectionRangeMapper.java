package com.zhishu.autonomy.ownerCommitteeElectionRange.mapper;

import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRange;

import java.math.BigDecimal;
import java.util.List;

/**
 * 业委会决策户室范围Mapper接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeElectionRangeMapper {

    /**
     * 查询业委会决策户室范围
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 业委会决策户室范围
     */
    OwnerCommitteeElectionRange selectCommitteeElectionRangeByDecisionRangeId(Long committeeElectionRangeId);

    /**
     * 查询业委会决策户室范围列表
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 业委会决策户室范围集合
     */
    List<OwnerCommitteeElectionRange> selectCommitteeElectionRangeList(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 新增业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    int insertCommitteeElectionRange(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 修改业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    int updateCommitteeElectionRange(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 删除业委会决策户室范围
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 结果
     */
    int deleteCommitteeElectionRangeByDecisionRangeId(Long committeeElectionRangeId);

    /**
     * 删除业委会决策户室范围
     *
     * @param committeeElectionId 业委会决策户室范围主键
     * @return 结果
     */
    int deleteCommitteeElectionRangeByOwnerApplyId(Long committeeElectionId);

    /**
     * 批量删除业委会决策户室范围
     *
     * @param decisionRangeIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCommitteeElectionRangeByDecisionRangeIds(Long[] decisionRangeIds);

    /**
     * 批量新增
     * @param list
     * @return
     */
    int batchInsertObject(List<OwnerCommitteeElectionRange> list);

    /**
     * count
     * @param committeeElectionId
     * @return
     */
    Long selectCountByOwnerApplyId(Long committeeElectionId);

    /**
     * 建筑面积求和
     * @param committeeElectionId
     * @return
     */
    BigDecimal selectSumAreaByOwnerApplyId(Long committeeElectionId);
}
