package com.zhishu.autonomy.decisionResult.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionResult.domain.DecisionManageResultVo;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import com.zhishu.autonomy.decisionResult.mapper.DecisionResultMapper;
import com.zhishu.autonomy.decisionResult.service.DecisionResultService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 决策结果Service业务层处理
 *
 * @author zhishu
 * @date 2022-07-04
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionResultServiceImpl implements DecisionResultService {

    @Resource
    private DecisionResultMapper decisionResultMapper;

    @Resource
    private DecisionManageMapper decisionManageMapper;

    /**
     * 查询决策结果
     *
     * @param resultId 决策结果主键
     * @return 决策结果
     */
    @Override
    public DecisionResult getByDecisionResultId(Long resultId) {
        return decisionResultMapper.selectTMfDecisionResultByResultId(resultId);
    }

    /**
     * 查询决策结果列表
     *
     * @param decisionResult 决策结果
     * @return 决策结果
     */
    @Override
    public List<DecisionResult> list(DecisionResult decisionResult) {
        decisionResult.setTheState(DataConstants.TheState.VALID);
        return decisionResultMapper.selectTMfDecisionResultList(decisionResult);
    }

    /**
     * 新增决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    @Override
    public int add(DecisionResult decisionResult) {
        decisionResult.setTheState(DataConstants.TheState.VALID);
        decisionResult.setCreateUser(SecurityUtils.getUsername());
        decisionResult.setCreateTime(DateUtils.getNowDate());
        return decisionResultMapper.insertTMfDecisionResult(decisionResult);
    }

    /**
     * 修改决策结果
     *
     * @param decisionResult 决策结果
     * @return 结果
     */
    @Override
    public int update(DecisionResult decisionResult) {
        decisionResult.setUpdateUser(SecurityUtils.getUsername());
        decisionResult.setUpdateTime(DateUtils.getNowDate());
        return decisionResultMapper.updateTMfDecisionResult(decisionResult);
    }

    /**
     * 批量删除决策结果
     *
     * @param resultIds 需要删除的决策结果主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionResultIds(Long[] resultIds) {
        return decisionResultMapper.deleteTMfDecisionResultByResultIds(resultIds);
    }

    /**
     * 删除决策结果信息
     *
     * @param resultId 决策结果主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionResultId(Long resultId) {
        return decisionResultMapper.deleteTMfDecisionResultByResultId(resultId);
    }

    @Override
    public void addManageDecisionResult(DecisionManageResultVo decisionManageResultVo) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageResultVo.getDecisionManageId());

        if (ObjectUtil.isNull(decisionManage)) {
            throw new ServiceException("决策不存在");
        }
        List<DecisionResult> decisionResults = decisionManageResultVo.getDecisionResults();
        if (CollUtil.isEmpty(decisionResults)) {
            throw new ServiceException("议题结果信息为空！");
        }
        for (DecisionResult decisionResult : decisionResults) {
            this.add(decisionResult);
        }
    }

    @Override
    public void updateManageDecisionResult(DecisionManageResultVo decisionManageResultVo) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageResultVo.getDecisionManageId());

        if (ObjectUtil.isNull(decisionManage)) {
            throw new ServiceException("决策不存在");
        }
        List<DecisionResult> decisionResults = decisionManageResultVo.getDecisionResults();
        if (CollUtil.isEmpty(decisionResults)) {
            throw new ServiceException("议题结果信息为空！");
        }
        for (DecisionResult decisionResult : decisionResults) {
            this.update(decisionResult);
        }
    }
}
