package com.zhishu.autonomy.decisionManage.service;

import com.github.yulichang.base.MPJBaseService;
import com.zhishu.autonomy.api.decision.domain.DecisionResultVo;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.DecisionVo;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import com.zhishu.autonomy.decisionManage.domain.DecisionResultCheck;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

import java.util.List;

/**
 * 业主决策主表Service接口
 *
 * @author zhishu
 * @date 2022-06-23
 */
public interface DecisionManageService extends MPJBaseService<DecisionManageEntity> {

    /**
     * 查询业主决策主表列表
     *
     * @param decisionManage 业主决策主表
     * @return 业主决策主表集合
     */
    List<DecisionManage> list(DecisionManage decisionManage);

    /**
     * 查询业主决策主表
     *
     * @param decisionManageId 业主决策主表主键
     * @return 业主决策主表
     */
    DecisionManage getByDecisionManageId(Long decisionManageId);

    /**
     * 新增业主决策主表
     *
     * @param decisionManage 业主决策主表
     * @return 结果
     */
    Long add(DecisionManage decisionManage);

    /**
     * 修改业主决策主表
     *
     * @param decisionManage 业主决策主表
     * @return 结果
     */
    int update(DecisionManage decisionManage);

    /**
     * 批量删除业主决策主表
     *
     * @param decisionManageIds 需要删除的业主决策主表主键集合
     * @return 结果
     */
    int deleteByDecisionManageIds(List<Long> decisionManageIds);

    /**
     * 创建业主表决
     *
     * @param decisionSaveDto
     * @return
     */
    Long addByDecisionSaveDto(DecisionSaveDto decisionSaveDto);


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
     * 撤销
     *
     * @param decisionManage
     * @return
     */
    JsonResult repeal(DecisionManage decisionManage);


    /**
     * 撤销
     *
     * @param decisionManage
     * @return
     */
    JsonResult postpone(DecisionManage decisionManage);


    /**
     * 提前开始表决
     *
     * @return
     */
    JsonResult inAdvanceStart(DecisionManage decisionManage);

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
     * @param decisionManage
     * @return
     */
    JsonResult inAdvanceEnd(DecisionManage decisionManage);

    /**
     * 维护表决结果
     *
     * @param decisionManage
     * @return
     */
    JsonResult maintainResult(DecisionManage decisionManage);


    /**
     * 排序表决结果查看
     *
     * @param decisionManage
     * @return
     */
    DecisionChartVo calculationChartSort(DecisionManage decisionManage);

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

    void updateDecisionPlayerAndWeight(DecisionManage decisionManage);

    /**
     * 发送部门消息
     *
     * @param decisionTitle
     * @param complexId
     * @param templateCode
     */
    void sendDeptMsg(String decisionTitle, Long complexId, String templateCode, DecisionManage decisionManage, String type);

    /**
     * 表决结果计算
     *
     * @param decisionManageId
     * @return
     */
    void calculateTheResult(Long decisionManageId);

    void updateDecisionState(Long decisionManageId);
}
