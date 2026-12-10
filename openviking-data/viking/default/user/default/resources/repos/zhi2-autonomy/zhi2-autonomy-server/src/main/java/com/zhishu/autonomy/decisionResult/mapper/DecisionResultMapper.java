package com.zhishu.autonomy.decisionResult.mapper;

import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import feign.Param;

import java.util.List;

/**
 * 决策结果Mapper接口
 *
 * @author zhishu
 * @date 2022-07-04
 */
public interface DecisionResultMapper {

    /**
     * 查询决策结果
     *
     * @param decisionResultId 决策结果主键
     * @return 决策结果
     */
    public DecisionResult selectTMfDecisionResultByResultId(Long decisionResultId);

    /**
     * 查询决策结果列表
     *
     * @param decisionResult 决策结果
     * @return 决策结果集合
     */
    public List<DecisionResult> selectTMfDecisionResultList(DecisionResult decisionResult);

    /**
     * 新增决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    public int insertTMfDecisionResult(DecisionResult decisionResult);

    /**
     * 修改决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    public int updateTMfDecisionResult(DecisionResult decisionResult);

    /**
     * 删除决策结果
     *
     * @param decisionResultId 决策结果主键
     * @return 结果
     */
    public int deleteTMfDecisionResultByResultId(Long decisionResultId);

    /**
     * 批量删除决策结果
     *
     * @param resultIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfDecisionResultByResultIds(Long[] resultIds);

    /**
     * 删除决策id下的结果数据
     */
    public int deleteTMfDecisionResultByDecisionId(@Param("decisionId") Long decisionId);
}
