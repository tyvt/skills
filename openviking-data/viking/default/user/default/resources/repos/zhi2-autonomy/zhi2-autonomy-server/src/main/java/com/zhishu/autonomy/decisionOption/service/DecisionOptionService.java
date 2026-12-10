package com.zhishu.autonomy.decisionOption.service;


import com.zhishu.autonomy.decisionOption.domain.DecisionOption;

import java.util.List;

/**
 * 表决项Service接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionOptionService {

    /**
     * 查询表决项
     *
     * @param optionId 表决项主键
     * @return 表决项
     */
    public DecisionOption getByDecisionOptionId(Long optionId);

    /**
     * 查询表决项列表
     *
     * @param decisionOption 表决项
     * @return 表决项集合
     */
    public List<DecisionOption> list(DecisionOption decisionOption);

    /**
     * 新增表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    public int add(DecisionOption decisionOption);

    /**
     * 新增表决项(处理附件上传问题)
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    public int insertByFile(DecisionOption decisionOption);

    /**
     * 修改表决项
     *
     * @param decisionOption 表决项
     * @return 结果
     */
    public int update(DecisionOption decisionOption);

    /**
     * 批量删除表决项
     *
     * @param optionIds 需要删除的表决项主键集合
     * @return 结果
     */
    public int deleteByDecisionOptionIds(Long[] optionIds);

    /**
     * 删除表决项信息
     *
     * @param optionId 表决项主键
     * @return 结果
     */
    public int deleteByDecisionOptionId(Long optionId);
}
