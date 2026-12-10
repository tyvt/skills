package com.zhishu.autonomy.suggestTopic.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggest.domain.SuggestBatchSaveVo;
import com.zhishu.autonomy.suggestTopic.domain.*;
import com.zhishu.autonomy.suggestTopic.service.SuggestTopicService;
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
 * 倡议议题Controller
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Api(tags = "倡议议题")
@RestController
@RequestMapping("/v2.0/autonomy/suggestTopic")
public class SuggestTopicController extends BaseController {

    @Autowired
    private SuggestTopicService suggestTopicService;

    /**
     * 获取父级议题
     * @param queryDto
     * @return
     */
    @ApiOperation("获取父级议题")
    @Log(title = "获取父级议题" )
    @GetMapping("/listSuggestWithoutParent")
    public JsonResult<List<SuggestTopicListVo>> listSuggestWithoutParent(SuggestTopicQueryDto queryDto) {
        List<SuggestTopicListVo> tSuggestTopicListVos = suggestTopicService.listSuggestWithoutParent(queryDto);
        return JsonResult.success(tSuggestTopicListVos);
    }

    /**
     * 获取议题下拉列表
     * @param queryDto
     * @return
     */
    @ApiOperation("获取议题下拉列表")
    @Log(title = "获取议题下拉列表" )
    @GetMapping("/listSuggestTopicDown")
    public JsonResult<List<SuggestTopicDownVo>> listSuggestTopicDown(SuggestTopicQueryDto queryDto) {
        List<SuggestTopicDownVo> tSuggestTopicListVos = suggestTopicService.listSuggestTopicDown(queryDto);
        return JsonResult.success(tSuggestTopicListVos);
    }

    /**
     * 获取议题树状图
     * @param queryDto
     * @return
     */
    @ApiOperation("获取议题树状图")
    @Log(title = "获取议题树状图")
    @GetMapping("/listSuggestParentTree")
    public JsonResult<List<SuggestTopicVo>> listSuggestParentTree(SuggestTopicQueryDto queryDto) {
        List<SuggestTopicVo> tSuggestTopicListVos = suggestTopicService.listSuggestParentTree(queryDto);
        return JsonResult.success(tSuggestTopicListVos);
    }


    /**
     * 查询倡议议题列表
     */
    @RequiresPermissions(value = "autonomy:suggestTopic:list")
    @ApiOperation("查询倡议议题列表")
    @GetMapping("/page")
    public PageResult<SuggestTopicListVo> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            SuggestTopicQueryDto queryDto) {
        IPage<SuggestTopicListVo> page = suggestTopicService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }


    /**
     * 导出倡议议题列表
     */
    @ApiOperation("导出倡议议题列表")
    @RequiresPermissions(value = "autonomy:suggestTopic:export")
    @Log(title = "倡议议题" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestTopicQueryDto queryDto) throws IOException {
        List<SuggestTopicListVo> list = suggestTopicService.list(queryDto);
        ExcelUtil<SuggestTopicListVo> util = new ExcelUtil<SuggestTopicListVo>(SuggestTopicListVo.class);
        util.exportExcel(response, list, "倡议议题数据");
    }

    /**
     * 获取倡议议题详细信息
     */
    @RequiresPermissions(value = "autonomy:suggestTopic:query")
    @ApiOperation("获取倡议议题详细信息")
    @GetMapping(value = "/{suggestTopicId}")
    public JsonResult<SuggestTopicVo> getBySuggestTopicId(
            @PathVariable("suggestTopicId") Long suggestTopicId) {
        return JsonResult.success(suggestTopicService.getBySuggestTopicId(suggestTopicId));
    }

    /**
     * 新增倡议议题
     */
    @RequiresPermissions(value = "autonomy:suggestTopic:add")
    @ApiOperation("新增倡议议题")
    @Log(title = "倡议议题" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestTopicDto suggestTopicDto) {
        Long SuggestTopicId = suggestTopicService.add(suggestTopicDto);
        return JsonResult.success(SuggestTopicId);
    }

    /**
     * 修改倡议议题
     */
    @RequiresPermissions(value = "autonomy:suggestTopic:edit")
    @ApiOperation("修改倡议议题")
    @Log(title = "倡议议题" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) SuggestTopicDto suggestTopicDto) {
        return JsonResult.success(suggestTopicService.update(suggestTopicDto));
    }

    /**
     * 删除倡议议题
     */
    @RequiresPermissions(value = "autonomy:suggestTopic:remove")
    @ApiOperation("删除倡议议题")
    @Log(title = "倡议议题" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{suggestTopicIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> suggestTopicIds) {
        return JsonResult.success(suggestTopicService.deleteByIds(suggestTopicIds));
    }
}
