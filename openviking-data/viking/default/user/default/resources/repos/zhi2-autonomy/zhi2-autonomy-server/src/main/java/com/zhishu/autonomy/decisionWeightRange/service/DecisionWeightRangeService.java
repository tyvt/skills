package com.zhishu.autonomy.decisionWeightRange.service;

import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;

import java.util.List;

/**
 * 决策权数范围Service接口
 *
 * @author zhishu
 * @date 2022-06-28
 */
public interface DecisionWeightRangeService {

    /**
     * 查询决策权数范围
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 决策权数范围
     */
    public DecisionWeightRange getByDecisionWeightId(Long decisionWeightId);

    /**
     * 查询决策权数范围列表
     *
     * @param decisionWeightRange 决策权数范围
     * @return 决策权数范围集合
     */
    public List<DecisionWeightRange> list(DecisionWeightRange decisionWeightRange);

    /**
     * 新增决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    public int add(DecisionWeightRange decisionWeightRange);

    /**
     * 修改决策权数范围
     *
     * @param decisionWeightRange 决策权数范围
     * @return 结果
     */
    public int update(DecisionWeightRange decisionWeightRange);

    /**
     * 批量删除决策权数范围
     *
     * @param decisionWeightIds 需要删除的决策权数范围主键集合
     * @return 结果
     */
    public int deleteByDecisionWeightIds(Long[] decisionWeightIds);

    /**
     * 删除决策权数范围信息
     *
     * @param decisionWeightId 决策权数范围主键
     * @return 结果
     */
    public int deleteByDecisionWeightId(Long decisionWeightId);

    /**
     * 初始化权数范围
     */
    public void initialize(Long decisionId) throws Exception;
}
