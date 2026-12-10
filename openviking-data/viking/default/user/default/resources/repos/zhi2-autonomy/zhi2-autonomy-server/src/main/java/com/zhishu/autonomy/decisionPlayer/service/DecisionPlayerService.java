package com.zhishu.autonomy.decisionPlayer.service;

import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;

import java.util.List;

/**
 * 决策需参与人Service接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionPlayerService {

    /**
     * 查询决策需参与人
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 决策需参与人
     */
    public DecisionPlayer getByDecisionPlayerId(Long decisionPlayerId);

    /**
     * 查询决策需参与人列表
     *
     * @param decisionPlayer 决策需参与人
     * @return 决策需参与人集合
     */
    public List<DecisionPlayer> list(DecisionPlayer decisionPlayer);

    List<DecisionPlayer> listByIdNumberAndDecisionId(String idNumber, Long decisionId);

    /**
     * 新增决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    public int add(DecisionPlayer decisionPlayer);

    /**
     * 修改决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    public int update(DecisionPlayer decisionPlayer);

    /**
     * 批量删除决策需参与人
     *
     * @param decisionPlayerIds 需要删除的决策需参与人主键集合
     * @return 结果
     */
    public int deleteByDecisionPlayerIds(Long[] decisionPlayerIds);

    /**
     * 删除决策需参与人信息
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 结果
     */
    public int deleteByDecisionPlayerId(Long decisionPlayerId);
}
