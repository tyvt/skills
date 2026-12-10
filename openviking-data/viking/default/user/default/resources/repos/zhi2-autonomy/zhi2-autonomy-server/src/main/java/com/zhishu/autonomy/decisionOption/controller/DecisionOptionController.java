package com.zhishu.autonomy.decisionOption.controller;

import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 表决项Controller
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Api(tags = "表决项")
@RestController
@RequestMapping("/v2.0/autonomy/decisionOption")
public class DecisionOptionController extends BaseController {

    @Autowired
    private DecisionOptionService decisionOptionService;
    @Autowired
    private DecisionOptionMapper decisionOptionMapper;

    /**
     * 查询表决项列表
     */
    @ApiOperation("查询表决项列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionOption> page(DecisionOption decisionOption) {
        startPage();
        decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
        List<DecisionOption> list = decisionOptionService.list(decisionOption);
        TableDataInfo dataTable = getDataTable(list);

        DecisionOption query = new DecisionOption();
        query.setTheState(DataConstants.TheState.VALID);
        query.setDecisionId(decisionOption.getDecisionId());
        query.setBizState(FlowableConstants.BizState.FINISHED);
        List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(query);
        Map map = new HashMap();
        if (optionList != null && !optionList.isEmpty()) {
            map.put("waiver", optionList.get(0));
        }
        dataTable.setCostMap(map);
        return dataTable;
    }

    /**
     * 导出表决项列表
     */
    @ApiOperation("导出表决项列表")
    @Log(title = "表决项", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionOption decisionOption) throws IOException {
        List<DecisionOption> list = decisionOptionService.list(decisionOption);
        ExcelUtil<DecisionOption> util = new ExcelUtil<DecisionOption>(DecisionOption.class, new DictProviderImpl());
        util.exportExcel(response, list, "表决项数据");
    }

    /**
     * 获取表决项详细信息
     */
    @ApiOperation("获取表决项详细信息")
    @GetMapping(value = "/{decisionOptionId}")
    public JsonResult<DecisionOption> getInfo(@PathVariable("decisionOptionId") Long decisionOptionId) {
        return JsonResult
                .success(decisionOptionService.getByDecisionOptionId(decisionOptionId));
    }

    /**
     * 新增表决项
     */
    @ApiOperation("新增表决项")
    @Log(title = "表决项", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody @Validated(Insert.class) DecisionOption decisionOption) {
        decisionOptionService.add(decisionOption);
        return JsonResult.success(decisionOption.getDecisionOptionId());
    }

    /**
     * 修改表决项
     */
    @ApiOperation("修改表决项")
    @Log(title = "表决项", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody @Validated(Edit.class) DecisionOption decisionOption) {
        return toAjax(decisionOptionService.update(decisionOption));
    }

    /**
     * 删除表决项
     */
    @ApiOperation("删除表决项")
    @Log(title = "表决项", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{optionIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] optionIds) {
        return toAjax(decisionOptionService.deleteByDecisionOptionIds(optionIds));
    }


    /**
     * 新增表决项（为了处理上传多个附件问题)
     */
    @ApiOperation("新增表决项")
    @Log(title = "表决项", businessType = BusinessType.INSERT)
    @PostMapping("/insertByFile")
    public JsonResult insertByFile(@RequestBody DecisionOption decisionOption) {
        decisionOptionService.insertByFile(decisionOption);
        return JsonResult.success(decisionOption.getDecisionOptionId());
    }
}
