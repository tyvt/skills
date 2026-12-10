package com.zhishu.autonomy.decisionPlayer.mapper;

import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.domain.HouseIdNumPlayerVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 决策需参与人Mapper接口
 *
 * @author zhishu
 * @date 2022-06-24
 */
public interface DecisionPlayerMapper {

    /**
     * 查询决策需参与人
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 决策需参与人
     */
    public DecisionPlayer selectTMfDecisionPlayerByDecisionPlayerId(Long decisionPlayerId);

    /**
     * 查询决策需参与人列表
     *
     * @param decisionPlayer 决策需参与人
     * @return 决策需参与人集合
     */
    public List<DecisionPlayer> selectTMfDecisionPlayerList(DecisionPlayer decisionPlayer);

    public Integer selectCountTMfDecisionPlayerList(DecisionPlayer decisionPlayer);

    /**
     * 新增决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    public int insertTMfDecisionPlayer(DecisionPlayer decisionPlayer);

    /**
     * 修改决策需参与人
     *
     * @param decisionPlayer 决策需参与人
     * @return 结果
     */
    public int updateTMfDecisionPlayer(DecisionPlayer decisionPlayer);

    /**
     * 删除决策需参与人
     *
     * @param decisionPlayerId 决策需参与人主键
     * @return 结果
     */
    public int deleteTMfDecisionPlayerByDecisionPlayerId(Long decisionPlayerId);

    /**
     * 批量删除决策需参与人
     *
     * @param decisionPlayerIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMfDecisionPlayerByDecisionPlayerIds(Long[] decisionPlayerIds);

    public int deleteByDecisionId(Long decisionId);

    public int deleteByHouseIdDecisionId(@Param("decisionId") Long decisionId,
                                         @Param("houseChangeList") List<Long> houseChangeList);


    public int batchInsertObject(List<DecisionPlayer> list);

    public List<DecisionPlayer> selectDecisionPlayerByDecisIdList(DecisionPlayer decisionPlayer);

    public List<Long> selectTMfDecisionPlayerIdList(DecisionPlayer decisionPlayer);

    /**
     * 查询表决下 参与人 证件号拼接
     */
    public List<HouseIdNumPlayerVo> queryDecisioonPlayerNum(@Param("decisionId") Long decisionId);

    DecisionPlayer selectOneByDevisionId(@Param("decisionId") Long decisionId, @Param("idNumber") String idNumber);

}
