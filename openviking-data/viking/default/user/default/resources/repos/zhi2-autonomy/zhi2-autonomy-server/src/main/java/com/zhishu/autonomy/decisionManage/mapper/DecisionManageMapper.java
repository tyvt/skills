package com.zhishu.autonomy.decisionManage.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 业主决策主表Mapper接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionManageMapper extends MPJBaseMapper<DecisionManageEntity> {

    /**
     * 查询业主决策管理(多议题)表
     *
     * @param decisionManageId 业主决策管理(多议题)表主键
     * @return 业主决策管理(多议题)表
     */
    DecisionManage selectTMfOwnerDecisionManageByDecisionManageId(Long decisionManageId);

    /**
     * 查询业主决策管理(多议题)表列表
     *
     * @param decisionManage 业主决策管理(多议题)表
     * @return 业主决策管理(多议题)表集合
     */
    List<DecisionManage> selectDecisionManageList(DecisionManage decisionManage);

    DecisionManage selectTmfOwnerDecisionByDecisionCode(String decisionCode);

    /**
     * 新增业主决策管理(多议题)表
     *
     * @param decisionManage 业主决策管理(多议题)表
     * @return 结果
     */
    int insertTMfOwnerDecision(DecisionManage decisionManage);

    /**
     * 修改业主决策管理(多议题)表
     *
     * @param decisionManage 业主决策管理(多议题)表
     * @return 结果
     */
    int updateDecisionManage(DecisionManage decisionManage);

    /**
     * 删除业主决策管理(多议题)表
     *
     * @param decisionManageId 业主决策管理(多议题)表主键
     * @return 结果
     */
    int deleteTMfOwnerDecisionByDecisionId(Long decisionManageId);

    /**
     * 批量删除业主决策管理(多议题)表
     *
     * @param decisionManageIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTMfOwnerDecisionByDecisionIds(@Param("list") List<Long> decisionManageIds);

    /**
     * 批量更新
     */
    int batchUpdateObject(List<DecisionManage> list);


    int selectCount(@Param("decisionType") String decisionType, @Param("relBusinessType") String relBusinessType, @Param("relBusiness") Long relBusiness);

    int updatePublicityIdIsNull(Long decisionManageId);

    /**
     * 查询表决预警
     *
     * @param decisionEndTime 表决结束时间
     * @return 表决列表
     */
    List<DecisionManage> selectListByDecisionEndTime(Date decisionEndTime);

    long selectSerialNumber();
}
