package com.zhishu.autonomy.decisionResult.controller;

import com.zhishu.autonomy.decisionResult.domain.DecisionManageResultVo;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import com.zhishu.autonomy.decisionResult.service.DecisionResultService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * 决策结果Controller
 * @author zhishu
 * @date 2022-07-04
 */
@Api(tags = "决策结果")
@RestController
@RequestMapping("/v2.0/autonomy/decisionResult")
public class DecisionResultController extends BaseController {

    @Autowired
    private DecisionResultService decisionResultService;

    /**
     * 查询决策结果列表
     */
    @ApiOperation("查询决策结果列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionResult> page(DecisionResult decisionResult) {
        startPage();
        List<DecisionResult> list = decisionResultService.list(decisionResult);
        return getDataTable(list);
    }

    /**
     * 导出决策结果列表
     */
    @ApiOperation("导出决策结果列表")
    @Log(title = "决策结果", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionResult decisionResult) throws IOException {
        List<DecisionResult> list = decisionResultService.list(decisionResult);
        ExcelUtil<DecisionResult> util = new ExcelUtil<DecisionResult>(DecisionResult.class, new DictProviderImpl());
        util.exportExcel(response, list, "决策结果数据");
    }

    /**
     * 获取决策结果详细信息
     */
    @ApiOperation("获取决策结果详细信息")
    @GetMapping(value = "/{resultId}")
    public JsonResult<DecisionResult> getInfo(@PathVariable("resultId") Long resultId) {
        return JsonResult
                .success(decisionResultService.getByDecisionResultId(resultId));
    }

    /**
     * 新增决策结果
     */
    @ApiOperation("新增决策结果")
    @Log(title = "决策结果", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionResult decisionResult) {
        decisionResultService.add(decisionResult);
        return JsonResult.success(decisionResult.getDecisionResultId());
    }

    /**
     * 修改决策结果
     */
    @ApiOperation("修改决策结果")
    @Log(title = "决策结果", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionResult decisionResult) {
        return toAjax(decisionResultService.update(decisionResult));
    }

    /**
     * 删除决策结果
     */
    @ApiOperation("删除决策结果")
    @Log(title = "决策结果", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{resultIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] resultIds) {
        return toAjax(decisionResultService.deleteByDecisionResultIds(resultIds));
    }

    /**
     * 多议题新增决策结果
     */
    @ApiOperation("多议题新增决策结果")
    @Log(title = "多议题决策结果", businessType = BusinessType.INSERT)
    @PostMapping("/manage")
    public JsonResult addManageDecisionResult(@RequestBody DecisionManageResultVo decisionManageResultVo) {
        decisionResultService.addManageDecisionResult(decisionManageResultVo);
        return JsonResult.success();
    }

    /**
     * 多议题修改决策结果
     */
    @ApiOperation("多议题修改决策结果")
    @Log(title = "多议题决策结果", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/manage", headers = "zs-method=put")
    public JsonResult updateManageDecisionResult(@RequestBody DecisionManageResultVo decisionManageResultVo) {
        decisionResultService.updateManageDecisionResult(decisionManageResultVo);
        return JsonResult.success();
    }
}
