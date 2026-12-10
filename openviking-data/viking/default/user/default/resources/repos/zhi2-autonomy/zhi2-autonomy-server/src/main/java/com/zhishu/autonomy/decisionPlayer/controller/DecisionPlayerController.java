package com.zhishu.autonomy.decisionPlayer.controller;

import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.service.DecisionPlayerService;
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
 * 决策需参与人Controller
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Api(tags = "决策需参与人")
@RestController
@RequestMapping("/v2.0/autonomy/decisionPlayer")
public class DecisionPlayerController extends BaseController {

    @Autowired
    private DecisionPlayerService decisionPlayerService;

    /**
     * 查询决策需参与人列表
     */
    @ApiOperation("查询决策需参与人列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionPlayer> page(DecisionPlayer decisionPlayer) {
        startPage();
        List<DecisionPlayer> list = decisionPlayerService.list(decisionPlayer);
        return getDataTable(list);
    }


    /**
     * 导出决策需参与人列表
     */
    @ApiOperation("导出决策需参与人列表")
    @Log(title = "决策需参与人", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionPlayer decisionPlayer) throws IOException {
        List<DecisionPlayer> list = decisionPlayerService.list(decisionPlayer);
        ExcelUtil<DecisionPlayer> util = new ExcelUtil<DecisionPlayer>(DecisionPlayer.class, new DictProviderImpl());
        util.exportExcel(response, list, "决策需参与人数据");
    }

    /**
     * 获取决策需参与人详细信息
     */
    @ApiOperation("获取决策需参与人详细信息")
    @GetMapping(value = "/{decisionPlayerId}")
    public JsonResult<DecisionPlayer> getInfo(@PathVariable("decisionPlayerId") Long decisionPlayerId) {
        return JsonResult
                .success(decisionPlayerService.getByDecisionPlayerId(decisionPlayerId));
    }

    /**
     * 新增决策需参与人
     */
    @ApiOperation("新增决策需参与人")
    @Log(title = "决策需参与人", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionPlayer decisionPlayer) {
        decisionPlayerService.add(decisionPlayer);
        return JsonResult.success(decisionPlayer.getDecisionPlayerId());
    }

    /**
     * 修改决策需参与人
     */
    @ApiOperation("修改决策需参与人")
    @Log(title = "决策需参与人", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionPlayer decisionPlayer) {
        return toAjax(decisionPlayerService.update(decisionPlayer));
    }

    /**
     * 删除决策需参与人
     */
    @ApiOperation("删除决策需参与人")
    @Log(title = "决策需参与人", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionPlayerIds}", headers = "zs-method=delete")
    public JsonResult deleteByIds(@PathVariable Long[] decisionPlayerIds) {
        return toAjax(decisionPlayerService.deleteByDecisionPlayerIds(decisionPlayerIds));
    }
}
