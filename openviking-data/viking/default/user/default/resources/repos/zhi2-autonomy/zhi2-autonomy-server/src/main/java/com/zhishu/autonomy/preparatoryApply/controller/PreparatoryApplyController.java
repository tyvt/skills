package com.zhishu.autonomy.preparatoryApply.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplyDto;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplyListDto;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplyQueryDto;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplySaveDto;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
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
* 业主大会筹建申请Controller
*
* @author zhishu
* @date 2023-12-12
*/
@Api(tags = "业主大会筹建申请")
@RestController
@RequestMapping("/v2.0/autonomy/preparatoryApply")
public class PreparatoryApplyController extends BaseController {

    @Autowired
    private PreparatoryApplyService preparatoryApplyService;

    /**
     * 查询业主大会筹建申请列表
     */
    @RequiresPermissions(value = "autonomy:preparatoryApply:list")
    @ApiOperation("查询业主大会筹建申请列表")
    @GetMapping("/page")
    public PageResult<PreparatoryApplyListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            PreparatoryApplyQueryDto queryDto) {
        IPage<PreparatoryApplyListDto> page = preparatoryApplyService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }
    /**
    * 导出业主大会筹建申请列表
    */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:preparatoryApply:export")
    @Log(title = "业主大会筹建申请" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PreparatoryApplyQueryDto queryDto) throws IOException {
        List<PreparatoryApplyListDto> list = preparatoryApplyService.list(queryDto);
        ExcelUtil<PreparatoryApplyListDto> util = new ExcelUtil<PreparatoryApplyListDto>(PreparatoryApplyListDto.class);
        util.exportExcel(response, list, "业主大会筹建申请数据");
    }

    /**
    * 获取业主大会筹建申请详细信息
    */
    @RequiresPermissions(value = "autonomy:preparatoryApply:query")
    @ApiOperation("获取业主大会筹建申请详细信息")
    @GetMapping(value = "/{preparatoryApplyId}")
    public JsonResult<PreparatoryApplyDto> getByPreparatoryApplyId(
            @PathVariable("preparatoryApplyId") Long preparatoryApplyId) {
        return JsonResult.success(preparatoryApplyService.getByPreparatoryApplyId(preparatoryApplyId));
    }

    /**
    * 新增业主大会筹建申请
    */
    @RequiresPermissions(value = "autonomy:preparatoryApply:add")
    @ApiOperation("新增业主大会筹建申请")
    @Log(title = "业主大会筹建申请" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) PreparatoryApplySaveDto preparatoryApplySaveDto) {
        Long preparatoryApplyId = preparatoryApplyService.add(preparatoryApplySaveDto);
        return JsonResult.success(preparatoryApplyId);
    }

    /**
    * 修改业主大会筹建申请
    */
    @RequiresPermissions(value = "autonomy:preparatoryApply:edit")
    @ApiOperation("修改业主大会筹建申请")
    @Log(title = "业主大会筹建申请" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) PreparatoryApplySaveDto preparatoryApplySaveDto) {
        return JsonResult.success(preparatoryApplyService.update(preparatoryApplySaveDto));
    }

    /**
    * 删除业主大会筹建申请
    */
    @RequiresPermissions(value = "autonomy:preparatoryApply:remove")
    @ApiOperation("删除业主大会筹建申请")
    @Log(title = "业主大会筹建申请" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{preparatoryApplyIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> preparatoryApplyIds) {
        return JsonResult.success(preparatoryApplyService.deleteByIds(preparatoryApplyIds));
    }

    /**
     * 提交
     */
    @ApiOperation("提交备案")
    @RequiresPermissions(value = "autonomy:preparatoryApply:submit")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@Validated @RequestBody SubmitInfoDto dto) {
        preparatoryApplyService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审核
     */
    @ApiOperation("审批备案")
    @RequiresPermissions(value = "autonomy:preparatoryApply:approval")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@Validated @RequestBody ApprovalInfoDto dto) {
        preparatoryApplyService.approval(dto);
        return JsonResult.success();
    }
}
