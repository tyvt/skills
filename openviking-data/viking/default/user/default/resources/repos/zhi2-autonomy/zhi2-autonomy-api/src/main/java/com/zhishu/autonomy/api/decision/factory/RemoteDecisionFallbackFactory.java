package com.zhishu.autonomy.api.decision.factory;


import com.zhishu.autonomy.api.decision.RemoteDecisionService;
import com.zhishu.autonomy.api.decision.domain.DecisionResultVo;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.DecisionVo;
import com.zhishu.common.web.domain.JsonResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Slf4j
public class RemoteDecisionFallbackFactory implements FallbackFactory<RemoteDecisionService> {

    @Override
    public RemoteDecisionService create(Throwable cause) {
        return new RemoteDecisionService() {

            @Override
            public JsonResult<String> getResResult(String businessType, Long relBusiness) {
                log.error("获取表决结果失败", cause);
                return JsonResult.fail("获取表决结果失败");
            }

            @Override
            public JsonResult<String> getResultByCode(String relBusinessType, String relBusinessCode) {
                log.error("获取表决结果失败", cause);
                return JsonResult.fail("获取表决结果失败");
            }

            @Override
            public JsonResult<String> repeal(DecisionVo decision) {
                log.error("撤销表决失败", cause);
                return JsonResult.fail("撤销表决失败");
            }

            /**
             * 创建业主决策
             *
             * @param decisionSaveDto
             * @return
             */
            @Override
            public JsonResult<Long> createDecision(DecisionSaveDto decisionSaveDto) {
                log.error("创建表决失败", cause);
                String errorMsg = cause.getMessage();
                Pattern pattern = Pattern.compile("\"msg\":\"([^\"]+)\"");
                Matcher matcher = pattern.matcher(errorMsg);
                if (matcher.find()) {
                    errorMsg = matcher.group(1);
                }
                return JsonResult.fail(errorMsg);
            }

            /**
             * 查询表决主表信息
             *
             * @param decisionIds
             * @return
             */
            @Override
            public JsonResult<List<DecisionVo>> queryByDecisionIds(List<Long> decisionIds) {
                log.error("查询表决主表信息失败", cause);
                return JsonResult.fail("查询表决主表信息失败");
            }

            @Override
            public JsonResult<List<DecisionVo>> listByParams(DecisionVo decisionVo) {
                log.error("查询表决主表信息失败", cause);
                return JsonResult.fail("查询表决主表信息失败");
            }

            /**
             * 查询表决主表信息
             *
             * @param decisionId
             * @return
             */
            @Override
            public JsonResult<DecisionVo> queryByDecisionId(Long decisionId) {
                log.error("查询表决主表信息失败", cause);
                return JsonResult.fail("查询表决主表信息失败");
            }

            @Override
            public JsonResult<DecisionResultVo> queryDecisionResult(Long decisionId) {
                log.error("查询表决结果失败", cause);
                return JsonResult.fail("查询表决结果失败");
            }

            @Override
            public JsonResult<DecisionVo> queryDecisionByIdNumber(Long decisionId, String idNumber) {
                log.error("获取对应用户的表决失败", cause);
                return JsonResult.fail("获取对应用户的表决失败");
            }
        };
    }
}
