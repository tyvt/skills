package com.zhishu.autonomy.decision.mapper;

import com.github.yulichang.base.MPJBaseMapper;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 业主决策主表Mapper接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionMapper extends MPJBaseMapper<DecisionEntity> {

    /**
     * 查询业主决策主表
     *
     * @param decisionId 业主决策主表主键
     * @return 业主决策主表
     */
    public Decision selectTMfOwnerDecisionByDecisionId(Long decisionId);

    public Decision selectTmfOwnerDecisionByDecisionCode(String decisionCode);

    /**
     * 查询业主决策主表列表
     *
     * @param decision 业主决策主表
     * @return 业主决策主表集合
     */
    public List<Decision> selectTMfOwnerDecisionList(Decision decision);

    /**
     * 新增业主决策主表
     *
     * @param decision 业主决策主表
     * @return 结果
     */
    public int insertTMfOwnerDecision(Decision decision);

    /**
     * 修改业主决策主表
     *
     * @param decision 业主决策主表
     * @return 结果
     */
    public int updateTMfOwnerDecision(Decision decision);

    /**
     * 删除业主决策主表
     *
     * @param decisionId 业主决策主表主键
     * @return 结果
     */
    public int deleteTMfOwnerDecisionByDecisionId(Long decisionId);

    /**
     * 批量删除业主决策主表
     *
     * @param decisionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfOwnerDecisionByDecisionIds(Long[] decisionIds);

    /**
     * 批量更新
     */
    int batchUpdateObject(List<Decision> list);


    int selectCount(@Param("decisionType") String decisionType, @Param("relBusinessType") String relBusinessType, @Param("relBusiness") Long relBusiness);

    public int updatePublicityIdIsNull(Long decisionId);

    /**
     * 查询表决预警
     *
     * @param decisionEndTime 表决结束时间
     * @return 表决列表
     */
    List<Decision> selectListByDecisionEndTime(Date decisionEndTime);

    long selectSerialNumber();

    //=============== 多议题扩展 ==============

    void deleteTMfOwnerDecisionByDecisionManageIds(Long[] decisionManageIds);

    List<Decision> selectByDecisionManageId(@Param("decisionManageId") Long decisionManageId);

    void updateHouseInfo(Decision tMfOwnerDecision);

    int countByBizState(@Param("decisionIds") Long[] decisionIds, @Param("bizState") String finished);

    List<Decision> selectListByDecisionIds(@Param("decisionIds") Long[] decisionIds);

    List<Long> selectManageIdsByFilter(@Param("resultList") List<String> resultList);
}
