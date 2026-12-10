package com.zhishu.autonomy.decisionSortWeight.controller;

import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.service.DecisionSortWeightService;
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
 * 排序权重Controller
 *
 * @author zhishu
 * @date 2022-08-25
 */
@Api(tags = "排序权重")
@RestController
@RequestMapping("/v2.0/autonomy/decisionSortWeight")
public class DecisionSortWeightController extends BaseController {

    @Autowired
    private DecisionSortWeightService decisionSortWeightService;

    /**
     * 查询排序权重列表
     */
    @ApiOperation("查询排序权重列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionSortWeight> page(DecisionSortWeight decisionSortWeight) {
        startPage();
        List<DecisionSortWeight> list = decisionSortWeightService.list(decisionSortWeight);
        return getDataTable(list);
    }

    /**
     * 导出排序权重列表
     */
    @ApiOperation("导出排序权重列表")
    @Log(title = "排序权重", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionSortWeight decisionSortWeight) throws IOException {
        List<DecisionSortWeight> list = decisionSortWeightService.list(decisionSortWeight);
        ExcelUtil<DecisionSortWeight> util = new ExcelUtil<DecisionSortWeight>(DecisionSortWeight.class,new DictProviderImpl());
        util.exportExcel(response, list, "排序权重数据");
    }

    /**
     * 获取排序权重详细信息
     */
    @ApiOperation("获取排序权重详细信息")
    @GetMapping(value = "/{decisionSortWeightId}")
    public JsonResult getInfo(@PathVariable("decisionSortWeightId") Long decisionSortWeightId) {
        return JsonResult
                .success(decisionSortWeightService.getByDecisionSortWeightId(decisionSortWeightId));
    }

    /**
     * 新增排序权重
     */
    @ApiOperation("新增排序权重")
    @Log(title = "排序权重", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionSortWeight decisionSortWeight) {
        decisionSortWeightService.add(decisionSortWeight);
        return JsonResult.success(decisionSortWeight.getDecisionSortWeightId());
    }

    /**
     * 修改排序权重
     */
    @ApiOperation("修改排序权重")
    @Log(title = "排序权重", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionSortWeight decisionSortWeight) {
        return toAjax(decisionSortWeightService.update(decisionSortWeight));
    }

    /**
     * 删除排序权重
     */
    @ApiOperation("删除排序权重")
    @Log(title = "排序权重", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{sortWeightIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] sortWeightIds) {
        return toAjax(decisionSortWeightService.deleteByDecisionSortWeightIds(sortWeightIds));
    }
}
