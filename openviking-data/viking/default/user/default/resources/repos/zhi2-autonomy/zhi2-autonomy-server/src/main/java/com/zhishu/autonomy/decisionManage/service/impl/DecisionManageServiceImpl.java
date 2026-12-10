package com.zhishu.autonomy.decisionManage.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.zhishu.autonomy.api.decision.constant.*;
import com.zhishu.autonomy.api.decision.domain.*;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.app.service.AppDecisionChartService;
import com.zhishu.autonomy.common.constant.CommonConstants;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.common.utils.NumberUtil;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import com.zhishu.autonomy.decisionManage.domain.DecisionResultCheck;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.autonomy.decisionOption.constant.PersonalTypeConstant;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionGroup.mapper.DecisionOptionGroupMapper;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.mapper.DecisionOptionResponseMapper;
import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.domain.HouseIdNumPlayerVo;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.mapper.DecisionResponseMapper;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import com.zhishu.autonomy.decisionResult.mapper.DecisionResultMapper;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.mapper.DecisionSortWeightMapper;
import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;
import com.zhishu.autonomy.decisionWeightRange.mapper.DecisionWeightRangeMapper;
import com.zhishu.autonomy.decisionWeightRange.service.DecisionWeightRangeService;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.api.publicity.constant.PublicityCallBackBeanType;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.regulation.constant.RegulationTypeConstant;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.Regulation;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.common.core.constant.CacheConstants;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentSimplifiedVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.msg.api.RemoteMsgService;
import com.zhishu.msg.api.config.property.MsgTemplateProperties;
import com.zhishu.msg.api.constant.BusCodeConstant;
import com.zhishu.msg.api.constant.MsgChannel;
import com.zhishu.msg.api.constant.MsgType;
import com.zhishu.msg.api.constant.ReceiveDeptType;
import com.zhishu.msg.api.domain.DeptMsgSendDto;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.elevatorApply.RemoteElevatorApplyService;
import com.zhishu.property.api.elevatorApply.domain.ElevatorApplyVO;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeQuery;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeSimple;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import com.zhishu.utils.idcard.IdCardUtil;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 业主决策主表Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Slf4j
@Service
public class DecisionManageServiceImpl extends MPJBaseServiceImpl<DecisionManageMapper, DecisionManageEntity> implements DecisionManageService {

    @Autowired
    private DecisionWeightRangeService decisionWeightRangeService;

    @Resource
    private DecisionManageMapper decisionManageMapper;

    @Resource
    private DecisionMapper decisionMapper;

    @Resource
    private DecisionRangeMapper decisionRangeMapper;

    @Resource
    private DecisionOptionMapper decisionOptionMapper;

    @Autowired
    private SqlSessionUtil sqlSessionUtil;

    @Resource
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Resource
    private DecisionWeightRangeMapper decisionWeightRangeMapper;

    @Resource
    private DecisionResultMapper decisionResultMapper;

    @Resource
    private RemoteHouseObligeeService houseObligeeService;

    @Resource
    private DecisionPlayerMapper decisionPlayerMapper;

    @Resource
    private DecisionResponseMapper decisionResponseMapper;

    @Resource
    private DecisionOptionGroupMapper decisionOptionGroupMapper;

    @Resource
    private DecisionSortWeightMapper decisionSortWeightMapper;

    @Autowired
    private RedisTemplate redisTemplate;

    @Resource
    private DecisionOptionResponseMapper decisionOptionResponseMapper;

    @Resource
    private RemoteElevatorApplyService remoteElevatorApplyService;

    @Autowired
    private MsgTemplateProperties msgTemplateProperties;
    @Autowired
    private AppDecisionChartService appDecisionChartService;
    @Autowired
    private DecisionService decisionService;

    @Resource
    private RemoteAttachmentService remoteAttachmentService;
   /* @Resource
    private RemoteMaintenanceObjectService remoteMaintenanceObjectService;
    @Resource
    private RemoteMaintenanceProjectConfService remoteMaintenanceProjectConfService;*/
    @Resource
    private RemoteHouseService estateHouseService;
    @Resource
    private RemoteMsgService remoteMsgService;
    @Resource
    private RemoteComplexService complexService;

    @Value("${std.totalAmount:null}")
    private String stdTotalArea;

    @Value("${std.joinSumAmount:null}")
    private String stdArea;

    @Value("${std.joinTotalAmount:null}")
    private String stdActualTotal;

    @Value("${std.agree:null}")
    private String stdAgree;

    @Value("${decision.weight-calculate.version:v1}")
    private String decisionWeightCalculateVersion;

    private static final String REDIS_KEY_PREFIX = "decisionManage_";

    /**
     * 查询业主决策主表列表
     *
     * @param decisionManage 业主决策主表
     * @return 业主决策主表
     */
    @Override
    public List<DecisionManage> list(DecisionManage decisionManage) {
        decisionManage.setTheState(DataConstants.TheState.VALID);
        //如果resultList条件不为空，则查询子议题为筛选条件
        if (CollUtil.isNotEmpty(decisionManage.getResultList())) {
            decisionManage.setDecisionManageIdList(decisionMapper.selectManageIdsByFilter(decisionManage.getResultList()));
        }

        List<DecisionManage> rtnDecisionManageList = decisionManageMapper.selectDecisionManageList(decisionManage);
        if (CollUtil.isNotEmpty(rtnDecisionManageList)) {
            Map<Long, List<Decision>> decisionMap = getDecisionMap(rtnDecisionManageList.stream().map(DecisionManage::getDecisionManageId).distinct().collect(Collectors.toList()));
            for (DecisionManage mfOwnerDecisionManage : rtnDecisionManageList) {
                List<Decision> decisionList = decisionMap.get(mfOwnerDecisionManage.getDecisionManageId());
                if (CollUtil.isEmpty(decisionList)) {
                    mfOwnerDecisionManage.setDecisionCount(0);
                    continue;
                }
                mfOwnerDecisionManage.setDecisionList(decisionList);
                mfOwnerDecisionManage.setDecisionCount(decisionList.size());
            }
        }
//        assembleOthers(rtnDecisionManageList);
        return rtnDecisionManageList;
    }

    /**
     * 查询业主决策主表
     *
     * @param decisionManageId 业主决策主表主键
     * @return 业主决策主表
     */
    @Override
    public DecisionManage getByDecisionManageId(Long decisionManageId) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (Objects.isNull(decisionManage)) {
            return decisionManage;
        }
        decisionManage.setButtonShow("0");//重新发起表决不显示
        Map<Long, List<Decision>> decisionMap = getDecisionMap(Collections.singletonList(decisionManageId));
//        if (decisionManage.getDecisionState().equals(DecisionState.NOT_START)
//                || decisionManage.getDecisionState().equals(DecisionState.IN_THE_ELECTION)) {
//            int count = decisionWeightRangeMapper.selectCountByDecisionId(decisionManageId);
//
//            DecisionManage updateDecisionManage = new DecisionManage();
//            updateDecisionManage.setDecisionManageId(decisionManageId);
//            updateDecisionManage.setTotalWeight(Long.valueOf(count));
//
//            Long count1 = decisionRangeMapper.selectCountByDecisionId(decisionManageId);
//
//            BigDecimal bigDecimal = decisionRangeMapper.selectSumAreaByDecisionId(decisionManageId);
//            updateDecisionManage.setTotalArea(bigDecimal);
//            updateDecisionManage.setTotalHouse(count1);
//
//            decisionManageMapper.updateTMfOwnerDecision(updateDecisionManage);
//        }
//
//        decisionManage = decisionManageMapper.selectTMfOwnerDecisionByDecisionId(decisionManageId);
        List<Decision> decisions = decisionMap.get(decisionManageId);

        //TODO 维修资金相关查询
        String voteMsg = "";
        /*
        if (decisionWeightCalculateVersion.equals("v1")) {
            JsonResult<MaintenanceProjectConfVo> jsonResult = remoteMaintenanceProjectConfService.getEnabled();
            if (JsonResult.SUCCESS == jsonResult.getCode() && jsonResult.getData() != null) {
                voteMsg = jsonResult.getData().getVoteMsg();
                decisionManage.setVoteMsg(voteMsg);
            }
        }*/

        if (CollUtil.isNotEmpty(decisions)) {
            for (Decision decision : decisions) {
                if (RelBusinessTypeConstant.FIANL.getRelBusinessType().equals(decision.getRelBusinessType())
                        || RelBusinessTypeConstant.BUDGET.getRelBusinessType().equals(decision.getRelBusinessType())) {
                    //TODO 维修资金相关查询
                   /* Long relBusiness = decision.getRelBusiness();
                    if (relBusiness != null) {
                        String relBusinessType = decision.getRelBusinessType();
                        JsonResult<MaintenanceObjectVo> jsonResult = remoteMaintenanceObjectService.queryMainObj(relBusiness);
                        MaintenanceObjectVo maintenanceObjectVo = jsonResult.getCheckedData();
                        decision.setMaintenanceProjectId(maintenanceObjectVo.getMaintenanceProjectId());
                        if (relBusinessType.equals(RelBusinessTypeConstant.BUDGET.getRelBusinessType())) {
                            decision.setTotalAmount(maintenanceObjectVo.getTotalFeeLike());
                        } else {
                            decision.setTotalAmount(maintenanceObjectVo.getTotalFeeFianl());
                        }

                        // 任务6890 重新发起表决
                        String bizState = decision.getBizState();
                        String decisionState = decision.getDecisionState();
                        String result = decision.getResult();
                        // 查询维修立项状态
                        if (Boolean.TRUE.equals(maintenanceObjectVo.getProjectState())) {
                            if (bizState.equals(FlowableConstants.BizState.FINISHED) && decisionState
                                    .equals(DecisionState.ELECTION_END)
                                    && !Optional.ofNullable(result).orElse("").isEmpty()) {
                                decision.setButtonShow("1");//重新发起表决显示
                            }
                        }
                    }*/
                }
                decision.setVoteMsg(voteMsg);
            }
            decisionManage.setDecisionList(decisions);
        }
        return decisionManage;
    }

    /**
     * 查询表决主表信息
     *
     * @param decisionIds
     * @return
     */
    @Override
    public List<DecisionVo> listByDecisionIds(List<Long> decisionIds) {
        if (CollUtil.isEmpty(decisionIds)) {
            return new ArrayList<>();
        }
        DecisionManage decisionManage = new DecisionManage();
        decisionManage.setDecisionIdList(decisionIds);
        List<DecisionManage> decisionManages = decisionManageMapper.selectDecisionManageList(decisionManage);
        return BeanUtil.copyToList(decisionManages, DecisionVo.class);
    }

    @Override
    public DecisionVo getVoByDecisionId(Long decisionId) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
        return BeanUtil.copyProperties(decisionManage, DecisionVo.class);
    }

    @Override
    public DecisionResultVo getDecisionResultByDecisionId(Long decisionId) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
        DecisionResult mfDecisionResult = new DecisionResult();
        mfDecisionResult.setDecisionId(decisionManage.getDecisionManageId());
        mfDecisionResult.setTheState(DataConstants.TheState.VALID);
        List<DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(mfDecisionResult);
        if (decisionResults != null && decisionResults.size() > 0) {
            DecisionResult decisionResult = decisionResults.get(0);
            DecisionResultVo ownerDecisionResultVo = BeanUtil.copyProperties(decisionResult, DecisionResultVo.class);
            ownerDecisionResultVo.setTotalWeight(decisionManage.getTotalWeight());
            ownerDecisionResultVo.setRelBusinessType(decisionManage.getRelBusinessType());
            ownerDecisionResultVo.setResult(decisionManage.getResult());

            DecisionRange decisionRange = new DecisionRange();
            decisionRange.setDecisionId(decisionManage.getDecisionManageId());
            decisionRange.setTheState(DataConstants.TheState.VALID);
            List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                    decisionRange);
            List<DecisionRangeResultVo> decisionRangeResultVos = decisionRanges.stream().map(i -> {
                DecisionRangeResultVo result = new DecisionRangeResultVo();
                result.setHouseId(i.getHouseId());
                result.setVoteResult(i.getVoteResult());
                result.setVoteTime(i.getUpdateTime());
                return result;
            }).collect(Collectors.toList());
            ownerDecisionResultVo.setDecisionRangeResultVoList(decisionRangeResultVos);
            return ownerDecisionResultVo;
        }
        return null;
    }

    /**
     * 新增业主决策主表
     *
     * @param decisionManage 业主决策主表
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(DecisionManage decisionManage) {
        if (ObjectUtil.isNull(decisionManage)) {
            throw new ServiceException("请检查请求入参");
        }
        if (decisionManage.getDecisionStartTime().compareTo(DateUtils.getNowDate()) <= 0) {
            throw new ServiceException("表决的开始时间不得早于当前时间");
        }
        if (StrUtil.isBlank(decisionManage.getDecisionBusinessType())) {
            throw new ServiceException("请选择业务类型");
        }
        //重新发起表决
        decisionManage.setEndUser(null);
        decisionManage.setResult(null);
        decisionManage.setResultUserName(null);
        decisionManage.setResultTime(null);
        decisionManage.setResultExplain(null);
        decisionManage.setRecordTime(null);
        decisionManage.setRecordUser(null);
        decisionManage.setEndReason(null);
        decisionManage.setOptionNum(0);

        Long NO = serialNumber(CacheConstants.OWNER_APPLY_NO_KEY);
        decisionManage.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        decisionManage.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        decisionManage.setDecisionCode("JC" + String.format("%09d", NO));
        decisionManage.setTheState(DataConstants.TheState.VALID);
        decisionManage.setCreateUser(SecurityUtils.getUsername());
        decisionManage.setCreateTime(DateUtils.getNowDate());
        decisionManage.setDecisionState(DecisionState.NOT_START);//设置表决未开始
        decisionManage.setDecisionManageId(null);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = complexService.getById(decisionManage.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }

        //防抖
        String redisKey = REDIS_KEY_PREFIX + decisionManage.getComplexId() + ":" + SecurityUtils.getUserId();
        Boolean success = redisTemplate.opsForValue().setIfAbsent(redisKey, "1", 120, TimeUnit.SECONDS);
        if (!success) {
            throw new ServiceException("请勿重复发起表决！");
        }

        ComplexDto complex = complexResult.getData();
        decisionManage.setDeptId(complex.getDeptId());
        decisionManage.setRegion(complex.getRegion());
        decisionManageMapper.insertTMfOwnerDecision(decisionManage);
        insertRangeApply(decisionManage);
        return decisionManage.getDecisionManageId();
    }


    /**
     * 修改业主决策主表
     *
     * @param decisionManage 业主决策主表
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    @PreUpdateCheck
    public int update(DecisionManage decisionManage) {
        // 决策起止时间校验
//        decisionTimeJY(decisionManage, false);
        DecisionManageEntity oldData = getById(decisionManage.getDecisionManageId());
        if (oldData == null) {
            throw new ServiceException("数据不存在");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(oldData.getBizState())) {
            throw new ServiceException("非待提交单据无法编辑");
        }

        if (decisionManage.getDecisionStartTime().compareTo(DateUtils.getNowDate()) <= 0) {
            throw new ServiceException("表决的开始时间不得早于当前时间");
        }
        if (StrUtil.isBlank(decisionManage.getDecisionBusinessType())) {
            throw new ServiceException("请选择业务类型");
        }
        decisionManage.setUpdateUser(SecurityUtils.getUsername());
        decisionManage.setUpdateTime(DateUtils.getNowDate());
        decisionManage.setDecisionState(DecisionState.NOT_START);

        if (!oldData.getComplexId().equals(decisionManage.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = complexService.getById(decisionManage.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            decisionManage.setDeptId(complexResult.getData().getDeptId());
        }
        return decisionManageMapper.updateDecisionManage(decisionManage);
    }

    /**
     * 批量删除业主决策主表
     *
     * @param decisionManageIds 需要删除的业主决策主表主键
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    @PreUpdateCheck(tableNames = "t_decision_manage")
    public int deleteByDecisionManageIds(List<Long> decisionManageIds) {
        if (ArrayUtil.isEmpty(decisionManageIds)) {
            throw new ServiceException("参数不能为空");
        }
        List<Decision> decisionList = getDecisions(decisionManageIds);
        if (CollUtil.isNotEmpty(decisionList)) {
            Long[] decisionIds = decisionList.stream()
                    .map(Decision::getDecisionId)
                    .toArray(Long[]::new);
            //删除决策管理信息时，同时删除决策决议项信息、决策范围信息、决议项选项信息
            decisionMapper.deleteTMfOwnerDecisionByDecisionIds(decisionIds);
            decisionRangeMapper.deleteTMfDecisionRangeByDecisionIds(decisionIds);
            decisionOptionMapper.deleteTMfOptionByDecisionIds(decisionIds);
        }

        decisionRangeMapper.deleteTMfDecisionRangeByDecisionManageIds(decisionManageIds);
        return decisionManageMapper.deleteTMfOwnerDecisionByDecisionIds(decisionManageIds);
    }

    /**
     * 创建业主表决
     *
     * @param decisionSaveDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addByDecisionSaveDto(DecisionSaveDto decisionSaveDto) {
        DecisionManage decisionManage = BeanUtil.copyProperties(decisionSaveDto, DecisionManage.class);
        if (!RelBusinessTypeConstant.REGULATION.getRelBusinessType().equals(decisionManage.getRelBusinessType())) {
            // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
            decisionTimeJY(decisionManage, false);
        }

        int count = decisionManageMapper.selectCount(decisionManage.getDecisionType(), decisionManage.getRelBusinessType(), decisionManage.getRelBusiness());
        if (count > 0) {
            throw new ServiceException("该业务已发起表决");
        }

        Long NO = serialNumber(CacheConstants.OWNER_APPLY_NO_KEY);
        decisionManage.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        decisionManage.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        decisionManage.setDecisionCode("JC" + String.format("%09d", NO));
        decisionManage.setTheState(DataConstants.TheState.VALID);
        decisionManage.setCreateUser(SecurityUtils.getUsername());
        decisionManage.setCreateTime(DateUtils.getNowDate());
        decisionManage.setDecisionState(DecisionState.NOT_START);//设置表决未开始
        decisionManage.setDecisionBusinessType(RelBusinessTypeConstant.getByRelBusinessType(decisionManage.getRelBusinessType()).getDecisionBusinessType());

        //查询物业小区
        JsonResult<ComplexDto> complexResult = complexService.getById(decisionManage.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        decisionManage.setDeptId(complex.getDeptId());
        decisionManage.setRegion(complex.getRegion());
        decisionManageMapper.insertTMfOwnerDecision(decisionManage);
        List<DecisionRangeDto> rangeList = decisionSaveDto.getRangeList();
        insertRange(decisionManage, rangeList);

        //业委会选举
        if (decisionManage.getRelBusinessType().equals(RelBusinessTypeConstant.OWNERS.getRelBusinessType())
                || decisionManage.getRelBusinessType().equals(RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType())) {
            // 保存分组、选项
            insertGroupOption(decisionManage, decisionSaveDto.getGroupList());
        } else if (decisionManage.getDecisionType().equals(DecisionType.OPTION)
                || decisionManage.getDecisionType().equals(DecisionType.SORT)) {
            //选项表决
            List<DecisionOptionDto> optionList = decisionSaveDto.getOptionList();
            insertOption(decisionManage, optionList);
        } else {
            insertDefaultOption(decisionManage);
        }
        return decisionManage.getDecisionManageId();
    }

    /**
     * 保存选项
     *
     * @param decisionManage
     * @param optionList
     */
    private void insertOption(DecisionManage decisionManage, List<DecisionOptionDto> optionList) {
        if (CollUtil.isEmpty(optionList)) {
            throw new ServiceException("表决项列表为空");
        }
        Long decisionId = decisionManage.getDecisionManageId();
        optionList.forEach(i -> {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setDecisionId(decisionId);
            decisionOption.setDecisionOptionName(i.getDecisionOptionName());
            decisionOption.setRemark(i.getRemark());
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setCreateUser(SecurityUtils.getUsername());
            decisionOption.setCreateTime(DateUtils.getNowDate());
            decisionOption.setDeptId(decisionManage.getDeptId());
            decisionOptionMapper.insertTMfOption(decisionOption);
            insertOptionFile(decisionOption.getDecisionOptionId(), i.getAttachments());
        });

        DecisionManage updateObj = new DecisionManage();
        updateObj.setDecisionManageId(decisionId);
        updateObj.setOptionNum(optionList.size());
        decisionManageMapper.updateDecisionManage(updateObj);
    }

    private void insertOptionFile(Long optionId, List<AttachmentSimplifiedVo> attachments) {
        if (CollUtil.isNotEmpty(attachments)) {
            attachments.forEach(a -> {
                AttachmentVo attachmentVo = new AttachmentVo();
                attachmentVo.setBusId(String.valueOf(optionId));
                attachmentVo.setBusCode(AttachmentBusCode.OPTION);
                attachmentVo.setFileName(a.getFileName());
                attachmentVo.setFileSite(a.getFileSite());
                attachmentVo.setFileThumbnailSite(a.getFileThumbnailSite());
                attachmentVo.setFileSize(a.getFileSize());
                attachmentVo.setCreateUser(SecurityUtils.getUsername());
                attachmentVo.setCreateTime(DateUtils.getNowDate());
                remoteAttachmentService.add(attachmentVo);
            });
        }
    }

    /**
     * 保存分组表决项
     *
     * @param decisionManage
     * @param groupList
     */
    private void insertGroupOption(DecisionManage decisionManage, List<DecisionGroupDto> groupList) {
        if (CollUtil.isEmpty(groupList)) {
            throw new ServiceException("表决项分组不能为空");
        }
        Long decisionId = decisionManage.getDecisionManageId();
        Integer optionNum = 0;
        for (DecisionGroupDto i : groupList) {
            List<OwnerDecisionOptionDto> optionList = i.getOptionList();
            DecisionOptionGroup decisionOptionGroup = BeanUtil.copyProperties(i, DecisionOptionGroup.class);
            decisionOptionGroup.setDecisionId(decisionId);
            decisionOptionGroup.setDeptId(decisionManage.getDeptId());
            decisionOptionGroupMapper.insertTMfOptionGroup(decisionOptionGroup);
            optionNum += optionList.size();
            optionList.forEach(j -> {
                DecisionOption decisionOption = new DecisionOption();
                BeanUtils.copyProperties(j, decisionOption);
                decisionOption.setDecisionOptionGroupId(decisionOptionGroup.getDecisionOptionGroupId());
                decisionOption.setDecisionId(decisionId);
                decisionOption.setTheState(DataConstants.TheState.VALID);
                decisionOption.setPersonnelType(PersonalTypeConstant.DEFAULT);
                decisionOption.setDeptId(decisionManage.getDeptId());
                decisionOptionMapper.insertTMfOption(decisionOption);
                insertOptionFile(decisionOption.getDecisionOptionId(), j.getAttachments());
            });
        }

        DecisionManage updateObj = new DecisionManage();
        updateObj.setDecisionManageId(decisionId);
        updateObj.setOptionNum(optionNum);
        decisionManageMapper.updateDecisionManage(updateObj);
    }

    public void insertRangeApply(DecisionManage decisionManage) {
        Long complexId = decisionManage.getComplexId();//物业小区Id
        String complexName = decisionManage.getComplexName();
        Long decisionManageId = decisionManage.getDecisionManageId();

        //查出物业小区下所有户室
        JsonResult<List<HouseVo>> jsonResult = estateHouseService.listByComplexId(complexId);
        List<HouseVo> houseVos = jsonResult.getCheckedData();
        if (CollUtil.isNotEmpty(houseVos)) {
            List<DecisionRange> rangeApplyList = new ArrayList<>();
            BigDecimal totalArea = BigDecimal.ZERO;
            for (HouseVo externalHouseVO : houseVos) {
                DecisionRange tMfRangeApply = new DecisionRange();
                BeanUtils.copyProperties(externalHouseVO, tMfRangeApply);
                tMfRangeApply.setConstructionNo(externalHouseVO.getBuildingNo());
                tMfRangeApply.setPoliceNo(externalHouseVO.getBuildingNo());
                tMfRangeApply.setComplexId(complexId);
                tMfRangeApply.setComplexName(complexName);
                tMfRangeApply.setDecisionManageId(decisionManageId);
                tMfRangeApply.setTheState(DataConstants.TheState.VALID);
                tMfRangeApply.setHouseId(externalHouseVO.getHouseId());
                tMfRangeApply.setHouseCode(externalHouseVO.getHouseCode());
                String position = BuildingUtil.genHousePosition(complexName, externalHouseVO.getBuildingNo(), externalHouseVO.getUnitName(), externalHouseVO.getHouseNo());
                tMfRangeApply.setPosition(position);
                BigDecimal area = BuildingUtil.calculateArea(externalHouseVO);
                tMfRangeApply.setActualarea(area);
                tMfRangeApply.setPurpose(externalHouseVO.getPurpose());
                tMfRangeApply.setVoteState(DecisionConstant.NOT_SEND);
                tMfRangeApply.setDeptId(decisionManage.getDeptId());
                rangeApplyList.add(tMfRangeApply);
                totalArea = totalArea.add(tMfRangeApply.getActualarea());
            }
            try {
                sqlSessionUtil.batchSave(rangeApplyList, DecisionRangeMapper.class.getName(),
                        "batchInsertObject");
            } catch (Exception e) {
                throw new ServiceException("新增状态失败:" + e.getMessage());
            }

            DecisionManage tMfOwnerApplyFrom = new DecisionManage();
            tMfOwnerApplyFrom.setDecisionManageId(decisionManageId);
            tMfOwnerApplyFrom.setTotalArea(totalArea);
            tMfOwnerApplyFrom.setTotalHouse((long) houseVos.size());
            decisionManageMapper.updateDecisionManage(tMfOwnerApplyFrom);
        }
    }

    /**
     * 在单据新赠的时候表决项自动新增(同意、不同意、弃权)
     */
    public void insertDefaultOption(DecisionManage decisionManageData) {
        for (int i = 0; i < 3; i++) {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setDecisionId(decisionManageData.getDecisionManageId());
            decisionOption.setScore("1");
            decisionOption.setAreaSocre("0");
            decisionOption.setWeightSocre("0");
            decisionOption.setCreateTime(DateUtils.getNowDate());
            decisionOption.setCreateUser(SecurityUtils.getUsername());
            decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            decisionOption.setDeptId(decisionManageData.getDeptId());
            switch (i) {
                case 0:
                    decisionOption.setDecisionOptionName(DecisionConstant.AGREE);
                    break;
                case 1:
                    decisionOption.setDecisionOptionName(DecisionConstant.DISAGREE);
                    break;
                case 2:
                    decisionOption.setDecisionOptionName(DecisionConstant.WAIVER);
                    break;
                default:
                    break;
            }
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOptionMapper.insertTMfOption(decisionOption);

            decisionOption = null;
        }

        DecisionManage decisionManage = new DecisionManage();
        decisionManage.setDecisionManageId(decisionManageData.getDecisionManageId());
        decisionManage.setOptionNum(3);
        decisionManage.setMinOptionNum(1);
        decisionManage.setMixOptionNum(1);

        decisionManageMapper.updateDecisionManage(decisionManage);
    }

    /**
     * 获取维修资金的分摊范围 新增决策范围
     */
    public void insertRange(DecisionManage decisionManage, List<DecisionRangeDto> rangeList) {
        Long decisionId = decisionManage.getDecisionManageId();
        if (CollUtil.isEmpty(rangeList)) {
            throw new ServiceException("表决范围为空");
        }
        List<DecisionRange> decisionRangeList = rangeList.stream().map(i -> {
            DecisionRange range = BeanUtil.copyProperties(i, DecisionRange.class);
            range.setDecisionId(decisionId);
            range.setVoteState(DecisionConstant.NOT_SEND);
            range.setTheState(DataConstants.TheState.VALID);
            range.setComplexId(decisionManage.getComplexId());
            range.setComplexCode(decisionManage.getComplexCode());
            range.setComplexName(decisionManage.getComplexName());
            range.setDeptId(decisionManage.getDeptId());
            return range;
        }).collect(Collectors.toList());

        BigDecimal totalArea = decisionRangeList.stream()
                .map(DecisionRange::getActualarea)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        try {
            SpringUtil.getBean(DecisionRangeService.class).saveBatch(decisionRangeList);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException(e.getMessage());
        }
        DecisionManage decisionManageFrom = new DecisionManage();
        decisionManageFrom.setTotalArea(totalArea);
        decisionManageFrom.setDecisionManageId(decisionId);
        decisionManageFrom.setTotalHouse(Long.valueOf(decisionRangeList.size()));
        decisionManageMapper.updateDecisionManage(decisionManageFrom);
    }

    /**
     * 完成备案
     */
    public AjaxResult finishFiled(DecisionManage detail, List<Decision> decisions) {
        Long decisionManageId = detail.getDecisionManageId();
        List<DecisionOption> updateOptions = new ArrayList<>();
        //更新管理下议题备案状态
        for (Decision x : decisions) {
            x.setApproveState(FlowableConstants.ApproveState.FINISHED);
            x.setBizState(FlowableConstants.BizState.FINISHED);
            x.setRecordUser(SecurityUtils.getUsername());
            x.setRecordTime(DateUtils.getNowDate());
            x.setUpdateUser(SecurityUtils.getUsername());
            x.setUpdateTime(DateUtils.getNowDate());
            if (DecisionType.MULTIPLE_ISSUES.equals(x.getDecisionType())) {
                DecisionOptionGroup decisionOptionGroup = new DecisionOptionGroup();
                decisionOptionGroup.setDecisionId(x.getDecisionId());
                decisionOptionGroup.setDecisionOptionGroupName("默认分组");
                decisionOptionGroup.setOptionNum(Long.valueOf(x.getMixOptionNum()));
                decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
                decisionOptionGroup.setDeptId(detail.getDeptId());
                decisionOptionGroupMapper.insertTMfOptionGroup(decisionOptionGroup);

                DecisionOption tMfOptionApply = new DecisionOption();
                tMfOptionApply.setDecisionId(x.getDecisionId());
                tMfOptionApply.setDecisionOptionGroupId(decisionOptionGroup.getDecisionOptionGroupId());
                updateOptions.add(tMfOptionApply);
            }
        }

        if (CollUtil.isNotEmpty(decisions)) {
            decisionMapper.batchUpdateObject(decisions);
            //重置子议题决策范围投票状态未未投票
            decisionRangeMapper.updateDidNotVoteByDecisionIds(decisions.stream().map(Decision::getDecisionId).collect(Collectors.toList()));
        }

        if (CollUtil.isNotEmpty(updateOptions)) {
            decisionOptionMapper.batchUpdateOptionGroupId(updateOptions);
        }
        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());
        detail.setUpdateUser(SecurityUtils.getUsername());
        detail.setUpdateTime(DateUtils.getNowDate());
        decisionManageMapper.updateDecisionManage(detail);

        // 重置决策范围投票状态未未投票
        decisionRangeMapper.updateDidNotVoteByDecisionManageId(decisionManageId);
        //TODO V1版本存在自动提前开始
        sendDeptMsg(detail.getDecisionTitle(), detail.getComplexId(),
                msgTemplateProperties.getDecisonResult(), detail, null);
        return AjaxResult.success("提交成功");
    }

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    @GlobalTransactional(rollbackFor = Exception.class)
    @Override
    public JsonResult submit(SubmitInfoDto dto) {
        // 根据主键id查询数据是否存在
        Long id = dto.getId();
        if (null == id) {
            return JsonResult.fail("请选择单据！");
        }
        DecisionManage detail = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(id);

        if (null == detail) {
            return JsonResult.fail("单据不存在！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            return JsonResult.fail("单据已提交！");
        }
        //提交时校验数据
        //1.获取议题信息
        List<Decision> decisions = decisionMapper.selectByDecisionManageId(id);
        if (CollUtil.isEmpty(decisions)) {
            return JsonResult.fail("请维护议题!");
        }
        //2.获取议题选项信息
        List<Long> decisionIds = decisions.stream().map(Decision::getDecisionId).collect(Collectors.toList());
        List<DecisionOption> decisionOptions = decisionOptionMapper.selectByDecisionIds(decisionIds);
        if (CollUtil.isEmpty(decisionOptions)) {
            return JsonResult.fail("请维护选项!");
        }
        //3.决策范围信息校验
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectDecisionRangeListByDecisionManageIds(Collections.singletonList(id));
        if (CollUtil.isEmpty(decisionRanges)) {
            return JsonResult.fail("请维护决策范围!");
        }

        Map<Long, List<DecisionOption>> optionMap = decisionOptions.stream().collect(Collectors.groupingBy(DecisionOption::getDecisionId));
        for (Decision mfOwnerDecision : decisions) {
            List<DecisionOption> options = optionMap.get(mfOwnerDecision.getDecisionId());
            if (CollUtil.isEmpty(options)) {
                return JsonResult.fail(String.format("请为议题%s的议题维护选项!", mfOwnerDecision.getDecisionTitle()));
            }
            if (DecisionType.MULTIPLE_ISSUES.equals(mfOwnerDecision.getDecisionType())) {
                Integer mixOptionNum = mfOwnerDecision.getMixOptionNum();
                if (mixOptionNum > options.size()) {
                    throw new ServiceException("最大选项数不能大于选项数！");
                }
            }
        }

        dto.setDeptId(detail.getDeptId());
        Long deptId = SecurityUtils.getUserLoginInfo().getDeptId();
        if (dto.getDeptId() == null) {
            dto.setDeptId(deptId);
        }
        String submitTittle = "业主决策：" + detail.getComplexName();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitInfoVoR = remoteFlowDefinitionService
                .startProcessInstance(dto, SecurityConstants.FROM_SOURCE);
        if (HttpStatus.SUCCESS != submitInfoVoR.getCode()) {
            throw new ServiceException(submitInfoVoR.getMsg());
        }

        if (ObjectUtils.isEmpty(submitInfoVoR.getData()) || submitInfoVoR.getData().getEndTime() != null) {
            // 终审通过业务处理
            finishFiled(detail, decisions);

        } else {
            // 中间节点，先更新子议题信息
            decisions.forEach(x -> {
                x.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
                x.setBizState(FlowableConstants.BizState.READ_COMMITTED);
                x.setUpdateUser(SecurityUtils.getUsername());
                x.setUpdateTime(DateUtils.getNowDate());
            });
            decisionMapper.batchUpdateObject(decisions);
            // 中间节点审批通过，只做状态修改
            detail.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            detail.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            detail.setUpdateUser(SecurityUtils.getUsername());
            detail.setUpdateTime(DateUtils.getNowDate());
            decisionManageMapper.updateDecisionManage(detail);
        }

        return JsonResult.success("提交成功");
    }

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    @GlobalTransactional(rollbackFor = Exception.class)
    @Override
    public JsonResult approval(ApprovalInfoDto dto) {
        DecisionManage detail = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(dto.getDataId());
        if (null == detail) {
            return JsonResult.fail("单据不存在！");
        }

        // 获取子议题信息
        List<Decision> decisions = decisionMapper.selectByDecisionManageId(detail.getDecisionManageId());

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            if (detail.getDecisionStartTime().compareTo(DateUtils.getNowDate()) <= 0) {
                throw new ServiceException("表决的发起的开始时间已到，请确认（重新修改或驳回修改）");
            }

            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finishFiled(detail, decisions);
            } else {
                // 中间节点审批通过，只做状态修改
                decisions.forEach(x -> {
                    x.setApproveState(FlowableConstants.ApproveState.IN_APPROVAL);
                    x.setBizState(FlowableConstants.BizState.READ_COMMITTED);
                    x.setUpdateUser(SecurityUtils.getUsername());
                    x.setUpdateTime(DateUtils.getNowDate());
                });
                decisionMapper.batchUpdateObject(decisions);

                detail.setBizState(FlowableConstants.BizState.READ_COMMITTED);
                detail.setApproveState(FlowableConstants.ApproveState.IN_APPROVAL);
                detail.setUpdateUser(SecurityUtils.getUsername());
                detail.setUpdateTime(DateUtils.getNowDate());
                decisionManageMapper.updateDecisionManage(detail);
            }
        } else {
            // 中间节点审批，只做状态修改
            decisions.forEach(x -> {
                x.setApproveState(approvalInfoVo.getApproveState());
                x.setBizState(approvalInfoVo.getBizState());
                x.setUpdateUser(SecurityUtils.getUsername());
                x.setUpdateTime(DateUtils.getNowDate());
            });
            decisionMapper.batchUpdateObject(decisions);

            detail.setBizState(approvalInfoVo.getBizState());
            detail.setApproveState(approvalInfoVo.getApproveState());
            detail.setUpdateUser(SecurityUtils.getUsername());
            detail.setUpdateTime(DateUtils.getNowDate());
            decisionManageMapper.updateDecisionManage(detail);
        }

        return JsonResult.success();
    }

    /**
     * 如果是结果维护，那么需要传入type值为result 其他则传null
     *
     * @param decisionTitle
     * @param complexId
     * @param templateCode
     * @param decisionManage
     * @param type
     */
    public void sendDeptMsg(String decisionTitle, Long complexId, String templateCode, DecisionManage decisionManage, String type) {
        try {
            if (StringUtils.isEmpty(templateCode)) {
                log.error("获取消息模板失败");
                return;
            }
            //发送消息提醒
            String msgBusCode = null;
            String msgUrl = null;
            if (DecisionBusinessTypeConstant.OWNER_COMMITTEE_ELECTION.equals(decisionManage.getDecisionBusinessType())) {
                //选举
                if ("result".equals(type)) {
                    //结果维护
                    msgBusCode = BusCodeConstant.DECISON_SELECT_RESULT_BUS_CODE;
                    msgUrl = "/pages_owner/elect/ResultStatistics?id=" + decisionManage.getDecisionManageId();
                } else {
                    msgBusCode = BusCodeConstant.DECISON_SELECT_BUS_CODE;
                    msgUrl = "/pages_owner/elect/detail?id=" + decisionManage.getDecisionManageId();
                }
            } else {
                if (DecisionBusinessTypeConstant.PROPERTY_ESTATE.equals(decisionManage.getDecisionBusinessType()) ||
                        DecisionBusinessTypeConstant.OWNER_AUTONOMY.equals(decisionManage.getDecisionBusinessType()) ||
                        DecisionBusinessTypeConstant.OTHER.equals(decisionManage.getDecisionBusinessType()) ||
                        DecisionType.SORT.equals(decisionManage.getDecisionType())) {
                    //决策
                    if ("result".equals(type)) {
                        //结果维护
                        msgBusCode = BusCodeConstant.DECISON_RESULT_BUS_CODE;
                        if (DecisionType.NORMAL.equals(decisionManage.getDecisionType())) {
                            msgUrl = "/pages_owner/decision/common/ResultStatistics?id=" + decisionManage.getDecisionManageId();
                        } else if (DecisionType.SORT.equals(decisionManage.getDecisionType())) {
                            msgUrl = "/pages_owner/decision/sort/ResultStatistics?id=" + decisionManage.getDecisionManageId();
                        } else {
                            msgUrl = "/pages_owner/decision/optional/ResultStatistics?id=" + decisionManage.getDecisionManageId();
                        }
                    } else {
                        msgBusCode = BusCodeConstant.DECISON_PUBLISH_BUS_CODE;
                        msgUrl = "/pages_owner/decision/detail?id=" + decisionManage.getDecisionManageId();
                    }
                }
            }
            if (ObjectUtil.isNull(msgBusCode)) {
                log.error("模板{}发送提醒失败,失败原因:{}", templateCode, "msgBusCode为空");
                return;
            }
            //查询小区的部门id
            ComplexDto complexDto = complexService.getById(complexId).getCheckedData();
            if (ObjectUtil.isNull(complexDto)) {
                log.error("模板{}发送提醒失败,失败原因:{}", templateCode, "小区不存在");
                return;
            }
            if (ObjectUtil.isNull(complexDto.getDeptId())) {
                log.error("模板{}发送提醒失败,失败原因:{}", templateCode, "小区没有部门id");
                return;
            }
            DeptMsgSendDto deptMsgSendDto = new DeptMsgSendDto();
            deptMsgSendDto.setMsgChannel(MsgChannel.JPUSH);
            deptMsgSendDto.setMsgType(MsgType.NORMAL);
            deptMsgSendDto.setReceiveDeptIds(Collections.singletonList(complexDto.getDeptId()));
            deptMsgSendDto.setReceiveDeptType(ReceiveDeptType.C);
            deptMsgSendDto.setBusId(String.valueOf(IdWorker.getId()));
            deptMsgSendDto.setBusCode(msgBusCode);
            Map<String, String> map = new HashMap<>();
            map.put("decisionTitle", decisionTitle);
            deptMsgSendDto.setMsgData(JSONObject.toJSONString(map));
            deptMsgSendDto.setTemplateCode(templateCode);
            deptMsgSendDto.setMsgUrl(msgUrl);
            remoteMsgService.sendDeptMsg(deptMsgSendDto).getCheckedData();
        } catch (Exception e) {
            log.error("模板{}发送提醒失败", templateCode, e);
        }
    }

    @Override
    public void calculateTheResult(Long decisionManageId) {
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        for (Decision tMfOwnerDecision : tMfOwnerDecisions) {
            decisionService.calculateTheResult(tMfOwnerDecision.getDecisionId());
        }
        //处理子议题信息
        tMfOwnerDecisions.forEach(x -> {
            x.setDecisionState(DecisionState.ELECTION_END);
            x.setUpdateTime(DateUtils.getNowDate());
            x.setEndUser("schedule");
        });
        decisionMapper.batchUpdateObject(tMfOwnerDecisions);

        DecisionManage entity = new DecisionManage();
        entity.setDecisionManageId(decisionManageId);
        entity.setDecisionState(DecisionState.ELECTION_END);
        entity.setUpdateTime(DateUtils.getNowDate());
        entity.setEndUser("schedule");
        decisionManageMapper.updateDecisionManage(entity);
    }

    @Override
    public void updateDecisionState(Long decisionManageId) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (decisionManage == null) {
            throw new ServiceException("表决不存在");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(decisionManage.getBizState())) {
            return;
        }
        Date nowDate = DateUtils.getNowDate();

        if ((DecisionState.NOT_START.equals(decisionManage.getDecisionState()) || DecisionState.IN_THE_ELECTION.equals(decisionManage.getDecisionState()) || DecisionState.POSTPONE.equals(decisionManage.getDecisionState())) && nowDate.compareTo(decisionManage.getDecisionEndTime()) >= 0) {
            calculateTheResult(decisionManageId);
        } else if (DecisionState.NOT_START.equals(decisionManage.getDecisionState()) && nowDate.compareTo(decisionManage.getDecisionStartTime()) >= 0) {
            List<Decision> decisions = decisionMapper.selectByDecisionManageId(decisionManageId);
            List<Decision> updateDecisionList = decisions.stream().map(x -> {
                Decision decision = new Decision();
                decision.setDecisionId(x.getDecisionId());
                decision.setDecisionStartTime(nowDate);
                decision.setDecisionState(DecisionState.IN_THE_ELECTION);
                decision.setUpdateTime(nowDate);
                return decision;
            }).collect(Collectors.toList());
            DecisionManage updateDecisionManage = new DecisionManage();
            updateDecisionManage.setDecisionManageId(decisionManageId);
            updateDecisionManage.setDecisionStartTime(nowDate);
            updateDecisionManage.setDecisionState(DecisionState.IN_THE_ELECTION);
            updateDecisionManage.setUpdateTime(nowDate);

            decisionMapper.batchUpdateObject(updateDecisionList);
            decisionManageMapper.updateDecisionManage(updateDecisionManage);
        }
    }

    /**
     * 计算饼图数据
     * <p>
     * (从权数范围表拿出总票数，根据投票结果分组（计算出同意票数，不同意票数，弃权票数），根据投票方式算出线上，线下投票数) (从户室范围表里算出总面积，根据投票结果分组（计算出同意面积，不同意面积，弃权面积）)
     *
     * @param decisionId
     */
    @Override
    public DecisionChartVo calculationChart(Long decisionId) {
        if (decisionWeightCalculateVersion.equals("v1")) {
            return calculationChartV1(decisionId);
        } else {
            return appDecisionChartService.getCachedDecisionChart(decisionId);
        }
    }

    public DecisionChartVo calculationChartV1(Long decisionId) {
        //创建饼图数据储存对象
        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setActualTotalVote(0L);
        decisionChartVo.setAgreeNum(0L);
        decisionChartVo.setDisagreeNum(0L);
        decisionChartVo.setWaiverNum(0L);
        decisionChartVo.setNotvoteNum(0L);
        decisionChartVo.setOnlineNum(0L);
        decisionChartVo.setOfflineNum(0L);
        decisionChartVo.setAgreeArea(BigDecimal.ZERO);
        decisionChartVo.setDisagreeArea(BigDecimal.ZERO);
        decisionChartVo.setWaiverArea(BigDecimal.ZERO);
        decisionChartVo.setNotVoteArea(BigDecimal.ZERO);
        //查询出决策主单据
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
        if (decisionManage.getDecisionState().equals(DecisionState.ELECTION_END)) {
            DecisionResult decisionResult = new DecisionResult();
            decisionResult.setDecisionId(decisionId);
            decisionResult.setTheState(DataConstants.TheState.VALID);
            List<DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(
                    decisionResult);
            if (decisionResults != null && decisionResults.size() > 0) {
                DecisionResult decisionResult1 = decisionResults.get(0);
                BeanUtils.copyProperties(decisionResult1, decisionChartVo);
                decisionChartVo.setNotvoteNum(decisionResult1.getNotvoteNum());
                decisionChartVo.setNotVoteArea(decisionResult1.getNotvoteArea());
                decisionChartVo.setTotal(decisionResult1.getTotalHouse());

                decisionChartVo.setTotalWeight(Optional.ofNullable(decisionResult1.getActualTotalVote()).orElse(0L));
                int totalHouseNum = 0;
                if (Objects.nonNull(decisionResult1.getTotalHouse())) {
                    totalHouseNum = decisionResult1.getTotalHouse().intValue();
                }
                decisionChartVo.setTotalHouseNum(totalHouseNum);
                return decisionChartVo;
            }
        }

        decisionChartVo.setVoteEndDate(decisionManage.getDecisionEndTime());

        decisionChartVo.setVoteEndDate(decisionManage.getDecisionEndTime());//设置决策结束时间
        DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
        decisionWeightRange.setDecisionId(decisionId);
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        //查询出权数范围表的数据
        List<DecisionWeightRange> decisionWeightRanges = decisionWeightRangeMapper
                .selectTMfDecisionWeightRangeList(decisionWeightRange);
        if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
            decisionChartVo.setActualTotalVote(Long.valueOf(decisionWeightRanges.size()));
            decisionChartVo.setTotalWeight(decisionChartVo.getActualTotalVote());
            //筛选投票结果(同意)
            List<DecisionWeightRange> WeightAgree = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.AGREE)).collect(Collectors.toList());
            //筛选投票结果(不同意)
            List<DecisionWeightRange> WeightDisAgree = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.DISAGREE)).collect(Collectors.toList());
            //筛选投票结果(弃权)
            List<DecisionWeightRange> WeightWaiver = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.WAIVER)).collect(Collectors.toList());
            decisionChartVo.setAgreeNum(Long.valueOf(WeightAgree.size()));
            decisionChartVo.setDisagreeNum(Long.valueOf(WeightDisAgree.size()));
            decisionChartVo.setWaiverNum(Long.valueOf(WeightWaiver.size()));

            //筛选户室投票结果(线上)
            List<DecisionWeightRange> onLine = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.ON_LINE)).collect(Collectors.toList());
            //筛选户室投票结果(线下)
            List<DecisionWeightRange> offLine = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.OFF_LINE)).collect(Collectors.toList());

            decisionChartVo.setOnlineNum(Long.valueOf(onLine.size()));
            decisionChartVo.setOfflineNum(Long.valueOf(offLine.size()));
        }
        //查询表决户室范围
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        decisionRange.setTheState(DataConstants.TheState.VALID);
        List<DecisionRange> decisionRangeList = decisionRangeMapper
                .selectTMfDecisionRangeList(decisionRange);
        if (decisionRangeList != null && decisionRangeList.size() > 0) {
            //总面积
            BigDecimal sumArea = decisionRangeList.stream().map(item -> Optional.ofNullable(item.getActualarea()).orElse(BigDecimal.ZERO))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            decisionChartVo.setTotalAreaAll(sumArea);
            decisionChartVo.setTotalArea(sumArea);
            decisionChartVo.setTotal(Long.valueOf(decisionRangeList.size()));
            decisionChartVo.setTotalHouseNum(decisionRangeList.size());
            //筛选户室投票结果(同意)
            List<DecisionRange> rangeAgree = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.AGREE)).collect(Collectors.toList());
            //筛选户室投票结果(不同意)
            List<DecisionRange> rangeDisAgree = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.DISAGREE)).collect(Collectors.toList());
            //筛选户室投票结果(弃权)
            List<DecisionRange> rangeWaiver = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteResult(), DecisionConstant.WAIVER)).collect(Collectors.toList());

            //筛选户室投票状态（已投票）
            List<DecisionRange> rangeVote = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.HAVE_TO_VOTE)).collect(Collectors.toList());

            //筛选户室投票状态（未投票）
            List<DecisionRange> rangeNotVote = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.DID_NOT_VOTE)).collect(Collectors.toList());

            //筛选户室投票状态（已送达）
            List<DecisionRange> rangeSentVote = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.HAVE_BEEN_SENT))
                    .collect(Collectors.toList());
            decisionChartVo.setVoteHouseNum(rangeVote.size());//已投票
            decisionChartVo.setNotVoteHouseNum(rangeNotVote.size());//未投票
            decisionChartVo.setDeliveredNotvoteHouseNum(rangeSentVote.size());//已送达
            decisionChartVo.setHaveSentHouseNum(rangeSentVote.size());//已送达

            //同意面积
            BigDecimal agreeArea = rangeAgree.stream().map(DecisionRange::getActualarea)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            //不同意面积
            BigDecimal disAgreeArea = rangeDisAgree.stream().map(DecisionRange::getActualarea)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            //弃权面积
            BigDecimal waiverArea = rangeWaiver.stream().map(DecisionRange::getActualarea)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            decisionChartVo.setAgreeArea(agreeArea);
            decisionChartVo.setDisagreeArea(disAgreeArea);
            decisionChartVo.setWaiverArea(waiverArea);
            decisionChartVo.setNotvoteNum(
                    decisionChartVo.getActualTotalVote() - decisionChartVo.getAgreeNum() - decisionChartVo.getDisagreeNum()
                            - decisionChartVo.getWaiverNum());
            decisionChartVo.setNotVoteArea(
                    decisionChartVo.getTotalAreaAll().subtract(decisionChartVo.getAgreeArea())
                            .subtract(decisionChartVo.getDisagreeArea()).subtract(decisionChartVo.getWaiverArea()));
        }
        return decisionChartVo;
    }

    /**
     * 计算出业主决策结果
     *
     * @param decisionId
     * @return
     */
    @Override
    public DecisionChartVo ownerCalculationChart(Long decisionId) {
        if (decisionWeightCalculateVersion.equals("v1")) {
            return ownerCalculationChartV1(decisionId);
        } else {
            return appDecisionChartService.getCachedDecisionChart(decisionId);
        }
    }

    public DecisionChartVo ownerCalculationChartV1(Long decisionId) {
        //创建饼图数据储存对象
        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setActualTotalVote(0L);
        decisionChartVo.setAgreeNum(0L);
        decisionChartVo.setDisagreeNum(0L);
        decisionChartVo.setWaiverNum(0L);
        decisionChartVo.setNotvoteNum(0L);
        decisionChartVo.setOnlineNum(0L);
        decisionChartVo.setOfflineNum(0L);
        decisionChartVo.setAgreeArea(BigDecimal.ZERO);
        decisionChartVo.setDisagreeArea(BigDecimal.ZERO);
        decisionChartVo.setWaiverArea(BigDecimal.ZERO);
        decisionChartVo.setNotVoteArea(BigDecimal.ZERO);
        //查询出决策主单据
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);
        //查询出选项数据
        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setDecisionId(decisionId);
        decisionOption.setTheState(DataConstants.TheState.VALID);

        List<DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOption);

        decisionChartVo.setVoteEndDate(decisionManage.getDecisionEndTime());

        decisionChartVo.setVoteEndDate(decisionManage.getDecisionEndTime());//设置决策结束时间

        // 结束后取结果表数据 230213
        boolean boo = false;

        List<DecisionWeightRange> decisionWeightRanges = new ArrayList<>();

        List<DecisionRange> decisionRangeList = new ArrayList<>();
        if (decisionManage.getDecisionState().equals(DecisionState.ELECTION_END)) {
            DecisionResult decisionResult = new DecisionResult();
            decisionResult.setDecisionId(decisionId);
            decisionResult.setTheState(DataConstants.TheState.VALID);
            List<DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(
                    decisionResult);
            if (decisionResults != null && decisionResults.size() > 0) {
                DecisionResult decisionResult1 = decisionResults.get(0);
                BeanUtils.copyProperties(decisionResult1, decisionChartVo);
                decisionChartVo.setNotvoteNum(decisionResult1.getNotvoteNum());
                decisionChartVo.setNotVoteArea(decisionResult1.getNotvoteArea());
                decisionChartVo.setTotal(decisionResult1.getTotalHouse());

                decisionChartVo.setVote(Optional.ofNullable(decisionChartVo.getActualTotalVote()).orElse(0L) - Optional
                        .ofNullable(decisionChartVo.getNotvoteNum()).orElse(0L));
                decisionChartVo.setVoteArea(
                        Optional.ofNullable(decisionChartVo.getTotalAreaAll()).orElse(BigDecimal.ZERO).subtract(
                                Optional.ofNullable(decisionChartVo.getNotVoteArea()).orElse(BigDecimal.ZERO)));
                boo = true;
            }
        } else {
            DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
            decisionWeightRange.setDecisionId(decisionId);
            decisionWeightRange.setTheState(DataConstants.TheState.VALID);
            //查询出权数范围表的数据
            decisionWeightRanges = decisionWeightRangeMapper
                    .selectTMfDecisionWeightRangeList(decisionWeightRange);
            if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
                decisionChartVo.setActualTotalVote(Long.valueOf(decisionWeightRanges.size()));
                //筛选户室投票结果(线上)
                List<DecisionWeightRange> onLine = decisionWeightRanges.stream()
                        .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.ON_LINE)).collect(Collectors.toList());
                //筛选户室投票结果(线下)
                List<DecisionWeightRange> offLine = decisionWeightRanges.stream()
                        .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.OFF_LINE)).collect(Collectors.toList());

                decisionChartVo.setOnlineNum(Long.valueOf(onLine.size()));
                decisionChartVo.setOfflineNum(Long.valueOf(offLine.size()));
                //计算出未投票票数
                List<DecisionWeightRange> collect = decisionWeightRanges.stream()
                        .filter(x -> x.getVoteResult() != null)
                        .collect(Collectors.toList());
                decisionChartVo.setNotvoteNum(Long.valueOf(decisionWeightRanges.size() - collect.size()));

                decisionChartVo.setVote(decisionChartVo.getActualTotalVote() - decisionChartVo.getNotvoteNum());
            }
            //查询表决户室范围
            DecisionRange decisionRange = new DecisionRange();
            decisionRange.setDecisionId(decisionId);
            decisionRange.setTheState(DataConstants.TheState.VALID);
            decisionRangeList = decisionRangeMapper
                    .selectTMfDecisionRangeList(decisionRange);
            if (decisionRangeList != null && decisionRangeList.size() > 0) {
                //总面积
                BigDecimal sumArea = decisionRangeList.stream().map(DecisionRange::getActualarea)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                decisionChartVo.setTotalAreaAll(sumArea);
                decisionChartVo.setTotal(Long.valueOf(decisionRangeList.size()));
                //计算出未投票面积
                List<DecisionRange> collect = decisionRangeList.stream().filter(x -> x.getVoteResult() != null)
                        .collect(Collectors.toList());
                BigDecimal voteArea = collect.stream().map(DecisionRange::getActualarea)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                decisionChartVo.setNotVoteArea(sumArea.subtract(voteArea));
                decisionChartVo.setVoteArea(voteArea);
                //筛选户室投票状态（已投票）
                List<DecisionRange> rangeVote = decisionRangeList.stream()
                        .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.HAVE_TO_VOTE))
                        .collect(Collectors.toList());
                //筛选户室投票状态（未投票）
                List<DecisionRange> rangeNotVote = decisionRangeList.stream()
                        .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.DID_NOT_VOTE))
                        .collect(Collectors.toList());

                //筛选户室投票状态（已送达）
                List<DecisionRange> rangeSentVote = decisionRangeList.stream()
                        .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.HAVE_BEEN_SENT))
                        .collect(Collectors.toList());
                decisionChartVo.setVoteHouseNum(rangeVote.size());//已投票
                decisionChartVo.setNotVoteHouseNum(rangeNotVote.size());//未投票
                decisionChartVo.setDeliveredNotvoteHouseNum(rangeSentVote.size());//已送达
                decisionChartVo.setHaveSentHouseNum(rangeSentVote.size());//已送达
            }
        }

        // 选项占比计算
        tMfOptionsRatioCom(decisionOptions, decisionChartVo, decisionWeightRanges, decisionRangeList, boo);

        DecisionOptionGroup decisionOptionGroup = new DecisionOptionGroup();
        decisionOptionGroup.setDecisionId(decisionId);
        decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
        List<DecisionOptionGroup> decisionOptionGroups = decisionOptionGroupMapper.selectTMfOptionGroupList(decisionOptionGroup);
        for (DecisionOptionGroup mfOptionGroup : decisionOptionGroups) {
            List<DecisionOption> list = new ArrayList<>();
            for (DecisionOption mfOption : decisionOptions) {
                if (mfOptionGroup.getDecisionOptionGroupId().equals(mfOption.getDecisionOptionGroupId())) {
                    list.add(mfOption);
                }
            }
            mfOptionGroup.setDecisionOptionApplyList(list);
            mfOptionGroup.setTotalOptionNum(list.size());
            //查询决策主表，返回最大选项和最小选项数
            mfOptionGroup.setMixOptionNum(Math.toIntExact(mfOptionGroup.getOptionNum()));
        }
        decisionChartVo.setDecisionOptionGroupList(decisionOptionGroups);
//        // 过滤掉弃权
//        List<DecisionOption> options = decisionOptions.stream()
//                .filter(i -> !DecisionConstant.WAIVER.equals(i.getDecisionOptionName()))
//                .collect(Collectors.toList());
        decisionChartVo.setDecisionOptionList(decisionOptions);
        return decisionChartVo;
    }


    /**
     * 初始化参与权利人
     *
     * @param detail
     */
    public void initializePlayer(DecisionManage detail, List<Long> houseChangeList) throws Exception {
        long startTime = System.currentTimeMillis();
        Long decisionId = detail.getDecisionManageId();
        //查询表决户室范围
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        decisionRange.setTheState(DataConstants.TheState.VALID);

        if (houseChangeList != null && !houseChangeList.isEmpty()) {
            decisionRange.setRoomIdList(houseChangeList);
        }
        List<DecisionRange> decisionRangeList = decisionRangeMapper
                .selectDecRangeRoomIdList(decisionRange);
        long firstSearchEnd = System.currentTimeMillis();
        log.info("初始化权利人,decisionId: {} firstSearchCost: {},decisionRangeList= {}", decisionId, firstSearchEnd - startTime, decisionRangeList.size());
        if (decisionRangeList != null && !decisionRangeList.isEmpty()) {
            List<Long> houseIds = decisionRangeList.stream().map(DecisionRange::getHouseId)
                    .collect(Collectors.toList());

            Map<Long, Long> longListMap = decisionRangeList.stream()
                    .collect(Collectors.toMap(DecisionRange::getHouseId, DecisionRange::getDecisionRangeId, (e1, e2) -> e1));
            if (!houseIds.isEmpty()) {
                HouseObligeeQuery houseObligeeQuery = new HouseObligeeQuery();
                houseObligeeQuery.setHouseIds(houseIds);
                JsonResult<List<HouseObligeeVo>> jsonResult = houseObligeeService.queryByHouseIds(houseObligeeQuery);
                List<HouseObligeeVo> tMfHouseObligees = jsonResult.getCheckedData();
                if (tMfHouseObligees != null && !tMfHouseObligees.isEmpty()) {
                    List<DecisionPlayer> decisionPlayerList = new ArrayList<>();
                    Iterator<HouseObligeeVo> iterator = tMfHouseObligees.iterator();
                    while (iterator.hasNext()) {
                        HouseObligeeVo mfHouseObligee = iterator.next();

                        Long houseId = mfHouseObligee.getHouseId();
                        DecisionPlayer decisionPlayer = new DecisionPlayer();

                        decisionPlayer.setDecisionRangeId(longListMap.get(houseId));
                        decisionPlayer.setDecisionPlayerName(mfHouseObligee.getObligeeName());
                        decisionPlayer.setIdNumber(mfHouseObligee.getObligeeIdNumber());
                        decisionPlayer.setPhone(mfHouseObligee.getPhone());
                        decisionPlayer.setTheState(DataConstants.TheState.VALID);

                        decisionPlayer.setCreateTime(DateUtils.getNowDate());
                        decisionPlayer.setDecisionId(decisionId);
                        decisionPlayerList.add(decisionPlayer);

                        iterator.remove();
                    }

                    try {
                        sqlSessionUtil.batchSave(decisionPlayerList, DecisionPlayerMapper.class.getName(),
                                "batchInsertObject");
                    } catch (Exception e) {
                        log.error("异常：", e);
                        throw new ServiceException("异常：" + e);
                    }

                    decisionPlayerList = null;
                    tMfHouseObligees = null;
                }
            }
            houseIds = null;

        }
        decisionRangeList = null;

        long beforeInRange = System.currentTimeMillis();
        log.info("初始化权利人,批量新增决策参与人耗时:{}", beforeInRange - firstSearchEnd);
    }

    /**
     * 撤销
     *
     * @param decisionManage
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult repeal(DecisionManage decisionManage) {
        String repealReason = decisionManage.getRepealReason();
        if (repealReason == null) {
            throw new ServiceException("撤销说明不能为空");
        }
        Long decisionManageId = decisionManage.getDecisionManageId();
        DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (null == tMfOwnerDecisionManage) {
            throw new ServiceException("决策单据不存在");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecisionManage.getBizState())) {
            throw new ServiceException("决策单据未备案，无法执行撤销操作！");
        }
        if (!DecisionState.NOT_START.equals(tMfOwnerDecisionManage.getDecisionState())) {
            throw new ServiceException("只能对未开始的决策执行撤销操作！");
        }
        //先更新子议题信息
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        tMfOwnerDecisions.forEach(x -> {
            x.setDecisionState(DecisionState.REPEAL);
            x.setRepealReason(repealReason);
            x.setRepealDate(DateUtils.getNowDate());
            x.setRepealUser(SecurityUtils.getUsername());
            x.setUpdateTime(DateUtils.getNowDate());
            x.setUpdateUser(SecurityUtils.getUsername());
        });
        decisionMapper.batchUpdateObject(tMfOwnerDecisions);
        decisionManage.setRepealDate(DateUtils.getNowDate());
        decisionManage.setRepealUser(SecurityUtils.getUsername());
        decisionManage.setUpdateTime(DateUtils.getNowDate());
        decisionManage.setUpdateUser(SecurityUtils.getUsername());
        decisionManage.setDecisionState(DecisionState.REPEAL);
        decisionManageMapper.updateDecisionManage(decisionManage);
        return JsonResult.success();
    }


    /**
     * 延期
     *
     * @param decisionManage
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult postpone(DecisionManage decisionManage) {
        String postponeReason = decisionManage.getPostponeReason();
        if (postponeReason == null) {
            throw new ServiceException("延期说明不能为空");
        }
        Long decisionManageId = decisionManage.getDecisionManageId();
        DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (null == tMfOwnerDecisionManage) {
            throw new ServiceException("表决单据不存在！");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(tMfOwnerDecisionManage.getBizState())) {
            throw new ServiceException("无法对非备案状态单据进行延期！");
        }
        if (DecisionState.REPEAL.equals(tMfOwnerDecisionManage.getDecisionState())) {
            throw new ServiceException("表决已撤销，无法进行延期操作！");
        }
        if (StrUtil.isNotBlank(tMfOwnerDecisionManage.getResult())) {
            throw new ServiceException("表决结果已维护，无法进行延期操作！");
        }
        //先更新子议题信息
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        tMfOwnerDecisions.forEach(x -> {
//            x.setDecisionState(DecisionState.POSTPONE);
            x.setDecisionEndTime(decisionManage.getPostponeDate());
            x.setPostponeReason(postponeReason);
            x.setPostponeUser(SecurityUtils.getUsername());
            x.setPostponeDate(DateUtils.getNowDate());
            x.setUpdateTime(DateUtils.getNowDate());
            x.setUpdateUser(SecurityUtils.getUsername());
        });
        decisionMapper.batchUpdateObject(tMfOwnerDecisions);
        decisionManage.setDecisionEndTime(decisionManage.getPostponeDate());
        decisionManage.setPostponeDate(DateUtils.getNowDate());
        decisionManage.setPostponeUser(SecurityUtils.getUsername());
        decisionManage.setUpdateTime(DateUtils.getNowDate());
        decisionManage.setUpdateUser(SecurityUtils.getUsername());
//        decisionManage.setDecisionState(DecisionState.POSTPONE);
        decisionManageMapper.updateDecisionManage(decisionManage);
        return JsonResult.success();
    }

    /**
     * 提前开始表决
     *
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult inAdvanceStart(DecisionManage decisionManage) {
        Long decisionManageId = decisionManage.getDecisionManageId();
        DecisionManage decisionManage1 = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (decisionManage1 == null || !DataConstants.TheState.VALID.equals(decisionManage1.getTheState())) {
            throw new ServiceException("找不到决策管理记录！");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(decisionManage1.getBizState())) {
            throw new ServiceException("决策单据尚未完成备案，无法启动表决！");
        }
        if (DecisionState.REPEAL.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("表决已撤销，无法启动表决！");
        }
        if (DecisionState.POSTPONE.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("正在表决中，无法启动表决！");
        }
        if (DecisionState.IN_THE_ELECTION.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("正在表决中，无法启动表决！");
        }
        if (DecisionState.ELECTION_END.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("表决已完成，无法启动表决！");
        }

        startDecision(decisionManageId);

        return JsonResult.success();
    }

    @Override
    public int startDecision(Long decisionManageId) {
        //设置子议题状态
        List<Decision> tmfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        tmfOwnerDecisions.forEach(x -> {
            x.setDecisionState(DecisionState.IN_THE_ELECTION);
            x.setDecisionStartTime(DateUtils.getNowDate());
            x.setUpdateTime(DateUtils.getNowDate());
        });
        decisionMapper.batchUpdateObject(tmfOwnerDecisions);

        DecisionManage tMfOwnerDecisionManage = new DecisionManage();
        tMfOwnerDecisionManage.setDecisionManageId(decisionManageId);
        tMfOwnerDecisionManage.setDecisionStartTime(DateUtils.getNowDate());
        tMfOwnerDecisionManage.setDecisionState(DecisionState.IN_THE_ELECTION);
        tMfOwnerDecisionManage.setUpdateTime(DateUtils.getNowDate());
        int result = decisionManageMapper.updateDecisionManage(tMfOwnerDecisionManage);
        decisionRangeMapper.updateDidNotVoteByDecisionManageId(decisionManageId);
        if (CollUtil.isNotEmpty(tmfOwnerDecisions)) {
            decisionRangeMapper.updateDidNotVoteByDecisionIds(tmfOwnerDecisions.stream().map(Decision::getDecisionId).collect(Collectors.toList()));
        }
        return result;
    }

    /**
     * 提前结束表决
     *
     * @param decisionManage
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult inAdvanceEnd(DecisionManage decisionManage) {
        String endReason = decisionManage.getEndReason();
        if (endReason == null) {
            return JsonResult.fail("提前结束说明不能为空");
        }
        Long decisionManageId = decisionManage.getDecisionManageId();
        DecisionManage decisionManage1 = decisionManageMapper
                .selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (!FlowableConstants.BizState.FINISHED.equals(decisionManage1.getBizState())) {
            throw new ServiceException("无法对非备案状态单据进行该操作！");
        }
        if (DecisionState.REPEAL.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("表决已撤销， 无法操作！");
        }
        if (DecisionState.ELECTION_END.equals(decisionManage1.getDecisionState())) {
            throw new ServiceException("表决已完成， 无法操作！");
        }

        //处理子议题信息
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        Date nowDate = DateUtils.getNowDate();
        tMfOwnerDecisions.forEach(x -> {
            appDecisionChartService.computeTheResult(x.getDecisionId(), SecurityUtils.getUsername());
        });
        List<Decision> updateDecisionList = tMfOwnerDecisions.stream().map(x -> {
            Decision decision = new Decision();
            decision.setDecisionId(x.getDecisionId());
            decision.setDecisionState(DecisionState.ELECTION_END);
            decision.setDecisionEndTime(nowDate);
            decision.setEndReason(endReason);
            decision.setEndUser(SecurityUtils.getUsername());
            decision.setUpdateTime(nowDate);
            decision.setUpdateUser(SecurityUtils.getUsername());
            return decision;
        }).collect(Collectors.toList());
        decisionMapper.batchUpdateObject(updateDecisionList);
        decisionManage.setDecisionState(DecisionState.ELECTION_END);
        decisionManage.setEndUser(SecurityUtils.getUsername());
        decisionManage.setUpdateTime(nowDate);
        decisionManage.setUpdateUser(SecurityUtils.getUsername());
        decisionManage.setDecisionEndTime(nowDate);
        decisionManageMapper.updateDecisionManage(decisionManage);
        return JsonResult.success();
    }

    /**
     * 维护表决结果
     *
     * @param decisionManage 表决结果请求体
     * @return 结果
     */
    @GlobalTransactional(rollbackFor = Exception.class)
    @Override
    public JsonResult maintainResult(DecisionManage decisionManage) {
        String endReason = decisionManage.getResult();
        if (endReason == null) {
            return JsonResult.fail("表决结果不能为空");
        }
        Long decisionManageId = decisionManage.getDecisionManageId();
        DecisionManage previous = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionManageId);
        if (ObjectUtil.isNull(previous)) {
            throw new ServiceException("非法决策ID，表决不存在");
        }
        if (DecisionState.REPEAL.equals(previous.getDecisionState())) {
            throw new ServiceException("表决已经撤销，无法维护表决结果");
        }
        if (!DecisionState.ELECTION_END.equals(previous.getDecisionState())) {
            throw new ServiceException("表决尚未结束，无法维护表决结果");
        }
        //处理子议题信息
        List<Decision> tMfOwnerDecisions = decisionMapper.selectByDecisionManageId(decisionManageId);
        for (Decision tMfOwnerDecision : tMfOwnerDecisions) {
            List<DecisionResult> tMfDecisionResults = selectTMfDecisionResultList(tMfOwnerDecision.getDecisionId());
            if (CollUtil.isEmpty(tMfDecisionResults)) {
                throw new ServiceException("表决结果不存在");
            }
            tMfOwnerDecision.setResult(decisionManage.getResult());
            tMfOwnerDecision.setResultUserName(decisionManage.getResultUserName());
            tMfOwnerDecision.setResultExplain(decisionManage.getResultExplain());
            tMfOwnerDecision.setResultTime(decisionManage.getResultTime());
            tMfOwnerDecision.setUpdateTime(DateUtils.getNowDate());
            tMfOwnerDecision.setUpdateUser(SecurityUtils.getUsername());
        }
        decisionMapper.batchUpdateObject(tMfOwnerDecisions);

        decisionManage.setUpdateTime(DateUtils.getNowDate());
        decisionManage.setUpdateUser(SecurityUtils.getUsername());
        decisionManage.setDecisionState(null);
        decisionManage.setDecisionEndTime(null);
        decisionManage.setDecisionStartTime(null);
        decisionManage.setDecisionType(null);
        decisionManageMapper.updateDecisionManage(decisionManage);

        //结果维护发送提醒
        log.info("表决维护结果发送消息");
        sendDeptMsg(previous.getDecisionTitle(), previous.getComplexId(),
                msgTemplateProperties.getDecisonResult(),
                previous, "result");
        return JsonResult.success();
    }

    private Publicity getPublicityByElevatorApply(ElevatorApplyVO checkedData) {
        Publicity publicity = new Publicity();
        publicity.setComplexId(checkedData.getComplexId());
        publicity.setComplexName(checkedData.getComplexName());
        publicity.setRelBusinessId(checkedData.getElevatorApplyId());
        publicity.setRelBusinessCode(checkedData.getElevatorApplyNo());
        String business = RelBusinessTypeConstant.ELEVATOR_APPLY.getMessage();
        String topic = checkedData.getComplexName() + "小区" + business + "表决通过公示";
        publicity.setPublicityTopic(topic);
        publicity.setPublicityWay("发送公示通知");
        publicity.setPublicityDays(7L);
        publicity.setPublicityBeginDate(new Date());
        publicity.setPublicityEndDate(DateUtils.offsetDay(new Date(), 7));
        publicity.setPublicityConclusion(PublicityConclusion.PASS);
        publicity.setPublicityType(PublicityCallBackBeanType.getByMessage(business).getType());
        String publicityConsultant = checkedData.getComplexName() + business;
        publicity.setPublicityConsultant(publicityConsultant);
        return publicity;
    }

    private Publicity getPublicityByOwnerCommitteeElection(OwnerCommitteeElection ownerCommitteeElection) {
        Publicity publicity = new Publicity();
        publicity.setComplexId(ownerCommitteeElection.getComplexId());
        publicity.setComplexName(ownerCommitteeElection.getComplexName());
        publicity.setRelBusinessId(ownerCommitteeElection.getCommitteeElectionId());
        publicity.setRelBusinessCode(ownerCommitteeElection.getCommitteeElectionCode());
        String business = RelBusinessTypeConstant.OWNERS.getMessage();
        String topic = ownerCommitteeElection.getComplexName() + "小区" + business + "表决通过公示";
        publicity.setPublicityTopic(topic);
        publicity.setPublicityWay("发送公示通知");
        publicity.setPublicityDays(7L);
        publicity.setPublicityBeginDate(new Date());
        publicity.setPublicityEndDate(DateUtils.offsetDay(new Date(), 7));
        publicity.setPublicityConclusion(PublicityConclusion.PASS);
        publicity.setPublicityType(PublicityCallBackBeanType.getByMessage(business).getType());
        String publicityConsultant = ownerCommitteeElection.getComplexName() + "业委会选举";
        publicity.setPublicityConsultant(publicityConsultant);
        return publicity;
    }

    private Publicity getPublicityByRegulation(Regulation regulation) {
        Publicity publicity = new Publicity();
        publicity.setComplexId(regulation.getComplexId());
        publicity.setComplexName(regulation.getComplexName());
        publicity.setRelBusinessId(regulation.getRegulationId());
        publicity.setRelBusinessCode(regulation.getPreparatoryApplyCode());
        String business = RegulationTypeConstant.getByValue(regulation.getRegulationType()).getMessage()
                + VersionTypeConstant.getByValue(regulation.getVersionType()).getMessage();
        String topic = regulation.getComplexName() + "小区" + business + "表决通过公示";
        publicity.setPublicityTopic(topic);
        publicity.setPublicityWay("发送公示通知");
        publicity.setPublicityDays(7L);
        publicity.setPublicityBeginDate(new Date());
        publicity.setPublicityEndDate(DateUtils.offsetDay(new Date(), 7));
        publicity.setPublicityConclusion(PublicityConclusion.PASS);
        publicity.setPublicityType(PublicityCallBackBeanType.getByMessage(business).getType());
        String publicityConsultant = regulation.getComplexName() + "小区筹备组";
        publicity.setPublicityConsultant(publicityConsultant);
        return publicity;
    }

    private SysMsgDto getMsgByPublicity(Publicity publicity, String content, Long complexId) {
        SysMsgDto msg = new SysMsgDto();
        msg.setMsgType("1");
        msg.setDisplayLocation("1");
        msg.setMsgTitle(publicity.getPublicityTopic());
        if (StringUtils.isBlank(content)) {
            content = publicity.getPublicityTopic();
        }
        msg.setMsgContent(content);
        msg.setPublishTime(publicity.getPublicityBeginDate());
        msg.setEffectiveTime(publicity.getPublicityEndDate());
        msg.setPublishUnit(publicity.getPublicityConsultant());
        msg.setUseRange("1");
        msg.setRangeType("1");
        JsonResult<ComplexDto> complex = complexService.getById(complexId);
        msg.setRangeList(Collections.singletonList(complex.getCheckedData().getDeptId()));
        msg.setPublishState(PublishState.PUBLISH);
        return msg;
    }

    public synchronized Long serialNumber(String key) {

        Boolean hsaKey = redisTemplate.hasKey(key);
        if (hsaKey) {
            return redisTemplate.opsForValue().increment(key);
        } else {
            long i = decisionManageMapper.selectSerialNumber();

            redisTemplate.opsForValue().set(key, i);
            return Long.valueOf(i);
        }
    }

    /**
     * 排序表决结果查看
     *
     * @param decisionManage
     * @return
     */
    @Override
    public DecisionChartVo calculationChartSort(DecisionManage decisionManage) {
        Long decisionId = decisionManage.getDecisionManageId();//业主决策ID

        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setActualTotalVote(0L);
        decisionChartVo.setAgreeNum(0L);
        decisionChartVo.setDisagreeNum(0L);
        decisionChartVo.setWaiverNum(0L);
        decisionChartVo.setNotvoteNum(0L);
        decisionChartVo.setOnlineNum(0L);
        decisionChartVo.setOfflineNum(0L);
        decisionChartVo.setAgreeArea(BigDecimal.ZERO);
        decisionChartVo.setDisagreeArea(BigDecimal.ZERO);
        decisionChartVo.setWaiverArea(BigDecimal.ZERO);
        decisionChartVo.setNotVoteArea(BigDecimal.ZERO);
        //查询出决策主单据
        DecisionManage previous = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);

        decisionChartVo.setVoteEndDate(previous.getDecisionEndTime());
        decisionChartVo.setVoteEndDate(previous.getDecisionEndTime());//设置决策结束时间
        DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
        decisionWeightRange.setDecisionId(decisionId);
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        //查询出权数范围表的数据
        List<DecisionWeightRange> decisionWeightRanges = decisionWeightRangeMapper
                .selectTMfDecisionWeightRangeList(decisionWeightRange);
        if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
            decisionChartVo.setActualTotalVote(Long.valueOf(decisionWeightRanges.size()));
            decisionChartVo.setTotalWeight(decisionChartVo.getActualTotalVote());
            //筛选户室投票结果(线上)
            List<DecisionWeightRange> onLine = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.ON_LINE)).collect(Collectors.toList());
            //筛选户室投票结果(线下)
            List<DecisionWeightRange> offLine = decisionWeightRanges.stream()
                    .filter(x -> Objects.equals(x.getVoteMethod(), DecisionConstant.OFF_LINE)).collect(Collectors.toList());

            decisionChartVo.setOnlineNum(Long.valueOf(onLine.size()));
            decisionChartVo.setOfflineNum(Long.valueOf(offLine.size()));
            //计算出未投票票数
            List<DecisionWeightRange> collect = decisionWeightRanges.stream()
                    .filter(x -> x.getVoteResult() != null)
                    .collect(Collectors.toList());
            decisionChartVo.setNotvoteNum(Long.valueOf(decisionWeightRanges.size() - collect.size()));

            decisionChartVo.setVote(decisionChartVo.getActualTotalVote() - decisionChartVo.getNotvoteNum());
        }
        //查询表决户室范围
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        decisionRange.setTheState(DataConstants.TheState.VALID);
        List<DecisionRange> decisionRangeList = decisionRangeMapper
                .selectTMfDecisionRangeList(decisionRange);
        if (decisionRangeList != null && decisionRangeList.size() > 0) {
            //总面积
            BigDecimal sumArea = decisionRangeList.stream().map(DecisionRange::getActualarea)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            decisionChartVo.setTotalAreaAll(sumArea);
            decisionChartVo.setTotal(Long.valueOf(decisionRangeList.size()));
            //计算出未投票面积
            List<DecisionRange> collect = decisionRangeList.stream().filter(x -> x.getVoteResult() != null)
                    .collect(Collectors.toList());
            BigDecimal voteArea = collect.stream().map(DecisionRange::getActualarea)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            decisionChartVo.setNotVoteArea(sumArea.subtract(voteArea));
            decisionChartVo.setVoteArea(voteArea);

            //筛选户室投票状态（已投票）
            List<DecisionRange> rangeVote = decisionRangeList.stream()
                    .filter(x -> Objects.equals(x.getVoteState(), DecisionConstant.HAVE_TO_VOTE)).collect(Collectors.toList());
            decisionChartVo.setVoteHouseNum(rangeVote.size());//已投票
        }

        //投票记录
        List<Long> decisionResponseIds = decisionWeightRanges.stream().filter(e -> e.getDecisionResponseId() != null)
                .map(DecisionWeightRange::getDecisionResponseId).collect(Collectors.toList());
        if (CollUtil.isEmpty(decisionResponseIds)) {
            decisionChartVo.setDecisionOptionList(new ArrayList<>());
            return decisionChartVo;
        }
        Map<Long, String> responseRangeMap = decisionWeightRanges.stream()
                .filter(e -> e.getDecisionResponseId() != null)
                .collect(Collectors.toMap(DecisionWeightRange::getDecisionResponseId, DecisionWeightRange::getDecisionRangeIds));
        //查出所有投票记录下选择的选项
        DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
        decisionOptionResponse.setDecisionResponseIds(decisionResponseIds);
        List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper.selectTMfOptionDecisionList(
                decisionOptionResponse);

        //查询出选项数据
        DecisionOption tMfOption = new DecisionOption();
        tMfOption.setDecisionId(decisionId);
        tMfOption.setTheState(DataConstants.TheState.VALID);
        List<DecisionOption> tMfOptions = decisionOptionMapper.selectTMfOptionList(tMfOption);
        decisionChartVo.setDecisionOptionList(tMfOptions);
        // 权重
        List<DecisionSortWeight> sortWeightList = new ArrayList<>();
        decisionChartVo.setDecisionSortWeightList(sortWeightList);

        if (CollUtil.isEmpty(decisionOptionResponses)) {
            return decisionChartVo;
        }

        //查出排序权重得出每个选项的全部分值
        DecisionSortWeight decisionSortWeight = new DecisionSortWeight();
        decisionSortWeight.setDecisionId(decisionId);
        decisionSortWeight.setTheState(DataConstants.TheState.VALID);
        List<DecisionSortWeight> decisionSortWeights = decisionSortWeightMapper.selectTMfSortWeightList(decisionSortWeight);
        Map<Long, Map<String, List<DecisionOptionResponse>>> optionSortWeightMap = decisionOptionResponses
                .stream()
                .filter(i -> StrUtil.isNotBlank(i.getScore()))
                .collect(Collectors.groupingBy(DecisionOptionResponse::getDecisionOptionId,
                        Collectors.groupingBy(DecisionOptionResponse::getScore)));
        if (decisionSortWeights != null && decisionSortWeights.size() > 0) {
            Map<String, List<DecisionOptionResponse>> sortWeightMap = null;
            for (DecisionOption mfOption : tMfOptions) {
                BigDecimal areaSocre = BigDecimal.ZERO;
                Long weightSocre = 0L;
                sortWeightMap = optionSortWeightMap.get(mfOption.getDecisionOptionId());
                for (DecisionSortWeight mfSortWeight : decisionSortWeights) {
                    DecisionSortWeight optionWeight = BeanUtil.copyProperties(mfSortWeight, DecisionSortWeight.class);
                    sortWeightList.add(optionWeight);
                    if (CollUtil.isEmpty(sortWeightMap)) {
                        optionWeight.setScoreNum(0L);
                        optionWeight.setScoreArea(BigDecimal.ZERO);
                        continue;
                    }
                    Integer score = mfSortWeight.getScore();
                    //筛选出选项下每个分数的票数
                    List<DecisionOptionResponse> collect = sortWeightMap.get(String.valueOf(score));
                    mfSortWeight.setScoreNum(0L);
                    mfSortWeight.setScoreArea(BigDecimal.ZERO);
                    if (collect != null) {
                        mfSortWeight.setScoreNum(Long.valueOf(collect.size()));
                        List<Long> decisionRecordIdList = collect.stream().map(DecisionOptionResponse::getDecisionResponseId)
                                .collect(Collectors.toList());
                        List<Long> rangeIds = decisionRecordIdList.stream()
                                .map(i -> responseRangeMap.get(i))
                                .filter(Objects::nonNull)
                                .map(i -> StrUtil.split(i, ","))
                                .flatMap(Collection::stream)
                                .filter(Objects::nonNull)
                                .map(i -> Long.valueOf(i))
                                .collect(Collectors.toList());
                        if (CollUtil.isNotEmpty(rangeIds)) {
                            DecisionRange tMfDecisionRangeVo = new DecisionRange();
                            tMfDecisionRangeVo.setTheState(DataConstants.TheState.VALID);
                            tMfDecisionRangeVo.setDecisionId(decisionId);
                            tMfDecisionRangeVo.setDecisionRangeIds(rangeIds);
                            List<DecisionRange> tMfDecisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                                    tMfDecisionRangeVo);
                            BigDecimal sumArea = tMfDecisionRanges.stream().map(DecisionRange::getActualarea)
                                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                            mfSortWeight.setScoreArea(sumArea);
                        } else {
                            mfSortWeight.setScoreArea(BigDecimal.ZERO);
                        }
                    }

                    //计算每个选项的总分数
                    weightSocre = weightSocre + score * mfSortWeight.getScoreNum();
                    areaSocre = areaSocre.add(BigDecimal.valueOf(score).multiply(mfSortWeight.getScoreArea()));
                }
                mfOption.setAreaSocre(String.valueOf(areaSocre));
                mfOption.setWeightSocre(String.valueOf(weightSocre));
            }
        }

        return decisionChartVo;

    }


    @Override
    public JsonResult decisionResultCheck(DecisionResultCheck decisionResultCheck) {
        if (decisionResultCheck.getDecisionId() == null || StringUtils.isBlank(decisionResultCheck.getResult())) {
            return JsonResult.fail("校验缺少必填参数");
        }
        if (StringUtils.isBlank(stdTotalArea) || StringUtils.isBlank(stdArea) || StringUtils.isBlank(stdActualTotal)
                || StringUtils.isBlank(stdAgree)) {
            return JsonResult.fail("配置标准为空");
        }
        DecisionResult searchDto = new DecisionResult();
        searchDto.setDecisionId(decisionResultCheck.getDecisionId());
        searchDto.setTheState(DataConstants.TheState.VALID);
        List<DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(searchDto);
        if (decisionResults == null || decisionResults.size() == 0) {
            return JsonResult.fail("表决结果不存在");
        }
        DecisionResult tmfDecisionR = decisionResults.get(0);
        if (tmfDecisionR.getTotalAreaAll() == null || tmfDecisionR.getActualTotalVote() == null) {
            return JsonResult.fail("此次表决结果存在异常,请确认");
        }
        Boolean comFlag = isCompliance(dealData(tmfDecisionR));
        String errorMsg = "";
        if (comFlag) {
            if ("0".equals(decisionResultCheck.getResult())) {
                log.info("此次表决结果已满足要求,且选择通过,不提示");
                return JsonResult.success();
            } else {
                log.info("此次表决结果已满足要求,未选择通过");
                String midMsg = "";
                if ("1".equals(decisionResultCheck.getResult())) {
                    midMsg = "不通过";
                }
                if ("2".equals(decisionResultCheck.getResult())) {
                    midMsg = "未形成有效决定";
                }
                errorMsg = "本次表决结果满足双" + NumberUtil.toChineseIncludeUnit(stdTotalArea) + "分之" + NumberUtil
                        .toChineseIncludeUnit(stdArea) + "参与且双" + NumberUtil.toChineseIncludeUnit(stdActualTotal) + "分之"
                        + NumberUtil.toChineseIncludeUnit(stdAgree) + "同意条件,已符合通过要求,是否确认维护结果为" + midMsg
                        + ",确认后将无法进行修改?";
            }
        } else {
            if ("0".equals(decisionResultCheck.getResult())) {
                log.info("此次表决结果未满足要求,选择通过");
                errorMsg = "本次表决结果不满足双" + NumberUtil.toChineseIncludeUnit(stdTotalArea) + "分之" + NumberUtil
                        .toChineseIncludeUnit(stdArea) + "参与且双" + NumberUtil.toChineseIncludeUnit(stdActualTotal) + "分之"
                        + NumberUtil.toChineseIncludeUnit(stdAgree) + "同意条件，不符合通过要求，是否确认维护结果为通过，确认后将无法进行修改?";
            } else {
                log.info("此次表决结果未满足要求,未选择通过,不提示");
                return JsonResult.success();
            }
        }
        return JsonResult.fail(errorMsg);
    }

    private Map<String, String> dealData(DecisionResult tmfDecisionR) {
        BigDecimal initialBd = new BigDecimal("0");
        Map<String, String> rtnMap = new HashMap<>();
        BigDecimal totalAreaAll = tmfDecisionR.getTotalAreaAll(); //总面积
        BigDecimal agreeArea = tmfDecisionR.getAgreeArea(); //同意面积
        BigDecimal disagreeArea = tmfDecisionR.getDisagreeArea();//不同意面积
        BigDecimal waiverArea = tmfDecisionR.getWaiverArea(); //不同意面积
        log.info(
                "this Decision areaDetailInfo,decisionId:{},agreeArea:{},disagreeArea:{},waiverArea:{},totalAreaAll:{}",
                tmfDecisionR.getDecisionId(), agreeArea, disagreeArea, waiverArea, totalAreaAll);
        if (agreeArea == null) {
            agreeArea = initialBd;
        }
        if (disagreeArea == null) {
            disagreeArea = initialBd;
        }
        if (waiverArea == null) {
            waiverArea = initialBd;
        }
        BigDecimal areaAddSum = agreeArea.add(disagreeArea).add(waiverArea);
        rtnMap.put("agreeArea", agreeArea.toString());
        rtnMap.put("areaAddSum", areaAddSum.toString());
        rtnMap.put("totalAreaAll", totalAreaAll.toString());
        Long actualTotalVote = tmfDecisionR.getActualTotalVote(); //总票数
        Long agree = tmfDecisionR.getAgreeNum(); //同意票数
        Long disagreeNum = tmfDecisionR.getDisagreeNum();//不同意票数
        Long waiverNum = tmfDecisionR.getWaiverNum(); //弃权票数
        log.info("this Decision areaDetailInfo,decisionId:{},agree:{},disagreeNum:{},waiverNum:{},actualTotalVote:{}",
                tmfDecisionR.getDecisionId(), agree, disagreeNum, waiverNum, actualTotalVote);
        if (agree == null) {
            agree = 0L;
        }
        if (disagreeNum == null) {
            disagreeNum = 0L;
        }
        if (waiverNum == null) {
            waiverNum = 0L;
        }
        BigDecimal actualTotalBd = new BigDecimal(String.valueOf(actualTotalVote));
        BigDecimal agreeBd = new BigDecimal(String.valueOf(agree));
        BigDecimal disagreeBd = new BigDecimal(String.valueOf(disagreeNum));
        BigDecimal waiverBd = new BigDecimal(String.valueOf(waiverNum));
        BigDecimal agreeeAddSum = agreeBd.add(disagreeBd).add(waiverBd);
        rtnMap.put("agree", agreeBd.toString());
        rtnMap.put("agreeeAddSum", agreeeAddSum.toString());
        rtnMap.put("actualTotalVote", actualTotalBd.toString());
        return rtnMap;
    }

    private Boolean isCompliance(Map<String, String> rtnMap) {
        Boolean rtFlag = false;
        BigDecimal comPa = new BigDecimal("0");
        String agreeArea = rtnMap.get("agreeArea");
        String areaAddSum = rtnMap.get("areaAddSum");
        String totalAreaAll = rtnMap.get("totalAreaAll");

        String agree = rtnMap.get("agree");
        String agreeeAddSum = rtnMap.get("agreeeAddSum");
        String actualTotalVote = rtnMap.get("actualTotalVote");

        if (rtnMap == null || StringUtils.isBlank(areaAddSum) || StringUtils.isBlank(totalAreaAll) || StringUtils
                .isBlank(agreeeAddSum) || StringUtils.isBlank(actualTotalVote)
                || StringUtils.isBlank(agreeArea) || StringUtils.isBlank(agree)) {
            log.error("isCompliance rtnMap is null");
            return rtFlag;
        }
        BigDecimal agreeAreaBd = new BigDecimal(agreeArea);//同意面积
        BigDecimal areaAddSumBd = new BigDecimal(areaAddSum); //参与面积
        BigDecimal totalAreaAllBd = new BigDecimal(totalAreaAll); //总面积
        BigDecimal agreeBd = new BigDecimal(agree); //同意权数
        BigDecimal agreeeAddSumBd = new BigDecimal(agreeeAddSum); //参与权数
        BigDecimal actualTotalBd = new BigDecimal(actualTotalVote); //总权数

        BigDecimal stdBdArea = new BigDecimal(stdArea);
        BigDecimal stdBdTotalArea = new BigDecimal(stdTotalArea);
        BigDecimal stdBdActualTotal = new BigDecimal(stdActualTotal);
        BigDecimal stBddAgree = new BigDecimal(stdAgree);

        if (areaAddSumBd.compareTo(comPa) == 0 || agreeeAddSumBd.compareTo(comPa) == 0 ||
                totalAreaAllBd.compareTo(comPa) == 0 || actualTotalBd.compareTo(comPa) == 0) {
            return rtFlag;
        }

        BigDecimal areaAddDivTotalBd = areaAddSumBd.divide(totalAreaAllBd, 2, BigDecimal.ROUND_DOWN);//参与面积/总面积
        BigDecimal agreeAddDivTotalBd = agreeeAddSumBd.divide(actualTotalBd, 2, BigDecimal.ROUND_DOWN);//参与权数/总权数

        BigDecimal areaDivBd = agreeAreaBd.divide(areaAddSumBd, 2, BigDecimal.ROUND_DOWN);//同意面积/参与面积
        BigDecimal agreeDivBd = agreeBd.divide(agreeeAddSumBd, 2, BigDecimal.ROUND_DOWN); //同意权数/参与权数

        BigDecimal stdAreaBd = stdBdArea.divide(stdBdTotalArea, 2, BigDecimal.ROUND_DOWN);
        BigDecimal stdAgreeDes = stBddAgree.divide(stdBdActualTotal, 2, BigDecimal.ROUND_DOWN);

        log.info("compareBefore,areaAddDivTotalBd:{},agreeAddDivTotalBd:{},agreeDivDes:{},stdAgreeDivDes:{}",
                areaAddDivTotalBd, agreeAddDivTotalBd, areaDivBd, agreeDivBd);
        if (areaAddDivTotalBd.compareTo(stdAreaBd) != -1 && agreeAddDivTotalBd.compareTo(stdAreaBd) != -1 &&
                areaDivBd.compareTo(stdAgreeDes) != -1 && agreeDivBd.compareTo(stdAgreeDes) != -1) {
            rtFlag = true;
        }
        return rtFlag;
    }

    /**
     * 选项占比计算
     */
    public void tMfOptionsRatioCom(List<DecisionOption> decisionOptions, DecisionChartVo decisionChartVo,
                                   List<DecisionWeightRange> decisionWeightRanges
            , List<DecisionRange> decisionRangeList, boolean boo) {
        if (decisionOptions != null && decisionOptions.size() > 0) {
            for (DecisionOption mfOption : decisionOptions) {
                BigDecimal totalArea = Optional.ofNullable(decisionChartVo.getTotalAreaAll()).orElse(BigDecimal.ZERO);
                Long total = Optional.ofNullable(decisionChartVo.getActualTotalVote()).orElse(0L);
                Long decisionOptionId = mfOption.getDecisionOptionId();

                // 到期后直接取选项表的结果字段
                // 投票面积
                BigDecimal areaSocre = BigDecimal.ZERO;
                Long weightSocre = 0L;
                if (boo) {
                    // 决策到期
                    areaSocre = BigDecimal
                            .valueOf(Double.valueOf(Optional.ofNullable(mfOption.getAreaSocre()).orElse("0")));
                    weightSocre = Long.valueOf(Optional.ofNullable(mfOption.getWeightSocre()).orElse("0"));
                } else {
                    if (decisionRangeList != null && decisionRangeList.size() > 0) {
                        for (DecisionRange mfDecisionRange : decisionRangeList) {
                            mfDecisionRange.setVoteResult("," + mfDecisionRange.getVoteResult() + ",");
                        }
                        List<DecisionRange> range = decisionRangeList.stream()
                                .filter(x -> x.getVoteResult().contains("," + decisionOptionId + ","))
                                .collect(Collectors.toList());
                        areaSocre = range.stream().map(DecisionRange::getActualarea)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                        mfOption.setAreaSocre(String.valueOf(areaSocre));
                    }
                    if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
                        for (DecisionWeightRange mfDecisionWeightRange : decisionWeightRanges) {
                            mfDecisionWeightRange.setVoteResult("," + mfDecisionWeightRange.getVoteResult() + ",");
                        }
                        List<DecisionWeightRange> weightRanges = decisionWeightRanges.stream()
                                .filter(x -> x.getVoteResult().contains("," + decisionOptionId + ","))
                                .collect(Collectors.toList());
                        weightSocre = Long.valueOf(weightRanges.size());
                        mfOption.setWeightSocre(String.valueOf(weightRanges.size()));
                    }
                }

                weightSocre = weightSocre * 100;

                BigDecimal divide = BigDecimal.ZERO;
                if (total.intValue() != 0) {
                    divide = BigDecimal.valueOf(weightSocre)
                            .divide(BigDecimal.valueOf(total), 2, BigDecimal.ROUND_HALF_UP);
                }
                String areaSocreRatio = "0";
                if (totalArea.compareTo(BigDecimal.ZERO) > 0) {
                    areaSocreRatio = String.valueOf(BigDecimal.valueOf(100)
                            .multiply(areaSocre.divide(totalArea, 4, BigDecimal.ROUND_HALF_UP)));
                }

                mfOption.setWeightSocreRatio(String.valueOf(divide));
                mfOption.setAreaSocreRatio(areaSocreRatio);

                if (decisionChartVo.getVoteArea() != null
                        && decisionChartVo.getVoteArea().compareTo(BigDecimal.ZERO) > 0) {
                    mfOption.setAreaActorRatio(String.valueOf(BigDecimal.valueOf(100)
                            .multiply(areaSocre.divide(decisionChartVo.getVoteArea(), 4,
                                    BigDecimal.ROUND_HALF_UP))));
                } else {
                    mfOption.setAreaActorRatio("0.00");
                }

                if (decisionChartVo.getVote() != null && decisionChartVo.getVote() > 0) {
                    BigDecimal divide1 = BigDecimal.valueOf(weightSocre)
                            .divide(BigDecimal.valueOf(decisionChartVo.getVote()), 2, BigDecimal.ROUND_HALF_UP);
                    mfOption.setWeightActorRatio(String.valueOf(divide1));
                } else {
                    mfOption.setWeightActorRatio("0.00");
                }
            }
        }
    }

    /**
     * 决策起止日期校验
     */
    public void decisionTimeJY(DecisionManage decisionManage, boolean boo) {
        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        Date decisionStartTime = decisionManage.getDecisionStartTime();
        Date decisionEndTime = decisionManage.getDecisionEndTime();
        if (boo) {
            if (DateUtil.compare(decisionEndTime, DateUtils.getNowDate(), "yyyy-MM-dd HH:mm") < 0) {
                throw new ServiceException("决策结束日期不能是今天之前的日期，请确认");
            }
        } else {
            if (DateUtil.compare(decisionStartTime, DateUtils.getNowDate(), "yyyy-MM-dd HH:mm") < 0) {
                throw new ServiceException("决策开始日期不能是今天之前的日期，请确认");
            }
        }

        if (DateUtil.compare(decisionEndTime, decisionStartTime, "yyyy-MM-dd HH:mm") < 0) {
            throw new ServiceException("决策结束时间不能小于决策开始时间，请确认");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDecisionPlayerAndWeight(DecisionManage decisionManage) {
        List<DecisionEntity> decisionEntities = decisionMapper.selectList(
                new LambdaQueryWrapper<DecisionEntity>()
                        .eq(DecisionEntity::getDecisionManageId, decisionManage.getDecisionManageId())
                        .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
                        .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
        );
        if (CollUtil.isNotEmpty(decisionEntities)) {
            for (DecisionEntity decisionEntity : decisionEntities) {
                decisionService.updateDecisionPlayerAndWeight(BeanUtil.copyProperties(decisionEntity, Decision.class));
            }
        }
    }

    private int updateDecisionPlayerAndWeight(DecisionManage decisionManage, String key) throws Exception {
        log.info("ks updateDecisionPlayerAndWeight start >>>>>>>>>>>");
        long startTime = System.currentTimeMillis();
        Long decisionId = decisionManage.getDecisionManageId();
        if (decisionId == null) {
            return 0;
        }

        decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionId);

        // 比较有变化的房屋
        List<Long> houseChangeList = compareHouseNum(decisionId);
        if (houseChangeList != null && houseChangeList.size() > 0) {
            decisionPlayerMapper.deleteByHouseIdDecisionId(decisionId, houseChangeList);
        } else {
            //删除决策下所有的决策参与人
            //            decisionPlayerMapper.deleteByDecisionId(decisionId);
        }

        //删出决策下所有的权数范围
        decisionWeightRangeMapper.deleteByDecisionId(decisionManage.getDecisionManageId());
        long beforInitialTime = System.currentTimeMillis();
        log.info("权数更新 初始化之前耗时,time:{}", beforInitialTime - startTime);
        //初始化权利人
        if (houseChangeList != null && houseChangeList.size() > 0) {
            initializePlayer(decisionManage, houseChangeList);
        }

        long beforeInRange = System.currentTimeMillis();
        decisionWeightRangeService.initialize(decisionManage.getDecisionManageId());
        log.info("初始化权利人,初始化权数范围总耗时耗时:{}", System.currentTimeMillis() - beforeInRange);

        long afterInitialTime = System.currentTimeMillis();
        log.info("权数更新 初始化共计耗时,time:{}", afterInitialTime - beforInitialTime);
        //将之前的结果重新的放进权数范围表
        updateWeight(decisionManage);
        log.info("权数更新 所有的权数范围表共计耗时,time:{}", System.currentTimeMillis() - afterInitialTime);
        redisTemplate.delete(key);
        log.info("ks updateDecisionPlayerAndWeight end >>>>>>>>>>>");
        return 1;
    }

    /**
     * 比较有变化的房屋
     */
    public List<Long> compareHouseNum(Long decisionId) {
        // 查询表决下 权利人 证件号拼接
        JsonResult<List<HouseObligeeSimple>> jsonResult = houseObligeeService.queryByDecision(decisionId);
        List<HouseObligeeSimple> checkedData = jsonResult.getCheckedData();
        List<HouseIdNumPlayerVo> houseObliNumList = BeanUtil.copyToList(checkedData, HouseIdNumPlayerVo.class);
        // 查询表决下 参与人 证件号拼接
        List<HouseIdNumPlayerVo> decisioonPlayerNumList = decisionPlayerMapper.queryDecisioonPlayerNum(decisionId);

        List<String> strings1 = new ArrayList<>();
        List<String> strings2 = new ArrayList<>();
        if (houseObliNumList != null && houseObliNumList.size() > 0) {
            strings1 = houseObliNumList.stream().filter(e -> e.getHouseId() != null)
                    .map(e -> e.getHouseId() + CommonConstants.hen + Optional.ofNullable(e.getPjIdNumber())).distinct()
                    .collect(Collectors.toList());
        }
        if (decisioonPlayerNumList != null && decisioonPlayerNumList.size() > 0) {
            strings2 = decisioonPlayerNumList.stream().filter(e -> e.getHouseId() != null)
                    .map(e -> e.getHouseId() + CommonConstants.hen + Optional.ofNullable(e.getPjIdNumber())).distinct()
                    .collect(Collectors.toList());
        }

        // 交集
        List<String> stringsta = new ArrayList<>();
        stringsta.addAll(strings1);
        stringsta.retainAll(strings2);
        // 原list去重
        strings1.removeAll(stringsta);
        strings2.removeAll(stringsta);
        List<String> stringAll = new ArrayList<>();
        stringAll.addAll(strings1);
        stringAll.addAll(strings2);

        List<Long> houseIdList = new ArrayList<>();
        if (stringAll != null && !stringAll.isEmpty()) {
            for (String s : stringAll) {
                houseIdList.add(Long.valueOf(s.substring(0, s.indexOf(CommonConstants.hen))));
            }
        }

        return houseIdList;
    }

    private final int stepSize = 2000;

    //通过权利人证件号  和决策范围寻找决策记录  重新汇总结果
    public void updateWeight(DecisionManage decisionManage) throws Exception {
        Long decisionId = decisionManage.getDecisionManageId();
        //        Decision decision = decisionMapper.getByDecisionId(decisionId);

        if (decisionId == null) {
            return;
        }
        long startTime = System.currentTimeMillis();

        //查出所有的决策范围
        List<DecisionRange> decisionRanges = new ArrayList<>();
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        decisionRange.setTheState(DataConstants.TheState.VALID);
        List<Long> longs = decisionRangeMapper.selectTMfDecisionRangeIdList(decisionRange);
        if (longs != null && longs.size() > 0) {
            for (int i = 0; i < longs.size(); i += stepSize) {
                if (i + stepSize > longs.size()) {
                    List<Long> subList = longs.subList(i, longs.size());
                    decisionRange = new DecisionRange();
                    decisionRange.setDecisionRangeIds(subList);
                    decisionRanges.addAll(decisionRangeMapper.selectTMfDecisionRangeList(decisionRange));
                } else {
                    List<Long> subList = longs.subList(i, i + stepSize);
                    decisionRange = new DecisionRange();
                    decisionRange.setDecisionRangeIds(subList);
                    decisionRanges.addAll(decisionRangeMapper.selectTMfDecisionRangeList(decisionRange));
                }
            }
        }
        longs = null;

        long beforInitialTime = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-1,time:{}", beforInitialTime - startTime);

        Map<String, List<DecisionResponse>> decRecordIdCardMap = null;
        if (decisionRanges != null && decisionRanges.size() > 0) {
            List<Long> decisionRangeIdList = decisionRanges.stream().filter(e -> e.getDecisionRangeId() != null)
                    .map(e -> e.getDecisionRangeId()).distinct().collect(Collectors.toList());
            if (decisionRangeIdList != null && decisionRangeIdList.size() > 0) {
                DecisionResponse mfDecisionRecord1 = new DecisionResponse();
                mfDecisionRecord1.setDecisionRangeIds(decisionRangeIdList);
                mfDecisionRecord1.setTheState(DataConstants.TheState.VALID);
                List<Long> longs1 = decisionResponseMapper.selectTMfDecisionRecordIdList(mfDecisionRecord1);
                if (longs1 != null && longs1.size() > 0) {
                    List<DecisionResponse> mfDecisionRecordList = new ArrayList<>();

                    for (int i = 0; i < longs1.size(); i += stepSize) {
                        if (i + stepSize > longs1.size()) {
                            List<Long> subList = longs1.subList(i, longs1.size());
                            mfDecisionRecord1 = new DecisionResponse();
                            mfDecisionRecord1.setDecisionResponseIds(subList);
                            mfDecisionRecordList.addAll(
                                    decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
                        } else {
                            List<Long> subList = longs1.subList(i, i + stepSize);
                            mfDecisionRecord1 = new DecisionResponse();
                            mfDecisionRecord1.setDecisionResponseIds(subList);
                            mfDecisionRecordList.addAll(
                                    decisionResponseMapper.selectTMfDecisionRecordList(mfDecisionRecord1));
                        }
                    }

                    if (mfDecisionRecordList != null && mfDecisionRecordList.size() > 0) {
                        decRecordIdCardMap = mfDecisionRecordList.stream()
                                .filter(e -> e.getDecisionRangeId() != null && e.getDecisionPlayerIdNumber() != null).collect(
                                        Collectors.groupingBy(
                                                e -> e.getDecisionRangeId() + "_" + IdCardUtil.convert18To15(
                                                        e.getDecisionPlayerIdNumber())));
                    }
                }
                longs1 = null;
            }
            decisionRangeIdList = null;
        }

        long beforInitialTime1 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-2,time:{}", beforInitialTime1 - beforInitialTime);

        //查出所有的决策参与人
        Map<Long, List<DecisionPlayer>> tMfDecisionPlayerMap = null;
        DecisionPlayer decisionPlayer = new DecisionPlayer();
        decisionPlayer.setDecisionId(decisionId);
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        List<Long> longs1 = decisionPlayerMapper.selectTMfDecisionPlayerIdList(decisionPlayer);
        if (longs1 != null && longs1.size() > 0) {

            List<DecisionPlayer> decisionPlayers = new ArrayList<>();
            for (int i = 0; i < longs1.size(); i += stepSize) {
                if (i + stepSize > longs1.size()) {
                    List<Long> subList = longs1.subList(i, longs1.size());
                    decisionPlayer = new DecisionPlayer();
                    decisionPlayer.setDecisionPlayerIdList(subList);
                    decisionPlayers.addAll(decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer));
                } else {
                    List<Long> subList = longs1.subList(i, i + stepSize);
                    decisionPlayer = new DecisionPlayer();
                    decisionPlayer.setDecisionPlayerIdList(subList);
                    decisionPlayers.addAll(decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer));
                }
            }

            if (decisionPlayers != null && decisionPlayers.size() > 0) {
                tMfDecisionPlayerMap = decisionPlayers.stream()
                        .collect(Collectors.groupingBy(DecisionPlayer::getDecisionRangeId));
            }

            decisionPlayers = null;
        }
        longs1 = null;

        long beforInitialTime3 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-3,time:{}", beforInitialTime3 - beforInitialTime1);

        List<DecisionWeightRange> decisionWeightRanges = new ArrayList<>();
        DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        decisionWeightRange.setDecisionId(decisionId);
        List<Long> longs2 = decisionWeightRangeMapper.selectTMfDecisionWeightRangeIdList(decisionWeightRange);
        if (longs2 != null && longs2.size() > 0) {

            for (int i = 0; i < longs2.size(); i += stepSize) {
                if (i + stepSize > longs2.size()) {
                    List<Long> subList = longs2.subList(i, longs2.size());
                    decisionWeightRange = new DecisionWeightRange();
                    decisionWeightRange.setDecisionWeightList(subList);
                    decisionWeightRanges.addAll(
                            decisionWeightRangeMapper.selectTMfDecisionWeightRangeList(decisionWeightRange));
                } else {
                    List<Long> subList = longs2.subList(i, i + stepSize);
                    decisionWeightRange = new DecisionWeightRange();
                    decisionWeightRange.setDecisionWeightList(subList);
                    decisionWeightRanges.addAll(
                            decisionWeightRangeMapper.selectTMfDecisionWeightRangeList(decisionWeightRange));
                }
            }
        }
        longs2 = null;

        long beforInitialTime4 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-4,time:{}", beforInitialTime4 - beforInitialTime3);

        List<Long> rangeIds = new ArrayList<>();

        List<DecisionResponse> decisionResponses = new ArrayList<>();
        DecisionResponse decisionResponse = new DecisionResponse();
        //        decisionResponse.setDecisionRangeId(decisionRangeId);
        decisionResponse.setTheState(DataConstants.TheState.VALID);
        decisionResponse.setDecisionId(decisionId);
        //        decisionResponse.setIdNumberList(idNumberList);
        List<Long> longs3 = decisionResponseMapper.selectTMfDecisionRecordIdList(decisionResponse);
        if (longs3 != null && longs3.size() > 0) {

            for (int i = 0; i < longs3.size(); i += stepSize) {
                if (i + stepSize > longs3.size()) {
                    List<Long> subList = longs3.subList(i, longs3.size());
                    decisionResponse = new DecisionResponse();
                    decisionResponse.setDecisionResponseIds(subList);
                    decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
                } else {
                    List<Long> subList = longs3.subList(i, i + stepSize);
                    decisionResponse = new DecisionResponse();
                    decisionResponse.setDecisionResponseIds(subList);
                    decisionResponses.addAll(decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse));
                }
            }
        }
        longs3 = null;

        long beforInitialTime5 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-5,time:{}", beforInitialTime5 - beforInitialTime4);

        Map<Long, List<DecisionResponse>> decisionRangeMap = null;
        Map<Long, List<DecisionOptionResponse>> decisionRecordMap = null;
        if (decisionResponses != null && decisionResponses.size() > 0) {
            decisionRangeMap = decisionResponses.stream().filter(e -> e.getDecisionRangeId() != null)
                    .collect(Collectors.groupingBy(e -> e.getDecisionRangeId()));

            List<Long> decisionRecordIdList = decisionResponses.stream().filter(e -> e.getDecisionResponseId() != null)
                    .map(e -> e.getDecisionResponseId()).distinct().collect(Collectors.toList());
            if (decisionRecordIdList != null && decisionRecordIdList.size() > 0) {
                List<DecisionOptionResponse> decisionOptionResponses = new ArrayList<>();

                for (int i = 0; i < decisionRecordIdList.size(); i += stepSize) {
                    if (i + stepSize > decisionRecordIdList.size()) {
                        List<Long> subList = decisionRecordIdList.subList(i, decisionRecordIdList.size());
                        DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                        decisionOptionResponse.setDecisionResponseIds(subList);
                        decisionOptionResponses.addAll(
                                decisionOptionResponseMapper.selectTMfOptionDecisionList(decisionOptionResponse));
                    } else {
                        List<Long> subList = decisionRecordIdList.subList(i, i + stepSize);
                        DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                        decisionOptionResponse.setDecisionResponseIds(subList);
                        decisionOptionResponses.addAll(
                                decisionOptionResponseMapper.selectTMfOptionDecisionList(decisionOptionResponse));
                    }
                }

                if (decisionOptionResponses != null && decisionOptionResponses.size() > 0) {
                    decisionRecordMap = decisionOptionResponses.stream()
                            .filter(e -> e.getDecisionResponseId() != null && e.getDecisionOptionId() != null)
                            .collect(Collectors.groupingBy(e -> e.getDecisionResponseId()));
                }
                decisionOptionResponses = null;
            }
            decisionRecordIdList = null;
        }
        decisionResponses = null;

        long beforInitialTime6 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-6,time:{}", beforInitialTime6 - beforInitialTime5);

        List<DecisionResponse> mfDecisionRecords = new ArrayList<>();
        List<DecisionRange> decisionRangesUp = new ArrayList<>();
        if (decisionRanges != null && decisionRanges.size() > 0) {
            DecisionRange decisionRange1 = null;
            Iterator<DecisionRange> iterator = decisionRanges.iterator();
            while (iterator.hasNext()) {
                DecisionRange mfDecisionRange = iterator.next();

                //决策范围ID
                Long decisionRangeId = mfDecisionRange.getDecisionRangeId();

                List<DecisionPlayer> mfDecisionPlayers = null;
                if (tMfDecisionPlayerMap != null && tMfDecisionPlayerMap.get(decisionRangeId) != null) {
                    mfDecisionPlayers = tMfDecisionPlayerMap.get(decisionRangeId);

                }
                if (mfDecisionPlayers != null && mfDecisionPlayers.size() > 0) {

                    decisionRange1 = new DecisionRange();
                    decisionRange1.setDecisionRangeId(decisionRangeId);

                    //                    List<String> idNumberList = mfDecisionPlayers.stream().map(DecisionPlayer::getIdNumber)
                    //                            .collect(Collectors.toList());
                    //                    List<DecisionResponse> collect = decisionResponses.stream().filter(e -> e.getDecisionRangeId().equals(decisionRangeId)).collect(Collectors.toList());
                    List<DecisionResponse> collect = null;
                    if (decisionRangeMap != null && decisionRangeMap.get(decisionRangeId) != null) {
                        collect = decisionRangeMap.get(decisionRangeId);
                    }

                    if (collect != null && collect.size() > 0) {
                        collect = collect.stream()
                                .sorted(Comparator.comparing(DecisionResponse::getCreateTime).reversed())
                                .collect(Collectors.toList());

                        DecisionResponse mfDecisionRecord = collect.get(0);

                        Long decisionResponseId = mfDecisionRecord.getDecisionResponseId();
                        //                        DecisionOptionResponse tMfOptionDecision = new DecisionOptionResponse();
                        //                        tMfOptionDecision.setTheState(DataConstants.TheStateConstants.VALID);
                        //                        tMfOptionDecision.setDecisionResponseId();
//                                                List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper
//                                                        .list(tMfOptionDecision);
                        List<DecisionOptionResponse> decisionOptionResponses = null;
                        if (decisionRecordMap != null && decisionRecordMap.get(decisionResponseId) != null) {
                            decisionOptionResponses = decisionRecordMap.get(decisionResponseId);
                        }
                        if (decisionOptionResponses != null && decisionOptionResponses.size() > 0) {
                            // 升序排序
                            decisionOptionResponses.sort(new Comparator<DecisionOptionResponse>() {
                                @Override
                                public int compare(DecisionOptionResponse o1, DecisionOptionResponse o2) {
                                    return Optional.ofNullable(o1.getSort()).orElse("0").compareTo(Optional.ofNullable(o2.getSort()).orElse("0"));
                                }
                            });

                            String voteResult = decisionOptionResponses.stream().map(DecisionOptionResponse::getDecisionOptionName)
                                    .collect(Collectors.joining(","));
                            if (decisionManage.getDecisionType().equals(DecisionType.OPTION)) {
                                voteResult = decisionOptionResponses.stream().map(x -> x.getDecisionOptionId().toString())
                                        .collect(Collectors.joining(","));
                            }
                            //                            mfDecisionRange.setVoteWay(mfDecisionRecord.getVoteWay());
                            mfDecisionRange.setVoteResult(voteResult);
                            mfDecisionRange.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());

                            decisionRange1.setVoteResult(voteResult);
                            decisionRange1.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());
                            decisionRangesUp.add(decisionRange1);
                        }
                        for (DecisionPlayer mfDecisionPlayer : mfDecisionPlayers) {
                            String idNumber = mfDecisionPlayer.getIdNumber();
                            if (StringUtils.isBlank(idNumber)) {
                                continue;
                            }
                            //                            DecisionResponse mfDecisionRecord1 = new DecisionResponse();
                            //                            mfDecisionRecord1.setDecisionRangeId(decisionRangeId);
                            //                            mfDecisionRecord1.setTheState(DataConstants.TheStateConstants.VALID);
                            //                            mfDecisionRecord1.setIdNumber(idNumber);
                            //                            List<DecisionResponse> mfDecisionRecordList = decisionResponseMapper
                            //                                    .list(mfDecisionRecord1);
                            List<DecisionResponse> mfDecisionRecordList = null;
                            String idCardPJ = decisionRangeId + "_" + IdCardUtil.convert18To15(idNumber);
                            if (decRecordIdCardMap != null && decRecordIdCardMap.get(idCardPJ) != null) {
                                mfDecisionRecordList = decRecordIdCardMap.get(idCardPJ);
                            }
                            if (mfDecisionRecordList != null && mfDecisionRecordList.size() > 0) {
                                for (DecisionResponse decisionRecord : mfDecisionRecordList) {
                                    decisionRecord.setDecisionPlayerId(mfDecisionPlayer.getDecisionPlayerId());
                                    mfDecisionRecords.add(decisionRecord);
                                    //                                    decisionResponseMapper.update(decisionRecord);
                                }
                            }
                            mfDecisionRecordList = null;
                        }
                        decisionOptionResponses = null;

                    } else {
                        mfDecisionRange.setVoteWay(null);
                        mfDecisionRange.setVoteState(DecisionConstant.DID_NOT_VOTE);
                        mfDecisionRange.setVoteResult(null);
                        mfDecisionRange.setDecisionResponseId(null);

                        decisionRange1.setVoteWay(null);
                        decisionRange1.setVoteState(DecisionConstant.DID_NOT_VOTE);
                        decisionRange1.setVoteResult(null);
                        decisionRange1.setDecisionResponseId(null);
                        rangeIds.add(mfDecisionRange.getDecisionRangeId());
                    }

                    //                    mfDecisionRange.setUpdateTime(DateUtils.getNowDate());
                    //                    mfDecisionRange.setUpdateUser(SecurityUtils.getUserLoginInfo().getUsername());
                    collect = null;
                }
                mfDecisionPlayers = null;

                //                iterator.remove();
            }
        }

        long beforInitialTime7 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-7,time:{}", beforInitialTime7 - beforInitialTime6);

        if (mfDecisionRecords != null && mfDecisionRecords.size() > 0) {
            try {
                sqlSessionUtil.batchUpdate(mfDecisionRecords, DecisionResponseMapper.class.getName(),
                        "batchUpdateObject");
            } catch (Exception e) {
                log.error("异常：", e);
                throw new RuntimeException(e);
            }
        }

        long beforInitialTime8 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-8,time:{}", beforInitialTime8 - beforInitialTime7);

        if (decisionRangesUp != null && decisionRangesUp.size() > 0) {
            try {
                sqlSessionUtil.batchUpdate(decisionRangesUp, DecisionRangeMapper.class.getName(),
                        "batchUpdateObject");
            } catch (Exception e) {
                log.error("异常：", e);
                throw new RuntimeException(e);
            }
        }

        long beforInitialTime9 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-9,time:{}", beforInitialTime9 - beforInitialTime8);

        if (rangeIds != null && rangeIds.size() > 0) {
            decisionRangeMapper.batchUpdate(rangeIds);
        }

        long beforInitialTime10 = System.currentTimeMillis();
        log.info("权数更新 所有的权数范围表耗时-10,time:{}", beforInitialTime10 - beforInitialTime9);

        Map<Long, DecisionRange> tMfDecisionRangeMap = decisionRanges.stream()
                .collect(Collectors.toMap(DecisionRange::getDecisionRangeId, e -> e, (e1, e2) -> e1));
        // 更新权重表  批量更新决策范围表
        if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
            for (DecisionWeightRange mfDecisionWeightRange : decisionWeightRanges) {

                String decisionRangeIds = mfDecisionWeightRange.getDecisionRangeIds();

                List<String> collect = Arrays.stream(decisionRangeIds.split(",")).collect(Collectors.toList());

                String s = collect.get(0);

                DecisionRange mfDecisionRange = tMfDecisionRangeMap.get(Long.valueOf(s));
                String voteResult = mfDecisionRange.getVoteResult();
                Long decisionResponseId = mfDecisionRange.getDecisionResponseId();
                String voteMethod = mfDecisionRange.getVoteWay();

                String voteSource = mfDecisionRange.getVoteSource();
                mfDecisionWeightRange.setVoteResult(voteResult);
                mfDecisionWeightRange.setDecisionResponseId(decisionResponseId);
                mfDecisionWeightRange.setVoteMethod(voteMethod);
                mfDecisionWeightRange.setVoteSource(voteSource);
                //            mfDecisionWeightRange.setUpdateTime(DateUtils.getNowDate());
                //            mfDecisionWeightRange.setUpdateUser(SecurityUtils.getUserLoginInfo().getUsername());
            }

            long beforInitialTime11 = System.currentTimeMillis();
            log.info("权数更新 所有的权数范围表耗时-11,time:{}", beforInitialTime11 - beforInitialTime10);

            try {
                sqlSessionUtil.batchUpdate(decisionWeightRanges, DecisionWeightRangeMapper.class.getName(),
                        "batchUpdateObject");
            } catch (Exception e) {
                log.error("异常：", e);
                throw new RuntimeException(e);
            }
            long beforInitialTime12 = System.currentTimeMillis();
            log.info("权数更新 所有的权数范围表耗时-12,time:{}", beforInitialTime12 - beforInitialTime11);
        }
    }

    private LambdaQueryWrapper<DecisionManageEntity> getScreenQueryWrapper(int year) {
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);
        Date startDate = Date.from(startOfYear.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfYear.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant());
        return new LambdaQueryWrapper<DecisionManageEntity>()
                .eq(DecisionManageEntity::getBizState, FlowableConstants.BizState.FINISHED)
                .ge(DecisionManageEntity::getDecisionStartTime, startDate)
                .le(DecisionManageEntity::getDecisionStartTime, endDate);
    }

    private Map<Long, List<Decision>> getDecisionMap(List<Long> decisionManageIds) {
        return getDecisions(decisionManageIds).stream().map(x -> BeanUtil.copyProperties(x, Decision.class)).collect(Collectors.groupingBy(Decision::getDecisionManageId));
    }

    private List<Decision> getDecisions(List<Long> decisionManageIds) {
        List<DecisionEntity> decisionEntities = decisionMapper.selectList(
                new LambdaQueryWrapper<DecisionEntity>()
                        .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
                        .in(DecisionEntity::getDecisionManageId, decisionManageIds)
        );
        return BeanUtil.copyToList(decisionEntities, Decision.class);
    }

    /**
     * 查询决策结果
     *
     * @param decisionId 决策ID
     * @return 决策结果列表
     */
    private List<DecisionResult> selectTMfDecisionResultList(Long decisionId) {
        DecisionResult mfDecisionResult = new DecisionResult();
        mfDecisionResult.setDecisionId(decisionId);
        mfDecisionResult.setTheState(DataConstants.TheState.VALID);
        return decisionResultMapper.selectTMfDecisionResultList(mfDecisionResult);
    }
}
