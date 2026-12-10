package com.zhishu.autonomy.ownerCommitteeMember.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.zhishu.autonomy.api.ownerCommitteeMember.domain.OwnerCommitteeMemberBasicVo;
import com.zhishu.autonomy.ownerCommitteeMember.domain.*;
import com.zhishu.autonomy.ownerCommitteeMember.service.OwnerCommitteeMemberService;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.zhishu.common.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 委员信息
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Api(tags = "委员信息")
@RestController
@RequestMapping("/v2.0/autonomy/ownerCommitteeMember")
public class OwnerCommitteeMemberController extends BaseController {

    @Autowired
    private OwnerCommitteeMemberService committeeMemberService;

    /**
     * 根据小区id查询委员
     */
    @ApiOperation("根据小区id查询委员")
    @GetMapping("/listByComplex")
    public JsonResult<List<OwnerCommitteeMemberBasicVo>> listByComplexId(@RequestParam(value = "complexName", required = false) String complexName) {
        List<OwnerCommitteeMemberBasicVo> list = committeeMemberService.listByComplex(complexName);
        return JsonResult.success(list);
    }

    /**
     * SERVER-API
     * @param requestVo
     * @return
     */
    @ApiOperation("业委会委员查询接口")
    @PostMapping("/list")
    public JsonResult<List<OwnerCommitteeMemberListResponseDto>> list(@RequestBody OwnerCommitteeMemberListRequestDto requestVo){
        List<OwnerCommitteeMemberListResponseDto> list = committeeMemberService
                .listByComplex(requestVo.getComplexName())
                .stream().map(m -> OwnerCommitteeMemberListResponseDto.builder()
                                    .complexName(m.getComplexName())
                                    .name(m.getCommitteeMemberName())
                                    .idType(m.getIdType())
                                    .idNumber(m.getIdNumber())
                                    .address(m.getAddress())
                                    .phone(m.getPhone())
                                    .build()
                ).collect(Collectors.toList());
        return JsonResult.success(list);
    }

    /**
     * 查询委员信息列表
     */
    @ApiOperation("查询委员信息列表")
    @GetMapping("/page")
    public TableDataInfo<OwnerCommitteeMemberVo> page(OwnerCommitteeMemberDto ownerCommitteeMember) {
        startPage();
        List<OwnerCommitteeMemberVo> list = committeeMemberService.list(ownerCommitteeMember);
        return getDataTable(list);
    }

    /**
     * 导出委员信息列表
     */
    //    @PreAuthorize(hasPermi = "ownercommittee:houseowner:export")
    //    @Log(title = "委员信息", businessType = BusinessType.EXPORT)
    //    @PostMapping("/export")
    public void export(HttpServletResponse response, OwnerCommitteeMemberDto ownerCommitteeMember) {
        List<OwnerCommitteeMemberVo> list = committeeMemberService.list(ownerCommitteeMember);
        ExcelUtil<OwnerCommitteeMemberVo> util = new ExcelUtil<>(OwnerCommitteeMemberVo.class);
        util.exportExcel(response, list, "委员信息数据");
    }

    /**
     * 根据小区id查询委员/候补委员信息(job:2表示委员，3表示候补委员)
     */
    @ApiOperation("根据小区id查询委员/候补委员信息(job:2表示委员，3表示候补委员)")
    @GetMapping("/pageByComplexIdAndTitleType")
    public PageResult<OwnerCommitteeMemberVo> pageByComplexIdAndTitleType(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "complexId", required = true) Long complexId,
            @RequestParam(value = "jobs", required = true) List<String> jobs) {
        IPage<OwnerCommitteeMemberVo> page = committeeMemberService.pageByComplexIdAndTitleType(pageNum, pageSize, complexId, jobs);
        return new PageResult<>(page);
    }

    /**
     * 获取委员信息详细信息
     */
    @ApiOperation("获取委员信息详细信息")
    @GetMapping(value = "/{committeeMemberId}")
    public JsonResult getByCommitteeMemberId(@PathVariable("committeeMemberId") Long committeeMemberId) {
        return JsonResult.success(committeeMemberService.getByCommitteeMemberId(committeeMemberId));
    }

    /**
     * 新增委员信息
     */
    @ApiOperation("新增委员信息")
    @Log(title = "委员信息", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody OwnerCommitteeMember ownerCommitteeMember) {
        Long committeeVersionId = ownerCommitteeMember.getCommitteeVersionId();
        if (committeeVersionId == null) {
            throw new ServiceException("业委会ID为空");
        }
        committeeMemberService.add(ownerCommitteeMember);
        return JsonResult.success(ownerCommitteeMember.getCommitteeMemberId());
    }

    /**
     * 新增委员信息
     */
    @ApiOperation("批量新增委员信息")
    @Log(title = "委员信息", businessType = BusinessType.INSERT)
    @PostMapping(value = "/batchAdd")
    public JsonResult<?> batchAdd(@RequestBody OwnerCommitteeMemberBatchSaveDto ownerCommitteeMemberBatchSaveDto) {
        if (CollectionUtils.isEmpty(ownerCommitteeMemberBatchSaveDto.getOwnerCommitteeMembers())) {
            throw new ServiceException("委员信息为空");
        }
        committeeMemberService.addBatch(ownerCommitteeMemberBatchSaveDto.getOwnerCommitteeMembers());
        return JsonResult.success();
    }

    /**
     * 修改委员信息
     */
    @ApiOperation("修改委员信息")
    @Log(title = "委员信息", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult<?> update(@RequestBody OwnerCommitteeMember ownerCommitteeMember) {
        int rows = committeeMemberService.update(ownerCommitteeMember);
        return JsonResult.success(rows);
    }

    /**
     * 删除委员信息
     */
    @ApiOperation("删除委员信息")
    @Log(title = "委员信息", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{committeeMemberId}", headers = "zs-method=delete")
    public JsonResult<?> deleteByIds(@PathVariable Long[] committeeMemberId) {
        int rows = committeeMemberService.deleteByIds(committeeMemberId);
        return JsonResult.success(rows);
    }
}
