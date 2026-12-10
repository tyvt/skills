package com.zhishu.autonomy.suggest.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.suggest.domain.*;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicQueryDto;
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
import liquibase.pro.packaged.B;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
/**
 * 倡议Controller
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Api(tags = "倡议")
@RestController
@RequestMapping("/v2.0/autonomy/suggest")
public class SuggestController extends BaseController {

    @Autowired
    private SuggestService suggestService;
    /**
     * app倡议列表
     * @param queryDto
     * @return
     */
    @ApiOperation("app倡议列表")
    @Log(title = "app倡议列表" )
    @PostMapping("/listByComplexIdAndStatus")
    public JsonResult<List<SuggestAppVo>> listByComplexIdAndStatus(@RequestBody AppSuggestQueryDto queryDto) {
        List<SuggestAppVo> appSuggestListVo = suggestService.listByComplexIdAndStatus(queryDto);
        return JsonResult.success(appSuggestListVo);
    }

    /**
     * app倡议议题列表
     * @return
     */
    @ApiOperation("app倡议议题列表")
    @Log(title = "app倡议议题列表" )
    @PostMapping ("/listSuggestTopic")
    public JsonResult<List<SuggestAppVo>> listSuggestTopic() {
        List<SuggestAppVo> appSuggestListVo = suggestService.listSuggestTopic();
        return JsonResult.success(appSuggestListVo);
    }


    /**
     * App新增倡议
     */
    @ApiOperation("App新增倡议")
    @Log(title = "App新增倡议" , businessType = BusinessType.INSERT)
    @PostMapping("/addAppSuggest")
    public JsonResult<Boolean> addAppSuggest(@RequestBody @Validated(Insert.class) AppSuggestDto suggestDto) {
        return JsonResult.success(suggestService.addAppSuggest(suggestDto));
    }

    /**
     * App依据倡议ID判断当前前登录人是否已响应
     * 已响应,返回响应信息
     */
    @ApiOperation("App依据倡议ID判断当前前登录人是否已响应")
    @GetMapping("/hasResponded/{suggestId}")
    public JsonResult<HasRespondInfo> hasResponded(@PathVariable("suggestId") Long suggestId) {
        return JsonResult.success(suggestService.hasResponded(suggestId));
    }


    /**
     * 查询倡议列表
     */
    @RequiresPermissions(value = "autonomy:suggest:list")
    @ApiOperation("查询倡议列表")
    @GetMapping("/page")
    public PageResult<SuggestListVo> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
        SuggestQueryDto queryDto) {
        IPage<SuggestListVo> page = suggestService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出倡议列表
     */
    @ApiOperation("导出倡议列表")
    @RequiresPermissions(value = "autonomy:suggest:export")
    @Log(title = "倡议" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SuggestQueryDto queryDto) throws IOException {
        List<SuggestVo> list = suggestService.list(queryDto);
        ExcelUtil<SuggestVo> util = new ExcelUtil<SuggestVo>(SuggestVo. class);
        util.exportExcel(response, list, "倡议数据");
    }

    /**
     * 获取倡议详细信息
     */
    @RequiresPermissions(value = "autonomy:suggest:query")
    @ApiOperation("获取倡议详细信息")
    @GetMapping(value = "/{suggestId}")
    public JsonResult<SuggestVo> getBySuggestId(
            @PathVariable("suggestId") Long suggestId) {
        return JsonResult.success(suggestService.getBySuggestId(suggestId));
    }

    /**
     * 新增倡议
     */
    @RequiresPermissions(value = "autonomy:suggest:add")
    @ApiOperation("新增倡议")
    @Log(title = "倡议" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) SuggestDto suggestDto) {
        Long suggestId = suggestService.add(suggestDto);
        return JsonResult.success(suggestId);
    }

    /**
     * 修改倡议
     */
    @RequiresPermissions(value = "autonomy:suggest:edit")
    @ApiOperation("修改倡议")
    @Log(title = "倡议" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) SuggestDto suggestDto) {
        return JsonResult.success(suggestService.update(suggestDto));
    }

    /**
     *更新倡议结果
     * @param suggestIds
     */
    @ApiOperation("更新倡议结果")
    @PostMapping("/updateSuggestResult/{suggestIds}")
    public JsonResult updateSuggestResult(@PathVariable List<Long> suggestIds) {
        suggestService.updateSuggestResult(suggestIds);
        return JsonResult.success();
    }

    /**
     * 重新发起倡议
     */
    @ApiOperation("重新发起倡议")
    @Log(title = "重新发起倡议" , businessType = BusinessType.UPDATE)
    @PostMapping("/reissue")
    public JsonResult<SuggestRestartVo> reissueSuggest(@RequestBody SuggestDto suggestDto) {
        return JsonResult.success(suggestService.reissueSuggest(suggestDto));
    }

    /**
     * 关闭倡议
     */
    @ApiOperation("关闭倡议")
    @Log(title = "关闭倡议" )
    @PostMapping(value = "/close")
    public JsonResult<Integer> closeSuggest(@RequestBody SuggestCloseDto suggestCloseDto) {
        return JsonResult.success(suggestService.closeSuggest(suggestCloseDto));
    }

    /**
     * 撤回倡议
     */
    @ApiOperation("撤回倡议")
    @Log(title = "撤回倡议" )
    @PostMapping(value = "/cancel")
    public JsonResult<Integer> cancelSuggest(@RequestBody SuggestCancelDto suggestCancelDto) {
        return JsonResult.success(suggestService.cancelSuggest(suggestCancelDto));
    }

    /**
     * 一键撤回倡议
     */
    @ApiOperation("一键撤回倡议")
    @Log(title = "一键撤回倡议" )
    @PostMapping(value = "/oneKeyCancel")
    public JsonResult<Boolean> oneKeyCancelSuggest(@RequestBody SuggestCancelDto suggestCancelDto) {
        return JsonResult.success(suggestService.oneKeyCancelSuggest(suggestCancelDto));
    }


    /**
     * 删除倡议
     */
    @RequiresPermissions(value = "autonomy:suggest:remove")
    @ApiOperation("删除倡议")
    @Log(title = "倡议" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{suggestIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> suggestIds) {
        return JsonResult.success(suggestService.deleteByIds(suggestIds));
    }

    /**
     * 提交备案申请
     */
    @ApiOperation("提交备案申请")
    @PostMapping(value = "/submit")
    @RequiresPermissions(value = "autonomy:suggest:submit")
    @Log(title = "备案申请", businessType = BusinessType.UPDATE)
    public JsonResult<Boolean> submit(@RequestBody SubmitInfoDto dto) {
        suggestService.submit(dto);
        return JsonResult.success(true);
    }

    /**
     * 审批备案申请
     */
    @ApiOperation("审批备案申请")
    @PostMapping(value = "/approval")
    @RequiresPermissions(value = "autonomy:suggest:approval")
    @Log(title = "备案申请", businessType = BusinessType.UPDATE)
    public JsonResult approval(@RequestBody ApprovalInfoDto dto) {
        suggestService.approval(dto);
        return JsonResult.success();
    }
}
