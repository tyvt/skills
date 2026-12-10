package com.zhishu.autonomy.decisionRange.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeVo;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionHouseQuery;
import com.zhishu.autonomy.decisionRange.domain.DecisionObgExportVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;

import java.util.List;
import java.util.Map;

/**
 * 决策户室范围Service接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionRangeService extends IService<DecisionRange> {

    /**
     * 查询决策户室范围
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 决策户室范围
     */
    public DecisionRange getByDecisionRangeId(Long decisionRangeId);

    /**
     * 查询决策户室范围列表
     *
     * @param decisionRange 决策户室范围
     * @return 决策户室范围集合
     */
    public List<DecisionRange> list(DecisionRange decisionRange);

    /**
     * 新增决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    public int add(DecisionRange decisionRange);

    /**
     * 修改决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    public int update(DecisionRange decisionRange);

    /**
     * 批量删除决策户室范围
     *
     * @param decisionRangeIds 需要删除的决策户室范围主键集合
     * @return 结果
     */
    public int deleteByDecisionRangeIds(Long[] decisionRangeIds);

    /**
     * 批量删除决策户室范围
     *
     * @param decisionRangeIds 需要删除的决策户室范围主键集合
     * @return 结果
     */
    public Boolean deleteByIds(List<Long> decisionRangeIds);

    /**
     * 删除决策户室范围信息
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 结果
     */
    public int deleteByDecisionRangeId(Long decisionRangeId);


    /**
     * 导入投票结果
     *
     * @param decisionRanges  导入投票结果列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        是否更新支持，如果已存在，则进行更新数据
     * @return 结果
     */
    public String importResult(List<DecisionRange> decisionRanges, Boolean isUpdateSupport, String operName,
                               Long decisionId);

    public List<DecisionRange> listByBuildingAndUnitAndDecisionId(DecisionRange decisionRange);

    /**
     * 批量新增
     *
     * @param decisionRange
     * @return
     */
    public int batchAddByDecisionIdAndExternalHouseVO(DecisionRange decisionRange);

    List<Long> listDecisionRangeIds(DecisionRange decisionRange);

    List<DecisionRange> listByDecisionIdAndDecisionRangeIds(List<Long> decisionRangeIdList,
                                                            Long decisionId);


    public List<DecisionObgExportVo> listDecisionObgExportVo(DecisionObgExportVo decisionObgExportVo);

    /**
     * 表决范围楼盘表
     *
     * @param query
     * @return
     */
    List<BuildingFloorVo> listBuildingFloorVoForDecisionRange(DecisionHouseQuery query);

    List<DecisionRangeVo> getDecisionRangeVoByDecisionId(Long decisionId);

    List<DecisionRange> listDecisionRangeByIdNumberAndHouseId(String idNumber, String decisionStateFilterType, Long houseId);

    List<DecisionRange> listByRoomIds(List<Long> roomIds);

    List<DecisionRange> listByRangeIds(List<Long> rangeIds);

    List<JSONObject> getVoteWayData(int year);

    List<Map<String, String>> queryDecisionPurpose(DecisionRange tMfDecisionRange);

    List<DecisionRange> listByDecisionManageIdAndDecisionRangeIds(List<Long> decisionRangeIdList,
                                                                  Long decisionManageId);

    List<DecisionRange> selectDecisionRangeListByDecisionIds(List<Long> decisionIds);
}
