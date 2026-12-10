package com.zhishu.autonomy.ownerCandidateConfirm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyListVo;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.*;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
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
* 业主候选人征集确认Controller
*
* @author zhishu
* @date 2023-11-23
*/
@Api(tags = "业主候选人征集确认")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCandidateConfirm")
public class OwnerCandidateConfirmController extends BaseController {

    @Autowired
    private OwnerCandidateConfirmService ownerCandidateConfirmService;

    /**
    * 查询业主候选人征集确认列表
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:list")
    @ApiOperation("查询业主候选人征集确认列表")
    @GetMapping("/page")
    public PageResult<OwnerCandidateConfirmListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCandidateConfirmQueryDto queryDto) {
        IPage<OwnerCandidateConfirmListVo> page = ownerCandidateConfirmService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 查询业主候选人征集确认列表
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:list")
    @ApiOperation("查询征集确认候选人列表")
    @GetMapping("/pageApply")
    public PageResult<OwnerCandidateApplyListVo> pageApply(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "candidateConfirmId") Long candidateConfirmId) {
        IPage<OwnerCandidateApplyListVo> page = ownerCandidateConfirmService.pageApply(pageNum, pageSize, candidateConfirmId);
        return new PageResult<>(page);
    }

    /**
    * 导出业主候选人征集确认列表
    */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:export")
    @Log(title = "业主候选人征集确认" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCandidateConfirmQueryDto queryDto) throws IOException {
        List<OwnerCandidateConfirmVo> list = ownerCandidateConfirmService.list(queryDto);
        ExcelUtil<OwnerCandidateConfirmVo> util = new ExcelUtil<OwnerCandidateConfirmVo>(OwnerCandidateConfirmVo. class);
        util.exportExcel(response, list, "业主候选人征集确认数据");
    }

    /**
    * 获取业主候选人征集确认详细信息
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:query")
    @ApiOperation("获取业主候选人征集确认详细信息")
    @GetMapping(value = "/{candidateConfirmId}")
    public JsonResult<OwnerCandidateConfirmVo> getByCandidateConfirmId(
    @PathVariable("candidateConfirmId") Long candidateConfirmId) {
        return JsonResult.success(ownerCandidateConfirmService.getByCandidateConfirmId(candidateConfirmId));
    }

    /**
    * 新增业主候选人征集确认
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:add")
    @ApiOperation("新增业主候选人征集确认")
    @Log(title = "业主候选人征集确认" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) OwnerCandidateConfirmDto ownerCandidateConfirmDto) {
        Long candidateConfirmId = ownerCandidateConfirmService.add(ownerCandidateConfirmDto);
        return JsonResult.success(candidateConfirmId);
    }

    /**
    * 征集确认添加人选
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:add")
    @ApiOperation("征集确认添加人选")
    @Log(title = "征集确认添加人选" , businessType = BusinessType.INSERT)
    @PostMapping("/addByApply")
    public JsonResult<Long> addByApply(@RequestBody @Validated(Insert.class) OwnerCandidateConfirmApplyDto addApplyDto) {
        Long candidateConfirmId = ownerCandidateConfirmService.addByApply(addApplyDto);
        return JsonResult.success(candidateConfirmId);
    }

    /**
    * 修改业主候选人征集确认
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:edit")
    @ApiOperation("修改业主候选人征集确认")
    @Log(title = "业主候选人征集确认" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) OwnerCandidateConfirmDto ownerCandidateConfirmDto) {
        return JsonResult.success(ownerCandidateConfirmService.update(ownerCandidateConfirmDto));
    }

    /**
    * 删除业主候选人征集确认
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:remove")
    @ApiOperation("删除业主候选人征集确认")
    @Log(title = "业主候选人征集确认" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{candidateConfirmIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> candidateConfirmIds) {
        return JsonResult.success(ownerCandidateConfirmService.deleteByIds(candidateConfirmIds));
    }

    /**
     * 征集确认删除人选
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:remove")
    @ApiOperation("征集确认删除人选")
    @Log(title = "征集确认删除人选" , businessType = BusinessType.INSERT)
    @PostMapping("/deleteApply")
    public JsonResult<Long> deleteApply(@RequestBody @Validated(Insert.class) OwnerCandidateConfirmApplyDto deleteApplyDto) {
        ownerCandidateConfirmService.deleteApply(deleteApplyDto);
        return JsonResult.success();
    }

    /**
     * 提交
     */
    @ApiOperation("提交备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:submit")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@Validated @RequestBody SubmitInfoDto dto) {
        ownerCandidateConfirmService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审核
     */
    @ApiOperation("审批备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateConfirm:approval")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@Validated @RequestBody ApprovalInfoDto dto) {
        ownerCandidateConfirmService.approval(dto);
        return JsonResult.success();
    }
}
