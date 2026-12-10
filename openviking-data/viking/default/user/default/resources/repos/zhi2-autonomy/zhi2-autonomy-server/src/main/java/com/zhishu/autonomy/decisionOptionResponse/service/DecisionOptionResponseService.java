package com.zhishu.autonomy.decisionOptionResponse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;

import java.util.List;

/**
 * 决项决策Service接口
 *
 * @author zhishu
 * @date 2022-06-27
 */
public interface DecisionOptionResponseService extends IService<DecisionOptionResponse> {

    /**
     * 查询决项决策
     *
     * @param optionDecisionId 决项决策主键
     * @return 决项决策
     */
    public DecisionOptionResponse getByDecisionOptionResponseId(Long optionDecisionId);

    /**
     * 查询决项决策列表
     *
     * @param decisionOptionResponse 决项决策
     * @return 决项决策集合
     */
    public List<DecisionOptionResponse> list(DecisionOptionResponse decisionOptionResponse);

    /**
     * 新增决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    public int add(DecisionOptionResponse decisionOptionResponse);

    /**
     * 修改决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    public int update(DecisionOptionResponse decisionOptionResponse);

    /**
     * 批量删除决项决策
     *
     * @param optionDecisionIds 需要删除的决项决策主键集合
     * @return 结果
     */
    public int deleteByDecisionOptionResponseIds(Long[] optionDecisionIds);

    /**
     * 删除决项决策信息
     *
     * @param optionDecisionId 决项决策主键
     * @return 结果
     */
    public int deleteByDecisionOptionResponseId(Long optionDecisionId);
}
