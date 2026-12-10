package com.zhishu.autonomy.ownerCommitteeUser.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCommitteeUser.domain.*;
import com.zhishu.autonomy.ownerCommitteeUser.service.OwnerCommitteeUserService;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.zhishu.system.api.user.domain.OperableProjectVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 用户信息
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Api(tags = "用户信息")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeUser")
public class OwnerCommitteeUserController extends BaseController {

    @Autowired
    private OwnerCommitteeUserService committeeUserService;

    /**
     * 查询用户信息列表
     */
    @ApiOperation("查询用户信息列表")
    @GetMapping("/page")
    public PageResult<OwnerCommitteeUserVo> page(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            OwnerCommitteeUserDto queryDto) {
        IPage<OwnerCommitteeUserVo> page = committeeUserService.page(pageNum, pageSize, queryDto);
        return new PageResult<>(page);
    }

    /**
     * 导出用户信息列表
     */
    @Log(title = "用户信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeUserDto queryDto) throws IOException {
        List<OwnerCommitteeUserVo> list = committeeUserService.list(queryDto);
        ExcelUtil<OwnerCommitteeUserVo> util = new ExcelUtil<>(OwnerCommitteeUserVo.class);
        util.exportExcel(response, list, "用户信息数据");
    }

    /**
     * 获取用户信息详细信息
     */
    @ApiOperation("获取用户信息详细信息")
    @GetMapping(value = "/{committeeUserId}")
    public JsonResult<OwnerCommitteeUserVo> getByCommitteeUserId(@PathVariable("committeeUserId") Long committeeUserId) {
        return JsonResult.success(committeeUserService.getByCommitteeUserId(committeeUserId));
    }

    /**
     * 校验用户唯一
     */
    @ApiOperation("校验用户唯一")
    @GetMapping(value = "/checkUserUnique/{committeeVersionId}")
    public JsonResult<Boolean> checkUserUnique(@PathVariable("committeeVersionId") Long committeeVersionId) {
        return JsonResult.success(committeeUserService.checkUserUnique(committeeVersionId));
    }

    /**
     * 新增用户信息
     */
    @ApiOperation("新增用户信息")
    @Log(title = "用户信息", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated OwnerCommitteeUserSaveDto ownerCommitteeUserSaveDto) {
        return JsonResult.success(committeeUserService.add(ownerCommitteeUserSaveDto));
    }

    /**
     * 修改用户信息
     */
    @ApiOperation("修改用户信息")
    @Log(title = "用户信息", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Long> update(@RequestBody @Validated OwnerCommitteeUserSaveDto ownerCommitteeUserSaveDto) {
        return JsonResult.success(committeeUserService.update(ownerCommitteeUserSaveDto));
    }

    /**
     * 删除用户信息
     */
    @ApiOperation("删除用户信息")
    @Log(title = "用户信息", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeUserId}", headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> committeeUserId) {
        return JsonResult.success(committeeUserService.deleteByIds(committeeUserId));
    }

    /**
     * 查询业委会、物管会、监委会用户关联的物业管理区域
     */
    @ApiOperation("查询业委会、物管会、监委会用户关联的物业管理区域")
    @GetMapping(value = "/operableProjectList")
    public JsonResult<List<OperableProjectVo>> operableProjectList() {
        return JsonResult.success(committeeUserService.operableProjectList());
    }
}
