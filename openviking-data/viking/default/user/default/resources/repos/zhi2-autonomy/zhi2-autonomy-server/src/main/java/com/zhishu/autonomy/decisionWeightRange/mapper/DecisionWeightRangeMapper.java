package com.zhishu.autonomy.decisionWeightRange.mapper;

import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;

import java.util.List;

/**
 * 决策权数范围Mapper接口
 *
 * @author zhishu
 * @date 2022-06-28
 */
public interface DecisionWeightRangeMapper {

    /**
     * 查询决策权数范围
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 决策权数范围
     */
    public DecisionWeightRange selectTMfDecisionWeightRangeByDecisionWeight(Long decisionWeightId);

    /**
     * 查询决策权数范围列表
     *
     * @param decisionWeightRange 决策权数范围
     * @return 决策权数范围集合
     */
    public List<DecisionWeightRange> selectTMfDecisionWeightRangeList(DecisionWeightRange decisionWeightRange);

    /**
     * 新增决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    public int insertTMfDecisionWeightRange(DecisionWeightRange decisionWeightRange);

    /**
     * 修改决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    public int updateTMfDecisionWeightRange(DecisionWeightRange decisionWeightRange);

    /**
     * 删除决策权数范围
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 结果
     */
    public int deleteTMfDecisionWeightRangeByDecisionWeight(Long decisionWeightId);

    /**
     * 批量删除决策权数范围
     *
     * @param decisionWeights 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfDecisionWeightRangeByDecisionWeights(Long[] decisionWeights);

    /**
     * 批量写入
     */
    public int batchInsertObject(List<DecisionWeightRange> list);


    public int batchUpdateObject(List<DecisionWeightRange> list);


    public int selectCountByDecisionId(Long decisionId);


    public int deleteByDecisionId(Long decisionId);

    public List<DecisionWeightRange> queryWeightRangByDecisId(DecisionWeightRange decisionWeightRange);

    public List<Long> selectTMfDecisionWeightRangeIdList(DecisionWeightRange decisionWeightRange);

}
