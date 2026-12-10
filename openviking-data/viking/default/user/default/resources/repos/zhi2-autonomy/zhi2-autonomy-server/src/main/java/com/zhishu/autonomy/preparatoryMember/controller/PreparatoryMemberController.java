package com.zhishu.autonomy.preparatoryMember.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberDto;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberListVo;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberQueryDto;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberVo;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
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
* 筹备组成员Controller
*
* @author zhishu
* @date 2023-11-09
*/
@Api(tags = "筹备组成员")
@RestController
@RequestMapping("/v2.0/autonomy/preparatoryMember")
public class PreparatoryMemberController extends BaseController {

    @Autowired
    private PreparatoryMemberService preparatoryMemberService;

    /**
    * 查询筹备组成员列表
    */
    @RequiresPermissions(value = "autonomy:preparatoryMember:list")
    @ApiOperation("查询筹备组成员列表")
    @GetMapping("/page")
    public PageResult<PreparatoryMemberListVo> page(
    @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
    @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
    PreparatoryMemberQueryDto queryDto) {
    IPage<PreparatoryMemberListVo> page = preparatoryMemberService.page(pageNum, pageSize,queryDto);
        return new PageResult<>(page);
    }

    /**
    * 导出筹备组成员列表
    */
    @ApiOperation("导出")
    @RequiresPermissions(value = "autonomy:preparatoryMember:export")
    @Log(title = "筹备组成员" , businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PreparatoryMemberQueryDto queryDto) throws IOException {
        List<PreparatoryMemberVo> list = preparatoryMemberService.list(queryDto);
        ExcelUtil<PreparatoryMemberVo> util = new ExcelUtil<PreparatoryMemberVo>(PreparatoryMemberVo. class);
        util.exportExcel(response, list, "筹备组成员数据");
    }

    /**
    * 获取筹备组成员详细信息
    */
    @RequiresPermissions(value = "autonomy:preparatoryMember:query")
    @ApiOperation("获取筹备组成员详细信息")
    @GetMapping(value = "/{preparatoryMemberId}")
    public JsonResult<PreparatoryMemberVo> getByPreparatoryMemberId(
    @PathVariable("preparatoryMemberId") Long preparatoryMemberId) {
        return JsonResult.success(preparatoryMemberService.getByPreparatoryMemberId(preparatoryMemberId));
    }

    /**
    * 新增筹备组成员
    */
    @RequiresPermissions(value = "autonomy:preparatoryMember:add")
    @ApiOperation("新增筹备组成员")
    @Log(title = "筹备组成员" , businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult<Long> add(@RequestBody @Validated(Insert.class) PreparatoryMemberDto preparatoryMemberDto) {
        Long preparatoryMemberId = preparatoryMemberService.add(preparatoryMemberDto);
        return JsonResult.success(preparatoryMemberId);
    }

    /**
     * 新增候选业主
     */
    @ApiOperation("根据候选人征集新增")
    @Log(title = "候选业主", businessType = BusinessType.INSERT)
    @PostMapping("addByApply")
    public JsonResult addByApply(@RequestBody OwnerCandidateConfirmApplyDto dto) {
        preparatoryMemberService.addByApply(dto);
        return JsonResult.success();
    }

    /**
    * 修改筹备组成员
    */
    @RequiresPermissions(value = "autonomy:preparatoryMember:edit")
    @ApiOperation("修改筹备组成员")
    @Log(title = "筹备组成员" , businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<Boolean> update(@RequestBody @Validated(Edit.class) PreparatoryMemberDto preparatoryMemberDto) {
        return JsonResult.success(preparatoryMemberService.update(preparatoryMemberDto));
    }

    /**
    * 删除筹备组成员
    */
    @RequiresPermissions(value = "autonomy:preparatoryMember:remove")
    @ApiOperation("删除筹备组成员")
    @Log(title = "筹备组成员" , businessType = BusinessType.DELETE)
    @PostMapping(value = "/{preparatoryMemberIds}" , headers = "zs-method=delete")
    public JsonResult<Boolean> deleteByIds(@PathVariable List<Long> preparatoryMemberIds) {
        return JsonResult.success(preparatoryMemberService.deleteByIds(preparatoryMemberIds));
    }
}
