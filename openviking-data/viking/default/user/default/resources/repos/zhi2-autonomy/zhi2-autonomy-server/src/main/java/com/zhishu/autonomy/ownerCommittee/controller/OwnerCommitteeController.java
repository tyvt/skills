package com.zhishu.autonomy.ownerCommittee.controller;

import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommittee;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeDto;
import com.zhishu.autonomy.ownerCommittee.domain.OwnerCommitteeVo;
import com.zhishu.autonomy.ownerCommittee.service.OwnerCommitteeService;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 业主委员会备案Controller
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Api(tags = "业主委员会备案")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommittee")
public class OwnerCommitteeController extends BaseController {

    @Autowired
    private OwnerCommitteeService ownerCommitteeService;

    /**
     * 查询业主委员会备案列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:list")
    @ApiOperation("查询业主委员会备案列表")
    @DataScope(deptAlias = "t_owner_committee", userAlias = "t_owner_committee")
    @GetMapping("/page")
    public TableDataInfo page(OwnerCommittee ownerCommittee) {
        startPage();
        List<OwnerCommitteeVo> list = ownerCommitteeService.listVo(ownerCommittee);
        return getDataTable(list);
    }

    /**
     * 查询历届业委会信息
     */
    @ApiOperation("查询历届业委会信息")
    @GetMapping("/pagePreviousByComplexId")
    public PageResult<OwnerCommitteeDto> pagePreviousByComplexId(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "complexId", required = true) Long complexId) {
        return new PageResult<>(ownerCommitteeService.pagePreviousByComplexId(pageNum, pageSize, complexId));
    }

    /**
     * 查询当届业委会信息
     */
    @ApiOperation("查询当届业委会信息")
    @GetMapping("/getCurrentByComplexId/{complexId}")
    public JsonResult<OwnerCommitteeDto> getCurrentByComplexId(@PathVariable("complexId") Long complexId) {
        return ownerCommitteeService.getCurrentByComplexId(complexId);
    }

    /**
     * 导出业主委员会备案列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:export")
    @ApiOperation("导出业主委员会备案列表")
    @Log(title = "业主委员会备案", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommittee ownerCommittee) {
        List<OwnerCommittee> list = ownerCommitteeService.list(ownerCommittee);
        ExcelUtil<OwnerCommittee> util = new ExcelUtil<>(OwnerCommittee.class);
        util.exportExcel(response, list, "业主委员会备案数据");
    }

    /**
     * 获取业主委员会备案详细信息
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:query")
    @ApiOperation("获取业主委员会备案详细信息")
    @GetMapping(value = "/{committeeId}")
    public JsonResult<?> getByCommitteeId(@PathVariable("committeeId") Long committeeId) {
        return JsonResult.success(ownerCommitteeService.getByCommitteeId(committeeId));
    }

    /**
     * 新增业主委员会备案
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:add")
    @ApiOperation("新增业主委员会备案")
    @Log(title = "业主委员会备案", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommittee ownerCommittee) {
        ownerCommitteeService.add(ownerCommittee);
        return JsonResult.success(ownerCommittee.getCommitteeId());
    }

    /**
     * 修改业主委员会备案
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:edit")
    @ApiOperation("修改业主委员会备案")
    @Log(title = "业主委员会备案", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody OwnerCommittee ownerCommittee) {
        int rows = ownerCommitteeService.update(ownerCommittee);
        return JsonResult.success(rows);
    }

    /**
     * 删除业主委员会备案
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:remove")
    @ApiOperation("删除业主委员会备案")
    @Log(title = "业主委员会备案", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeIds}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] committeeIds) {
        int rows = ownerCommitteeService.deleteByIds(committeeIds);
        return JsonResult.success(rows);
    }

    /**
     * 提前结束任期
     */
    @RequiresPermissions(value = "autonomy:ownerCommittee:edit")
    @ApiOperation("提前结束任期")
    @PostMapping(value = "/endTermById/{committeeId}")
    public JsonResult<Boolean> endTermById(@PathVariable("committeeId") Long committeeId) {
        ownerCommitteeService.endTermById(committeeId);
        return JsonResult.success();
    }

    /**
     * 提交
     */
    @ApiOperation("提交")
    @Log(title = "提交", businessType = BusinessType.UPDATE)
    @RequiresPermissions(value = "autonomy:ownerCommittee:submit")
    @PostMapping("/submit")
    public JsonResult submit(@RequestBody SubmitInfoDto dto) {
        ownerCommitteeService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批
     */
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    @RequiresPermissions(value = "autonomy:ownerCommittee:approval")
    public JsonResult approval(@RequestBody ApprovalInfoDto dto) {
        ownerCommitteeService.approval(dto);
        return JsonResult.success();
    }
}
