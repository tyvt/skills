package com.zhishu.autonomy.decisionRange.api;

import com.zhishu.autonomy.api.decisionRange.RemoteDecisionRangeService;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeVo;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.common.web.domain.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "Api接口：决策户室范围")
@RestController
public class DecisionRangeApiImpl implements RemoteDecisionRangeService {
    @Autowired
    private DecisionRangeService decisionRangeService;

    /**
     * 查询表决范围信息
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("查询表决范围信息")
    @Override
    public JsonResult<List<DecisionRangeVo>> queryByDecisionId(Long decisionId) {
        List<DecisionRangeVo> rangeList = decisionRangeService.getDecisionRangeVoByDecisionId(decisionId);
        return JsonResult.success(rangeList);
    }
}
