package com.zhishu.autonomy.preparatoryRange.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionHouseQuery;
import com.zhishu.property.api.building.domain.BuildingMenuVo;
import com.zhishu.property.api.building.domain.BuildingQueryDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import org.springframework.validation.annotation.Validated;
import com.zhishu.autonomy.preparatoryRange.domain.*;
import com.zhishu.autonomy.preparatoryRange.service.PreparatoryRangeService;

 /**
 * 筹建范围 (t_preparatory_range)表控制层
 * @author : zhishu
 * @date : 2025-1-15
 */
@Api(tags = "筹建范围功能接口")
@RestController
@RequestMapping("/v2.0/autonomy/preparatoryRange")
public class PreparatoryRangeController{
    
    @Autowired
    private PreparatoryRangeService preparatoryRangeService;
    
    /**
     * 查询筹建范围列表
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:list")
    @ApiOperation("查询筹建范围列表")
    @GetMapping("/page")
    public PageResult<PreparatoryRangeListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            PreparatoryRangeQueryDto queryDto) {
        IPage<PreparatoryRangeListDto> page = preparatoryRangeService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }
    
    /**
     * 导出筹建范围列表
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:export")
    @Log(title = "筹建范围" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PreparatoryRangeQueryDto queryDto) throws IOException {
        List<PreparatoryRangeListDto> list = preparatoryRangeService.list(queryDto);
        ExcelUtil<PreparatoryRangeListDto> util = new ExcelUtil<PreparatoryRangeListDto>(PreparatoryRangeListDto.class);
        util.exportExcel(response, list, "筹建范围数据");
    }
    
    /**
     * 获取筹建范围详细信息
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:query")
    @ApiOperation("获取筹建范围详细信息")
    @GetMapping(value = "/{preparatoryRangeId}")
    public JsonResult<PreparatoryRangeDto> getByPreparatoryRangeId(@PathVariable("preparatoryRangeId") Long preparatoryRangeId) {
        return JsonResult.success(preparatoryRangeService.getByPreparatoryRangeId(preparatoryRangeId));
    }
    
    /**
     * 新增筹建范围
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:add")
    @ApiOperation("新增筹建范围")
    @Log(title = "筹建范围" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) PreparatoryRangeSaveDto preparatoryRangeSaveDto) {
        Long preparatoryRangeId = preparatoryRangeService.add(preparatoryRangeSaveDto);
        return JsonResult.success(preparatoryRangeId);
    }

    /**
     * 新增筹建范围
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:add")
    @ApiOperation("批量新增筹建范围")
    @Log(title = "筹建范围" , businessType = BusinessType.INSERT)
    @PostMapping("/batchAdd")
    public JsonResult<?> batchAdd(@RequestBody @Validated PreparatoryRangeBatchSaveDto batchSaveDto) {
        preparatoryRangeService.batchAdd(batchSaveDto);
        return JsonResult.success();
    }
    
    /**
     * 修改筹建范围
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:edit")
    @ApiOperation("修改筹建范围")
    @Log(title = "筹建范围" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) PreparatoryRangeSaveDto preparatoryRangeSaveDto) {
        return JsonResult.success(preparatoryRangeService.update(preparatoryRangeSaveDto));
    }
    
    /**
     * 删除筹建范围
     */
    @RequiresPermissions(value = "preparatoryRange:preparatoryRange:remove")
    @ApiOperation("删除筹建范围")
    @Log(title = "筹建范围" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds")
    public JsonResult<Boolean> deleteByIds(@RequestBody PreparatoryRangeDeleteDto dto) {
        return JsonResult.success(preparatoryRangeService.deleteByIds(dto.getPreparatoryRangeIds()));
    }

     /**
      * 查询决策范围选择楼盘表
      *
      * @param preparatoryApplyId
      */
     @ApiOperation("查询决策范围选择楼盘表")
     @GetMapping("/listBuildingFloorVo")
     public JsonResult<List<BuildingFloorVo>> listBuildingFloorVo(@RequestParam("preparatoryApplyId") Long preparatoryApplyId) {
         List<BuildingFloorVo> list = preparatoryRangeService.listBuildingFloorVoForPreparatoryRange(preparatoryApplyId);
         return JsonResult.success(list);
     }

     @RequiresPermissions(value = "preparatoryRange:preparatoryRange:list")
     @ApiOperation("获取筹建申请下的筹建范围-楼幢列表菜单")
     @GetMapping(value = "/applyBuildTreeList")
     public PageResult<BuildingMenuVo> applyBuildTreeList(
             @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
             @RequestParam(value = "pageSize" , defaultValue = "30") Integer pageSize,
             @RequestParam(value = "preparatoryApplyId") Long preparatoryApplyId,
             @RequestParam(value = "keyWord", required = false) String keyWord) {
         IPage<BuildingMenuVo> page = preparatoryRangeService.applyBuildTreeList(pageNum, pageSize, preparatoryApplyId, keyWord);
         return new PageResult<>(page);
     }

     @ApiOperation("获取筹建申请下的筹建范围-房屋列表")
     @RequiresPermissions(value = "preparatoryRange:preparatoryRange:list")
     @GetMapping(value = "/pageByBuildingIdAndApply")
     public PageResult<PreparatoryRangeListDto> pageByBuildingIdAndApply(
             @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
             @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
             PreparatoryRangeQueryDto queryDto) {
         IPage<PreparatoryRangeListDto> page = new Page<>();
         if(ObjectUtil.isNotEmpty(queryDto.getPreparatoryApplyId()) && ObjectUtil.isNotEmpty(queryDto.getBuildingId())){
             queryDto.setBizState(null);
             page = preparatoryRangeService.page(pageNum, pageSize, queryDto);
         }
         return new PageResult<>(page);
     }
}