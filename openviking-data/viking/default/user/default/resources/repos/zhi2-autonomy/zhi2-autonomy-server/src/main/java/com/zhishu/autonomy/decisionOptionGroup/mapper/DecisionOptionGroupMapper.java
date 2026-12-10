package com.zhishu.autonomy.decisionOptionGroup.mapper;

import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;

import java.util.List;

/**
 * 选项分组Mapper接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionOptionGroupMapper {

    /**
     * 查询选项分组
     *
     * @param decisionOptionGroupId 选项分组主键
     * @return 选项分组
     */
    public DecisionOptionGroup selectTMfOptionGroupByOptionGroupId(Long decisionOptionGroupId);

    /**
     * 查询选项分组列表
     *
     * @param decisionOptionGroup 选项分组
     * @return 选项分组集合
     */
    public List<DecisionOptionGroup> selectTMfOptionGroupList(DecisionOptionGroup decisionOptionGroup);

    /**
     * 新增选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    public int insertTMfOptionGroup(DecisionOptionGroup decisionOptionGroup);

    /**
     * 修改选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    public int updateTMfOptionGroup(DecisionOptionGroup decisionOptionGroup);

    /**
     * 删除选项分组
     *
     * @param decisionOptionGroupId 选项分组主键
     * @return 结果
     */
    public int deleteTMfOptionGroupByOptionGroupId(Long decisionOptionGroupId);

    /**
     * 批量删除选项分组
     *
     * @param optionGroupIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfOptionGroupByOptionGroupIds(Long[] optionGroupIds);
}
