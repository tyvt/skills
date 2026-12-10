package com.zhishu.autonomy.ownerCandidateApply.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyDto;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyListVo;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyQueryDto;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyVo;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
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
 * 业代报名Controller
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Api(tags = "业代报名")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCandidateApply")
public class OwnerCandidateApplyController extends BaseController {

    @Autowired
    private OwnerCandidateApplyService ownerCandidateApplyService;

    /**
     * 查询业代报名列表
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:list")
    @ApiOperation("查询业代报名列表")
    @GetMapping("/page")
    public PageResult<OwnerCandidateApplyListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCandidateApplyQueryDto queryDto) {
        IPage<OwnerCandidateApplyListVo> page = ownerCandidateApplyService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出业代报名列表
     */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:export")
    @Log(title = "业代报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCandidateApplyQueryDto queryDto) throws IOException {
        List<OwnerCandidateApplyVo> list = ownerCandidateApplyService.list(queryDto);
        ExcelUtil<OwnerCandidateApplyVo> util = new ExcelUtil<OwnerCandidateApplyVo>(OwnerCandidateApplyVo.class);
        util.exportExcel(response, list, "业代报名数据");
    }

    /**
     * 获取业代报名详细信息
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:query")
    @ApiOperation("获取业代报名详细信息")
    @GetMapping(value = "/{candidateApplyId}")
    public JsonResult<OwnerCandidateApplyVo> getByCandidateApplyId(
            @PathVariable("candidateApplyId") Long candidateApplyId) {
        return JsonResult.success(ownerCandidateApplyService.getByCandidateApplyId(candidateApplyId));
    }

    /**
     * 获取业主候选人征集详细信息
     */
    @ApiOperation("根据公告Id查询征集")
    @GetMapping(value = "/getByMsgId/{msgId}")
    public JsonResult<OwnerCandidateApplyVo> getByMsgId(
            @PathVariable("msgId") Long msgId) {
        return JsonResult.success(ownerCandidateApplyService.getByMsgId(msgId));
    }

    /**
     * 新增业代报名
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:add")
    @ApiOperation("新增业代报名")
    @Log(title = "业代报名", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) OwnerCandidateApplyDto ownerCandidateApplyDto) {
        Long candidateApplyId = ownerCandidateApplyService.add(ownerCandidateApplyDto);
        return JsonResult.success(candidateApplyId);
    }

    /**
     * 修改业代报名
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:edit")
    @ApiOperation("修改业代报名")
    @Log(title = "业代报名", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) OwnerCandidateApplyDto ownerCandidateApplyDto) {
        return JsonResult.success(ownerCandidateApplyService.update(ownerCandidateApplyDto));
    }

    /**
     * 撤回
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:edit")
    @ApiOperation("业代报名撤回")
    @Log(title = "业代报名", businessType = BusinessType.UPDATE)
    @PostMapping(value = "/updateApplyState")
    public JsonResult<Boolean> updateApplyState(@RequestBody @Validated(Edit.class) OwnerCandidateApplyDto ownerCandidateApplyDto) {
        return JsonResult.success(ownerCandidateApplyService.updateApplyState(ownerCandidateApplyDto));
    }

    /**
     * 删除业代报名
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:remove")
    @ApiOperation("删除业代报名")
    @Log(title = "业代报名", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{candidateApplyIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> candidateApplyIds) {
        return JsonResult.success(ownerCandidateApplyService.deleteByIds(candidateApplyIds));
    }

    /**
     * 提交
     */
    @ApiOperation("提交备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:submit")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@Validated @RequestBody SubmitInfoDto dto) {
        ownerCandidateApplyService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审核
     */
    @ApiOperation("审批备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateApply:approval")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@Validated @RequestBody ApprovalInfoDto dto) {
        ownerCandidateApplyService.approval(dto);
        return JsonResult.success();
    }

    /**
     * 查询决策范围选择楼盘表
     *
     * @param candidateCollectId
     */
    @ApiOperation("查询决策范围选择楼盘表")
    @GetMapping("/listBuildingFloorVo")
    public JsonResult<List<BuildingFloorVo>> listBuildingFloorVo(@RequestParam("candidateCollectId") Long candidateCollectId) {
        List<BuildingFloorVo> list = ownerCandidateApplyService.listBuildingFloorVo(candidateCollectId);
        return JsonResult.success(list);
    }
}
