package com.zhishu.autonomy.regulationChange.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

import com.zhishu.autonomy.regulation.domain.RegulationListVo;
import com.zhishu.autonomy.regulation.domain.RegulationQueryDto;
import com.zhishu.autonomy.regulationChange.domain.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.regulationChange.service.TRegulationChangeService;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.security.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

/**
 * 规则/规约变更Controller
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Api(tags = "规则/规约变更")
@RestController
@RequestMapping("/v2.0/autonomy/regulationChange")
public class TRegulationChangeController extends BaseController {

    @Autowired
    private TRegulationChangeService tRegulationChangeService;

    /**
     * 查询规则/规约变更列表
     */
    @RequiresPermissions(value = "autonomy:regulationChange:list")
    @ApiOperation("查询规则/规约变更列表")
    @GetMapping("/page")
    public PageResult<TRegulationChangeListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
        TRegulationChangeQueryDto queryDto) {
        IPage<TRegulationChangeListDto> page = tRegulationChangeService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出规则/规约变更列表
     */
    @RequiresPermissions(value = "autonomy:regulationChange:export")
    @Log(title = "规则/规约变更" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TRegulationChangeQueryDto queryDto) throws IOException {
        List<TRegulationChangeListDto> list = tRegulationChangeService.list(queryDto);
        ExcelUtil<TRegulationChangeListDto> util = new ExcelUtil<TRegulationChangeListDto>(TRegulationChangeListDto.class);
        util.exportExcel(response, list, "规则/规约变更数据");
    }

    /**
     * 获取规则/规约变更详细信息
     */
    @RequiresPermissions(value = "autonomy:regulationChange:query")
    @ApiOperation("获取规则/规约变更详细信息")
    @GetMapping(value = "/{platformTenantId}")
    public JsonResult<TRegulationChangeDto> getByPlatformTenantId(
            @PathVariable("platformTenantId") Long platformTenantId) {
        return JsonResult.success(tRegulationChangeService.getByPlatformTenantId(platformTenantId));
    }

    /**
     * 新增规则/规约变更
     */
    @RequiresPermissions(value = "autonomy:regulationChange:add")
    @ApiOperation("新增规则/规约变更")
    @Log(title = "规则/规约变更" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) TRegulationChangeSaveDto tRegulationChangeSaveDto) {
        Long platformTenantId = tRegulationChangeService.add(tRegulationChangeSaveDto);
        return JsonResult.success(platformTenantId);
    }

    /**
     * 修改规则/规约变更
     */
    @RequiresPermissions(value = "autonomy:regulationChange:edit")
    @ApiOperation("修改规则/规约变更")
    @Log(title = "规则/规约变更" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) TRegulationChangeSaveDto tRegulationChangeSaveDto) {
        return JsonResult.success(tRegulationChangeService.update(tRegulationChangeSaveDto));
    }

    /**
     * 删除规则/规约变更
     */
    @RequiresPermissions(value = "autonomy:regulationChange:remove")
    @ApiOperation("删除规则/规约变更")
    @Log(title = "规则/规约变更" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@RequestBody TRegulationChangeDeleteDto deleteDto) {
        return JsonResult.success(tRegulationChangeService.deleteByIds(deleteDto.getIds()));
    }

    /**
     * 提交备案申请
     */
    @ApiOperation("提交备案申请")
    @Log(title = "备案申请", businessType = BusinessType.UPDATE)
    @RequiresPermissions(value = "autonomy:regulationChange:submit")
    @PostMapping(value = "/submit")
    public JsonResult<Boolean> submit(@RequestBody @Validated SubmitInfoDto dto) {
        tRegulationChangeService.submit(dto);
        return JsonResult.success(true);
    }

    /**
     * 审批备案申请
     */
    @ApiOperation("审批备案申请")
    @Log(title = "备案申请", businessType = BusinessType.UPDATE)
    @RequiresPermissions(value = "autonomy:regulationChange:approval")
    @PostMapping(value = "/approval")
    public JsonResult<Boolean> approval(@RequestBody ApprovalInfoDto dto) {
        tRegulationChangeService.approval(dto);
        return JsonResult.success(true);
    }


    /**
     * 查询已备案规则/规约列表
     */
    @ApiOperation("查询已备案规则/规约列表")
    @GetMapping("/finishedRegulationPage")
    public PageResult<RegulationListVo> finishedRegulationPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            FinishedRegulationQueryDto queryDto) {
        IPage<RegulationListVo> page = tRegulationChangeService.finishedRegulationPage(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

}
