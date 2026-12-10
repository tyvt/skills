package com.zhishu.autonomy.decisionOptionResponse.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;

import java.util.List;

/**
 * 决项决策Mapper接口
 *
 * @author zhishu
 * @date 2022-06-27
 */
public interface DecisionOptionResponseMapper extends BaseMapper<DecisionOptionResponse> {

    /**
     * 查询决项决策
     *
     * @param decisionOptionResponseId 决项决策主键
     * @return 决项决策
     */
    public DecisionOptionResponse selectTMfOptionDecisionByOptionDecisionId(Long decisionOptionResponseId);

    /**
     * 查询决项决策列表
     *
     * @param decisionOptionResponse 决项决策
     * @return 决项决策集合
     */
    public List<DecisionOptionResponse> selectTMfOptionDecisionList(DecisionOptionResponse decisionOptionResponse);

    /**
     * 新增决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    public int insertTMfOptionDecision(DecisionOptionResponse decisionOptionResponse);

    /**
     * 修改决项决策
     *
     * @param decisionOptionResponse 决项决策
     * @return 结果
     */
    public int updateTMfOptionDecision(DecisionOptionResponse decisionOptionResponse);

    /**
     * 删除决项决策
     *
     * @param decisionOptionResponseId 决项决策主键
     * @return 结果
     */
    public int deleteTMfOptionDecisionByOptionDecisionId(Long decisionOptionResponseId);

    /**
     * 批量删除决项决策
     *
     * @param optionDecisionIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfOptionDecisionByOptionDecisionIds(Long[] optionDecisionIds);

    public List<DecisionOptionResponse> selectOptionDecisionByRecordIdList(DecisionOptionResponse decisionOptionResponse);
}
