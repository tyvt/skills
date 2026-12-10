package com.zhishu.autonomy.app.service;

import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;

public interface AppDecisionChartService {

    DecisionChartVo getCachedDecisionChart(Long decisionId);

    DecisionChartVo getMaintenanceDecisionChart(Long decisionId);

    DecisionChartVo getByDecisionResult(DecisionEntity appDecision, DecisionResult appDecisionResult);

    void computeTheResult(Long decisionId, String createUser);
}
