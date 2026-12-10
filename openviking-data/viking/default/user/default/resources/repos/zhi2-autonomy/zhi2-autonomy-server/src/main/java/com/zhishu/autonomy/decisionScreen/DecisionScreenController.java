package com.zhishu.autonomy.decisionScreen;

import com.alibaba.fastjson.JSONObject;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 决策大屏Controller
 *
 * @author zhishu
 * @date 2025-06-18
 */
@Api(tags = "决策大屏")
@RestController
@RequestMapping("/v2.0/autonomy/decisionScreen")
public class DecisionScreenController extends BaseController {

    @Autowired
    private DecisionService decisionService;

    @Autowired
    private DecisionRangeService decisionRangeService;

    @Autowired
    private OwnerCommitteeElectionService committeeElectionService;


    /**
     * 获取决策类别统计信息
     */
    @ApiOperation("获取决策类别统计信息")
    @GetMapping(value = "getCategoryData/{year}")
    public JsonResult<List<JSONObject>> getCategoryData(@PathVariable int year) {
        return JsonResult
                .success(decisionService.getCategoryData(year));
    }

    @ApiOperation("获取决策进度统计信息")
    @GetMapping(value = "getProgressData/{year}")
    public JsonResult<List<JSONObject>> getProgressData(@PathVariable int year) {
        return JsonResult
                .success(decisionService.getProgressData(year));
    }

    @ApiOperation("获取区域统计信息")
    @GetMapping(value = "getRegionData/{year}")
    public JsonResult<List<JSONObject>> getRegionData(@PathVariable int year) {
        return JsonResult
                .success(decisionService.getRegionData(year));
    }


    @ApiOperation("获取投票方式统计信息")
    @GetMapping(value = "getVoteWayData/{year}")
    public JsonResult<List<JSONObject>> getVoteWayData(@PathVariable int year) {
        return JsonResult
                .success(decisionRangeService.getVoteWayData(year));
    }

    @ApiOperation("获取选举结果统计信息")
    @GetMapping(value = "getResultData/{year}")
    public JsonResult<List<JSONObject>> getResultData(@PathVariable int year) {
        return JsonResult
                .success(decisionService.getResultData(year));
    }

    @ApiOperation("获取业委会选举趋势信息")
    @GetMapping(value = "getOwnersData/{year}")
    public JsonResult<List<JSONObject>> getOwnersData(@PathVariable int year) {
        return JsonResult
                .success(committeeElectionService.getOwnersData(year));
    }

    @ApiOperation("获取监委会选举趋势信息")
    @GetMapping(value = "getSupervisoryData/{year}")
    public JsonResult<List<JSONObject>> getSupervisoryData(@PathVariable int year) {
        return JsonResult
                .success(committeeElectionService.getSupervisoryData(year));
    }
}
