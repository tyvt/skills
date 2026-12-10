package com.zhishu.autonomy.decisionRange.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionConstant;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeVo;
import com.zhishu.autonomy.app.utils.AppUtils;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionHouseQuery;
import com.zhishu.autonomy.decisionRange.domain.DecisionObgExportVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.mapper.DecisionResponseMapper;
import com.zhishu.autonomy.decisionResponse.service.DecisionResponseService;
import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;
import com.zhishu.autonomy.decisionWeightRange.mapper.DecisionWeightRangeMapper;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.building.api.house.domain.ExternalHouseVO;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.property.api.ctUserIdentity.RemoteCtUserIdentityService;
import com.zhishu.property.api.ctUserIdentity.constant.UserIdentityType;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListRequestVo;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityListVo;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeServiceDto;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import com.zhishu.system.api.common.util.DictUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cglib.beans.BeanCopier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 决策户室范围Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionRangeServiceImpl extends ServiceImpl<DecisionRangeMapper, DecisionRange> implements DecisionRangeService {

    private static final Logger log = LoggerFactory.getLogger(DecisionRangeServiceImpl.class);

    @Resource
    private DecisionRangeMapper decisionRangeMapper;

    @Resource
    private DecisionMapper decisionMapper;

    @Resource
    private DecisionWeightRangeMapper decisionWeightRangeMapper;

    @Resource
    private DecisionOptionMapper decisionOptionMapper;

    @Autowired
    private SqlSessionUtil sqlSessionUtil;

    @Autowired
    private DecisionResponseMapper decisionResponseMapper;

    @Autowired
    private RemoteHouseObligeeService remoteHouseObligeeService;
    @Autowired
    private RemoteHouseService houseService;

    private static final BeanCopier importCper = BeanCopier.create(DecisionObgExportVo.class, DecisionObgExportVo.class, false);
    @Autowired
    private DecisionResponseService decisionResponseService;
    @Autowired
    private RemoteCtUserIdentityService remoteCtUserIdentityService;

    @Resource
    private DecisionManageMapper decisionManageMapper;

    @Value("${ctUserIdentity.verify:true}")
    private Boolean ctUserIdentityVerify;


    /**
     * 查询决策户室范围
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 决策户室范围
     */
    @Override
    public DecisionRange getByDecisionRangeId(Long decisionRangeId) {
        DecisionRange mfDecisionRange = decisionRangeMapper.selectTMfDecisionRangeByDecisionRangeId(
                decisionRangeId);

        DecisionResponse decisionResponse = new DecisionResponse();

        decisionResponse.setDecisionRangeId(mfDecisionRange.getDecisionRangeId());
        decisionResponse.setBizState(FlowableConstants.BizState.FINISHED);
        decisionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
                decisionResponse);
        if (decisionResponses != null && decisionResponses.size() > 0) {
            mfDecisionRange.setSignature(decisionResponses.get(0).getSignature());
        }
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(
                mfDecisionRange.getDecisionId());
        if (decision.getDecisionType().equals(DecisionType.OPTION)) {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setDecisionId(mfDecisionRange.getDecisionId());
            List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
            Map<Long, String> optionMap = optionList.stream()
                    .collect(Collectors.toMap(DecisionOption::getDecisionOptionId, DecisionOption::getDecisionOptionName, (s1, s2) -> s2));
            String voteResult = mfDecisionRange.getVoteResult();
            String collect = new String();
            if (voteResult != null) {
                List<String> optionNameList = new ArrayList<>();
                List<String> result = Arrays.stream(voteResult.split(",")).collect(Collectors.toList());
                for (String s : result) {
                    String decisionOptionName = optionMap.get(Long.valueOf(s));
                    optionNameList.add(decisionOptionName);
                }
                collect = optionNameList.stream().collect(Collectors.joining(","));
            }
            mfDecisionRange.setVoteResult(collect);
        }
        return mfDecisionRange;
    }

    /**
     * 查询决策户室范围列表
     *
     * @param decisionRange 决策户室范围
     * @return 决策户室范围
     */
    @Override
    public List<DecisionRange> list(DecisionRange decisionRange) {
        Long decisionId = decisionRange.getDecisionId();
        decisionRange.setTheState(DataConstants.TheState.VALID);
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (decisionRanges != null && decisionRanges.size() > 0) {
            if (decision.getDecisionType().equals(DecisionType.OPTION)) {
                DecisionOption decisionOption = new DecisionOption();
                decisionOption.setTheState(DataConstants.TheState.VALID);
                decisionOption.setDecisionId(decisionId);
                List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
                Map<Long, String> optionMap = optionList.stream()
                        .collect(Collectors.toMap(DecisionOption::getDecisionOptionId, DecisionOption::getDecisionOptionName, (s1, s2) -> s2));

                for (DecisionRange mfDecisionRange : decisionRanges) {
                    String voteResult = mfDecisionRange.getVoteResult();
                    String collect = "";
                    if (voteResult != null) {
                        List<String> optionNameList = new ArrayList<>();
                        List<String> result = Arrays.stream(voteResult.split(",")).collect(Collectors.toList());
                        for (String s : result) {
                            try {
                                String decisionOptionName = optionMap.get(Long.valueOf(s.trim()));
                                optionNameList.add(decisionOptionName);
                            } catch (NumberFormatException ignore) {
                            }
                        }
                        collect = optionNameList.stream().collect(Collectors.joining(","));

                    }
                    mfDecisionRange.setVoteResult(collect);
                }
            }
        }

        return decisionRanges;
    }

    @Override
    public List<DecisionRange> listByDecisionIdAndDecisionRangeIds(List<Long> decisionRangeIdList,
                                                                   Long decisionId) {

        if (CollectionUtils.isEmpty(decisionRangeIdList)) {
            return new ArrayList<>();
        }

        Set<String> roles = SecurityUtils.getUserLoginInfo().getRoleKeys();
        boolean hasPermission = roles == null || roles.isEmpty() || roles.contains("tpjg") || roles.contains("admin");

        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeListByDecisionRangeIdList(decisionRangeIdList);
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);

        if (!decisionRanges.isEmpty() && decision.getDecisionType().equals(DecisionType.OPTION)) {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setDecisionId(decisionId);
            List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
            Map<Long, String> optionMap = optionList.stream()
                    .collect(Collectors.toMap(DecisionOption::getDecisionOptionId, DecisionOption::getDecisionOptionName, (s1, s2) -> s1));

            for (DecisionRange mfDecisionRange : decisionRanges) {
                String voteResult = mfDecisionRange.getVoteResult();
                if (voteResult != null) {
                    List<String> optionNameList = new ArrayList<>();
                    try {
                        for (String idStr : voteResult.split(",")) {
                            Long id = Long.parseLong(idStr.trim());
                            String decisionOptionName = optionMap.get(id);
                            if (decisionOptionName != null) {
                                optionNameList.add(decisionOptionName);
                            }
                        }
                        String collect = String.join(",", optionNameList);
                        if (hasPermission) {
                            mfDecisionRange.setVoteResult(collect);
                        }
                    } catch (NumberFormatException e) {
                        // Log the exception or handle it appropriately
//                        logger.error("Invalid decision option ID format: " + e.getMessage());
                    }
                }
            }
        }

        // 填充业主认证数
        fillUserIdentityNums(decisionRanges, decision.getComplexId());

        return decisionRanges;
    }

    @Override
    public List<Long> listDecisionRangeIds(DecisionRange decisionRange) {
        decisionRange.setTheState(DataConstants.TheState.VALID);
        List<Long> decisonRangeIdList = decisionRangeMapper.selectTMfDecisionRangeIdList(decisionRange);
        return decisonRangeIdList;
    }

    /**
     * 新增决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    @Override
    public int add(DecisionRange decisionRange) {
        boolean isMultiIssue = decisionRange.getDecisionManageId() != null;
        if (isMultiIssue) {
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionRange.getDecisionManageId());
            if (tMfOwnerDecisionManage == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecisionManage.getTheState())) {
                throw new ServiceException("找不到多议题记录");
            }
            if (FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecisionManage.getBizState())) {
                throw new ServiceException("决策已备案，无法插入决策范围");
            }
            decisionRange.setDecisionId(null);
        } else {
            Decision tMfOwnerDecision = decisionMapper
                    .selectTMfOwnerDecisionByDecisionId(decisionRange.getDecisionId());
            if (tMfOwnerDecision == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecision.getTheState())) {
                throw new ServiceException("找不到决策主记录");
            }
            if (FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecision.getBizState())) {
                throw new ServiceException("决策已备案，无法插入决策范围");
            }
            decisionRange.setDecisionManageId(null);
        }

        decisionRange.setTheState(DataConstants.TheState.VALID);
        decisionRange.setCreateUser(SecurityUtils.getUsername());
        decisionRange.setCreateTime(DateUtils.getNowDate());
        decisionRange.setVoteState(DecisionConstant.NOT_SEND);
        int i = decisionRangeMapper.insertTMfDecisionRange(decisionRange);
        if (isMultiIssue) {
            syncDataToManageSubItem(decisionRange, BusinessType.INSERT, false);
        }
        updateTotalHouseholds(isMultiIssue ? decisionRange.getDecisionManageId() : decisionRange.getDecisionId(), isMultiIssue);
        return i;
    }

    /**
     * 修改决策户室范围
     *
     * @param decisionRange 决策户室范围
     * @return 结果
     */
    @Override
    public int update(DecisionRange decisionRange) {
        boolean isMultiIssue = decisionRange.getDecisionManageId() != null;
        validateTMfOwnerDecision(isMultiIssue ? decisionRange.getDecisionManageId() : decisionRange.getDecisionId(), isMultiIssue);
        decisionRange.setUpdateUser(SecurityUtils.getUsername());
        decisionRange.setUpdateTime(DateUtils.getNowDate());
        int i = decisionRangeMapper.updateTMfDecisionRange(decisionRange);
        updateTotalHouseholds(isMultiIssue ? decisionRange.getDecisionManageId() : decisionRange.getDecisionId(), isMultiIssue);
        return i;
    }

    /**
     * 批量删除决策户室范围
     *
     * @param decisionRangeIds 需要删除的决策户室范围主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionRangeIds(Long[] decisionRangeIds) {
//        //多议题改造，取其中一条判断
        List<DecisionRange> tMfDecisionRanges = decisionRangeMapper.selectTMfDecisionRangeListByDecisionRangeIdList(Arrays.asList(decisionRangeIds));
        List<Long> decisionIds = tMfDecisionRanges.stream().map(DecisionRange::getDecisionId).filter(ObjectUtil::isNotNull).distinct().collect(Collectors.toList());
        List<Long> decisionManageIds = tMfDecisionRanges.stream().map(DecisionRange::getDecisionManageId).filter(ObjectUtil::isNotNull).distinct().collect(Collectors.toList());

        if (CollUtil.isEmpty(decisionIds) && CollUtil.isEmpty(decisionManageIds)) {
            throw new ServiceException("找不到决策记录");
        }

        if (decisionIds.size() > 1 || decisionManageIds.size() > 1) {
            throw new ServiceException("暂不支持同时删除多个决策下的决策范围");
        }
        boolean isMultiIssue = CollUtil.isNotEmpty(decisionManageIds);
        validateTMfOwnerDecision(isMultiIssue ? decisionManageIds.get(0) : decisionIds.get(0), isMultiIssue);
        if (isMultiIssue) {
            DecisionRange tMfDecisionRange = new DecisionRange();
            tMfDecisionRange.setDecisionRangeIds(Arrays.asList(decisionRangeIds));
            tMfDecisionRange.setDecisionManageId(decisionManageIds.get(0));
            syncDataToManageSubItem(tMfDecisionRange, BusinessType.DELETE, false);
        }
        int i = decisionRangeMapper.deleteTMfDecisionRangeByDecisionRangeIds(decisionRangeIds);
        updateTotalHouseholds(isMultiIssue ? decisionManageIds.get(0) : decisionIds.get(0), isMultiIssue);
        return i;
    }

    /**
     * 批量删除决策户室范围
     *
     * @param decisionRangeIds 需要删除的决策户室范围主键
     * @return 结果
     */
    @Override
    public Boolean deleteByIds(List<Long> decisionRangeIds) {
        return removeBatchByIds(decisionRangeIds);
    }

    /**
     * 删除决策户室范围信息
     *
     * @param decisionRangeId 决策户室范围主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionRangeId(Long decisionRangeId) {
        return decisionRangeMapper.deleteTMfDecisionRangeByDecisionRangeId(decisionRangeId);
    }


    @Override
    public List<DecisionRange> listByBuildingAndUnitAndDecisionId(DecisionRange decisionRange) {

        List<DecisionRange> decisionRanges = new ArrayList<>();
        Long decisionId = decisionRange.getDecisionId();
        Long buildingId = decisionRange.getBuildingId();
        Long unitId = decisionRange.getUnitId();
        DecisionRange mfDecisionRange = new DecisionRange();
        mfDecisionRange.setTheState(DataConstants.TheState.VALID);
        if (decisionId != null) {
            mfDecisionRange.setDecisionId(decisionId);
            decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                    mfDecisionRange);
            decisionRanges.stream().distinct().collect(Collectors.toList());
            Set set = new HashSet(decisionRanges);
            decisionRanges = (List) set.stream().collect(Collectors.toList());
            decisionRanges = decisionRanges.stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(distBuildingId()))), ArrayList::new));

        }
        if (buildingId != null) {
            mfDecisionRange.setBuildingId(buildingId);
            decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                    mfDecisionRange);

            decisionRanges = decisionRanges.stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(distUnitId()))), ArrayList::new));
        }
        if (unitId != null) {
            mfDecisionRange.setUnitId(unitId);
            decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                    mfDecisionRange);
        }

        return decisionRanges;
    }

    @Override
    public List<DecisionObgExportVo> listDecisionObgExportVo(DecisionObgExportVo decisionObgExportVo) {
        if (decisionObgExportVo == null || decisionObgExportVo.getDecisionId() == null) {
            return null;
        }
        List<DecisionObgExportVo> tMfDecisionRanges = decisionRangeMapper.qryAllRangesByDecisionId(decisionObgExportVo.getDecisionId());
        if (tMfDecisionRanges == null || tMfDecisionRanges.size() == 0) {
            return null;
        }
        List<DecisionObgExportVo> rstList = new ArrayList<>();
        for (DecisionObgExportVo saveTMfDecisionVo : tMfDecisionRanges) {
            //根据房号查询权利人表
            JsonResult<List<HouseObligeeVo>> jsonResult =
                    remoteHouseObligeeService.queryByHouseId(saveTMfDecisionVo.getHouseId());
            List<HouseObligeeVo> tMfHouseObligees = jsonResult.getCheckedData();
            if (tMfHouseObligees == null || tMfHouseObligees.size() == 0) {
                rstList.add(saveTMfDecisionVo);
                continue;
            }
            for (HouseObligeeVo tMfHouseObligee : tMfHouseObligees) {
                DecisionObgExportVo importHouseObligee = new DecisionObgExportVo();
                importCper.copy(saveTMfDecisionVo, importHouseObligee, null);
                importHouseObligee.setObligeeName(tMfHouseObligee.getObligeeName());
                importHouseObligee.setCardNo(tMfHouseObligee.getObligeeIdNumber());
                rstList.add(importHouseObligee);
            }
        }
        return rstList;
    }

    public static Function<DecisionRange, String> distBuildingId() {

        return (DecisionRange decisionRange) -> decisionRange.getBuildingId().toString();
    }

    public static Function<DecisionRange, String> distUnitId() {
        return (DecisionRange decisionRange) -> decisionRange.getUnitId().toString();
    }

    /**
     * 导入投票结果
     *
     * @param decisionRanges  导入投票结果列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName
     * @return 结果
     */
    @Override
    public String importResult(List<DecisionRange> decisionRanges, Boolean isUpdateSupport, String operName,
                               Long decisionId) {

        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        if (ObjectUtil.isNull(decisionRanges) || decisionRanges.size() == 0) {
            successMsg.append("导入投票数据不能为空！");
            return successMsg.toString();
        }
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setDecisionId(decisionId);
        List<DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOption);
        for (DecisionRange decisionRange : decisionRanges) {
            try {
                Long decisionRangeId = decisionRange.getDecisionRangeId();
                DecisionRange mfDecisionRange = decisionRangeMapper.selectTMfDecisionRangeByDecisionRangeId(
                        decisionRangeId);
                if (!decisionId.equals(mfDecisionRange.getDecisionId())) {
                    throw new ServiceException("该条数据不属于此次表决");
                }
                String voteResult = decisionRange.getVoteResult();
                if (voteResult != null) {
                    List<String> collect = Arrays.stream(voteResult.split(",")).collect(Collectors.toList());
                    List<String> voteResultList = new ArrayList<>();
                    for (String s : collect) {
                        List<DecisionOption> optionList = decisionOptions.stream().filter(x -> x.getDecisionOptionName().equals(s))
                                .collect(Collectors.toList());
                        if (optionList != null && optionList.size() > 0) {
                            Long decisionOptionId = optionList.get(0).getDecisionOptionId();
                            voteResultList.add(decisionOptionId.toString());
                        }
                    }
                    String result = voteResultList.stream().collect(Collectors.joining(","));
                    mfDecisionRange.setVoteResult(result);
                    mfDecisionRange.setUpdateUser(SecurityUtils.getUsername());
                    mfDecisionRange.setUpdateTime(DateUtils.getNowDate());
                    decisionRangeMapper.updateTMfDecisionRange(mfDecisionRange);
                    Long decisionWeightId = mfDecisionRange.getDecisionWeightId();
                    DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
                    decisionWeightRange.setDecisionWeightId(decisionWeightId);
                    decisionWeightRange.setVoteResult(result);
                    decisionWeightRange.setUpdateUser(SecurityUtils.getUsername());
                    decisionWeightRange.setUpdateTime(DateUtils.getNowDate());
                    decisionWeightRangeMapper.updateTMfDecisionWeightRange(decisionWeightRange);
                }

                successNum++;
                successMsg.append("<br/>" + successNum + "、房号 " + decisionRange.getHouseNo() + "结果导入成功");
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、房号 " + decisionRange.getHouseNo() + "结果导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，请检查文档内容！");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    @Override
    public int batchAddByDecisionIdAndExternalHouseVO(DecisionRange decisionRange) {
        boolean isMultiIssue = decisionRange.getDecisionManageId() != null;
        Long complexId;
        String complexName;
        if (isMultiIssue) {
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionRange.getDecisionManageId());
            complexId = tMfOwnerDecisionManage.getComplexId();
            complexName = tMfOwnerDecisionManage.getComplexName();
        } else {
            Decision tMfOwnerDecision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionRange.getDecisionId());
            complexId = tMfOwnerDecision.getComplexId();
            complexName = tMfOwnerDecision.getComplexName();
        }

        List<DecisionRange> decisionRanges = new ArrayList<>();

        List<ExternalHouseVO> externalHouseVOList = decisionRange.getExternalHouseVOList().stream()
                .filter(x -> DataConstants.WhetherStatus.NO.equals(x.getExist()))
                .collect(Collectors.toList());
        if (CollUtil.isEmpty(externalHouseVOList)) {
            return 1;
        }
        for (ExternalHouseVO externalHouseVO : externalHouseVOList) {
            DecisionRange rangeApply = new DecisionRange();
            BeanUtils.copyProperties(externalHouseVO, rangeApply);
            if (isMultiIssue) {
                rangeApply.setDecisionManageId(decisionRange.getDecisionManageId());
            } else {
                rangeApply.setDecisionId(decisionRange.getDecisionId());
            }
            rangeApply.setComplexId(complexId);
            rangeApply.setComplexName(complexName);
            rangeApply.setTheState(DataConstants.TheState.VALID);
            rangeApply.setHouseId(externalHouseVO.getHouseId());
            rangeApply.setPosition(externalHouseVO.getPosition());
            rangeApply.setActualarea(externalHouseVO.getBuildArea());
            rangeApply.setPurpose(externalHouseVO.getPurpose());
            rangeApply.setVoteState(DecisionConstant.NOT_SEND);
            decisionRanges.add(rangeApply);
        }
        try {
            sqlSessionUtil.batchSave(decisionRanges, DecisionRangeMapper.class.getName(), "batchInsertObject");
            if (isMultiIssue) {
                DecisionRange syncData = new DecisionRange();
                syncData.setDecisionManageId(decisionRange.getDecisionManageId());
                syncData.setDecisionRangeList(decisionRanges);
                syncDataToManageSubItem(syncData, BusinessType.INSERT, true);
            }
            updateTotalHouseholds(isMultiIssue ? decisionRange.getDecisionManageId() : decisionRange.getDecisionId(), isMultiIssue);
        } catch (Exception e) {
            throw new ServiceException("新增状态失败:" + e.getMessage());
        }

        return 1;
    }

    /**
     * 表决范围楼盘表
     *
     * @param query
     * @return
     */
    @Override
    public List<BuildingFloorVo> listBuildingFloorVoForDecisionRange(DecisionHouseQuery query) {
        if (query.getDecisionId() == null && query.getDecisionManageId() == null) {
            throw new ServiceException("决策id不能为空");
        }
        Long complexId;
        DecisionRange decisionRange = new DecisionRange();
        if (query.getDecisionManageId() != null) {
            DecisionManageEntity decisionManageEntity = decisionManageMapper.selectById(query.getDecisionManageId());
            if (decisionManageEntity == null) {
                throw new ServiceException("单据不存在");
            }
            complexId = decisionManageEntity.getComplexId();
            decisionRange.setDecisionManageId(query.getDecisionManageId());
        } else {
            Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(query.getDecisionId());
            if (decision == null) {
                throw new ServiceException("单据不存在");
            }
            complexId = decision.getComplexId();
            decisionRange.setDecisionId(query.getDecisionId());
        }
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);
        List<Long> houseIds = decisionRanges.stream().map(DecisionRange::getHouseId).filter(Objects::nonNull).collect(Collectors.toList());
        JsonResult<List<HouseVo>> jsonResult = houseService.listByComplexId(complexId);
        List<HouseVo> houseVos = jsonResult.getCheckedData();
        return BuildingUtil.getBuildingFloor(houseVos, (house) -> {
            house.setChecked(DataConstants.WhetherStatus.NO);
            house.setExist(DataConstants.WhetherStatus.NO);
            if (houseIds.contains(house.getHouseId())) {
                house.setExist(DataConstants.WhetherStatus.YES);
            }
        });
    }

    @Override
    public List<DecisionRangeVo> getDecisionRangeVoByDecisionId(Long decisionId) {
        if (decisionId == null) {
            return new ArrayList<>();
        }
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);
        return BeanUtil.copyToList(decisionRanges, DecisionRangeVo.class);
    }

    @Override
    public List<DecisionRange> listDecisionRangeByIdNumberAndHouseId(String idNumber, String decisionStateFilterType, Long houseId) {
        if (StrUtil.isEmpty(idNumber)) {
            return Collections.emptyList();
        }
        UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
        log.info("宜兴当前登录用户信息：{}", userLoginInfo);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        List<HouseObligeeVo> appHouseObligeeList;
        List<String> idNumberList = AppUtils.getIdNumberList(idNumber);
        if (CollUtil.isNotEmpty(extensions) && idNumber.equals(extensions.get(UserExtensionName.ID_NUMBER))) {
            //查询当前登录用户下表决数据
            HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
            String userRealName = extensions.get(UserExtensionName.REAL_NAME);
            String userIdNumber = extensions.get(UserExtensionName.ID_NUMBER);
            houseObligeeServiceDto.setRealName(userRealName);
            houseObligeeServiceDto.setCertNumber(userIdNumber);
            appHouseObligeeList = remoteHouseObligeeService.queryByCertNumber(houseObligeeServiceDto).getCheckedData();
        }else {
            // bug 23522
            // 看到表决的前提是绑定房屋，如果出现一人多房，且所属房屋都在决策范围内，只要绑定其中一个即可看到该表决
            HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
            houseObligeeServiceDto.setCertNumberList(idNumberList);
            appHouseObligeeList = remoteHouseObligeeService.queryByCertNumberList(houseObligeeServiceDto).getCheckedData();
        }
        if (CollUtil.isEmpty(appHouseObligeeList)) {
            return Collections.emptyList();
        }
        // 找到绑定的房屋ID
        List<Long> appBoundHouseIds = appHouseObligeeList.stream()
                .map(HouseObligeeVo::getHouseId)
                .distinct().collect(Collectors.toList());
        List<DecisionRange> appDecisionRangeList = new ArrayList<>();
        if (ctUserIdentityVerify) {
            // 根据当前用户查询 绑定【已认证】房屋信息，取交集
            Long userId = SecurityUtils.getCtUserLoginInfo().getUserId();
            JsonResult<List<CtUserIdentityListVo>> jsonResult = remoteCtUserIdentityService.listByUserId(userId);
            List<CtUserIdentityListVo> userIdentityListVos = jsonResult.getCheckedData();
            if (CollUtil.isEmpty(userIdentityListVos)) {
                return Collections.emptyList();
            }
            List<Long> finalAppBoundHouseIds = appBoundHouseIds;
            List<Integer> identityTypeList = Arrays.asList(UserIdentityType.OWNER.intValue(), UserIdentityType.TENANT.intValue());
            appBoundHouseIds = userIdentityListVos.stream()
                    .filter(obj -> ObjectUtil.isNotEmpty(obj.getHouseId()) && identityTypeList.contains(obj.getIdentityType())
                            && finalAppBoundHouseIds.contains(obj.getHouseId()))
                    .map(CtUserIdentityListVo::getHouseId).distinct().collect(Collectors.toList());

            List<Long> appBoundFilterHouseIds =
                    ObjectUtil.isNotEmpty(houseId) && appBoundHouseIds.contains(houseId)
                            ? Collections.singletonList(houseId)
                            : appBoundHouseIds;

            // 找到可参加的决策范围
            appDecisionRangeList = CollUtil.isNotEmpty(appBoundFilterHouseIds)
                    ? this.listByRoomIds(appBoundFilterHouseIds)
                    : Collections.emptyList();
        }else{
            // 找到可参加的决策范围
            appDecisionRangeList = CollUtil.isNotEmpty(appBoundHouseIds)
                    ? this.listByRoomIds(appBoundHouseIds)
                    : Collections.emptyList();
        }

        //多议题的特殊逻辑
//        List<DecisionRange> appDecisionManageRanges = appDecisionRangeList.stream().filter(i -> ObjectUtil.isNotNull(i.getDecisionManageId())).collect(Collectors.toList());
//        if (CollUtil.isNotEmpty(appDecisionManageRanges)) {
//            List<Long> decisionManageIds = appDecisionManageRanges.stream().map(DecisionRange::getDecisionManageId).distinct().collect(Collectors.toList());
//            List<DecisionEntity> appDecisions = decisionMapper.selectList(
//                    new LambdaQueryWrapper<DecisionEntity>()
//                            .in(DecisionEntity::getDecisionManageId, decisionManageIds)
//                            .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
//            );
//            for (DecisionRange appDecisionManageRange : appDecisionManageRanges) {
//                List<Long> appDecisionIdList = appDecisions.stream().filter(i -> i.getDecisionManageId().equals(appDecisionManageRange.getDecisionManageId())).map(DecisionEntity::getDecisionId).collect(Collectors.toList());
//                if (result.stream().anyMatch(i -> i.getHouseId().equals(appDecisionManageRange.getHouseId()) && appDecisionIdList.contains(i.getDecisionId()))) {
//                    result.add(appDecisionManageRange);
//                }
//            }
//        }
//

        List<DecisionRange> result = BeanUtil.copyToList(appDecisionRangeList, DecisionRange.class);

        if (com.zhishu.autonomy.decision.constant.DecisionConstant.DecisionStateFilterType.NOT_JOIN.equals(decisionStateFilterType)) {
            Set<Long> joinedDecisionIds = getJoinedDecisionIds(appDecisionRangeList, idNumberList);
            result = result.stream()
                    .distinct()
                    .filter(i -> !joinedDecisionIds.contains(i.getDecisionId()))
                    .collect(Collectors.toList());
            //多议题处理
            //新获取对应的议题信息
            if (CollUtil.isNotEmpty(joinedDecisionIds)) {
                List<DecisionEntity> decisionEntities = decisionMapper.selectBatchIds(joinedDecisionIds);
                List<Long> decisionManageIds = decisionEntities.stream().map(DecisionEntity::getDecisionManageId).filter(Objects::nonNull).distinct().collect(Collectors.toList());
                if (CollUtil.isNotEmpty(decisionManageIds)) {
                    result = result.stream()
                            .distinct()
                            .filter(i -> !decisionManageIds.contains(i.getDecisionManageId()))
                            .collect(Collectors.toList());
                }
            }
        } else if (com.zhishu.autonomy.decision.constant.DecisionConstant.DecisionStateFilterType.JOINED.equals(decisionStateFilterType)) {
            Set<Long> joinedDecisionIds = getJoinedDecisionIds(appDecisionRangeList, idNumberList);
            result = result.stream()
                    .distinct()
                    .filter(i -> joinedDecisionIds.contains(i.getDecisionId()))
                    .collect(Collectors.toList());
            //多议题处理
            //新获取对应的议题信息
            if (CollUtil.isNotEmpty(joinedDecisionIds)) {
                List<DecisionEntity> decisionEntities = decisionMapper.selectBatchIds(joinedDecisionIds);
                List<Long> decisionManageIds = decisionEntities.stream().map(DecisionEntity::getDecisionManageId).filter(Objects::nonNull).distinct().collect(Collectors.toList());
                if (CollUtil.isNotEmpty(decisionManageIds)) {
                    result = result.stream()
                            .distinct()
                            .filter(i -> decisionManageIds.contains(i.getDecisionManageId()))
                            .collect(Collectors.toList());
                }
            }
        }
//        if (com.zhishu.autonomy.decision.constant.DecisionConstant.DecisionStateFilterType.NOT_JOIN.equals(decisionStateFilterType) || com.zhishu.autonomy.decision.constant.DecisionConstant.DecisionStateFilterType.JOINED.equals(decisionStateFilterType)) {

//        }
        return result;
    }

    @Override
    public List<DecisionRange> listByRoomIds(List<Long> roomIds) {
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setRoomIdList(roomIds);
        decisionRange.setTheState(DataConstants.TheState.VALID);
        return CollUtil.isNotEmpty(roomIds)
                ? decisionRangeMapper.selectDecRangeRoomIdList(decisionRange)
                : Collections.emptyList();
    }

    @Override
    public List<DecisionRange> listByRangeIds(List<Long> rangeIds) {
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionRangeIds(rangeIds);
        decisionRange.setTheState(DataConstants.TheState.VALID);
        return CollUtil.isNotEmpty(rangeIds)
                ? decisionRangeMapper.selectDecRangeRoomIdList(decisionRange)
                : Collections.emptyList();
    }

    @Override
    public List<JSONObject> getVoteWayData(int year) {
        LambdaQueryWrapper<DecisionRange> queryWrapper = getScreenQueryWrapper(year);
        queryWrapper.isNotNull(DecisionRange::getVoteWay);
        queryWrapper.isNotNull(DecisionRange::getVoteResult);
        List<DecisionRange> decisionRangeList = list(queryWrapper);
        // 按月份分组，然后在每个分组中按 voteWay 分组并统计数量
        Map<Integer, Map<String, Long>> result = decisionRangeList.stream()
                .collect(Collectors.groupingBy(
                        decisionRange -> {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(decisionRange.getUpdateTime());
                            return calendar.get(Calendar.MONTH) + 1; // 月份从 0 开始，加 1 转换为常规月份
                        },
                        Collectors.groupingBy(
                                DecisionRange::getVoteWay,
                                Collectors.counting()
                        )
                ));
        // 初始化两个列表，分别存储 voteWay 为 1 和 2 的数量
        List<Long> onlineNums = new ArrayList<>(Collections.nCopies(12, 0L));
        List<Long> offlineNums = new ArrayList<>(Collections.nCopies(12, 0L));
        // 遍历 result，填充两个列表
        for (Map.Entry<Integer, Map<String, Long>> entry : result.entrySet()) {
            int month = entry.getKey();
            Map<String, Long> voteWayCounts = entry.getValue();

            // 获取 voteWay 为 1 和 2 的数量
            onlineNums.set(month - 1, voteWayCounts.getOrDefault(DecisionConstant.ON_LINE, 0L));
            offlineNums.set(month - 1, voteWayCounts.getOrDefault(DecisionConstant.OFF_LINE, 0L));
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("online", onlineNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("offline", offlineNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("month", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12});
        return Collections.singletonList(jsonObject);
    }

    /**
     * 查询决策范围的房屋用户
     */
    @Override
    public List<Map<String, String>> queryDecisionPurpose(DecisionRange tMfDecisionRange) {
        Long decisionId = tMfDecisionRange.getDecisionId();
        Long decisionManageId = tMfDecisionRange.getDecisionManageId();
        List<Map<String, String>> maps = new ArrayList<>();
        if (ObjectUtil.isNull(decisionManageId) && ObjectUtil.isNull(decisionId)) {
            return maps;
        }

        List<String> strings = decisionRangeMapper.queryDecisionPurpose(decisionId, decisionManageId);

        if (CollectionUtil.isNotEmpty(strings)) {
            for (String string : strings) {
                Map<String, String> map = new HashMap<>();
                map.put("key", string);
                map.put("value", DictUtils.getDictLabelByTypeAndValue(string, "scope_house_type", string));
                maps.add(map);
            }
        }

        return maps;
    }

    @Override
    public List<DecisionRange> listByDecisionManageIdAndDecisionRangeIds(List<Long> decisionRangeIdList, Long decisionManageId) {
        if (CollectionUtils.isEmpty(decisionRangeIdList)) {
            return new ArrayList<>();
        }
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeListByDecisionRangeIdList(decisionRangeIdList);
        // 填充业主认证数
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (decisionManage != null) {
            fillUserIdentityNums(decisionRanges, decisionManage.getComplexId());
        }
        return decisionRanges;
    }

    private Set<Long> getJoinedDecisionIds(List<DecisionRange> appDecisionRangeList, List<String> idNumberList) {
        if (CollUtil.isEmpty(appDecisionRangeList) || CollUtil.isEmpty(idNumberList)) {
            return Collections.emptySet();
        }
        List<Long> appDecisionRangeIdList = appDecisionRangeList.stream()
                .map(DecisionRange::getDecisionRangeId).collect(Collectors.toList());

        // 找到决策ID
        DecisionResponse decisionResponse = new DecisionResponse();
        decisionResponse.setIdNumberList(idNumberList);
        decisionResponse.setDecisionRangeIds(appDecisionRangeIdList);
        decisionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionResponse> appDecisionRecordList = decisionResponseService.list(decisionResponse);
        if (CollUtil.isEmpty(appDecisionRecordList)) {
            return Collections.emptySet();
        }
        return appDecisionRecordList.stream()
                .map(DecisionResponse::getDecisionId).distinct()
                .filter(ObjectUtil::isNotNull)
                .collect(Collectors.toSet());
    }

    @Override
    public List<DecisionRange> selectDecisionRangeListByDecisionIds(List<Long> decisionIds) {
        return decisionRangeMapper.selectDecisionRangeListByDecisionIds(decisionIds);
    }

    private LambdaQueryWrapper<DecisionRange> getScreenQueryWrapper(int year) {
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);
        Date startDate = Date.from(startOfYear.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfYear.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant());
        return new LambdaQueryWrapper<DecisionRange>()
                .ge(DecisionRange::getUpdateTime, startDate)
                .le(DecisionRange::getUpdateTime, endDate);
    }

    /**
     * 同步决策范围数据到子议题
     *
     * @param tMfDecisionRange 决策范围参数
     * @param businessType     操作类型
     */
    private void syncDataToManageSubItem(DecisionRange tMfDecisionRange, BusinessType businessType, boolean isBatch) {
        Long decisionManageId = tMfDecisionRange.getDecisionManageId();
        if (ObjectUtil.isNull(decisionManageId)) {
            return;
        }
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        if (CollUtil.isEmpty(tMfOwnerDecisions)) {
            return;
        }
        if (isBatch && CollUtil.isEmpty(tMfDecisionRange.getDecisionRangeList())) {
            return;
        }
        List<DecisionRange> tMfDecisionRanges = decisionRangeMapper.selectDecisionRangeListByDecisionIds(tMfOwnerDecisions.stream().map(Decision::getDecisionId).collect(Collectors.toList()));
        Map<Long, List<DecisionRange>> rangeMap = tMfDecisionRanges.stream().collect(Collectors.groupingBy(DecisionRange::getDecisionId));
        if (BusinessType.INSERT.equals(businessType)) {
            List<DecisionRange> insertRanges = new ArrayList<>();
            for (Decision tMfOwnerDecision : tMfOwnerDecisions) {
                List<DecisionRange> existDecisionRangeList = rangeMap.get(tMfOwnerDecision.getDecisionId());
                if (isBatch) {
                    List<DecisionRange> decisionRangeList = tMfDecisionRange.getDecisionRangeList();
                    insertRanges.addAll(decisionRangeList.stream()
                            .filter(x -> existDecisionRangeList.stream().noneMatch(y -> y.getBuildingId().equals(x.getBuildingId()) && y.getHouseId().equals(x.getHouseId())))
                            .map(x -> {
                                DecisionRange decisionRange = BeanUtil.copyProperties(x, DecisionRange.class);
                                decisionRange.setDecisionManageId(null);
                                decisionRange.setDecisionId(tMfOwnerDecision.getDecisionId());
                                decisionRange.setDecisionRangeId(null);
                                return decisionRange;
                            }).collect(Collectors.toList())
                    );
                } else {
                    if (CollUtil.isNotEmpty(existDecisionRangeList) && existDecisionRangeList.stream().anyMatch(x -> x.getBuildingId().equals(tMfDecisionRange.getBuildingId()) && x.getHouseId().equals(tMfDecisionRange.getHouseId()))) {
                        continue;
                    }
                    DecisionRange decisionRange = BeanUtil.copyProperties(tMfDecisionRange, DecisionRange.class);
                    decisionRange.setDecisionRangeId(null);
                    decisionRange.setDecisionManageId(null);
                    decisionRange.setDecisionId(tMfOwnerDecision.getDecisionId());
                    insertRanges.add(decisionRange);
                }
            }
            if (CollUtil.isNotEmpty(insertRanges)) {
                decisionRangeMapper.batchInsertObject(insertRanges);
            }
        } else if (BusinessType.DELETE.equals(businessType)) {
            List<Long> decisionRangeIds = tMfDecisionRange.getDecisionRangeIds();
            if (CollUtil.isEmpty(decisionRangeIds)) {
                return;
            }
            List<DecisionRange> tMfDecisionManageRanges = decisionRangeMapper.selectDecisionRangeListByDecisionManageIds(Collections.singletonList(decisionManageId));
            if (CollUtil.isEmpty(tMfDecisionManageRanges)) {
                return;
            }
            List<DecisionRange> deleteManageRanges = tMfDecisionManageRanges.stream().filter(x -> decisionRangeIds.contains(x.getDecisionRangeId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(deleteManageRanges)) {
                return;
            }
            List<DecisionRange> deleteRanges = new ArrayList<>();
            for (DecisionRange deleteManageRange : deleteManageRanges) {
                deleteRanges.addAll(tMfDecisionRanges.stream().filter(x -> x.getBuildingId().equals(deleteManageRange.getBuildingId()) && x.getHouseId().equals(deleteManageRange.getHouseId())).collect(Collectors.toList()));
            }
            if (CollUtil.isNotEmpty(deleteRanges)) {
                decisionRangeMapper.deleteTMfDecisionRangeByDecisionRangeIds((Long[]) deleteRanges.stream().map(DecisionRange::getDecisionRangeId).toArray());
            }
        }
    }

    /**
     * 更新议题总户数
     *
     * @param decisionId
     * @param isMultiIssue
     */
    private void updateTotalHouseholds(Long decisionId, boolean isMultiIssue) {
        if (decisionId == null) {
            return;
        }
        DecisionRange tMfDecisionRange = new DecisionRange();
        tMfDecisionRange.setTheState(DataConstants.TheState.VALID);
        if (isMultiIssue) {
            tMfDecisionRange.setDecisionManageId(decisionId);
        } else {
            tMfDecisionRange.setDecisionId(decisionId);
        }
        List<DecisionRange> tMfDecisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(tMfDecisionRange);
        if (isMultiIssue) {
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
            if (tMfOwnerDecisionManage != null) {
                tMfOwnerDecisionManage.setTotalHouse((long) tMfDecisionRanges.size());
                BigDecimal totalArea = tMfDecisionRanges.stream().map(DecisionRange::getActualarea).reduce(BigDecimal.ZERO, BigDecimal::add);
                tMfOwnerDecisionManage.setTotalArea(totalArea);
                decisionManageMapper.updateDecisionManage(tMfOwnerDecisionManage);
                Decision tMfOwnerDecision = new Decision();
                tMfOwnerDecision.setDecisionManageId(decisionId);
                tMfOwnerDecision.setTotalHouse(tMfOwnerDecisionManage.getTotalHouse());
                tMfOwnerDecision.setTotalArea(totalArea);
                decisionMapper.updateHouseInfo(tMfOwnerDecision);
            }
        } else {
            Decision tMfOwnerDecision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
            if (tMfOwnerDecision != null) {
                tMfOwnerDecision.setTotalHouse((long) tMfDecisionRanges.size());
                BigDecimal totalArea = tMfDecisionRanges.stream().map(DecisionRange::getActualarea).reduce(BigDecimal.ZERO, BigDecimal::add);
                tMfOwnerDecision.setTotalArea(totalArea);
                decisionMapper.updateTMfOwnerDecision(tMfOwnerDecision);
            }
        }
    }

    /**
     * 填充业主认证数
     *
     * @param decisionRanges 决策范围列表
     * @param complexId      小区ID
     */
    private void fillUserIdentityNums(List<DecisionRange> decisionRanges, Long complexId) {
        if (CollUtil.isEmpty(decisionRanges) || complexId == null) {
            return;
        }
        try {
            CtUserIdentityByConfirmUserIdNumberListRequestVo query = new CtUserIdentityByConfirmUserIdNumberListRequestVo();
            query.setComplexId(complexId);
            query.setIdentityTypes(Collections.singletonList(UserIdentityType.OWNER));
            JsonResult<List<CtUserIdentityListVo>> jsonResult = remoteCtUserIdentityService.listByComplexIdAndIdentityTypes(query);
            List<CtUserIdentityListVo> identityList = jsonResult.getCheckedData();
            if (CollUtil.isNotEmpty(identityList)) {
                Map<Long, Long> identityCountMap = identityList.stream()
                        .filter(vo -> vo.getHouseId() != null)
                        .collect(Collectors.groupingBy(CtUserIdentityListVo::getHouseId, Collectors.counting()));
                for (DecisionRange decisionRange : decisionRanges) {
                    Long count = identityCountMap.get(decisionRange.getHouseId());
                    decisionRange.setUserIdentityNums(count == null ? 0L : count);
                }
            } else {
                for (DecisionRange decisionRange : decisionRanges) {
                    decisionRange.setUserIdentityNums(0L);
                }
            }
        } catch (Exception e) {
            log.error("填充业主认证数失败", e);
            for (DecisionRange decisionRange : decisionRanges) {
                decisionRange.setUserIdentityNums(0L);
            }
        }
    }

    /**
     * 验证决策主记录
     *
     * @param decisionId   表决id
     * @param isMultiIssue 是否多议题
     */
    private void validateTMfOwnerDecision(Long decisionId, boolean isMultiIssue) {
        if (isMultiIssue) {
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper
                    .selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
            if (tMfOwnerDecisionManage == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecisionManage.getTheState())) {
                throw new ServiceException("找不到决策主记录");
            }
            if (FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecisionManage.getBizState())) {
                throw new ServiceException("决策已备案，无法变更决策范围");
            }

        } else {
            Decision tMfOwnerDecision = decisionMapper
                    .selectTMfOwnerDecisionByDecisionId(decisionId);
            if (tMfOwnerDecision == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecision.getTheState())) {
                throw new ServiceException("找不到决策主记录");
            }
            if (FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecision.getBizState())) {
                throw new ServiceException("决策已备案，无法变更决策范围");
            }
        }
    }
}
