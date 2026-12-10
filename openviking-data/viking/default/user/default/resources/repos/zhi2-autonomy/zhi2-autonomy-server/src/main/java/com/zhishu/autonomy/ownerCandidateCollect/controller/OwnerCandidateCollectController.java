package com.zhishu.autonomy.ownerCandidateCollect.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectDto;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectListVo;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectQueryDto;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectVo;
import com.zhishu.autonomy.ownerCandidateCollect.service.OwnerCandidateCollectService;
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
* 业主候选人征集Controller
*
* @author zhishu
* @date 2023-11-21
*/
@Api(tags = "业主候选人征集")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCandidateCollect")
public class OwnerCandidateCollectController extends BaseController {

    @Autowired
    private OwnerCandidateCollectService ownerCandidateCollectService;

    /**
    * 查询业主候选人征集列表
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:list")
    @ApiOperation("查询业主候选人征集列表")
    @GetMapping("/page")
    public PageResult<OwnerCandidateCollectListVo> page(
    @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
    @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
    OwnerCandidateCollectQueryDto queryDto) {
    IPage<OwnerCandidateCollectListVo> page = ownerCandidateCollectService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
     * 查询业主候选人征集列表
     */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:list")
    @ApiOperation("查询已结束征集列表")
    @GetMapping("/pageFinished")
    public PageResult<OwnerCandidateCollectListVo> pageFinished(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCandidateCollectQueryDto queryDto) {
        IPage<OwnerCandidateCollectListVo> page = ownerCandidateCollectService.pageFinished(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
    * 导出业主候选人征集列表
    */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:export")
    @Log(title = "业主候选人征集" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCandidateCollectQueryDto queryDto) throws IOException {
        List<OwnerCandidateCollectVo> list = ownerCandidateCollectService.list(queryDto);
        ExcelUtil<OwnerCandidateCollectVo> util = new ExcelUtil<OwnerCandidateCollectVo>(OwnerCandidateCollectVo. class);
        util.exportExcel(response, list, "业主候选人征集数据");
    }

    /**
    * 获取业主候选人征集详细信息
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:query")
    @ApiOperation("获取业主候选人征集详细信息")
    @GetMapping(value = "/{candidateCollectId}")
    public JsonResult<OwnerCandidateCollectVo> getByCandidateCollectId(
    @PathVariable("candidateCollectId") Long candidateCollectId) {
        return JsonResult.success(ownerCandidateCollectService.getByCandidateCollectId(candidateCollectId));
    }

    /**
    * 获取业主候选人征集详细信息
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:query")
    @ApiOperation("根据筹建申请获取最新已结束的征集")
    @GetMapping(value = "getLatestByPreparatoryApplyId")
    public JsonResult<OwnerCandidateCollectVo> getLatestByPreparatoryApplyId(@RequestParam("preparatoryApplyId") Long preparatoryApplyId,
                                                                       @RequestParam("businessType") String businessType) {
        return JsonResult.success(ownerCandidateCollectService.getLatestByPreparatoryApplyId(preparatoryApplyId, businessType));
    }

    /**
    * 新增业主候选人征集
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:add")
    @ApiOperation("新增业主候选人征集")
    @Log(title = "业主候选人征集" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) OwnerCandidateCollectDto ownerCandidateCollectDto) {
        Long candidateCollectId = ownerCandidateCollectService.add(ownerCandidateCollectDto);
        return JsonResult.success(candidateCollectId);
    }

    /**
    * 修改业主候选人征集
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:edit")
    @ApiOperation("修改业主候选人征集")
    @Log(title = "业主候选人征集" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) OwnerCandidateCollectDto ownerCandidateCollectDto) {
        return JsonResult.success(ownerCandidateCollectService.update(ownerCandidateCollectDto));
    }

    /**
    * 删除业主候选人征集
    */
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:remove")
    @ApiOperation("删除业主候选人征集")
    @Log(title = "业主候选人征集" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{candidateCollectIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> candidateCollectIds) {
        return JsonResult.success(ownerCandidateCollectService.deleteByIds(candidateCollectIds));
    }

    /**
     * 提交
     */
    @ApiOperation("提交备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:submit")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@Validated @RequestBody SubmitInfoDto dto) {
        ownerCandidateCollectService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审核
     */
    @ApiOperation("审批备案")
    @RequiresPermissions(value = "autonomy:ownerCandidateCollect:approval")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@Validated @RequestBody ApprovalInfoDto dto) {
        ownerCandidateCollectService.approval(dto);
        return JsonResult.success();
    }
}
