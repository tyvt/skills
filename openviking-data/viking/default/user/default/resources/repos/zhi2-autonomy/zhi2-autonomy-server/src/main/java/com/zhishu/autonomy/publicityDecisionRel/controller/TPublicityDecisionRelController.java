package com.zhishu.autonomy.publicityDecisionRel.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRelDto;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRelListDto;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRelQueryDto;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRelSaveDto;
import com.zhishu.autonomy.publicityDecisionRel.service.TPublicityDecisionRelService;
import com.zhishu.common.core.validate.group.Insert;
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

/**
 * 公示决关系Controller
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Api(tags = "公示决关系")
@RestController
@RequestMapping("/v2.0/autonomy/PublicityDecisionRel")
public class TPublicityDecisionRelController extends BaseController {

    @Autowired
    private TPublicityDecisionRelService tPublicityDecisionRelService;

    /**
     * 查询公示决关系列表
     */
    @RequiresPermissions(value = "autonomy:PublicityDecisionRel:list")
    @ApiOperation("查询公示决关系列表")
    @GetMapping("/page")
    public PageResult<TPublicityDecisionRelListDto> page(
            @RequestParam(value = "pageNum" , defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize" , defaultValue = "10") Integer pageSize,
            TPublicityDecisionRelQueryDto queryDto) {
        IPage<TPublicityDecisionRelListDto> page = tPublicityDecisionRelService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
     * 获取公示决关系详细信息
     */
    @RequiresPermissions(value = "autonomy:PublicityDecisionRel:query")
    @ApiOperation("获取公示决关系详细信息")
    @GetMapping(value = "/{platformTenantId}")
    public JsonResult<TPublicityDecisionRelDto> getByPlatformTenantId(
            @PathVariable("platformTenantId") Long platformTenantId) {
        return JsonResult.success(tPublicityDecisionRelService.getByPlatformTenantId(platformTenantId));
    }

    /**
     * 新增公示决关系
     */
    @ApiOperation("新增公示决关系")
    @Log(title = "公示决关系" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) TPublicityDecisionRelSaveDto tPublicityDecisionRelSaveDto) {
        Long platformTenantId = tPublicityDecisionRelService.add(tPublicityDecisionRelSaveDto);
        return JsonResult.success(platformTenantId);
    }

}
