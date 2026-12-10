package com.zhishu.autonomy.decisionPlayer.service.impl;

import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionPlayer.service.DecisionPlayerService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 决策需参与人Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionPlayerServiceImpl implements DecisionPlayerService {

    @Resource
    private DecisionPlayerMapper decisionPlayerMapper;

    /**
     * 查询决策需参与人
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 决策需参与人
     */
    @Override
    public DecisionPlayer getByDecisionPlayerId(Long decisionPlayerId) {
        return decisionPlayerMapper.selectTMfDecisionPlayerByDecisionPlayerId(decisionPlayerId);
    }

    /**
     * 查询决策需参与人列表
     *
     * @param decisionPlayer 决策需参与人
     * @return 决策需参与人
     */
    @Override
    public List<DecisionPlayer> list(DecisionPlayer decisionPlayer) {
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        return decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer);
    }

    @Override
    public List<DecisionPlayer> listByIdNumberAndDecisionId(String idNumber, Long decisionId) {
        DecisionPlayer decisionPlayer = new DecisionPlayer();
        decisionPlayer.setIdNumber(idNumber);
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        decisionPlayer.setDecisionId(decisionId);
        return decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer);
    }

    /**
     * 新增决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    @Override
    public int add(DecisionPlayer decisionPlayer) {
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        decisionPlayer.setCreateUser(SecurityUtils.getUsername());
        decisionPlayer.setCreateTime(DateUtils.getNowDate());
        return decisionPlayerMapper.insertTMfDecisionPlayer(decisionPlayer);
    }

    /**
     * 修改决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    @Override
    public int update(DecisionPlayer decisionPlayer) {
        decisionPlayer.setUpdateUser(SecurityUtils.getUsername());
        decisionPlayer.setUpdateTime(DateUtils.getNowDate());
        return decisionPlayerMapper.updateTMfDecisionPlayer(decisionPlayer);
    }

    /**
     * 批量删除决策需参与人
     *
     * @param decisionPlayerIds 需要删除的决策需参与人主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionPlayerIds(Long[] decisionPlayerIds) {
        return decisionPlayerMapper.deleteTMfDecisionPlayerByDecisionPlayerIds(decisionPlayerIds);
    }

    /**
     * 删除决策需参与人信息
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionPlayerId(Long decisionPlayerId) {
        return decisionPlayerMapper.deleteTMfDecisionPlayerByDecisionPlayerId(decisionPlayerId);
    }
}
