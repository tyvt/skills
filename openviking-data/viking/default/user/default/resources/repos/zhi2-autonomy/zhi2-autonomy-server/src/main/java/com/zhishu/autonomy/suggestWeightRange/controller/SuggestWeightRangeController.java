package com.zhishu.autonomy.suggestWeightRange.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggestWeightRange.domain.SuggestWeightRangeDto;
import com.zhishu.autonomy.suggestWeightRange.domain.SuggestWeightRangeListVo;
import com.zhishu.autonomy.suggestWeightRange.domain.SuggestWeightRangeQueryDto;
import com.zhishu.autonomy.suggestWeightRange.domain.SuggestWeightRangeVo;
import com.zhishu.autonomy.suggestWeightRange.service.SuggestWeightRangeService;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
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
 * 倡议权数范围Controller
 *
 * @author zhishu
 * @date 2023-09-08
 */
@Api(tags = "倡议权数范围")
@RestController
@RequestMapping("/v2.0/autonomy/suggestWeightRange")
public class SuggestWeightRangeController extends BaseController {

    @Autowired
    private SuggestWeightRangeService suggestWeightRangeService;


    /**
     * 获取倡议权数范围详细信息
     */
    @RequiresPermissions(value = "autonomy:suggestWeightRange:query")
    @ApiOperation("获取倡议权数范围详细信息")
    @GetMapping(value = "/{suggestWeightRangeId}")
    public JsonResult<SuggestWeightRangeVo> getBySuggestWeightRangeId(
            @PathVariable("suggestWeightRangeId") Long suggestWeightRangeId) {
        return JsonResult.success(suggestWeightRangeService.getBySuggestWeightRangeId(suggestWeightRangeId));
    }

    /**
     * 查询倡议权数范围列表
     */
    @RequiresPermissions(value = "autonomy:suggestWeightRange:list")
    @ApiOperation("查询倡议权数范围列表")
    @GetMapping("/page")
    public PageResult<SuggestWeightRangeListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            SuggestWeightRangeQueryDto queryDto) {
        IPage<SuggestWeightRangeListVo> page = suggestWeightRangeService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出倡议权数范围列表
     */
    @ApiOperation("导出倡议权数范围列表")
    @RequiresPermissions(value = "autonomy:suggestWeightRange:export")
    @Log(title = "倡议权数范围", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestWeightRangeQueryDto queryDto) throws IOException {
        List<SuggestWeightRangeVo> list = suggestWeightRangeService.list(queryDto);
        ExcelUtil<SuggestWeightRangeVo> util = new ExcelUtil<SuggestWeightRangeVo>(SuggestWeightRangeVo.class);
        util.exportExcel(response, list, "倡议权数范围数据");
    }


    /**
     * 新增倡议权数范围
     */
    @RequiresPermissions(value = "autonomy:suggestWeightRange:add")
    @ApiOperation("新增倡议权数范围")
    @Log(title = "倡议权数范围", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestWeightRangeDto suggestWeightRangeDto) {
        Long suggestWeightRangeId = suggestWeightRangeService.add(suggestWeightRangeDto);
        return JsonResult.success(suggestWeightRangeId);
    }

    /**
     * 修改倡议权数范围
     */
    @RequiresPermissions(value = "autonomy:suggestWeightRange:edit")
    @ApiOperation("修改倡议权数范围")
    @Log(title = "倡议权数范围", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) SuggestWeightRangeDto suggestWeightRangeDto) {
        return JsonResult.success(suggestWeightRangeService.update(suggestWeightRangeDto));
    }

    /**
     * 删除倡议权数范围
     */
    @RequiresPermissions(value = "autonomy:suggestWeightRange:remove")
    @ApiOperation("删除倡议权数范围")
    @Log(title = "倡议权数范围", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{suggestWeightRangeIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> suggestWeightRangeIds) {
        return JsonResult.success(suggestWeightRangeService.deleteByIds(suggestWeightRangeIds));
    }
}
