package com.zhishu.autonomy.decisionOptionGroup.controller;

import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionGroup.service.DecisionOptionGroupService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 选项分组Controller
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Api(tags = "选项分组")
@RestController
@RequestMapping("/v2.0/autonomy/decisionOptionGroup")
public class DecisionOptionGroupController extends BaseController {

    @Autowired
    private DecisionOptionGroupService decisionOptionGroupService;

    @Autowired
    private DecisionOptionMapper decisionOptionMapper;

    /**
     * 查询选项分组列表
     */
    @ApiOperation("查询选项分组列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionOptionGroup> page(DecisionOptionGroup decisionOptionGroup) {
        startPage();
        List<DecisionOptionGroup> list = decisionOptionGroupService.list(decisionOptionGroup);
        TableDataInfo<DecisionOptionGroup> dataTable = getDataTable(list);

        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setDecisionId(decisionOptionGroup.getDecisionId());
        decisionOption.setBizState(FlowableConstants.BizState.FINISHED);
        List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
        Map map = new HashMap();
        map.put("waiver", new DecisionOption());
        if (optionList != null && !optionList.isEmpty()) {
            map.put("waiver", optionList.get(0));
        }
        dataTable.setCostMap(map);
        return dataTable;
    }

    /**
     * 导出选项分组列表
     */
    @ApiOperation("导出选项分组列表")
    @Log(title = "选项分组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionOptionGroup decisionOptionGroup) throws IOException {
        List<DecisionOptionGroup> list = decisionOptionGroupService.list(decisionOptionGroup);
        ExcelUtil<DecisionOptionGroup> util = new ExcelUtil<DecisionOptionGroup>(DecisionOptionGroup.class,new DictProviderImpl());
        util.exportExcel(response, list, "选项分组数据");
    }

    /**
     * 获取选项分组详细信息
     */
    @ApiOperation("获取选项分组详细信息")
    @GetMapping(value = "/{decisionOptionGroupId}")
    public JsonResult<DecisionOptionGroup> getInfo(@PathVariable("decisionOptionGroupId") Long decisionOptionGroupId) {
        return JsonResult
                .success(decisionOptionGroupService.getByDecisionOptionGroupId(decisionOptionGroupId));
    }

    /**
     * 新增选项分组
     */
    @ApiOperation("新增选项分组")
    @Log(title = "选项分组", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionOptionGroup decisionOptionGroup) {
        decisionOptionGroupService.add(decisionOptionGroup);
        return JsonResult.success(decisionOptionGroup.getDecisionOptionGroupId());
    }

    /**
     * 修改选项分组
     */
    @ApiOperation("修改选项分组")
    @Log(title = "选项分组", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionOptionGroup decisionOptionGroup) {
        return toAjax(decisionOptionGroupService.update(decisionOptionGroup));
    }

    /**
     * 删除选项分组
     */
    @ApiOperation("删除选项分组")
    @Log(title = "选项分组", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{optionGroupIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] optionGroupIds) {
        return toAjax(decisionOptionGroupService.deleteByDecisionOptionGroupIds(optionGroupIds));
    }
}
