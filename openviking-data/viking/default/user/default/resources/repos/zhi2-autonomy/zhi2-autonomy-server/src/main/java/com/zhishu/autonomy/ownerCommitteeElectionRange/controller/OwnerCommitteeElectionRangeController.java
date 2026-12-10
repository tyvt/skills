package com.zhishu.autonomy.ownerCommitteeElectionRange.controller;

import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRange;
import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRangeDeleteDto;
import com.zhishu.autonomy.ownerCommitteeElectionRange.service.OwnerCommitteeElectionRangeService;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.property.api.house.domain.BuildingFloor;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 业委会决策户室范围Controller
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Api(tags = "业委会决策户室范围")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeElectionRange")
public class OwnerCommitteeElectionRangeController extends BaseController {

    @Autowired
    private OwnerCommitteeElectionRangeService committeeElectionRangeService;

    @ApiOperation("根据Id或楼幢Id或单元Id查询列表")
    @PostMapping("/listByIdOrBuildingIdOrUnitId")
    public TableDataInfo listByIdOrBuildingIdOrUnitId(@RequestBody OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        List<OwnerCommitteeElectionRange> list = committeeElectionRangeService.listByIdOrBuildingIdOrUnitId(ownerCommitteeElectionRange);
        return getDataTable(list);
    }

    /**
     * 查询决策范围选择楼盘表
     *
     * @param committeeElectionId
     */
    @ApiOperation("查询决策范围选择楼盘表")
    @GetMapping("/listBuildingFloorById")
    public JsonResult<List<BuildingFloor>> listBuildingFloorByCommitteeElectionId(@RequestParam("committeeElectionId") Long committeeElectionId) {
        List<BuildingFloor> list = committeeElectionRangeService.listBuildingFloorById(committeeElectionId);
        return JsonResult.success(list);
    }

    /**
     * 查询业委会决策户室范围列表
     */
    @ApiOperation("查询业委会决策户室范围列表")
    @GetMapping("/page")
    public TableDataInfo page(OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        startPage();
        List<OwnerCommitteeElectionRange> list = committeeElectionRangeService.list(ownerCommitteeElectionRange);
        return getDataTable(list);
    }

    /**
     * 导出业委会决策户室范围列表
     */
    @ApiOperation("导出业委会决策户室范围列表")
    @Log(title = "业委会决策户室范围", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeElectionRange ownerCommitteeElectionRange) throws IOException {
        List<OwnerCommitteeElectionRange> list = committeeElectionRangeService.list(ownerCommitteeElectionRange);
        ExcelUtil<OwnerCommitteeElectionRange> util = new ExcelUtil<OwnerCommitteeElectionRange>(OwnerCommitteeElectionRange.class);
        util.exportExcel(response, list, "业委会决策户室范围数据");
    }

    /**
     * 获取业委会决策户室范围详细信息
     */
    @ApiOperation("获取业委会决策户室范围详细信息")
    @GetMapping(value = "/{committeeElectionRangeId}")
    public JsonResult<?> getByCommitteeElectionRangeId(@PathVariable("committeeElectionRangeId") Long committeeElectionRangeId) {
        return JsonResult.success(committeeElectionRangeService.getByCommitteeElectionRangeId(committeeElectionRangeId));
    }

    /**
     * 新增业委会决策户室范围
     */
    @ApiOperation("新增业委会决策户室范围")
    @Log(title = "业委会决策户室范围", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        committeeElectionRangeService.add(ownerCommitteeElectionRange);
        return JsonResult.success(ownerCommitteeElectionRange.getCommitteeElectionRangeId());
    }

    /**
     * 修改业委会决策户室范围
     */
    @ApiOperation("修改业委会决策户室范围")
    @Log(title = "业委会决策户室范围", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        return toAjax(committeeElectionRangeService.update(ownerCommitteeElectionRange));
    }

    /**
     * 删除业委会决策户室范围
     */
    @ApiOperation("删除业委会决策户室范围")
    @Log(title = "业委会决策户室范围", businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds")
    public JsonResult<?> deleteByIds(@RequestBody@Validated OwnerCommitteeElectionRangeDeleteDto rangeDeleteDto) {
        Long[] rangeIds = rangeDeleteDto.getCommitteeElectionRangeIds().toArray(new Long[0]);
        return toAjax(committeeElectionRangeService.deleteByIds(rangeIds));
    }
}
