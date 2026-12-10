package com.zhishu.autonomy.decisionRange.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhishu.autonomy.decisionRange.domain.DecisionObgExportVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * 决策户室范围Mapper接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionRangeMapper extends BaseMapper<DecisionRange> {

    /**
     * 查询决策户室范围
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 决策户室范围
     */
    public DecisionRange selectTMfDecisionRangeByDecisionRangeId(Long decisionRangeId);

    /**
     * 查询决策户室范围列表
     *
     * @param decisionRange 决策户室范围
     * @return 决策户室范围集合
     */
    public List<DecisionRange> selectTMfDecisionRangeList(DecisionRange decisionRange);

    /**
     * 新增决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    public int insertTMfDecisionRange(DecisionRange decisionRange);

    /**
     * 修改决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    public int updateTMfDecisionRange(DecisionRange decisionRange);

    /**
     * 删除决策户室范围
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 结果
     */
    public int deleteTMfDecisionRangeByDecisionRangeId(Long decisionRangeId);

    /**
     * 主单据删除  删除主单据选所有的决策范围
     *
     * @param decisionId
     * @return
     */
    public int deleteTMfDecisionRangeByDecisionId(Long decisionId);

    /**
     * 批量删除决策户室范围
     *
     * @param decisionRangeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfDecisionRangeByDecisionRangeIds(Long[] decisionRangeIds);


    public int batchUpdate(List<Long> decisionRangeIds);

    public int batchInsertObject(List<DecisionRange> list);

    public int batchUpdateObject(List<DecisionRange> list);

    public Long selectCountByDecisionId(Long decisionId);

    public BigDecimal selectSumAreaByDecisionId(Long decisionId);

    /**
     * 查询决策范围ID list
     *
     * @param decisionRange
     * @return
     */
    List<Long> selectTMfDecisionRangeIdList(DecisionRange decisionRange);

    List<DecisionRange> selectTMfDecisionRangeListByDecisionRangeIdList(List<Long> decisionRangeIdList);

    int updateVoteState(Long decisionId);

    List<DecisionRange> selectDecRangeRoomIdList(DecisionRange decisionRange);

    List<DecisionRange> queryPjIdNumberByDecisId(Long decisionId);

    public List<DecisionObgExportVo> qryAllRangesByDecisionId(Long decisionId);

    List<Long> selectPlayersByDecisionRangeId(@Param("decisionRangeId") Long decisionRangeId, @Param("decisionId") Long decisionId);

    Integer selectCountIsDoingByRoomId(@Param("houseId") Long houseId, @Param("decisionId") Long decisionId);

    //============= 多议题扩展 ===============
    void deleteTMfDecisionRangeByDecisionIds(Long[] decisionIds);

    void deleteTMfDecisionRangeByDecisionManageIds(@Param("decisionManageIds") List<Long> decisionManageIds);

    List<DecisionRange> selectDecisionRangeListByDecisionManageIds(@Param("decisionManageIds") List<Long> decisionManageIds);

    int updateDidNotVoteByDecisionManageId(Long decisionManageId);

    int updateDidNotVoteByDecisionIds(@Param("decisionIds") List<Long> decisionIds);

    List<String> queryDecisionPurpose(@Param("decisionId") Long decisionId, @Param("decisionManageId") Long decisionManageId);

    /**
     * 查询决策户室范围列表
     *
     * @param decisionIds 决策户室范围
     * @return 决策户室范围集合
     */
    List<DecisionRange> selectDecisionRangeListByDecisionIds(@Param("decisionIds") List<Long> decisionIds);
}
