package com.zhishu.autonomy.decisionRange.controller;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.PageInfo;
import com.zhishu.autonomy.api.decision.constant.DecisionState;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionRange.constant.PurposeEnum;
import com.zhishu.autonomy.decisionRange.domain.*;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.be.core.excel.DictProviderImpl;
import com.zhishu.common.excel.utils.ExcelUtil;
import com.zhishu.common.log.annotation.Log;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.controller.BaseController;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 决策户室范围Controller
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Api(tags = "决策户室范围")
@RestController
@RequestMapping("/v2.0/autonomy/decisionRange")
public class DecisionRangeController extends BaseController {

    @Autowired
    private DecisionRangeService decisionRangeService;

    @Resource
    private DecisionMapper decisionMapper;

    @Resource
    private DecisionManageMapper decisionManageMapper;

    /**
     * 查询决策户室范围列表
     */
    @ApiOperation("查询决策户室范围列表")
    @GetMapping("/page")
    public TableDataInfo<DecisionRange> page(DecisionRange decisionRange) {
        startPage();
        List<Long> decisionRangeIdList = decisionRangeService.listDecisionRangeIds(decisionRange);
        List<DecisionRange> list = decisionRangeService
                .listByDecisionIdAndDecisionRangeIds(decisionRangeIdList, decisionRange.getDecisionId());
        return getDataPageTable(list, new PageInfo<>(decisionRangeIdList).getTotal());
    }


    /**
     * 导出决策户室范围列表
     */
    @ApiOperation("导出决策户室范围列表")
    @Log(title = "决策户室范围", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DecisionRange decisionRange) throws IOException {
        List<DecisionRange> list = decisionRangeService.list(decisionRange);
        //转换房屋用途
        list.forEach(item -> item.setPurpose(PurposeEnum.getNameByCode(item.getPurpose())));
        boolean ended = false;
        Long decisionId = decisionRange.getDecisionId();
        if (decisionId != null) {
            Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
            ended = decision != null && DecisionState.ELECTION_END.equals(decision.getDecisionState());
        }
        //表决未结束时导出不含表决结果列（表决结果仅表决结束后展示）
        if (!ended) {
            List<DecisionRangeExportVo> exportList = BeanUtil.copyToList(list, DecisionRangeExportVo.class);
            ExcelUtil<DecisionRangeExportVo> util = new ExcelUtil<DecisionRangeExportVo>(DecisionRangeExportVo.class, new DictProviderImpl());
            util.exportExcel(response, exportList, "决策户室范围数据");
            return;
        }
        ExcelUtil<DecisionRange> util = new ExcelUtil<DecisionRange>(DecisionRange.class, new DictProviderImpl());
        util.exportExcel(response, list, "决策户室范围数据");
    }

    /**
     * 获取决策户室范围详细信息
     */
    @ApiOperation("获取决策户室范围详细信息")
    @GetMapping(value = "/{decisionRangeId}")
    public JsonResult<DecisionRange> getInfo(@PathVariable("decisionRangeId") Long decisionRangeId) {
        return JsonResult
                .success(decisionRangeService.getByDecisionRangeId(decisionRangeId));
    }

    /**
     * 新增决策户室范围
     */
    @ApiOperation("新增决策户室范围")
    @Log(title = "决策户室范围", businessType = BusinessType.INSERT)
    @PostMapping
    public JsonResult add(@RequestBody DecisionRange decisionRange) {
        decisionRangeService.add(decisionRange);
        return JsonResult.success(decisionRange.getDecisionRangeId());
    }

    /**
     * 修改决策户室范围
     */
    @ApiOperation("修改决策户室范围")
    @Log(title = "决策户室范围", businessType = BusinessType.UPDATE)
    @PostMapping(headers = "zs-method=put")
    public JsonResult update(@RequestBody DecisionRange decisionRange) {
        return toAjax(decisionRangeService.update(decisionRange));
    }

    /**
     * 删除决策户室范围
     */
    @ApiOperation("删除决策户室范围")
    @Log(title = "决策户室范围", businessType = BusinessType.DELETE)
    @PostMapping(value = "/{decisionRangeIds}", headers = "zs-method=delete")
    public JsonResult deleteByDecisionRangeIds(@PathVariable Long[] decisionRangeIds) {
        return toAjax(decisionRangeService.deleteByDecisionRangeIds(decisionRangeIds));
    }

    /**
     * 删除决策户室范围
     */
    @ApiOperation("删除决策户室范围")
    @Log(title = "决策户室范围", businessType = BusinessType.DELETE)
    @PostMapping(value = "/deleteByIds")
    public JsonResult deleteByIds(@RequestBody DecisionRangeDeleteDto dto) {
        return toAjax(decisionRangeService.deleteByIds(dto.getDecisionRangeIds()));
    }


    @ApiOperation("投票结果导入")
    @Log(title = "投票结果导入", businessType = BusinessType.IMPORT)
    //    @PreAuthorize(hasPermi = "system:houseinfo:import")
    @PostMapping("/importResult")
    public JsonResult importResult(MultipartFile file, boolean updateSupport, Long importId) throws Exception {
        List<DecisionRange> decisionRanges = new ArrayList<DecisionRange>();
        ExcelUtil<DecisionRange> util = new ExcelUtil<DecisionRange>(DecisionRange.class);
        decisionRanges = util.importExcel(file.getInputStream());
        String operName = SecurityUtils.getUsername();
        String message = decisionRangeService.importResult(decisionRanges, updateSupport, operName, importId);
        return JsonResult.success(message);
    }

    /**
     * 根据决策、楼幢、单元查询范围列表
     *
     * @param decisionRange
     * @return
     */
    @ApiOperation("根据决策、楼幢、单元查询范围列表")
    @PostMapping("/pageByBuildingAndUnitAndDecisionId")
    public TableDataInfo<DecisionRange> pageByBuildingAndUnitAndDecisionId(@RequestBody DecisionRange decisionRange) {
        return getDataTable(decisionRangeService.listByBuildingAndUnitAndDecisionId(decisionRange));
    }

    /**
     * 批量新增决策户室范围
     */
    @ApiOperation("批量新增决策户室范围")
    @Log(title = "批量新增决策户室范围", businessType = BusinessType.INSERT)
    @PostMapping("/batchAdd")
    public JsonResult batchAdd(@RequestBody DecisionRange decisionRange) {
        decisionRangeService.batchAddByDecisionIdAndExternalHouseVO(decisionRange);
        return JsonResult.success();
    }


    /**
     * 导出决策户室权利人
     */
    @ApiOperation("导出决策户室权利人")
    @Log(title = "导出决策户室权利人", businessType = BusinessType.EXPORT)
    @PostMapping("/decisionObgExport")
    public void decisionObgExport(HttpServletResponse response, DecisionObgExportVo decisionObgExportVo) throws IOException {
        List<DecisionObgExportVo> list = decisionRangeService.listDecisionObgExportVo(decisionObgExportVo);
        ExcelUtil<DecisionObgExportVo> util = new ExcelUtil<DecisionObgExportVo>(DecisionObgExportVo.class);
        util.exportExcel(response, list, "产权人信息数据");
    }

    /**
     * 查询决策范围选择楼盘表
     *
     * @param query
     */
    @ApiOperation("查询决策范围选择楼盘表")
    @GetMapping("/listBuildingFloorVo")
    public JsonResult<List<BuildingFloorVo>> listBuildingFloorVo(@Validated DecisionHouseQuery query) {
        List<BuildingFloorVo> list = decisionRangeService.listBuildingFloorVoForDecisionRange(query);
        return JsonResult.success(list);
    }

    /**
     * 查询房屋用途
     */
    @ApiOperation("查询决策范围的房屋用户")
    @PostMapping("/queryDecisionPurpose")
    public JsonResult queryDecisionPurpose(@RequestBody DecisionRange tMfDecisionRange) {
        if (tMfDecisionRange.getDecisionId() == null && tMfDecisionRange.getDecisionManageId() == null) {
            return JsonResult.fail("决策id不能为空");
        }
        return JsonResult.success(decisionRangeService.queryDecisionPurpose(tMfDecisionRange));
    }

    /**
     * 查询决策户室范围列表
     */
    @ApiOperation("查询决策户室范围列表")
    @GetMapping("/listForManage")
    public TableDataInfo listForManage(DecisionRange tMfDecisionRange) {
        startPage();
        List<Long> decisionRangeIdList = decisionRangeService.listDecisionRangeIds(tMfDecisionRange);
        List<DecisionRange> list = decisionRangeService
                .listByDecisionManageIdAndDecisionRangeIds(decisionRangeIdList, tMfDecisionRange.getDecisionManageId());
        return getDataPageTable(list, new PageInfo<>(decisionRangeIdList).getTotal());
    }

    /**
     * 导出多议题决策户室范围列表
     */
    @Log(title = "多议题决策户室范围", businessType = BusinessType.EXPORT)
    @PostMapping("/manage/export")
    public void manageExport(HttpServletResponse response, DecisionRange tMfDecisionRange) throws IOException {
        List<DecisionRange> exportList = new ArrayList<>();
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(tMfDecisionRange.getDecisionManageId());
        List<Long> decisionIds = tMfOwnerDecisions.stream().map(Decision::getDecisionId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(decisionIds)) {
            List<DecisionRange> list = decisionRangeService.selectDecisionRangeListByDecisionIds(decisionIds);
            for (DecisionRange decisionRange : list) {
                if (exportList.stream().noneMatch(x -> decisionRange.getBuildingId().equals(x.getBuildingId()) && decisionRange.getHouseId().equals(x.getHouseId()))) {
                    exportList.add(decisionRange);
                }
            }
        }
        boolean ended = false;
        if (tMfDecisionRange.getDecisionManageId() != null) {
            DecisionManage decisionManage = decisionManageMapper
                    .selectTMfOwnerDecisionManageByDecisionManageId(tMfDecisionRange.getDecisionManageId());
            ended = decisionManage != null && DecisionState.ELECTION_END.equals(decisionManage.getDecisionState());
        }
        //表决未结束时导出不含表决结果列（表决结果仅表决结束后展示）
        if (!ended) {
            List<DecisionRangeExportVo> exportVoList = BeanUtil.copyToList(exportList, DecisionRangeExportVo.class);
            ExcelUtil<DecisionRangeExportVo> util = new ExcelUtil<DecisionRangeExportVo>(DecisionRangeExportVo.class);
            util.exportExcel(response, exportVoList, "决策户室范围数据");
            return;
        }
        ExcelUtil<DecisionRange> util = new ExcelUtil<DecisionRange>(DecisionRange.class);
        util.exportExcel(response, exportList, "决策户室范围数据");
    }
}
