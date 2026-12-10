package com.zhishu.autonomy.decisionSortWeight.service.impl;

import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.mapper.DecisionSortWeightMapper;
import com.zhishu.autonomy.decisionSortWeight.service.DecisionSortWeightService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 排序权重Service业务层处理
 *
 * @author zhishu
 * @date 2022-08-25
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionSortWeightServiceImpl implements DecisionSortWeightService {

    @Resource
    private DecisionSortWeightMapper decisionSortWeightMapper;

    /**
     * 查询排序权重
     *
     * @param decisionSortWeightId 排序权重主键
     * @return 排序权重
     */
    @Override
    public DecisionSortWeight getByDecisionSortWeightId(Long decisionSortWeightId) {
        return decisionSortWeightMapper.selectTMfSortWeightBySortWeightId(decisionSortWeightId);
    }

    /**
     * 查询排序权重列表
     *
     * @param decisionSortWeight 排序权重
     * @return 排序权重
     */
    @Override
    public List<DecisionSortWeight> list(DecisionSortWeight decisionSortWeight) {
        decisionSortWeight.setTheState(DataConstants.TheState.VALID);
        return decisionSortWeightMapper.selectTMfSortWeightList(decisionSortWeight);
    }

    /**
     * 新增排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    @Override
    public int add(DecisionSortWeight decisionSortWeight) {
        decisionSortWeight.setTheState(DataConstants.TheState.VALID);
        decisionSortWeight.setCreateUser(SecurityUtils.getUsername());
        decisionSortWeight.setCreateTime(DateUtils.getNowDate());
        return decisionSortWeightMapper.insertTMfSortWeight(decisionSortWeight);
    }

    /**
     * 修改排序权重
     *
     * @param decisionSortWeight 排序权重
     * @return 结果
     */
    @Override
    public int update(DecisionSortWeight decisionSortWeight) {
        decisionSortWeight.setUpdateUser(SecurityUtils.getUsername());
        decisionSortWeight.setUpdateTime(DateUtils.getNowDate());
        return decisionSortWeightMapper.updateTMfSortWeight(decisionSortWeight);
    }

    /**
     * 批量删除排序权重
     *
     * @param sortWeightIds 需要删除的排序权重主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionSortWeightIds(Long[] sortWeightIds) {
        return decisionSortWeightMapper.deleteTMfSortWeightBySortWeightIds(sortWeightIds);
    }

    /**
     * 删除排序权重信息
     *
     * @param decisionSortWeightId 排序权重主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionSortWeightId(Long decisionSortWeightId) {
        return decisionSortWeightMapper.deleteTMfSortWeightBySortWeightId(decisionSortWeightId);
    }
}
