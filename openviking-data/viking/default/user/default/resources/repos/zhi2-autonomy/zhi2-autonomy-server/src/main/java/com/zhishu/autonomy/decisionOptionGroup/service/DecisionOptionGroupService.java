package com.zhishu.autonomy.decisionOptionGroup.service;

import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;

import java.util.List;

/**
 * 选项分组Service接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionOptionGroupService {

    /**
     * 查询选项分组
     *
     * @param optionGroupId 选项分组主键
     * @return 选项分组
     */
    public DecisionOptionGroup getByDecisionOptionGroupId(Long optionGroupId);

    /**
     * 查询选项分组列表
     *
     * @param decisionOptionGroup 选项分组
     * @return 选项分组集合
     */
    public List<DecisionOptionGroup> list(DecisionOptionGroup decisionOptionGroup);

    /**
     * 新增选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    public int add(DecisionOptionGroup decisionOptionGroup);

    /**
     * 修改选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    public int update(DecisionOptionGroup decisionOptionGroup);

    /**
     * 批量删除选项分组
     *
     * @param optionGroupIds 需要删除的选项分组主键集合
     * @return 结果
     */
    public int deleteByDecisionOptionGroupIds(Long[] optionGroupIds);

    /**
     * 删除选项分组信息
     *
     * @param optionGroupId 选项分组主键
     * @return 结果
     */
    public int deleteByDecisionOptionGroupId(Long optionGroupId);
}
