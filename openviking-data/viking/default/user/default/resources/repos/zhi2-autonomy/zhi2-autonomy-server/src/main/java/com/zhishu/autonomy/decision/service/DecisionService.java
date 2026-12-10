package com.zhishu.autonomy.decision.service;

import com.alibaba.fastjson.JSONObject;
import com.github.yulichang.base.MPJBaseService;
import com.zhishu.autonomy.api.decision.domain.DecisionResultVo;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.DecisionVo;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.domain.DecisionResultCheck;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;
import java.util.Map;

/**
 * 业主决策主表Service接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionService extends MPJBaseService<DecisionEntity> {

    /**
     * 查询业主决策主表
     *
     * @param decisionId 业主决策主表主键
     * @return 业主决策主表
     */
    Decision getByDecisionId(Long decisionId);

    /**
     * 查询业主决策主表列表
     *
     * @param decision 业主决策主表
     * @return 业主决策主表集合
     */
    List<Decision> list(Decision decision);

    /**
     * 新增业主决策主表
     *
     * @param decision 业主决策主表
     * @return 结果
     */
    Long add(Decision decision);

    /**
     * 修改业主决策主表
     *
     * @param decision 业主决策主表
     * @return 结果
     */
    int update(Decision decision);

    /**
     * 批量删除业主决策主表
     *
     * @param decisionIds 需要删除的业主决策主表主键集合
     * @return 结果
     */
    int deleteByDecisionIds(Long[] decisionIds);

    /**
     * 创建业主表决
     *
     * @param decisionSaveDto
     * @return
     */
    Long addByDecisionSaveDto(DecisionSaveDto decisionSaveDto);

    /**
     * 删除业主决策主表信息
     *
     * @param decisionId 业主决策主表主键
     * @return 结果
     */
    int deleteByDecisionId(Long decisionId);


    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    JsonResult submit(SubmitInfoDto dto);

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    JsonResult approval(ApprovalInfoDto dto);


    /**
     * 计算饼图数据
     * <p>
     * (从权数范围表拿出总票数，根据投票结果分组（计算出同意票数，不同意票数，弃权票数），根据投票方式算出线上，线下投票数) (从户室范围表里算出总面积，根据投票结果分组（计算出同意面积，不同意面积，弃权面积）)
     *
     * @param decisionId
     */
    DecisionChartVo calculationChart(Long decisionId);


    /**
     * 计算出业主决策结果
     *
     * @param decisionId
     * @return
     */
    DecisionChartVo ownerCalculationChart(Long decisionId);

    /**
     * 计算出排序决策结果
     *
     * @param decisionId
     * @return
     */
    DecisionChartVo sortCalculationChart(Long decisionId);

    /**
     * 撤销
     *
     * @param decision
     * @return
     */
    JsonResult repeal(Decision decision);


    /**
     * 撤销
     *
     * @param decision
     * @return
     */
    JsonResult postpone(Decision decision);


    /**
     * 提前开始表决
     *
     * @return
     */
    JsonResult inAdvanceStart(Decision decision);

    /**
     * 开始表决
     *
     * @param decisionId
     * @return
     */
    int startDecision(Long decisionId);

    /**
     * 提前结束表决
     *
     * @param decision
     * @return
     */
    JsonResult inAdvanceEnd(Decision decision);

    /**
     * 表决结果计算
     *
     * @param decisionId
     * @return
     */
    JsonResult calculateTheResult(Long decisionId);

    /**
     * 维护表决结果
     *
     * @param decision
     * @return
     */
    JsonResult maintainResult(Decision decision);


    /**
     * 排序表决结果查看
     *
     * @param decision
     * @return
     */
    DecisionChartVo calculationChartSort(Decision decision);

    JsonResult decisionResultCheck(DecisionResultCheck decisionResultCheck);

    /**
     * 查询表决主表信息
     *
     * @param decisionIds
     * @return
     */
    List<DecisionVo> listByDecisionIds(List<Long> decisionIds);

    DecisionVo getVoByDecisionId(Long decisionId);

    DecisionResultVo getDecisionResultByDecisionId(Long decisionId);

    int updateDecisionPlayerAndWeight(Decision decision);

    /**
     * 发送部门消息
     *
     * @param decisionTitle
     * @param complexId
     * @param templateCode
     */
    void sendDeptMsg(String decisionTitle, Long complexId, String templateCode, Decision decision, String type);

    DecisionVo queryDecisionByIdNumber(Long decisionId, String idNumber);

    List<JSONObject> getCategoryData(int year);

    List<JSONObject> getProgressData(int year);

    List<JSONObject> getRegionData(int year);

    List<JSONObject> getResultData(int year);

    Map<Integer, Long> getOwnersData(int year, String relBusinessType);

    JsonResult decisionPostpone(Decision decision);
}
