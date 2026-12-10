package com.zhishu.autonomy.ownerCommitteeCandidate.controller;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.PageInfo;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateElectionDefeatDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateVo;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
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
 * 候选业主Controller
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Api(tags = "候选业主")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeCandidate")
public class OwnerCommitteeCandidateController extends BaseController {

    @Autowired
    private OwnerCommitteeCandidateService ownerCommitteeCandidateService;

    /**
     * 查询候选业主列表
     */
    @ApiOperation("查询候选业主列表")
    @GetMapping("/page")
    public TableDataInfo<OwnerCommitteeCandidateVo> page(OwnerCommitteeCandidate ownerCommitteeCandidate) {
        startPage();
        List<OwnerCommitteeCandidate> list = ownerCommitteeCandidateService.list(ownerCommitteeCandidate);
        PageInfo<OwnerCommitteeCandidate> pageInfo = new PageInfo<>(list);
        TableDataInfo<OwnerCommitteeCandidateVo> tableDataInfo = new TableDataInfo<>();
        List<OwnerCommitteeCandidateVo> vos = BeanUtil.copyToList(pageInfo.getList(), OwnerCommitteeCandidateVo.class);
        tableDataInfo.setRows(vos);
        tableDataInfo.setTotal(pageInfo.getTotal());
        return tableDataInfo;
    }


    /**
     * 查询候选业主列表
     */
    @ApiOperation("查询未选举上候选业主列表")
    @GetMapping("/listElectionDefeat")
    public JsonResult<List<OwnerCommitteeCandidateElectionDefeatDto>> listElectionDefeat(Long ownerCommitteeElectionId){
        List<OwnerCommitteeCandidateElectionDefeatDto> electionDefeats = ownerCommitteeCandidateService.listElectionDefeat(ownerCommitteeElectionId);
        return JsonResult.success(electionDefeats);
    }

    /**
     * 导出候选业主列表
     */
    @ApiOperation("导出候选业主列表")
    @Log(title = "候选业主", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeCandidate ownerCommitteeCandidate) throws IOException {
        List<OwnerCommitteeCandidate> list = ownerCommitteeCandidateService.list(ownerCommitteeCandidate);
        ExcelUtil<OwnerCommitteeCandidate> util = new ExcelUtil<OwnerCommitteeCandidate>(OwnerCommitteeCandidate.class);
        util.exportExcel(response, list, "候选业主数据");
    }

    /**
     * 获取候选业主详细信息
     */
    @ApiOperation("获取候选业主详细信息")
    @GetMapping(value = "/{committeeCandidateId}")
    public JsonResult getByCommitteeCandidateId(@PathVariable("committeeCandidateId") Long committeeCandidateId) {
        return JsonResult.success(ownerCommitteeCandidateService.getByCommitteeCandidateId(committeeCandidateId));
    }

    /**
     * 新增候选业主
     */
    @ApiOperation("新增候选业主")
    @Log(title = "候选业主", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommitteeCandidate ownerCommitteeCandidate) {
        ownerCommitteeCandidateService.add(ownerCommitteeCandidate);
        return JsonResult.success(ownerCommitteeCandidate.getCommitteeCandidateId());
    }

    /**
     * 新增候选业主
     */
    @ApiOperation("根据候选人征集新增")
    @Log(title = "候选业主", businessType = BusinessType.INSERT)
    @PostMapping("addByApply")
    public JsonResult addByApply(@RequestBody OwnerCandidateConfirmApplyDto dto) {
        ownerCommitteeCandidateService.addByApply(dto);
        return JsonResult.success();
    }

    /**
     * 修改候选业主
     */
    @ApiOperation("修改候选业主")
    @Log(title = "候选业主", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody OwnerCommitteeCandidate ownerCommitteeCandidate) {
        return toAjax(ownerCommitteeCandidateService.update(ownerCommitteeCandidate));
    }

    /**
     * 删除候选业主
     */
    @ApiOperation("删除候选业主")
    @Log(title = "候选业主", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeCandidateIds}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] committeeCandidateIds) {
        return toAjax(ownerCommitteeCandidateService.deleteByIds(committeeCandidateIds));
    }
}
