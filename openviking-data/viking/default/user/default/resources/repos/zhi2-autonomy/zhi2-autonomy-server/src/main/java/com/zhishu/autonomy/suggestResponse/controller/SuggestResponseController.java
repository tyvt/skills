package com.zhishu.autonomy.suggestResponse.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggestResponse.domain.*;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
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
 * 倡议响应Controller
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Api(tags = "倡议响应")
@RestController
@RequestMapping("/v2.0/autonomy/suggestResponse")
public class SuggestResponseController extends BaseController {

    @Autowired
    private SuggestResponseService suggestResponseService;

    /**
     * 查询倡议响应列表
     */
    @RequiresPermissions(value = "autonomy:suggestResponse:list")
    @ApiOperation("查询倡议响应列表")
    @GetMapping("/page")
    public PageResult<SuggestResponseListVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            SuggestResponseQueryDto queryDto) {
        IPage<SuggestResponseListVo> page = suggestResponseService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出倡议响应列表
     */
    @ApiOperation("导出倡议响应列表")
    @RequiresPermissions(value = "autonomy:suggestResponse:export")
    @Log(title = "倡议响应", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestResponseQueryDto queryDto) throws IOException {
        List<SuggestResponseVo> list = suggestResponseService.list(queryDto);
        ExcelUtil<SuggestResponseVo> util = new ExcelUtil<SuggestResponseVo>(SuggestResponseVo.class);
        util.exportExcel(response, list, "倡议响应数据");
    }

    /**
     * 获取倡议响应详细信息
     */
    @ApiOperation("获取倡议响应详细信息")
    @GetMapping(value = "/{suggestResponseId}")
    public JsonResult<SuggestResponseVo> getInfo(
            @PathVariable("suggestResponseId") Long suggestResponseId) {
        return JsonResult.success(suggestResponseService.getBySuggestResponseId(suggestResponseId));
    }

    /**
     * 新增倡议响应
     */
    @ApiOperation("新增倡议响应")
    @Log(title = "倡议响应", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestResponseSaveDto suggestReponseDto) {
        Long suggestResponseId = suggestResponseService.add(suggestReponseDto);
        return JsonResult.success(suggestResponseId);
    }


    /**
     * 删除倡议响应
     */
    @RequiresPermissions(value = "autonomy:suggestResponse:remove")
    @ApiOperation("删除倡议响应")
    @Log(title = "倡议响应", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{suggestResponseIds}", headers = "zs-method=delete")
    public JsonResult<Boolean> remove(@PathVariable List<Long> suggestResponseIds) {
        return JsonResult.success(suggestResponseService.deleteByIds(suggestResponseIds));
    }

    /**
     * 撤回倡议响应
     */
    @ApiOperation("撤回倡议响应")
    @Log(title = "撤回倡议响应")
    @RequiresPermissions(value = "autonomy:suggestResponse:cancel")
    @PostMapping(value = "/cancel")
    public JsonResult<Integer> cancelSuggestResponse(@RequestBody SuggestResponseDto suggestReponseDto) {
        return JsonResult.success(suggestResponseService.cancelSuggestResponse(suggestReponseDto));
    }

    /**
     * App倡议响应
     */
    @ApiOperation("App倡议响应")
    @Log(title = "倡议App响应", businessType = BusinessType.INSERT)
    @PostMapping(value = "/appSuggestResponse")
    public JsonResult<Boolean> appSuggestResponse(@RequestBody AppSuggestResponseDto appSuggestResponseDto) {
        return JsonResult.success(suggestResponseService.appSuggestResponse(appSuggestResponseDto));
    }

}
