package com.zhishu.autonomy.api.decisionRange.factory;


import com.zhishu.autonomy.api.decisionRange.RemoteDecisionRangeService;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeVo;
import com.zhishu.common.web.domain.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;


@Slf4j
public class RemoteDecisionRangeFallbackFactory implements FallbackFactory<RemoteDecisionRangeService> {

    @Override
    public RemoteDecisionRangeService create(Throwable cause) {
        log.error("表决范围调用失败", cause);
        return new RemoteDecisionRangeService() {


            /**
             * 查询表决范围信息
             *
             * @param decisionId
             * @return
             */
            @Override
            public JsonResult<List<DecisionRangeVo>> queryByDecisionId(Long decisionId) {
                return JsonResult.fail("查询失败");
            }
        };
    }
}
