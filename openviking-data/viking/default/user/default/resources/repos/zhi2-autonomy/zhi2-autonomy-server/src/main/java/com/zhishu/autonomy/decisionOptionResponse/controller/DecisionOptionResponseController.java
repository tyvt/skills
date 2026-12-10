package com.zhishu.autonomy.decisionOptionResponse.controller;

import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.service.DecisionOptionResponseService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.domain.AjaxResult;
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
 * 决项决策Controller
 *
 * @author zhishu
 * @date 2022-06-27
 */
@Api(tags = "决项决策")
@RestController
@RequestMapping("/v2.0/autonomy/decisionOptionResponse")
public class DecisionOptionResponseController extends BaseController {

    @Autowired
    private DecisionOptionResponseService decisionOptionResponseService;

    /**
     * 查询决项决策列表
     */
    @ApiOperation("查询决项决策列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionOptionResponse> page(DecisionOptionResponse decisionOptionResponse) {
        startPage();
        List<DecisionOptionResponse> list = decisionOptionResponseService.list(decisionOptionResponse);
        return getDataTable(list);
    }

    /**
     * 导出决项决策列表
     */
    @ApiOperation("导出决项决策列表")
    @Log(title = "决项决策", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionOptionResponse decisionOptionResponse) throws IOException {
        List<DecisionOptionResponse> list = decisionOptionResponseService.list(decisionOptionResponse);
        ExcelUtil<DecisionOptionResponse> util = new ExcelUtil<DecisionOptionResponse>(DecisionOptionResponse.class,new DictProviderImpl());
        util.exportExcel(response, list, "决项决策数据");
    }

    /**
     * 获取决项决策详细信息
     */
    @ApiOperation("获取决项决策详细信息")
    @GetMapping(value = "/{optionDecisionId}")
    public JsonResult<DecisionOptionResponse> getInfo(@PathVariable("optionDecisionId") Long optionDecisionId) {
        return JsonResult
                .success(decisionOptionResponseService.getByDecisionOptionResponseId(optionDecisionId));
    }

    /**
     * 新增决项决策
     */
    @ApiOperation("新增决项决策")
    @Log(title = "决项决策", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionOptionResponse decisionOptionResponse) {
        decisionOptionResponseService.add(decisionOptionResponse);
        return JsonResult.success(decisionOptionResponse.getDecisionOptionResponseId());
    }

    /**
     * 修改决项决策
     */
    @ApiOperation("修改决项决策")
    @Log(title = "决项决策", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionOptionResponse decisionOptionResponse) {
        return toAjax(decisionOptionResponseService.update(decisionOptionResponse));
    }

    /**
     * 删除决项决策
     */
    @ApiOperation("删除决项决策")
    @Log(title = "决项决策", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{optionDecisionIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] optionDecisionIds) {
        return toAjax(decisionOptionResponseService.deleteByDecisionOptionResponseIds(optionDecisionIds));
    }
}
