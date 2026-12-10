package com.zhishu.autonomy.decisionWeightRange.controller;

import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;
import com.zhishu.autonomy.decisionWeightRange.service.DecisionWeightRangeService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.exception.ServiceException;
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
 * 决策权数范围Controller
 *
 * @author zhishu
 * @date 2022-06-28
 */
@Api(tags = "决策权数范围")
@RestController
@RequestMapping("/v2.0/autonomy/decisionWeightRange")
public class DecisionWeightRangeController extends BaseController {

    @Autowired
    private DecisionWeightRangeService decisionWeightRangeService;

    /**
     * 查询决策权数范围列表
     */
    @ApiOperation("查询决策权数范围列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionWeightRange> page(DecisionWeightRange decisionWeightRange) {
        startPage();
        List<DecisionWeightRange> list = decisionWeightRangeService
                .list(decisionWeightRange);
        return getDataTable(list);
    }

    /**
     * 导出决策权数范围列表
     */
    @ApiOperation("导出决策权数范围列表")
    @Log(title = "决策权数范围", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionWeightRange decisionWeightRange) throws IOException {
        List<DecisionWeightRange> list = decisionWeightRangeService
                .list(decisionWeightRange);
        ExcelUtil<DecisionWeightRange> util = new ExcelUtil<DecisionWeightRange>(DecisionWeightRange.class,new DictProviderImpl());
        util.exportExcel(response, list, "决策权数范围数据");
    }

    /**
     * 获取决策权数范围详细信息
     */
    @ApiOperation("获取决策权数范围详细信息")
    @GetMapping(value = "/{decisionWeight}")
    public JsonResult<DecisionWeightRange> getInfo(@PathVariable("decisionWeight") Long decisionWeight) {
        return JsonResult
                .success(decisionWeightRangeService.getByDecisionWeightId(decisionWeight));
    }

    /**
     * 新增决策权数范围
     */
    @ApiOperation("新增决策权数范围")
    @Log(title = "决策权数范围", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionWeightRange decisionWeightRange) {
        decisionWeightRangeService.add(decisionWeightRange);
        return JsonResult.success(decisionWeightRange.getDecisionWeightId());
    }

    /**
     * 修改决策权数范围
     */
    @ApiOperation("修改决策权数范围")
    @Log(title = "决策权数范围", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionWeightRange decisionWeightRange) {
        return toAjax(decisionWeightRangeService.update(decisionWeightRange));
    }

    /**
     * 删除决策权数范围
     */
    @ApiOperation("删除决策权数范围")
    @Log(title = "决策权数范围", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionWeights}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] decisionWeights) {
        return toAjax(decisionWeightRangeService.deleteByDecisionWeightIds(decisionWeights));
    }

    /**
     * 初始化权数范围
     */
    @ApiOperation("初始化权数范围")
    @GetMapping("/initialize")
    public JsonResult initialize(@RequestParam("decisionId") Long decisionId) {
        try {
            decisionWeightRangeService.initialize(decisionId);
        } catch (Exception e) {
            logger.error("异常：", e);
            throw new ServiceException("异常：" + e.getMessage());
        }
        return JsonResult.success();
    }
}
