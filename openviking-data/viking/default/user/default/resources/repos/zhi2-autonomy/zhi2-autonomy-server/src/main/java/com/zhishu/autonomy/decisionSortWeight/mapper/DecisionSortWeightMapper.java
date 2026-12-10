package com.zhishu.autonomy.decisionSortWeight.mapper;

import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;

import java.util.List;

/**
 * 排序权重Mapper接口
 *
 * @author zhishu
 * @date 2022-08-25
 */
public interface DecisionSortWeightMapper {

    /**
     * 查询排序权重
     *
     * @param decisionSortWeightId 排序权重主键
     * @return 排序权重
     */
    public DecisionSortWeight selectTMfSortWeightBySortWeightId(Long decisionSortWeightId);

    /**
     * 查询排序权重列表
     *
     * @param decisionSortWeight 排序权重
     * @return 排序权重集合
     */
    public List<DecisionSortWeight> selectTMfSortWeightList(DecisionSortWeight decisionSortWeight);

    /**
     * 新增排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    public int insertTMfSortWeight(DecisionSortWeight decisionSortWeight);

    /**
     * 修改排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    public int updateTMfSortWeight(DecisionSortWeight decisionSortWeight);

    /**
     * 删除排序权重
     *
     * @param decisionSortWeightId 排序权重主键
     * @return 结果
     */
    public int deleteTMfSortWeightBySortWeightId(Long decisionSortWeightId);

    /**
     * 批量删除排序权重
     *
     * @param sortWeightIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfSortWeightBySortWeightIds(Long[] sortWeightIds);
}
