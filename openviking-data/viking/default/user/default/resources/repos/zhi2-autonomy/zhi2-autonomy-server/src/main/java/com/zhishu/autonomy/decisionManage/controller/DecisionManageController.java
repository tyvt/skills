package com.zhishu.autonomy.decisionManage.controller;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.domain.DecisionResultCheck;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 业主决策管理表(多议题)表Controller
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Api(tags = "业主决策管理表(多议题)表")
@RestController
@RequestMapping("/v2.0/autonomy/decisionManage")
public class DecisionManageController extends BaseController {

    @Autowired
    private DecisionManageService decisionManageService;

    @Autowired
    private DecisionService decisionService;

    /**
     * 查询业主决策管理表(多议题)列表
     */
    @DataScope(deptAlias = "d", userAlias = "d")
    @ApiOperation("查询业主决策管理表(多议题)列表")
    @PostMapping("/page")
    @RequiresPermissions(value = "autonomy:decisionManage:list")
    public TableDataInfo<DecisionManage> page(@RequestBody DecisionManage decisionManage) {
        PageHelper.startPage(decisionManage.getPageNum(), decisionManage.getPageSize());
        decisionManage.setDecisionType(DecisionType.MULTIPLE_ISSUES);
        List<DecisionManage> list = decisionManageService.list(decisionManage);
        return getDataTable(list);
    }

    /**
     * 导出业主决策管理表(多议题)列表
     */
    @ApiOperation("导出业主决策管理表(多议题)列表")
    @Log(title = "业主决策管理表(多议题)", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @RequiresPermissions(value = "autonomy:decisionManage:export")
    public void export(HttpServletResponse response, DecisionManage decisionManage) throws IOException {
        List<DecisionManage> list = decisionManageService.list(decisionManage);
        ExcelUtil<DecisionManage> util = new ExcelUtil<DecisionManage>(DecisionManage.class, new DictProviderImpl());
        util.exportExcel(response, list, "业主决策管理表(多议题)数据");
    }

    /**
     * 获取业主决策管理表(多议题)详细信息
     */
    @ApiOperation("获取业主决策管理表(多议题)详细信息")
    @GetMapping(value = "/{decisionManageId}")
    @RequiresPermissions(value = "autonomy:decisionManage:query")
    public JsonResult<DecisionManage> getInfo(@PathVariable("decisionManageId") Long decisionManageId) {
        DecisionManage decisionManage = decisionManageService.getByDecisionManageId(decisionManageId);
        if (decisionManage == null) {
            return JsonResult.fail("未查询到表决信息");
        }
        return JsonResult.success(decisionManage);
    }

    /**
     * 新增业主决策管理表(多议题)
     */
    @ApiOperation("新增业主决策管理表(多议题)")
    @Log(title = "业主决策管理表(多议题)", businessType = BusinessType.INSERT)
    @PostMapping
    @RequiresPermissions(value = "autonomy:decisionManage:add")
    public JsonResult add(@RequestBody DecisionManage decisionManage) {
        if (!DecisionType.MULTIPLE_ISSUES.equals(decisionManage.getDecisionType())) {
            throw new ServiceException("该功能只支持多议题表决新增");
        }
        return JsonResult.success(decisionManageService.add(decisionManage));
    }

    /**
     * 修改业主决策管理表(多议题)
     */
    @ApiOperation("修改业主决策管理表(多议题)")
    @Log(title = "业主决策管理表(多议题)", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    @RequiresPermissions(value = "autonomy:decisionManage:edit")
    public JsonResult update(@RequestBody DecisionManage decisionManage) {
        return toAjax(decisionManageService.update(decisionManage));
    }

    /**
     * 删除业主决策管理表(多议题)
     */
    @ApiOperation("删除业主决策管理表(多议题)")
    @Log(title = "业主决策管理表(多议题)", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionManageIds}", headers = "zs-method=delete")
    @RequiresPermissions(value = "autonomy:decisionManage:remove")
    public JsonResult deleteByIds(@PathVariable List<Long> decisionManageIds) {
        return toAjax(decisionManageService.deleteByDecisionManageIds(decisionManageIds));
    }

    /**
     * 提交
     *
     * @param dto
     * @return
     */
    @ApiOperation("提交")
    @PostMapping(value = "/submit")
    @RequiresPermissions(value = "autonomy:decisionManage:submit")
    public JsonResult submit(@RequestBody SubmitInfoDto dto) {
        return decisionManageService.submit(dto);
    }

    /**
     * 审批
     *
     * @param dto
     * @return
     */
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    @RequiresPermissions(value = "autonomy:decisionManage:approval")
    public JsonResult approval(@RequestBody ApprovalInfoDto dto) {
        return decisionManageService.approval(dto);
    }


    /**
     * 撤销表决
     *
     * @return
     */
    @ApiOperation("撤销表决")
    @PostMapping("/repeal")
    @RequiresPermissions(value = "autonomy:decisionManage:repeal")
    public JsonResult repeal(@RequestBody DecisionManage decisionManage) {
        return decisionManageService.repeal(decisionManage);
    }

    /**
     * 延期表决
     *
     * @return
     */
    @ApiOperation("延期表决")
    @PostMapping("/postpone")
    @RequiresPermissions(value = "autonomy:decisionManage:postpone")
    public JsonResult postpone(@RequestBody DecisionManage decisionManage) {
        return decisionManageService.postpone(decisionManage);
    }

    /**
     * 提前开始表决
     *
     * @return
     */
    @ApiOperation("提前开始表决")
    @PostMapping("/inAdvanceStart")
    @RequiresPermissions(value = "autonomy:decisionManage:inAdvanceStart")
    public JsonResult inAdvanceStart(@RequestBody DecisionManage decisionManage) {
        return decisionManageService.inAdvanceStart(decisionManage);
    }

    /**
     * 提前结束表决
     *
     * @return
     */
    @ApiOperation("提前结束表决")
    @PostMapping("/inAdvanceEnd")
    @RequiresPermissions(value = "autonomy:decisionManage:inAdvanceEnd")
    public JsonResult inAdvanceEnd(@RequestBody DecisionManage decisionManage) {
        return decisionManageService.inAdvanceEnd(decisionManage);
    }

    /**
     * 维护表决结果
     *
     * @return
     */
    @ApiOperation("维护表决结果")
    @PostMapping("/maintainResult")
    @RequiresPermissions(value = "autonomy:decisionManage:maintainResult")
    public JsonResult maintainResult(@RequestBody DecisionManage decisionManage) {
        return decisionManageService.maintainResult(decisionManage);
    }

    /**
     * 表决结果维护校验
     *
     * @return
     */
    @ApiOperation("表决结果维护校验")
    @PostMapping("/decisionResultCheck")
    public JsonResult decisionResultCheck(@RequestBody DecisionResultCheck decisionResultCheck) {
        return decisionManageService.decisionResultCheck(decisionResultCheck);
    }


    /**
     * 获取表决统计图表
     *
     * @param decisionManageId
     * @return
     */
    @ApiOperation("获取表决统计图表")
    @GetMapping(value = "calculationChart/{decisionManageId}")
//    @RequiresPermissions(value = "autonomy:decisionManage:query")
    public JsonResult<DecisionChartVo> calculationChart(@PathVariable("decisionManageId") Long decisionManageId) {
        //用子议题获取其中1个的图表
        List<DecisionEntity> decisionEntities = decisionService.list(
                new LambdaQueryWrapper<DecisionEntity>()
                        .eq(DecisionEntity::getDecisionManageId, decisionManageId)
                        .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
//                        .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
        );
        if (CollUtil.isEmpty(decisionEntities)) {
            return JsonResult.success(new DecisionChartVo());
        }
        return JsonResult
                .success(decisionManageService.calculationChart(decisionEntities.get(0).getDecisionId()));
    }

    /**
     * 业委会选举获取统计图表
     *
     * @param decisionId
     * @return
     */
    @ApiOperation("业委会选举获取统计图表")
    @GetMapping(value = "ownerCalculationChart/{decisionId}")
    @RequiresPermissions(value = "autonomy:decisionManage:query")
    public JsonResult<DecisionChartVo> ownerCalculationChart(@PathVariable("decisionId") Long decisionId) {
        return JsonResult
                .success(decisionManageService.ownerCalculationChart(decisionId));
    }

    /**
     * 排序表决结果查看
     *
     * @return
     */
    @ApiOperation("排序表决结果查看")
    @PostMapping("/calculationChartSort")
    @RequiresPermissions(value = "autonomy:decisionManage:query")
    public JsonResult<DecisionChartVo> calculationChartSort(@RequestBody DecisionManage decisionManage) {
        return JsonResult.success(decisionManageService.calculationChartSort(decisionManage));
    }

    /**
     * 更新权利人和权数
     *
     * @param decisionManage
     * @return
     */
    @ApiOperation("更新权利人和权数")
    @PostMapping("/updateDecisionPlayerAndWeight")
    public JsonResult updateDecisionPlayerAndWeight(@RequestBody DecisionManage decisionManage) {
        decisionManageService.updateDecisionPlayerAndWeight(decisionManage);
        return JsonResult.success("权数更新成功");
    }

}
