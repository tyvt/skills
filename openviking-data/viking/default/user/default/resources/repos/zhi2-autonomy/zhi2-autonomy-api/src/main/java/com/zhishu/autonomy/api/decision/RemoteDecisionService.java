package com.zhishu.autonomy.api.decision;

import com.zhishu.autonomy.api.decision.domain.DecisionResultVo;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.DecisionVo;
import com.zhishu.autonomy.api.decision.factory.RemoteDecisionFallbackFactory;
import com.zhishu.common.web.domain.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 业主表决远程调用接口
 */
@FeignClient(
        contextId = "remoteDecisionService",
        value = "${feign-service.autonomy:zhi2-autonomy}",
        fallbackFactory = RemoteDecisionFallbackFactory.class
)
public interface RemoteDecisionService {

    /**
     * 创建业主表决
     *
     * @param decisionSaveDto
     * @return
     */
    @PostMapping("/api/autonomy/decision/create")
    JsonResult<Long> createDecision(@RequestBody DecisionSaveDto decisionSaveDto);

    /**
     * 查询表决主表信息
     *
     * @param decisionIds
     * @return
     */
    @GetMapping("/api/autonomy/decision/getByIds/{decisionIds}")
    JsonResult<List<DecisionVo>> queryByDecisionIds(@PathVariable("decisionIds") List<Long> decisionIds);

    @PostMapping("/api/autonomy/decision/listByParams")
    JsonResult<List<DecisionVo>> listByParams(@RequestBody DecisionVo decisionVo);

    /**
     * 查询表决主表信息
     *
     * @param decisionId
     * @return
     */
    @GetMapping("/api/autonomy/decision/getById/{decisionId}")
    JsonResult<DecisionVo> queryByDecisionId(@PathVariable("decisionId") Long decisionId);

    @GetMapping("/api/autonomy/decision/decisionResult/{decisionId}")
    JsonResult<DecisionResultVo> queryDecisionResult(@PathVariable("decisionId") Long decisionId);

    /**
     * 获取对应用户的表决
     */
    @GetMapping("/api/autonomy/decision/decisionByIdNumber")
    JsonResult<DecisionVo> queryDecisionByIdNumber(@RequestParam("decisionId") Long decisionId,
                                                   @RequestParam("idNumber") String idNumber);

    /**
     * 获取对应用户的表决
     */
    @PostMapping("/api/autonomy/decision/getResResult/{businessType}/{relBusiness}")
    JsonResult<String> getResResult(@PathVariable("businessType") String businessType,
                                    @PathVariable("relBusiness") Long relBusiness);

    /**
     * 获取对应用户的表决
     */
    @PostMapping("/api/autonomy/decision/getResultByCode")
    JsonResult<String> getResultByCode(@RequestParam("relBusinessType") String relBusinessType,
                                    @RequestParam("relBusinessCode") String relBusinessCode);

    /**
     * 撤销表决
     */
    @PostMapping("/api/autonomy/decision/repealByRelBusiness")
    JsonResult<String> repeal(@RequestBody DecisionVo decision);
}
