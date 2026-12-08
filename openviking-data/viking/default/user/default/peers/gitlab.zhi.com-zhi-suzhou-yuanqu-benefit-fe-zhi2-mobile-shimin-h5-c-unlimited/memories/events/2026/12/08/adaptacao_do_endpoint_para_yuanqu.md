# Summary
Em 2026-12-08, o código do endpoint `owner/listProjectApplyByProjectId` foi adaptado do branch Huishan para o branch Yuanqu: `MfAccountAuthHelper` não existia em Yuanqu, então a autenticação passou a usar `SecurityUtils.getUserId()` com `RemoteCtUserService`, e a consulta de imóveis passou a usar `RemoteHouseService.pageByCertNumber(...)`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
rc=1 (空=园区分支无此类)

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 关键发现：`MfAccountAuthHelper` 在园区分支上不存在，它属于惠山分支。我这段 hop1-hop8 写的代码是基于惠山分支写的，需要适配。先看这段代码的完整形态和园区分支上可用的等价物：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
        }
        return new PageResult<>();
    }

    /**
     * C端（业主端）按维修项目查询可选维修申请（预算/决算公告深链选申请入口）。
     * <p>
     * 无需 @RequiresPermissions，走业主登录态；projectId 空、项目不存在或当前用户无该项目所属小区权限时返回空列表，
     * 不抛异常。复用 listProjectApply 完成分类/公示/表决过滤，再映射为前端所需原始字段。
     */
    @ApiOperation("按维修项目查询可选维修申请(公告深链)")
    @GetMapping("/owner/listProjectApplyByProjectId")
    public JsonResult<List<OwnerProjectApplyVo>> listProjectApplyByProjectId(@RequestParam("projectId") Long projectId) {
        if (projectId == null) {
            return JsonResult.success(Collections.emptyList());
        }
        // 前置查询项目：projectId 查不到时 listProjectApply 会抛异常，这里先判空返回空列表
        MaintenanceProjectDto project = maintenanceProjectService.getById(projectId);
        if (project == null || project.getId() == null) {
            return JsonResult.success(Collections.emptyList());
        }
        // 用户范围校验：当前用户可见小区 complexCode 必须包含该项目所属小区
        CtUserVo ctUser = mfAccountAuthHelper.requireCurrentUser();
        List<HouseCertVo> houses = mfAccountAuthHelper.listUserHouses(ctUser.getIdNumber());
        if (CollUtil.isEmpty(houses)) {
            return JsonResult.success(Collections.emptyList());
        }
        Set<String> visibleComplexCodes = houses.stream()
                .map(HouseCertVo::getComplexCode)
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toSet());
        if (StrUtil.isBlank(project.getComplexCode()) || !visibleComplexCodes.contains(project.getComplexCode())) {
            return JsonResult.success(Collections.emptyList());
        }
        // 复用既有过滤逻辑（分类/公示结束/表决通过），keyWord 传 null
        List<MaintenanceApply> applies = maintenanceApplyService.listProjectApply(projectId, null);
        if (CollUtil.isEmpty(applies)) {
            return JsonResult.success(Collections.emptyList());
        }
        List<OwnerProjectApplyVo> result = applies.stream().map(apply -> {
            OwnerProjectApplyVo vo = new OwnerProjectApplyVo();
            vo.setMaintenanceApplyNo(apply.getMaintenanceApplyNo());
            vo.setMaintenanceName(apply.getMaintenanceName());
            vo.setSortName(apply.getSortName());
            vo.setFacilityName(apply.getFacilityName());
            // displayState/applyTime 实体无对应字段：状态归一为进行中，时间取创建时间
            vo.setDisplayState("inProgress");
            vo.setApplyTime(apply.getCreateTime());
            vo.setCreateTime(apply.getCreateTime());
            return vo;
        }).collect(Collectors.toList());
        return JsonResult.success(result);
    }

    @ApiOperation("分页查询业主房屋维修申请")
    @GetMapping("/owner/selectMaintenanceApplyPage")
    public PageResult<HouseMaintenanceApplyVo> selectMaintenanceApplyPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "houseCode") String houseCode) {
        return new PageResult<>(miniAppService.selectHouseMaintenanceApplyPage(pageNum, pageSize, houseCode));
    }

    @ApiOperation("查询维修申请详细信息")
    @GetMapping(value = "/owner/selectMaintenanceApplyDetail")
    public JsonResult<HouseMaintenanceApplyVo> selectMaintenanceApplyDetail(@ApiParam(value = "维修申请编号", required = true) @RequestParam String applyNo, @RequestParam(required = false) String businessType) {
        MaintenanceApplyDto maintenanceApplyDto = maintenanceApplyService.getByApplyNo(applyNo);
        ShareSummary shareSummary = shareScopeService.getSummary(applyNo, businessType == null ? MaintenanceBusinessTypeEnum.LIKE.getCode() : businessType);
        HouseMaintenanceApplyVo houseMaintenanceApplyVo = new HouseMaintenanceApplyVo();
        BeanUtil.copyProperties(maintenanceApplyDto, houseMaintenanceApplyVo);
        houseMaintenanceApplyVo.setTotalNumber(shareSummary.getTotalNumber());

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 现在查园区分支上 `selectHousePage` 用什么方式取当前用户和房屋，作为等价实现：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
    private FeeCustomTypeService feeCustomTypeService;

    @ApiOperation("分页查询业主房屋")
    @GetMapping("/owner/selectHousePage")
    public PageResult<HouseMaintenanceStatisticsVo> selectHousePage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        Long userId = SecurityUtils.getUserId();
        if (userId.equals(0L) || ObjectUtils.isEmpty(userId)) {
            return new PageResult<>();
        }
        JsonResult<CtUserVo> jsonResult =  remoteCtUserService.getByUserId(userId.toString());
        if(ObjectUtil.isNotEmpty(jsonResult.getData())){
            if(StrUtil.isNotBlank(jsonResult.getData().getIdNumber())){
                return new PageResult<>(miniAppService.selectHouseMaintenanceStatisticsPage(pageNum, pageSize, jsonResult.getData().getIdNumber()));
            }
        }
        return new PageResult<>();
    }

    @ApiOperation("分页查询业主房屋维修申请")
    @GetMapping("/owner/selectMaintenanceApplyPage")
    public PageResult<HouseMaintenanceApplyVo> selectMaintenanceApplyPage(
            @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "houseCode") String houseCode) {
        return new PageResult<>(miniAppService.selectHouseMaintenanceApplyPage(pageNum, pageSize, houseCode));
    }

    @ApiOperation("查询维修申请详细信息")
    @GetMapping(value = "/owner/selectMaintenanceApplyDetail")
    public JsonResult<HouseMaintenanceApplyVo> selectMaintenanceApplyDetail(@ApiParam(value = "维修申请编号", required = true) @RequestParam String applyNo, @RequestParam(required = false) String businessType) {
        MaintenanceApplyDto maintenanceApplyDto = maintenanceApplyService.getByApplyNo(applyNo);
        ShareSummary shareSummary = shareScopeService.getSummary(applyNo, businessType == null ? MaintenanceBusinessTypeEnum.LIKE.getCode() : businessType);
        HouseMaintenanceApplyVo houseMaintenanceApplyVo = new HouseMaintenanceApplyVo();
        BeanUtil.copyProperties(maintenanceApplyDto, houseMaintenanceApplyVo);
        houseMaintenanceApplyVo.setTotalNumber(shareSummary.getTotalNumber());
        houseMaintenanceApplyVo.setTotalArea(shareSummary.getTotalArea());

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 园区分支上，对应的等价实现是 `SecurityUtils.getUserId()` 和 `remoteCtUserService.getByUserId()`，没有 `MfAccountAuthHelper`。需要看业主侧取房屋的接口：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== remoteCtUserService 方法 ===

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== import 来源 ===
41:import com.zhishu.security.api.ctUser.RemoteCtUserService;
62:    private RemoteCtUserService remoteCtUserService;

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: `RemoteCtUserService` 在外部安全模块里，无法直接改。先看惠山分支的 `MfAccountAuthHelper` 实现，弄清它如何取房屋；若逻辑简单，就改用现有服务复现：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
package com.zhishu.maintenance.miniapp.account.helper;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.maintenance.account.domain.TMfAccount;
import com.zhishu.maintenance.account.service.ITMfAccountService;
import com.zhishu.maintenance.entity.TMfAccDealDetail;
import com.zhishu.maintenance.account.service.ITMfAccDealDetailService;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseCertVo;
import com.zhishu.security.api.ctUser.RemoteCtUserService;
import com.zhishu.security.api.ctUser.domain.CtUserVo;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * C端维修资金账户鉴权辅助类
 */
@Component
public class MfAccountAuthHelper {

    @Resource
    private RemoteCtUserService remoteCtUserService;
    @Resource
    private RemoteHouseService remoteHouseService;
    @Resource
    private ITMfAccountService itMfAccountService;
    @Resource
    private ITMfAccDealDetailService tMfAccDealDetailService;

    public CtUserVo requireCurrentUser() {
        Long userId = SecurityUtils.getUserId();
        if (userId == null || userId.equals(0L)) {
            throw new ServiceException("用户未登录");
        }
        JsonResult<CtUserVo> jsonResult = remoteCtUserService.getByUserId(userId.toString());
        if (jsonResult == null || ObjectUtils.isEmpty(jsonResult.getData())) {
            throw new ServiceException("用户信息不存在");
        }
        CtUserVo ctUserVo = jsonResult.getData();
        if (StrUtil.isBlank(ctUserVo.getIdNumber())) {
            throw new ServiceException("用户未实名认证");
        }
        return ctUserVo;
    }

    public List<HouseCertVo> listUserHouses(String idNumber) {
        List<HouseCertVo> houseList = remoteHouseService.pageByCertNumber(1, Integer.MAX_VALUE, idNumber).getRows();
        if (CollUtil.isEmpty(houseList)) {
            return Collections.emptyList();
        }
        return houseList;
    }

    public TMfAccount requireOwnedAccount(Long accountId, String idNumber) {
        if (accountId == null) {
            throw new ServiceException("账户ID不能为空");
        }
        TMfAccount account = itMfAccountService.selectTMfAccountByAccountId(accountId);
        if (account == null) {
            throw new ServiceException("维修资金账户不存在");
        }
        assertHouseOwned(account.getRoomId(), account.getHouseCode(), idNumber);
        return account;
    }

    public TMfAccount requireOwnedAccountByHouseCode(String houseCode, String idNumber) {
        if (StrUtil.isBlank(houseCode)) {
            throw new ServiceException("房屋编号不能为空");
        }
        assertHouseOwned(null, houseCode, idNumber);

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 逻辑很清晰：它底层就是 `SecurityUtils.getUserId()` 加 `remoteCtUserService` 加 `remoteHouseService`。园区分支有这些吗？
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== RemoteHouseService 引用 ===
=== 园区分支全仓是否有 RemoteHouseService 使用 ===
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/decision/service/DecisionService.java
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/deposit/service/impl/TMfDepositNoticeSubsidyServiceImpl.java
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/dispatch/service/impl/SurveyDispatchServiceImpl.java
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/fundWithdraw/service/impl/FundWithdrawScopeServiceImpl.java
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/gbAllocation/service/impl/GbAllocationServiceImpl.java
=== 园区分支是否有 account 包 ===
zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/account/controller/AccountMultipleQueryController.java
zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/account/controller/HouseOwnerQueryController.java
zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/account/controller/TMfAccDealDetailController.java

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: `RemoteHouseService` 在园区分支可用。按园区分支的既有写法重写这段（内联，不依赖 `MfAccountAuthHelper`）：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== 园区分支 RemoteHouseService 用法样例 ===
81-
82-    @Resource
83:    private RemoteHouseService remoteHouseService;
84-
85-    @Override
86-    public IPage<FundWithdrawScope> page(Integer pageNum, Integer pageSize, FundWithdrawScope query) {
87-        Page<FundWithdrawScope> page = new Page<>(pageNum, pageSize);
88-        return this.page(page, new QueryWrapper<>(query)
89-                .lambda()
--
787-        if (CollUtil.isNotEmpty(houseCodes)) {
788-            try {
789:                List<HouseResponseVo> houseList = remoteHouseService.listByHouseCodes(new ArrayList<>(houseCodes)).getCheckedData();
790-                if (CollUtil.isNotEmpty(houseList)) {
791-                    houseMap = houseList.stream()
792-                            .filter(Objects::nonNull)
793-                            .filter(h -> StrUtil.isNotBlank(h.getHouseCode()))
794-                            .collect(Collectors.toMap(HouseResponseVo::getHouseCode, Function.identity(), (a, b) -> a));
795-                }

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== 园区分支 pageByCertNumber 是否存在 ===
origin/develop/v2.6.2-yuanqu-wg:zhi2-maintenance-server/src/main/java/com/zhishu/maintenance/miniapp/service/impl/MiniAppServiceImpl.java:59:        PageResult<HouseCertVo> pageResult = remoteHouseService.pageByCertNumber(pageNum,pageSize,certNumber);
=== 园区分支 RemoteHouseService import 路径 ===
12:import com.zhishu.building.api.ctUserIdentityFake.domain.HouseResponseVo;
13:import com.zhishu.building.api.house.RemoteHouseService;

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: `pageByCertNumber` 在园区分支可用，但 `RemoteHouseService` 的包路径不同：园区是 `com.zhishu.building.api.house`，惠山是 `com.zhishu.property.api.house`。看 MiniAppServiceImpl 的完整写法：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]

    @Resource
    private RemoteHouseService remoteHouseService;
    @Autowired
    private HouseDataMapper houseDataMapper;
    @Resource
    private ITMfAccountService itMfAccountService;
    @Autowired
    private ShareScopeService shareScopeService;

    @Override
    public IPage<HouseMaintenanceStatisticsVo> selectHouseMaintenanceStatisticsPage(Integer pageNum, Integer pageSize, String certNumber) {
        IPage<HouseMaintenanceStatisticsVo> page = new Page<>();
        PageResult<HouseCertVo> pageResult = remoteHouseService.pageByCertNumber(pageNum,pageSize,certNumber);
        List<HouseCertVo> houseVoList = pageResult.getRows();
        if (CollUtil.isEmpty(houseVoList)) {
            page.setRecords(Collections.emptyList());
            return page;
        }
        log.debug("----业务房屋信息----"+ JSONObject.toJSONString(houseVoList));
        List<String> houseCodeList = houseVoList.stream().map(HouseCertVo::getHouseCode).collect(Collectors.toList());
        List<Long> houseIdList = houseVoList.stream().map(HouseCertVo::getHouseId).collect(Collectors.toList());
        List<HouseMaintenanceDataEntity> maintenanceDataList = houseDataMapper.queryHouseMaintenanceDataByHouseCode(houseCodeList);
        // 同一户室存在多种账户(如 51 增值收益账户)，仅取业主基本账户的维修资金余额
        List<TMfAccount> accountList = itMfAccountService.listByRoomIds(houseIdList).stream()
                .filter(account -> MFAccountType.HOMEOWNER_ACCOUNT.equals(account.getAccountType()))
                .collect(Collectors.toList());
        //转换为map方便遍历取值
        Map<String, HouseMaintenanceDataEntity> maintenanceMap = maintenanceDataList.stream()
                .collect(Collectors.toMap(HouseMaintenanceDataEntity::getHouseCode, Function.identity(), (v1, v2) -> v1));
=== imports ===
27:import com.zhishu.property.api.house.RemoteHouseService;
28:import com.zhishu.property.api.house.domain.HouseCertVo;

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 好，`pageByCertNumber` 返回 `PageResult<HouseCertVo>`，`HouseCertVo` 的包路径也仍是 `com.zhishu.property.api.house.domain`（园区分支的 MiniAppServiceImpl 就在用）。所以只需把 `MfAccountAuthHelper` 两行内联即可。

先解决冲突标记：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The file D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\src\main\java\com\zhishu\maintenance\miniapp\controller\MiniAppController.java has been updated successfully.

<!-- MEMORY_FIELDS
{
  "event_name": "adaptacao_do_endpoint_para_yuanqu",
  "goal": "Registrar adaptação de endpoint",
  "summary": "Em 2026-12-08, o código do endpoint `owner/listProjectApplyByProjectId` foi adaptado do branch Huishan para o branch Yuanqu: `MfAccountAuthHelper` não existia em Yuanqu, então a autenticação passou a usar `SecurityUtils.getUserId()` com `RemoteCtUserService`, e a consulta de imóveis passou a usar `RemoteHouseService.pageByCertNumber(...)`.",
  "ranges": "1-132",
  "source_extraction_id": "b58613661d0f4f5891779a741af8e780",
  "version": 1,
  "memory_type": "events"
}
-->