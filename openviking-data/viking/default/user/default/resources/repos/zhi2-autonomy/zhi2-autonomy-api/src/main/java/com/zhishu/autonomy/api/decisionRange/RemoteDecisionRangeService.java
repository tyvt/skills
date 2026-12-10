package com.zhishu.autonomy.api.decisionRange;

import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeVo;
import com.zhishu.autonomy.api.decisionRange.factory.RemoteDecisionRangeFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * 业主表决范围远程调用接口
 */
@FeignClient(
        contextId = "remoteDecisionRangeService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemoteDecisionRangeFallbackFactory.class
)
public interface RemoteDecisionRangeService {

    /**
     * 查询表决范围信息
     *
     * @param decisionId
     * @return
     */
    @GetMapping("/api/autonomy/decisionRange/queryByDecisionId/{decisionId}")
    JsonResult<List<DecisionRangeVo>> queryByDecisionId(@PathVariable("decisionId") Long decisionId);

}
