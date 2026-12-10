package com.zhishu.autonomy.regulation.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.regulation.domain.*;
import com.zhishu.autonomy.regulation.service.RegulationService;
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
 * 规则/规约Controller
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Api(tags = "规则规约")
@RestController
@RequestMapping("/v2.0/autonomy/regulation")
public class RegulationController extends BaseController {

    @Autowired
    private RegulationService regulationService;

    /**
     * 查询规则/规约列表
     */
    @RequiresPermissions(value = "autonomy:regulation:list")
    @ApiOperation("查询规则/规约列表")
    @GetMapping("/page")
    public PageResult<RegulationListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            RegulationQueryDto queryDto) {
        IPage<RegulationListVo> page = regulationService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出规则/规约列表
     */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:regulation:export")
    @Log(title = "规则/规约", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, RegulationQueryDto queryDto) throws IOException {
        List<RegulationVo> list = regulationService.list(queryDto);
        ExcelUtil<RegulationVo> util = new ExcelUtil<RegulationVo>(RegulationVo.class);
        util.exportExcel(response, list, "规则/规约数据");
    }

    /**
     * 获取规则/规约详细信息
     */
    @RequiresPermissions(value = "autonomy:regulation:query")
    @ApiOperation("获取规则/规约详细信息")
    @GetMapping(value = "/{regulationId}")
    public JsonResult<RegulationVo> getByRegulationId(
            @PathVariable("regulationId") Long regulationId) {
        return JsonResult.success(regulationService.getByRegulationId(regulationId));
    }

    /**
     * 获取规则/规约详细信息
     */
    @RequiresPermissions(value = "autonomy:regulation:query")
    @ApiOperation("根据小区获取规则/规约详细信息")
    @GetMapping(value = "/getByComplexIdAndRegulationType")
    public JsonResult<RegulationVo> getByComplexIdAndRegulationType(
            @RequestParam("complexId") Long complexId,
            @RequestParam("regulationType") String regulationType) {
        return JsonResult.success(regulationService.getByComplexIdAndRegulationType(complexId, regulationType));
    }

    /**
     * 获取规则/规约详细信息
     */
    @ApiOperation("获取最新规约")
    @GetMapping("getLatest")
    public JsonResult<RegulationVo> getLatest(RegulationQueryDto queryDto) {
        return JsonResult.success(regulationService.getLatest(queryDto));
    }

    /**
     * 新增规则/规约
     */
    @RequiresPermissions(value = "autonomy:regulation:add")
    @ApiOperation("新增规则/规约")
    @Log(title = "规则/规约", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) RegulationDto regulationDto) {
        Long regulationId = regulationService.add(regulationDto);
        return JsonResult.success(regulationId);
    }

    /**
     * 修改规则/规约
     */
    @RequiresPermissions(value = "autonomy:regulation:edit")
    @ApiOperation("修改规则/规约")
    @Log(title = "规则/规约", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Long> update(@RequestBody @Validated(Edit.class) RegulationDto regulationDto) {
        return JsonResult.success(regulationService.update(regulationDto));
    }

    /**
     * 删除规则/规约
     */
    @RequiresPermissions(value = "autonomy:regulation:remove")
    @ApiOperation("删除规则/规约")
    @Log(title = "规则/规约", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{regulationIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> regulationIds) {
        return JsonResult.success(regulationService.deleteByIds(regulationIds));
    }

    /**
     * 提交
     *
     * @param dto
     * @return
     */
    @ApiOperation("提交")
    @RequiresPermissions(value = "autonomy:regulation:submit")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@RequestBody SubmitInfoDto dto) {
        regulationService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批
     *
     * @param dto
     * @return
     */
    @ApiOperation("审批")
    @RequiresPermissions(value = "autonomy:regulation:approval")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@RequestBody ApprovalInfoDto dto) {
        regulationService.approval(dto);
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
    public JsonResult<Long> decision(@RequestBody @Validated RegulationDecision dto) {
        Long decisionId = regulationService.decision(dto);
        return JsonResult.success(decisionId);
    }
}
