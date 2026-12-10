package com.zhishu.autonomy.ownerCommitteeCandidateGroup.controller;


import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.PageInfo;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroup;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroupVo;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.service.OwnerCommitteeCandidateGroupService;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 候选业主分组Controller
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Api(tags = "候选业主分组")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeCandidateGroup")
public class OwnerCommitteeCandidateGroupController extends BaseController {

    @Autowired
    private OwnerCommitteeCandidateGroupService committeeCandidateGroupService;

    /**
     * 查询候选业主分组列表
     */
    @ApiOperation("查询候选业主分组列表")
    @GetMapping("/page")
    public TableDataInfo<OwnerCommitteeCandidateGroupVo> page(OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {
        startPage();
        List<OwnerCommitteeCandidateGroup> list = committeeCandidateGroupService.list(ownerCommitteeCandidateGroup);
        PageInfo<OwnerCommitteeCandidateGroup> pageInfo = new PageInfo<>(list);
        TableDataInfo<OwnerCommitteeCandidateGroupVo> tableDataInfo = new TableDataInfo<>();
        List<OwnerCommitteeCandidateGroupVo> vos = BeanUtil.copyToList(pageInfo.getList(), OwnerCommitteeCandidateGroupVo.class);
        tableDataInfo.setRows(vos);
        tableDataInfo.setTotal(pageInfo.getTotal());
        return tableDataInfo;
    }

    /**
     * 导出候选业主分组列表
     */
    @ApiOperation("导出候选业主分组列表")
    @Log(title = "候选业主分组", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) throws IOException {
        List<OwnerCommitteeCandidateGroup> list = committeeCandidateGroupService.list(ownerCommitteeCandidateGroup);
        ExcelUtil<OwnerCommitteeCandidateGroup> util = new ExcelUtil<OwnerCommitteeCandidateGroup>(OwnerCommitteeCandidateGroup.class);
        util.exportExcel(response, list, "候选业主分组数据");
    }

    /**
     * 获取候选业主分组详细信息
     */
    @ApiOperation("获取候选业主分组详细信息")
    @GetMapping(value = "/{committeeCandidateGroupId}")
    public JsonResult<?> getByCommitteeCandidateGroupId(@PathVariable("committeeCandidateGroupId") Long committeeCandidateGroupId) {
        return JsonResult.success(committeeCandidateGroupService.getByCommitteeCandidateGroupId(committeeCandidateGroupId));
    }

    /**
     * 新增候选业主分组
     */
    @ApiOperation("新增候选业主分组")
    @Log(title = "候选业主分组", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {
        committeeCandidateGroupService.add(ownerCommitteeCandidateGroup);
        return JsonResult.success(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
    }

    /**
     * 修改候选业主分组
     */
    @ApiOperation("修改候选业主分组")
    @Log(title = "候选业主分组", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup) {
        return toAjax(committeeCandidateGroupService.update(ownerCommitteeCandidateGroup));
    }

    /**
     * 删除候选业主分组
     */
    @ApiOperation("删除候选业主分组")
    @Log(title = "候选业主分组", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeCandidateIdGroupIds}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] committeeCandidateIdGroupIds) {
        return toAjax(committeeCandidateGroupService.deleteByIds(committeeCandidateIdGroupIds));
    }
}
