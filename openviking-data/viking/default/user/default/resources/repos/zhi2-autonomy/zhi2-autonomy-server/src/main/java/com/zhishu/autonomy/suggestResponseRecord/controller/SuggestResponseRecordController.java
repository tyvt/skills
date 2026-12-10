package com.zhishu.autonomy.suggestResponseRecord.controller;

import java.util.List;
import java.io.IOException;
import javax.servlet.http.HttpServletResponse;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecord;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordQueryDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordSaveDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordListDto;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecordDeleteDto;
import com.zhishu.autonomy.suggestResponseRecord.service.SuggestResponseRecordService;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.security.annotation.RequiresPermissions;
import org.springframework.validation.annotation.Validated;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;

/**
 * 倡议响应记录Controller
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Api(tags = "倡议响应记录")
@RestController
@RequestMapping("/v2.0/autonomy/suggestResponseRecord")
public class SuggestResponseRecordController extends BaseController {

    @Autowired
    private SuggestResponseRecordService suggestResponseRecordService;

    /**
     * 查询倡议响应记录列表
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:list")
    @ApiOperation("查询倡议响应记录列表")
    @GetMapping("/page")
    public PageResult<SuggestResponseRecordListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
        SuggestResponseRecordQueryDto queryDto) {
        IPage<SuggestResponseRecordListDto> page = suggestResponseRecordService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出倡议响应记录列表
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:export")
    @Log(title = "倡议响应记录" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestResponseRecordQueryDto queryDto) throws IOException {
        List<SuggestResponseRecordListDto> list = suggestResponseRecordService.list(queryDto);
        ExcelUtil<SuggestResponseRecordListDto> util = new ExcelUtil<SuggestResponseRecordListDto>(SuggestResponseRecordListDto.class);
        util.exportExcel(response, list, "倡议响应记录数据");
    }

    /**
     * 获取倡议响应记录详细信息
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:query")
    @ApiOperation("获取倡议响应记录详细信息")
    @GetMapping(value = "/{id}")
    public JsonResult<SuggestResponseRecordDto> getById(
            @PathVariable("id") Long id) {
        return JsonResult.success(suggestResponseRecordService.getById(id));
    }

    /**
     * 新增倡议响应记录
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:add")
    @ApiOperation("新增倡议响应记录")
    @Log(title = "倡议响应记录" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestResponseRecordSaveDto suggestResponseRecordSaveDto) {
        Long id = suggestResponseRecordService.add(suggestResponseRecordSaveDto);
        return JsonResult.success(id);
    }

    /**
     * 修改倡议响应记录
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:edit")
    @ApiOperation("修改倡议响应记录")
    @Log(title = "倡议响应记录" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) SuggestResponseRecordSaveDto suggestResponseRecordSaveDto) {
        return JsonResult.success(suggestResponseRecordService.update(suggestResponseRecordSaveDto));
    }

    /**
     * 删除倡议响应记录
     */
    @RequiresPermissions(value = "autonomy:suggestResponseRecord:remove")
    @ApiOperation("删除倡议响应记录")
    @Log(title = "倡议响应记录" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@RequestBody SuggestResponseRecordDeleteDto deleteDto) {
        return JsonResult.success(suggestResponseRecordService.deleteByIds(deleteDto.getIds()));
    }

}
