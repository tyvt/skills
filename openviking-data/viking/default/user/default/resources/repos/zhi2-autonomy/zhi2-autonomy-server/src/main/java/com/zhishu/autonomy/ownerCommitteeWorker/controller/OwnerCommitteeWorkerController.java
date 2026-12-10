package com.zhishu.autonomy.ownerCommitteeWorker.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.OwnerCommitteeWorkerDto;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.OwnerCommitteeWorkerListVo;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.OwnerCommitteeWorkerQueryDto;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.OwnerCommitteeWorkerVo;
import com.zhishu.autonomy.ownerCommitteeWorker.service.OwnerCommitteeWorkerService;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 业委会工作人员Controller
 *
 * @author zhishu
 * @date 2023-08-07
 */
@Api(tags = "业委会工作人员")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeWorker")
public class OwnerCommitteeWorkerController extends BaseController {

    @Autowired
    private OwnerCommitteeWorkerService ownerCommitteeWorkerService;

    /**
     * 查询业委会工作人员列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:list")
    @ApiOperation("查询业委会工作人员列表")
    @GetMapping("/page")
    @DataScope
    public PageResult<OwnerCommitteeWorkerListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCommitteeWorkerQueryDto queryDto) {
        IPage<OwnerCommitteeWorkerListVo> page = ownerCommitteeWorkerService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 根据小区id查询当届业委会工作人员列表
     */
    @ApiOperation("根据小区id查询当届业委会工作人员列表")
    @GetMapping("/pageByComplexId")
    public PageResult<OwnerCommitteeWorkerListVo> pageByComplexId(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "complexId", required = true) Long complexId){
        IPage<OwnerCommitteeWorkerListVo> page = ownerCommitteeWorkerService.pageByComplexId(pageNum, pageSize, complexId);
        return new PageResult<>(page);
    }


    /**
     * 导出业委会工作人员列表
     */
    @ApiOperation("导出业委会工作人员列表")
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:export")
    @Log(title = "业委会工作人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeWorkerQueryDto queryDto) throws IOException {
        List<OwnerCommitteeWorkerVo> list = ownerCommitteeWorkerService.list(queryDto);
        ExcelUtil<OwnerCommitteeWorkerVo> util = new ExcelUtil<OwnerCommitteeWorkerVo>(OwnerCommitteeWorkerVo.class);
        util.exportExcel(response, list, "业委会工作人员数据");
    }

    /**
     * 获取业委会工作人员详细信息
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:query")
    @ApiOperation("获取业委会工作人员详细信息")
    @GetMapping(value = "/{committeeWorkerId}")
    public JsonResult<OwnerCommitteeWorkerVo> getByCommitteeWorkerId(
            @PathVariable("committeeWorkerId") Long committeeWorkerId) {
        return JsonResult.success(ownerCommitteeWorkerService.getByCommitteeWorkerId(committeeWorkerId));
    }

    /**
     * 新增业委会工作人员
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:add")
    @ApiOperation("新增业委会工作人员")
    @Log(title = "业委会工作人员", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) OwnerCommitteeWorkerDto ownerCommitteeWorkerDto) {
        Long committeeWorkerId = ownerCommitteeWorkerService.add(ownerCommitteeWorkerDto);
        return JsonResult.success(committeeWorkerId);
    }

    /**
     * 修改业委会工作人员
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:edit")
    @ApiOperation("修改业委会工作人员")
    @Log(title = "业委会工作人员", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) OwnerCommitteeWorkerDto ownerCommitteeWorkerDto) {
        return JsonResult.success(ownerCommitteeWorkerService.update(ownerCommitteeWorkerDto));
    }

    /**
     * 删除业委会工作人员
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeWorker:remove")
    @ApiOperation("删除业委会工作人员")
    @Log(title = "业委会工作人员", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{ownersCommitteeWorkerIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> ownersCommitteeWorkerIds) {
        return JsonResult.success(ownerCommitteeWorkerService.deleteByIds(ownersCommitteeWorkerIds));
    }
}
