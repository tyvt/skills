package com.zhishu.autonomy.publicity.controller;


import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 公示管理Controller
 *
 * @author zhishu
 * @date 2022-11-01
 */
@Api(tags = "公示管理")
@RestController
@RequestMapping("/v2.0/autonomy/publicity")
public class PublicityController extends BaseController {

    @Autowired
    private PublicityService publicityService;

    /**
     * 查询公示管理列表
     */
    @ApiOperation("查询公示管理列表")
    @GetMapping("/page")
    public TableDataInfo<Publicity> page(Publicity publicity) {
        startPage();
        List<Publicity> list = publicityService.list(publicity);
        return getDataTable(list);
    }

    /**
     * 导出公示管理列表
     */
    @ApiOperation("导出公示管理列表")
    @Log(title = "公示管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Publicity publicity) throws IOException {
        List<Publicity> list = publicityService.list(publicity);
        ExcelUtil<Publicity> util = new ExcelUtil<Publicity>(Publicity.class, new DictProviderImpl());
        util.exportExcel(response, list, "公示管理数据");
    }

    /**
     * 获取公示管理详细信息
     */
    @ApiOperation("获取公示管理详细信息")
    @GetMapping(value = "/{publicityId}")
    public JsonResult<?> getByPublicityId(@PathVariable("publicityId") Long publicityId) {
        return JsonResult.success(publicityService.getByPublicityId(publicityId));
    }

    /**
     * 新增公示管理
     */
    @ApiOperation("新增公示管理")
    @Log(title = "公示管理", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody Publicity publicity) {
        return JsonResult.success(publicityService.add(publicity));
    }

    /**
     * 修改公示管理
     */
    @ApiOperation("修改公示管理")
    @Log(title = "公示管理", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody Publicity publicity) {
        return toAjax(publicityService.update(publicity));
    }

    /**
     * 删除公示管理
     */
    @ApiOperation("删除公示管理")
    @Log(title = "公示管理", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{publicityIds}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] publicityIds) {
        return toAjax(publicityService.deleteByIds(publicityIds));
    }


    /**
     * @return
     */
    @ApiOperation("维护结果")
    @PostMapping("/maintainResult")
    public JsonResult<?> maintainResult(@RequestBody Publicity publicity) {
        publicityService.maintainResult(publicity);
        return JsonResult.success();
    }

    /**
     * 提交托管账户审批
     *
     * @param dto
     * @return
     */
    @ApiOperation("提交托管账户审批")
    @PostMapping(value = "/submit")
    public JsonResult<?> submit(@RequestBody SubmitInfoDto dto) {
        publicityService.submit(dto);
        return JsonResult.success();
    }

    /**
     * 审批托管账户备案
     *
     * @param dto
     * @return
     */
    @ApiOperation("审批托管账户备案")
    @PostMapping(value = "/approval")
    public JsonResult<?> approval(@RequestBody ApprovalInfoDto dto) {
        publicityService.approval(dto);
        return JsonResult.success();
    }
}
