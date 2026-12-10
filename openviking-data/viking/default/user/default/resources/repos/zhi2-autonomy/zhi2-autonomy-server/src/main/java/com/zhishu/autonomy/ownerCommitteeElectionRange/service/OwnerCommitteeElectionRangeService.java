package com.zhishu.autonomy.ownerCommitteeElectionRange.service;

import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRange;
import com.zhishu.property.api.house.domain.BuildingFloor;
import com.zhishu.property.api.house.domain.HouseVo;

import java.util.List;

/**
 * 业委会决策户室范围Service接口
 *
 * @author zhishu
 * @date 2022-07-21
 */
public interface OwnerCommitteeElectionRangeService {

    /**
     * 查询业委会决策户室范围列表
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 业委会决策户室范围集合
     */
    List<OwnerCommitteeElectionRange> list(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 根据
     * @param ownerCommitteeElectionRange
     * @return
     */
    List<OwnerCommitteeElectionRange> listByIdOrBuildingIdOrUnitId(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 查询申请户室
     *
     * @param committeeElectionId 申请主键
     * @return 申请户室
     */
    List<BuildingFloor> listBuildingFloorById(Long committeeElectionId);

    /**
     * 根据houseVo获取list
     * @param ownerCommitteeElection
     * @param houseVos
     * @return
     */
    List<OwnerCommitteeElectionRange> listByHouseVo(OwnerCommitteeElection ownerCommitteeElection, List<HouseVo> houseVos);

    /**
     * 查询业委会决策户室范围
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 业委会决策户室范围
     */
    OwnerCommitteeElectionRange getByCommitteeElectionRangeId(Long committeeElectionRangeId);

    /**
     * 新增业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    int add(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 修改业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    int update(OwnerCommitteeElectionRange ownerCommitteeElectionRange);

    /**
     * 批量删除业委会决策户室范围
     *
     * @param decisionRangeIds 需要删除的业委会决策户室范围主键集合
     * @return 结果
     */
    int deleteByIds(Long[] decisionRangeIds);

    /**
     * 删除业委会决策户室范围信息
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 结果
     */
    int deleteById(Long committeeElectionRangeId);
}
