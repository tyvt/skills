package com.zhishu.autonomy.decision.controller;

import com.github.pagehelper.PageHelper;
import com.zhishu.autonomy.api.decision.constant.DecisionState;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionResultCheck;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;
import java.util.List;

/**
 * 业主决策主表Controller
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Api(tags = "业主决策主表")
@RestController
@RequestMapping("/v2.0/autonomy/decision")
public class DecisionController extends BaseController {

    @Autowired
    private DecisionService decisionService;

    @Resource
    private DecisionMapper decisionMapper;

    @Autowired
    private DecisionManageService decisionManageService;

    /**
     * 查询业主决策主表列表
     */
    @DataScope(deptAlias = "d", userAlias = "d")
    @ApiOperation("查询业主决策主表列表")
    @PostMapping("/page")
//    @RequiresPermissions(value = "autonomy:decision:list")
    public TableDataInfo<Decision> page(@RequestBody Decision decision) {
        PageHelper.startPage(decision.getPageNum(), decision.getPageSize());
        List<Decision> list = decisionService.list(decision);
        return getDataTable(list);
    }

    /**
     * 导出业主决策主表列表
     */
    @ApiOperation("导出业主决策主表列表")
    @Log(title = "业主决策主表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @RequiresPermissions(value = "autonomy:decision:export")
    public void export(HttpServletResponse response, Decision decision) throws IOException {
        List<Decision> list = decisionService.list(decision);
        ExcelUtil<Decision> util = new ExcelUtil<Decision>(Decision.class, new DictProviderImpl());
        util.exportExcel(response, list, "业主决策主表数据");
    }

    /**
     * 获取业主决策主表详细信息
     */
    @ApiOperation("获取业主决策主表详细信息")
    @GetMapping(value = "/{decisionId}")
    public JsonResult<Decision> getInfo(@PathVariable("decisionId") Long decisionId) {
        Decision decision = decisionService.getByDecisionId(decisionId);
        if (decision == null) {
            return JsonResult.fail("未查询到表决信息");
        }
        return JsonResult.success(decision);
    }

    /**
     * 新增业主决策主表
     */
    @ApiOperation("新增业主决策主表")
    @Log(title = "业主决策主表", businessType = BusinessType.INSERT)
    @PostMapping
    @RequiresPermissions(value = "autonomy:decision:add")
    public JsonResult add(@RequestBody Decision decision) {
        return JsonResult.success(decisionService.add(decision));
    }

    /**
     * 修改业主决策主表
     */
    @ApiOperation("修改业主决策主表")
    @Log(title = "业主决策主表", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    @RequiresPermissions(value = "autonomy:decision:edit")
    public JsonResult update(@RequestBody Decision decision) {
        return toAjax(decisionService.update(decision));
    }

    /**
     * 删除业主决策主表
     */
    @ApiOperation("删除业主决策主表")
    @Log(title = "业主决策主表", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionIds}", headers = "zs-method=delete")
    @RequiresPermissions(value = "autonomy:decision:remove")
    public JsonResult deleteByIds(@PathVariable Long[] decisionIds) {
        return toAjax(decisionService.deleteByDecisionIds(decisionIds));
    }

    /**
     * 提交
     *
     * @param dto
     * @return
     */
    @ApiOperation("提交")
    @PostMapping(value = "/submit")
    @RequiresPermissions(value = "autonomy:decision:submit")
    public JsonResult submit(@RequestBody SubmitInfoDto dto) {
        return decisionService.submit(dto);
    }

    /**
     * 审批
     *
     * @param dto
     * @return
     */
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    @RequiresPermissions(value = "autonomy:decision:approval")
    public JsonResult approval(@RequestBody ApprovalInfoDto dto) {
        return decisionService.approval(dto);
    }


    /**
     * 撤销表决
     *
     * @return
     */
    @ApiOperation("撤销表决")
    @PostMapping("/repeal")
    @RequiresPermissions(value = "autonomy:decision:repeal")
    public JsonResult repeal(@RequestBody Decision decision) {
        return decisionService.repeal(decision);
    }

    /**
     * 修改表决状态
     *
     * @return
     */
    @ApiOperation("修改表决状态")
    @PostMapping("/updateDecisionState")
    public JsonResult updateDecisionState(@RequestBody Decision decision) {
        if (decision.getDecisionId() == null && decision.getDecisionManageId() == null) {
            throw new ServiceException("缺少必要参数");
        }
        boolean isMultiIssue = decision.getDecisionManageId() != null;
        if (isMultiIssue) {
            decisionManageService.updateDecisionState(decision.getDecisionManageId());
        } else {
            Decision decisionEntity = decisionMapper.selectTMfOwnerDecisionByDecisionId(decision.getDecisionId());
            if (decisionEntity == null) {
                throw new ServiceException("表决不存在");
            }
            if (!FlowableConstants.BizState.FINISHED.equals(decisionEntity.getBizState())) {
                return JsonResult.success();
            }
            Date nowDate = DateUtils.getNowDate();
            if (DecisionState.NOT_START.equals(decisionEntity.getDecisionState())) {
                if (nowDate.compareTo(decisionEntity.getDecisionEndTime()) >= 0) {
                    calculateTheResult(decisionEntity.getDecisionId());
                    Decision tMfOwnerDecision = new Decision();
                    tMfOwnerDecision.setDecisionId(decisionEntity.getDecisionId());
                    tMfOwnerDecision.setDecisionState(DecisionState.ELECTION_END);
                    tMfOwnerDecision.setUpdateTime(DateUtils.getNowDate());
                    decisionMapper.updateTMfOwnerDecision(tMfOwnerDecision);
                } else if (nowDate.compareTo(decisionEntity.getDecisionStartTime()) >= 0) {
                    Decision tMfOwnerDecision = new Decision();
                    tMfOwnerDecision.setDecisionId(decisionEntity.getDecisionId());
                    tMfOwnerDecision.setDecisionStartTime(DateUtils.getNowDate());
                    tMfOwnerDecision.setDecisionState(DecisionState.IN_THE_ELECTION);
                    tMfOwnerDecision.setUpdateTime(DateUtils.getNowDate());
                    decisionMapper.updateTMfOwnerDecision(tMfOwnerDecision);
                }

            } else if (DecisionState.IN_THE_ELECTION.equals(decisionEntity.getDecisionState()) || DecisionState.POSTPONE.equals(decisionEntity.getDecisionState())) {
                if (nowDate.compareTo(decisionEntity.getDecisionEndTime()) >= 0) {
                    calculateTheResult(decisionEntity.getDecisionId());
                    Decision tMfOwnerDecision = new Decision();
                    tMfOwnerDecision.setDecisionId(decisionEntity.getDecisionId());
                    tMfOwnerDecision.setDecisionState(DecisionState.ELECTION_END);
                    tMfOwnerDecision.setUpdateTime(DateUtils.getNowDate());
                    decisionMapper.updateTMfOwnerDecision(tMfOwnerDecision);
                }
            }
        }
        return JsonResult.success();
    }

    /**
     * 延期表决
     *
     * @return
     */
    @ApiOperation("延期表决")
    @PostMapping("/postpone")
    @RequiresPermissions(value = "autonomy:decision:postpone")
    public JsonResult postpone(@RequestBody Decision decision) {
        return decisionService.postpone(decision);
    }

    /**
     * 提前开始表决
     *
     * @return
     */
    @ApiOperation("提前开始表决")
    @PostMapping("/inAdvanceStart")
    @RequiresPermissions(value = "autonomy:decision:inAdvanceStart")
    public JsonResult inAdvanceStart(@RequestBody Decision decision) {
        return decisionService.inAdvanceStart(decision);
    }

    /**
     * 提前结束表决
     *
     * @return
     */
    @ApiOperation("提前结束表决")
    @PostMapping("/inAdvanceEnd")
    @RequiresPermissions(value = "autonomy:decision:inAdvanceEnd")
    public JsonResult inAdvanceEnd(@RequestBody Decision decision) {
        return decisionService.inAdvanceEnd(decision);
    }

    /**
     * 计算表决结果
     *
     * @return
     */
    @ApiOperation("计算表决结果")
    @GetMapping("/calculateTheResult/{decisionId}")
    public JsonResult calculateTheResult(@PathVariable("decisionId") Long decisionId) {
        return decisionService.calculateTheResult(decisionId);
    }

    /**
     * 维护表决结果
     *
     * @return
     */
    @ApiOperation("维护表决结果")
    @PostMapping("/maintainResult")
    @RequiresPermissions(value = "autonomy:decision:maintainResult")
    public JsonResult maintainResult(@RequestBody Decision decision) {
        return decisionService.maintainResult(decision);
    }

    /**
     * 排序表决结果查看
     *
     * @return
     */
    @ApiOperation("排序表决结果查看")
    @PostMapping("/calculationChartSort")
    @RequiresPermissions(value = "autonomy:decision:query")
    public JsonResult<DecisionChartVo> calculationChartSort(@RequestBody Decision decision) {
        return JsonResult.success(decisionService.calculationChartSort(decision));
    }


    /**
     * 获取表决统计图表
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("获取表决统计图表")
    @GetMapping(value = "calculationChart/{decisionId}")
    @RequiresPermissions(value = "autonomy:decision:query")
    public JsonResult<DecisionChartVo> calculationChart(@PathVariable("decisionId") Long decisionId) {
        return JsonResult
                .success(decisionService.calculationChart(decisionId));
    }

    /**
     * 业委会选举获取统计图表
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("业委会选举获取统计图表")
    @GetMapping(value = "ownerCalculationChart/{decisionId}")
    @RequiresPermissions(value = "autonomy:decision:query")
    public JsonResult<DecisionChartVo> ownerCalculationChart(@PathVariable("decisionId") Long decisionId) {
        return JsonResult
                .success(decisionService.ownerCalculationChart(decisionId));
    }

    /**
     * 表决结果维护校验
     *
     * @return
     */
    @ApiOperation("表决结果维护校验")
    @PostMapping("/decisionResultCheck")
    public JsonResult decisionResultCheck(@RequestBody DecisionResultCheck decisionResultCheck) {
        return decisionService.decisionResultCheck(decisionResultCheck);
    }

    /**
     * 更新权利人和权数
     *
     * @param decision
     * @return
     */
    @ApiOperation("更新权利人和权数")
    @PostMapping("/updateDecisionPlayerAndWeight")
    public JsonResult updateDecisionPlayerAndWeight(@RequestBody Decision decision) {
        return JsonResult.success("权数更新成功", decisionService.updateDecisionPlayerAndWeight(decision));
    }

    /**
     * 表决延期
     */
    @ApiOperation("表决延期")
    @PostMapping("/decisionPostpone")
    @RequiresPermissions(value = "autonomy:decision:votePostpone")
    public JsonResult decisionPostpone(@RequestBody Decision decision) {
        return decisionService.decisionPostpone(decision);
    }

}
