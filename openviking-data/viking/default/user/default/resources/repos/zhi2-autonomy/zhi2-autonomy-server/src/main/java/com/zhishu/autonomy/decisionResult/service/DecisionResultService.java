package com.zhishu.autonomy.decisionResult.service;

import com.zhishu.autonomy.decisionResult.domain.DecisionManageResultVo;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;

import java.util.List;

/**
 * 决策结果Service接口
 *
 * @author zhishu
 * @date 2022-07-04
 */
public interface DecisionResultService {

    /**
     * 查询决策结果
     *
     * @param resultId 决策结果主键
     * @return 决策结果
     */
    public DecisionResult getByDecisionResultId(Long resultId);

    /**
     * 查询决策结果列表
     *
     * @param decisionResult 决策结果
     * @return 决策结果集合
     */
    public List<DecisionResult> list(DecisionResult decisionResult);

    /**
     * 新增决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    public int add(DecisionResult decisionResult);

    /**
     * 修改决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    public int update(DecisionResult decisionResult);

    /**
     * 批量删除决策结果
     *
     * @param resultIds 需要删除的决策结果主键集合
     * @return 结果
     */
    public int deleteByDecisionResultIds(Long[] resultIds);

    /**
     * 删除决策结果信息
     *
     * @param resultId 决策结果主键
     * @return 结果
     */
    public int deleteByDecisionResultId(Long resultId);

    /**
     * 添加管理决策结果
     *
     * @param decisionManageResultVo
     */
    void addManageDecisionResult(DecisionManageResultVo decisionManageResultVo);

    void updateManageDecisionResult(DecisionManageResultVo decisionManageResultVo);
}
