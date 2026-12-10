package com.zhishu.autonomy.ownerCommitteeElection.controller;

import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElectionDecision;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 业委会选举申请Controller
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Api(tags = "业委会选举申请")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeElection")
public class OwnerCommitteeElectionController extends BaseController {

    @Autowired
    private OwnerCommitteeElectionService committeeElectionService;

    /**
     * 查询业委会选举申请列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:list")
    @DataScope(deptAlias = "d", userAlias = "d")
    @ApiOperation("查询业委会选举申请列表")
    @GetMapping("/page")
    public TableDataInfo page(OwnerCommitteeElection ownerCommitteeElection) {
        startPage();
        List<OwnerCommitteeElection> list = committeeElectionService.list(ownerCommitteeElection);
        return getDataTable(list);
    }

    /**
     * 导出业委会选举申请列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:export")
    @ApiOperation("导出业委会选举申请列表")
    @Log(title = "业委会选举申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeElection ownerCommitteeElection) throws IOException {
        List<OwnerCommitteeElection> list = committeeElectionService.list(ownerCommitteeElection);
        ExcelUtil<OwnerCommitteeElection> util = new ExcelUtil<OwnerCommitteeElection>(OwnerCommitteeElection.class);
        util.exportExcel(response, list, "业委会选举申请数据");
    }

    /**
     * 获取业委会选举申请详细信息
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:query")
    @ApiOperation("获取业委会选举申请详细信息")
    @GetMapping(value = "/{committeeElectionId}")
    public JsonResult<?> getByCommitteeElectionId(@PathVariable("committeeElectionId") Long committeeElectionId) {
        return JsonResult.success(committeeElectionService.getByCommitteeElectionId(committeeElectionId));
    }

    /**
     * 新增业委会选举申请
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:add")
    @ApiOperation("新增业委会选举申请")
    @Log(title = "业委会选举申请", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommitteeElection ownerCommitteeElection) {
        return JsonResult.success(committeeElectionService.add(ownerCommitteeElection));
    }

    /**
     * 修改业委会选举申请
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:edit")
    @ApiOperation("修改业委会选举申请")
    @Log(title = "业委会选举申请", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody OwnerCommitteeElection ownerCommitteeElection) {
        return toAjax(committeeElectionService.update(ownerCommitteeElection));
    }

    /**
     * 删除业委会选举申请
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:remove")
    @ApiOperation("删除业委会选举申请")
    @Log(title = "业委会选举申请", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeElectionIds}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] committeeElectionIds) {
        return toAjax(committeeElectionService.deleteByIds(committeeElectionIds));
    }

    /**
     * 提交
     *
     * @param dto
     * @return
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:submit")
    @ApiOperation("提交")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@RequestBody SubmitInfoDto dto) {
        committeeElectionService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批
     *
     * @param dto
     * @return
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeElection:approval")
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@RequestBody ApprovalInfoDto dto) {
        committeeElectionService.approval(dto);
        return JsonResult.success();
    }

    /**
     * 创建表决
     *
     * @param dto
     * @return
     */
    @ApiOperation("创建表决")
    @PostMapping(value = "/decision")
    public JsonResult<Long> decision(@RequestBody @Validated OwnerCommitteeElectionDecision dto) {
        Long decisionId = committeeElectionService.decision(dto);
        return JsonResult.success(decisionId);
    }
}
