package com.zhishu.autonomy.decisionOptionGroup.service.impl;

import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionGroup.mapper.DecisionOptionGroupMapper;
import com.zhishu.autonomy.decisionOptionGroup.service.DecisionOptionGroupService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 选项分组Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionOptionGroupServiceImpl implements DecisionOptionGroupService {

    @Resource
    private DecisionOptionGroupMapper decisionOptionGroupMapper;

    @Resource
    private DecisionOptionMapper decisionOptionMapper;

    @Resource
    private DecisionMapper decisionMapper;

    /**
     * 查询选项分组
     *
     * @param decisionOptionGroupId 选项分组主键
     * @return 选项分组
     */
    @Override
    public DecisionOptionGroup getByDecisionOptionGroupId(Long decisionOptionGroupId) {
        return decisionOptionGroupMapper.selectTMfOptionGroupByOptionGroupId(decisionOptionGroupId);
    }

    /**
     * 查询选项分组列表
     *
     * @param decisionOptionGroup 选项分组
     * @return 选项分组
     */
    @Override
    public List<DecisionOptionGroup> list(DecisionOptionGroup decisionOptionGroup) {
        Long decisionId = decisionOptionGroup.getDecisionId();
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        Integer minOptionNum = decision.getMinOptionNum();
        Integer mixOptionNum = decision.getMixOptionNum();
        String decisionType = decision.getDecisionType();

        decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
        List<DecisionOptionGroup> decisionOptionGroups = decisionOptionGroupMapper.selectTMfOptionGroupList(decisionOptionGroup);
        if (decisionOptionGroups != null && decisionOptionGroups.size() > 0) {
            for (DecisionOptionGroup mfOptionGroup : decisionOptionGroups) {
                DecisionOption decisionOption = new DecisionOption();
                decisionOption.setTheState(DataConstants.TheState.VALID);
                decisionOption.setDecisionOptionGroupId(mfOptionGroup.getDecisionOptionGroupId());
                List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
                mfOptionGroup.setDecisionOptionApplyList(optionList);
                mfOptionGroup.setTotalOptionNum(optionList.size());
                mfOptionGroup.setMinOptionNum(minOptionNum);
                mfOptionGroup.setMixOptionNum(mixOptionNum);
            }
        }
        return decisionOptionGroups;
    }

    /**
     * 新增选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    @Override
    public int add(DecisionOptionGroup decisionOptionGroup) {
        decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
        decisionOptionGroup.setCreateUser(SecurityUtils.getUsername());
        decisionOptionGroup.setCreateTime(DateUtils.getNowDate());
        return decisionOptionGroupMapper.insertTMfOptionGroup(decisionOptionGroup);
    }

    /**
     * 修改选项分组
     *
     * @param decisionOptionGroup 选项分组
     * @return 结果
     */
    @Override
    public int update(DecisionOptionGroup decisionOptionGroup) {
        decisionOptionGroup.setUpdateUser(SecurityUtils.getUsername());
        decisionOptionGroup.setUpdateTime(DateUtils.getNowDate());
        return decisionOptionGroupMapper.updateTMfOptionGroup(decisionOptionGroup);
    }

    /**
     * 批量删除选项分组
     *
     * @param optionGroupIds 需要删除的选项分组主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionGroupIds(Long[] optionGroupIds) {
        return decisionOptionGroupMapper.deleteTMfOptionGroupByOptionGroupIds(optionGroupIds);
    }

    /**
     * 删除选项分组信息
     *
     * @param decisionOptionGroupId 选项分组主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionGroupId(Long decisionOptionGroupId) {
        return decisionOptionGroupMapper.deleteTMfOptionGroupByOptionGroupId(decisionOptionGroupId);
    }
}
