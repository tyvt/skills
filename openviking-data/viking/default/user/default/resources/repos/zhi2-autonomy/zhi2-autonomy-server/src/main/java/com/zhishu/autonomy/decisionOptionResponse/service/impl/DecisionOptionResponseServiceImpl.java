package com.zhishu.autonomy.decisionOptionResponse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.mapper.DecisionOptionResponseMapper;
import com.zhishu.autonomy.decisionOptionResponse.service.DecisionOptionResponseService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 决项决策Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-27
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionOptionResponseServiceImpl extends ServiceImpl<DecisionOptionResponseMapper, DecisionOptionResponse> implements DecisionOptionResponseService {
    @Resource
    private DecisionOptionResponseMapper decisionOptionResponseMapper;

    /**
     * 查询决项决策
     *
     * @param optionDecisionId 决项决策主键
     * @return 决项决策
     */
    @Override
    public DecisionOptionResponse getByDecisionOptionResponseId(Long optionDecisionId) {
        return decisionOptionResponseMapper.selectTMfOptionDecisionByOptionDecisionId(optionDecisionId);
    }

    /**
     * 查询决项决策列表
     *
     * @param decisionOptionResponse 决项决策
     * @return 决项决策
     */
    @Override
    public List<DecisionOptionResponse> list(DecisionOptionResponse decisionOptionResponse) {
        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
        return decisionOptionResponseMapper.selectTMfOptionDecisionList(decisionOptionResponse);
    }

    /**
     * 新增决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    @Override
    public int add(DecisionOptionResponse decisionOptionResponse) {
        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
        decisionOptionResponse.setCreateUser(SecurityUtils.getUsername());
        decisionOptionResponse.setCreateTime(DateUtils.getNowDate());
        return decisionOptionResponseMapper.insertTMfOptionDecision(decisionOptionResponse);
    }

    /**
     * 修改决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    @Override
    public int update(DecisionOptionResponse decisionOptionResponse) {
        decisionOptionResponse.setUpdateUser(SecurityUtils.getUsername());
        decisionOptionResponse.setUpdateTime(DateUtils.getNowDate());
        return decisionOptionResponseMapper.updateTMfOptionDecision(decisionOptionResponse);
    }

    /**
     * 批量删除决项决策
     *
     * @param optionDecisionIds 需要删除的决项决策主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionResponseIds(Long[] optionDecisionIds) {
        return decisionOptionResponseMapper.deleteTMfOptionDecisionByOptionDecisionIds(optionDecisionIds);
    }

    /**
     * 删除决项决策信息
     *
     * @param optionDecisionId 决项决策主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionOptionResponseId(Long optionDecisionId) {
        return decisionOptionResponseMapper.deleteTMfOptionDecisionByOptionDecisionId(optionDecisionId);
    }
}
