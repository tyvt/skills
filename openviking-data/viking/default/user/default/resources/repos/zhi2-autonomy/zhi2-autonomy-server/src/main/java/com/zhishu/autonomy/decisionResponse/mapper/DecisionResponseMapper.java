package com.zhishu.autonomy.decisionResponse.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 决策记录Mapper接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionResponseMapper extends BaseMapper<DecisionResponse> {

    /**
     * 查询决策记录
     *
     * @param decisionResponseId 决策记录主键
     * @return 决策记录
     */
    public DecisionResponse selectTMfDecisionRecordByDecisionRecordId(Long decisionResponseId);

    /**
     * 查询决策记录列表
     *
     * @param decisionResponse 决策记录
     * @return 决策记录集合
     */
    public List<DecisionResponse> selectTMfDecisionRecordList(DecisionResponse decisionResponse);

    /**
     * 新增决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    public int insertTMfDecisionRecord(DecisionResponse decisionResponse);

    /**
     * 修改决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    public int updateTMfDecisionRecord(DecisionResponse decisionResponse);

    /**
     * 删除决策记录
     *
     * @param decisionResponseId 决策记录主键
     * @return 结果
     */
    public int deleteTMfDecisionRecordByDecisionRecordId(Long decisionResponseId);


    public int updateTMfDecisionRecordByDecisionRangeId(Long decisionRangeId);

    /**
     * 批量删除决策记录
     *
     * @param decisionResponseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfDecisionRecordByDecisionRecordIds(Long[] decisionResponseIds);


    public int batchUpdateObject(List<DecisionResponse> list);

    public List<Long> selectTMfDecisionRecordIdList(DecisionResponse decisionResponse);
}
