package com.zhishu.autonomy.ownerCommitteeVersion.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.*;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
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
 * 业主委员会变更记录Controller
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Api(tags = "业主委员会变更记录")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeLog")
public class OwnerCommitteeLogController extends BaseController {

    @Autowired
    private OwnerCommitteeVersionService ownerCommitteeVersionService;

    /**
     * 查询业主委员会列表
     */
    //@RequiresPermissions(value = "autonomy:ownerCommitteeLog:list")
    @ApiOperation("查询业主委员会备案列表")
    @GetMapping("/page")
    public PageResult<OwnerCommitteeVersionListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCommitteeVersionQueryDto queryDto) {
        IPage<OwnerCommitteeVersionListVo> page = ObjectUtil.isNull(queryDto.getComplexId()) ? ownerCommitteeVersionService.page(pageNum, pageSize, queryDto) : ownerCommitteeVersionService.noScopePage(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 查询业主委员会列表
     */
    @ApiOperation("查询业主委员会备案列表")
    @GetMapping("/pageNoScope")
    public PageResult<OwnerCommitteeVersionListVo> pageNoScope(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCommitteeVersionQueryDto queryDto) {
        IPage<OwnerCommitteeVersionListVo> page = ownerCommitteeVersionService.pageNoScope(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 查询业主委员会变更列表
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeLog:list")
    @ApiOperation("查询业主委员会变更列表")
    @GetMapping("/pageLog")
    public PageResult<OwnerCommitteeVersionListVo> pageLog(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCommitteeVersionQueryDto queryDto) {
        IPage<OwnerCommitteeVersionListVo> page = ownerCommitteeVersionService.pageLog(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 查询历届业委会信息
     */
    @ApiOperation("查询历届业委会信息")
    @GetMapping("/pagePreviousByComplexId")
    public PageResult<OwnerCommitteeVersionVo> pagePreviousByComplexId(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "complexId", required = true) Long complexId) {
        return new PageResult<>(ownerCommitteeVersionService.pagePreviousByComplexId(pageNum, pageSize, complexId));
    }

    /**
     * 查询当届业委会信息
     */
    @ApiOperation("查询当届业委会信息")
    @GetMapping("/getCurrentByComplexId/{complexId}")
    public JsonResult<OwnerCommitteeVersionVo> getCurrentByComplexId(@PathVariable("complexId") Long complexId) {
        return JsonResult.success(ownerCommitteeVersionService.getCurrentByComplexId(complexId));
    }

    /**
     * 查询当届业委/物管会信息
     */
    @ApiOperation("查询当届业委/物管会信息")
    @PostMapping("/getOwnerCommitteeInfo")
    public JsonResult<OwnerCommitteeVersionVo> getOwnerCommitteeInfo(@RequestBody @Validated OwnerCommitteeQueryDto queryDto) {
        return JsonResult.success(ownerCommitteeVersionService.getOwnerCommitteeInfo(queryDto));
    }


    /**
     * 导出业主委员会变更列表
     */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:ownerCommitteeLog:export")
    @Log(title = "业主委员会", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeVersionQueryDto queryDto) throws IOException {
        List<OwnerCommitteeVersionVo> list = ownerCommitteeVersionService.list(queryDto);
        ExcelUtil<OwnerCommitteeVersionVo> util = new ExcelUtil<OwnerCommitteeVersionVo>(OwnerCommitteeVersionVo.class);
        util.exportExcel(response, list, "业主委员会变更数据");
    }

    /**
     * 获取业主委员会变更详细信息
     */
    @ApiOperation("获取业主委员会详细信息")
    @GetMapping(value = "/{committeeVersionId}")
    public JsonResult<OwnerCommitteeVersionVo> getByCommitteeVersionId(
            @PathVariable("committeeVersionId") Long committeeVersionId) {
        return JsonResult.success(ownerCommitteeVersionService.getByCommitteeVersionId(committeeVersionId));
    }

    /**
     * 新增业主委员会变更
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeLog:add")
    @ApiOperation("新增业主委员会")
    @Log(title = "业主委员会变更", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) OwnerCommitteeVersionDto ownerCommitteeVersionDto) {
        Long committeeVersionId = ownerCommitteeVersionService.add(ownerCommitteeVersionDto);
        return JsonResult.success(committeeVersionId);
    }

    /**
     * 修改业主委员会变更
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeLog:edit")
    @ApiOperation("修改业主委员会")
    @Log(title = "业主委员会变更", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Long> update(@RequestBody @Validated(Edit.class) OwnerCommitteeVersionDto ownerCommitteeVersionDto) {
        return JsonResult.success(ownerCommitteeVersionService.update(ownerCommitteeVersionDto));
    }

    /**
     * 删除业主委员会变更
     */
    @RequiresPermissions(value = "autonomy:ownerCommitteeLog:remove")
    @ApiOperation("删除业主委员会")
    @Log(title = "业主委员会变更", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeVersionIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> committeeVersionIds) {
        return JsonResult.success(ownerCommitteeVersionService.deleteByIds(committeeVersionIds));
    }

    /**
     * 提前结束任期
     */
    @ApiOperation("提前结束任期")
    @PostMapping(value = "/endTermById/{committeeVersionId}")
    public JsonResult<Boolean> endTermById(@PathVariable("committeeVersionId") Long committeeVersionId) {
        ownerCommitteeVersionService.endTermById(committeeVersionId);
        return JsonResult.success();
    }

    /**
     * 提前结束任期
     */
    @ApiOperation("校验业委会成员信息")
    @GetMapping(value = "/checkMemberInfo/{committeeVersionId}")
    public JsonResult<Boolean> checkMemberInfo(@PathVariable("committeeVersionId") Long committeeVersionId) {
        ownerCommitteeVersionService.checkMemberInfo(committeeVersionId);
        return JsonResult.success();
    }

    /**
     * 提交
     */
    @ApiOperation("提交")
    @Log(title = "提交", businessType = BusinessType.UPDATE)
    @PostMapping("/submit")
    public JsonResult<?> submit(@RequestBody SubmitInfoDto dto) {
        ownerCommitteeVersionService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批
     */
    @ApiOperation("审批")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@RequestBody ApprovalInfoDto dto) {
        ownerCommitteeVersionService.approval(dto);
        return JsonResult.success();
    }

    /**
     * 查询当届生效的业委会、物管会信息
     */
    @ApiOperation("查询当届生效的业委会、物管会信息")
    @GetMapping("/getCurrentByComplexIdAndBusinessType")
    public JsonResult<OwnerCommitteeVersionVo> getCurrentByComplexIdAndBusinessType(@RequestParam("complexId") Long complexId, @RequestParam("businessType") String businessType) {
        return JsonResult.success(ownerCommitteeVersionService.getCurrentByComplexIdAndBusinessType(complexId, businessType));
    }
}
