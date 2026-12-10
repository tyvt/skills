package com.zhishu.autonomy.suggestTopicMatter.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggestTopicMatter.domain.*;
import com.zhishu.autonomy.suggestTopicMatter.service.SuggestTopicMatterService;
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
 * 倡议议题事项Controller
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Api(tags = "倡议议题事项")
@RestController
@RequestMapping("/v2.0/autonomy/suggestTopicMatter")
public class SuggestTopicMatterController extends BaseController {

    @Autowired
    private SuggestTopicMatterService suggestTopicMatterService;

    /**
     * 查询倡议议题事项列表
     */
    @ApiOperation("查询倡议议题事项列表")
    @GetMapping("/page")
    public PageResult<SuggestTopicMatterListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
        SuggestTopicMatterQueryDto queryDto) {
        IPage<SuggestTopicMatterListDto> page = suggestTopicMatterService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }


    /**
     * 查询倡议议题事项列表
     */
    @ApiOperation("查询倡议议题事项列表")
    @GetMapping("/list")
    public JsonResult<List<SuggestTopicMatterListDto>> list(SuggestTopicMatterQueryDto queryDto) {
        List<SuggestTopicMatterListDto> list = suggestTopicMatterService.list(queryDto);
        return JsonResult.success(list);
    }


    /**
     * 导出倡议议题事项列表
     */
    @Log(title = "倡议议题事项" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestTopicMatterQueryDto queryDto) throws IOException {
        List<SuggestTopicMatterListDto> list = suggestTopicMatterService.list(queryDto);
        ExcelUtil<SuggestTopicMatterListDto> util = new ExcelUtil<SuggestTopicMatterListDto>(SuggestTopicMatterListDto.class);
        util.exportExcel(response, list, "倡议议题事项数据");
    }

    /**
     * 获取倡议议题事项详细信息
     */
    @ApiOperation("获取倡议议题事项详细信息")
    @GetMapping(value = "/{id}")
    public JsonResult<SuggestTopicMatterDto> getById(
            @PathVariable("id") Long id) {
        return JsonResult.success(suggestTopicMatterService.getById(id));
    }

    /**
     * 新增倡议议题事项
     */
    @ApiOperation("新增倡议议题事项")
    @Log(title = "倡议议题事项" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestTopicMatterSaveDto suggestTopicMatterSaveDto) {
        Long id = suggestTopicMatterService.add(suggestTopicMatterSaveDto);
        return JsonResult.success(id);
    }

    /**
     * 修改倡议议题事项
     */
    @ApiOperation("修改倡议议题事项")
    @Log(title = "倡议议题事项" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) SuggestTopicMatterSaveDto suggestTopicMatterSaveDto) {
        return JsonResult.success(suggestTopicMatterService.update(suggestTopicMatterSaveDto));
    }

    /**
     * 删除倡议议题事项
     */
    @RequiresPermissions(value = "autonomy:suggestTopicMatter:remove")
    @ApiOperation("删除倡议议题事项")
    @Log(title = "倡议议题事项" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@RequestBody SuggestTopicMatterDeleteDto deleteDto) {
        return JsonResult.success(suggestTopicMatterService.deleteByIds(deleteDto.getIds()));
    }


    /**
     * 获取当前小区的发起的倡议的议题事项
     * @param queryDto
     * @return
     */
    @ApiOperation("获取当前小区的发起的倡议的议题事项")
    @Log(title = "获取当前小区的发起的倡议的议题事项" )
    @PostMapping("/listByComplexIdAndTopicId")
    public JsonResult<List<SuggestTopicMatterAppVo>> listByComplexIdAndTopicId(@RequestBody TopicMatterByComplexIdDto queryDto) {
        List<SuggestTopicMatterAppVo> tSuggestTopicListVos = suggestTopicMatterService.listByComplexIdAndTopicId(queryDto);
        return JsonResult.success(tSuggestTopicListVos);
    }

}
