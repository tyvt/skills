package com.zhishu.autonomy.decisionSortWeight.service;

import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;

import java.util.List;

/**
 * 排序权重Service接口
 *
 * @author zhishu
 * @date 2022-08-25
 */
public interface DecisionSortWeightService {

    /**
     * 查询排序权重
     *
     * @param sortWeightId 排序权重主键
     * @return 排序权重
     */
    public DecisionSortWeight getByDecisionSortWeightId(Long sortWeightId);

    /**
     * 查询排序权重列表
     *
     * @param decisionSortWeight 排序权重
     * @return 排序权重集合
     */
    public List<DecisionSortWeight> list(DecisionSortWeight decisionSortWeight);

    /**
     * 新增排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    public int add(DecisionSortWeight decisionSortWeight);

    /**
     * 修改排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    public int update(DecisionSortWeight decisionSortWeight);

    /**
     * 批量删除排序权重
     *
     * @param sortWeightIds 需要删除的排序权重主键集合
     * @return 结果
     */
    public int deleteByDecisionSortWeightIds(Long[] sortWeightIds);

    /**
     * 删除排序权重信息
     *
     * @param sortWeightId 排序权重主键
     * @return 结果
     */
    public int deleteByDecisionSortWeightId(Long sortWeightId);
}
