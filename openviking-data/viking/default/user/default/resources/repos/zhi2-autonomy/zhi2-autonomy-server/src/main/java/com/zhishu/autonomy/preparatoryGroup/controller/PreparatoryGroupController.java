package com.zhishu.autonomy.preparatoryGroup.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupDto;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupListVo;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupQueryDto;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupVo;
import com.zhishu.autonomy.preparatoryGroup.service.PreparatoryGroupService;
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
 * 筹备组Controller
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Api(tags = "筹备组")
@RestController
@RequestMapping("/v2.0/autonomy/preparatoryGroup")
public class PreparatoryGroupController extends BaseController {

    @Autowired
    private PreparatoryGroupService preparatoryGroupService;

    /**
     * 查询筹备组列表
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:list")
    @ApiOperation("查询筹备组列表")
    @GetMapping("/page")
    public PageResult<PreparatoryGroupListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            PreparatoryGroupQueryDto queryDto) {
        IPage<PreparatoryGroupListVo> page = preparatoryGroupService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出筹备组列表
     */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:preparatoryGroup:export")
    @Log(title = "筹备组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PreparatoryGroupQueryDto queryDto) throws IOException {
        List<PreparatoryGroupVo> list = preparatoryGroupService.list(queryDto);
        ExcelUtil<PreparatoryGroupVo> util = new ExcelUtil<PreparatoryGroupVo>(PreparatoryGroupVo.class);
        util.exportExcel(response, list, "筹备组数据");
    }

    /**
     * 获取筹备组详细信息
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:query")
    @ApiOperation("获取筹备组详细信息")
    @GetMapping(value = "/{preparatoryGroupId}")
    public JsonResult<PreparatoryGroupVo> getByPreparatoryGroupId(
            @PathVariable("preparatoryGroupId") Long preparatoryGroupId) {
        return JsonResult.success(preparatoryGroupService.getByPreparatoryGroupId(preparatoryGroupId));
    }

    /**
     * 获取筹备组详细信息
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:query")
    @ApiOperation("根据小区查询筹备组")
    @GetMapping(value = "/getByComplexId/{complexId}")
    public JsonResult<PreparatoryGroupVo> getByComplexId(
            @PathVariable("complexId") Long complexId) {
        return JsonResult.success(preparatoryGroupService.getByComplexId(complexId));
    }

    /**
     * 获取筹备组详细信息
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:query")
    @ApiOperation("根据筹建申请查询筹备组")
    @GetMapping(value = "/getByPreparatoryApplyId/{preparatoryApplyId}")
    public JsonResult<PreparatoryGroupVo> getByPreparatoryApplyId(
            @PathVariable("preparatoryApplyId") Long preparatoryApplyId) {
        return JsonResult.success(preparatoryGroupService.getByPreparatoryApplyId(preparatoryApplyId));
    }

    /**
     * 新增筹备组
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:add")
    @ApiOperation("新增筹备组")
    @Log(title = "筹备组", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) PreparatoryGroupDto preparatoryGroupDto) {
        Long preparatoryGroupId = preparatoryGroupService.add(preparatoryGroupDto);
        return JsonResult.success(preparatoryGroupId);
    }

    /**
     * 修改筹备组
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:edit")
    @ApiOperation("修改筹备组")
    @Log(title = "筹备组", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) PreparatoryGroupDto preparatoryGroupDto) {
        return JsonResult.success(preparatoryGroupService.update(preparatoryGroupDto));
    }

    /**
     * 删除筹备组
     */
    @RequiresPermissions(value = "autonomy:preparatoryGroup:remove")
    @ApiOperation("删除筹备组")
    @Log(title = "筹备组", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{preparatoryGroupIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> preparatoryGroupIds) {
        return JsonResult.success(preparatoryGroupService.deleteByIds(preparatoryGroupIds));
    }


    /**
     * 提交
     *
     * @param dto
     * @return
     */
    @ApiOperation("提交")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@RequestBody SubmitInfoDto dto) {
        preparatoryGroupService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批
     *
     * @param dto
     * @return
     */
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@RequestBody ApprovalInfoDto dto) {
        preparatoryGroupService.approval(dto);
        return JsonResult.success();
    }
}
