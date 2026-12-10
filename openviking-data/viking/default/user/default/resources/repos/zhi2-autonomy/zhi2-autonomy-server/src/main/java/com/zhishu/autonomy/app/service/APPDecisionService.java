package com.zhishu.autonomy.app.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.zhishu.autonomy.app.domain.appDto.DecisionView;
import com.zhishu.autonomy.app.domain.appDto.SortOption;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;

import java.util.List;
import java.util.Map;

public interface APPDecisionService extends IService<DecisionEntity> {

    /**
     * 查询业主决策主表列表
     *
     * @param decisionView 业主决策主表
     * @return 业主决策主表集合
     */
    public List<DecisionView> listDecisionView(DecisionView decisionView);

    /**
     * 查询改用户当前决策的上一次投票选项
     *
     * @param decisionView
     * @return
     */
    public List<Long> listLastDecisionOptionId(DecisionView decisionView);

    /**
     * 查询改用户当前决策的上一次投票选项的排序（排序表决）
     *
     * @param decisionView
     * @return
     */
    public List<SortOption> listLastSortOption(DecisionView decisionView);


    /**
     * 查询决策详情列表，附带分组，选项
     *
     * @param decisionId
     * @return
     */
    public DecisionView getDecisionViewByDecisionId(Long decisionId);

    /**
     * 查询业委会选举结果
     *
     * @param decisionView
     * @return
     */
    public DecisionView selectOwnerResult(DecisionView decisionView);


    /**
     * 查询选举结果和当选人已及我的候选人
     *
     * @param decisionView
     * @return
     */
    public DecisionView getDecisionResult(DecisionView decisionView);


    /**
     * 查询维修资金表决结果
     *
     * @param decisionView
     * @return
     */
    public DecisionView getMaintainResult(DecisionView decisionView);


    /**
     * 查询排序表决结果
     *
     * @param decisionView
     * @return
     */
    public DecisionView getSortResult(DecisionView decisionView);

//    /**
//     * 查询业主表决和业委会选举 未参与数量
//     *
//     * @param decisionView
//     * @return
//     */
//    List<AppActNumVO> selectActNum(DecisionView decisionView);


    /**
     * 获取决策范围Id更改投票状态为已送达未投票
     *
     * @param decisionView
     * @return
     */
    public int haveBeenSent(DecisionView decisionView);


    /**
     * 查询每个记录下的选项
     */
    public List<DecisionOptionResponse> listDecisionOptionResponseByDecisionResponseId(Long decisionResponseId);

    /**
     * 查询每个选项下的其他附件
     */
    List<AttachmentVo> listDecisionOptionFile(AttachmentRequestVo requestVo);

    Long getDecisionRangeId(Long decisionId, String idNumber);

    List<Long> listDecisionRangeId(Long decisionId);

    Map<Long, List<Long>> listDecisionRangeIdByManageId(Long manageId);

    List<DecisionView> getManageMaintainResult(DecisionView decisionView);

    /**
     * 查询改用户当前决策的上一次投票选项
     *
     * @param decisionView
     * @return
     */
    public Map<Long, List<Long>> manageListLastDecisionOptionId(DecisionView decisionView);
}
