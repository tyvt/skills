package com.zhishu.autonomy.decision.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.zhishu.autonomy.api.decision.constant.*;
import com.zhishu.autonomy.api.decision.domain.*;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.autonomy.api.publicity.constant.PublicityCallBackBeanType;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.api.publicityDecisionRel.constant.PublicityDecisionTypeEnum;
import com.zhishu.autonomy.app.service.AppDecisionChartService;
import com.zhishu.autonomy.common.constant.CommonConstants;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.common.utils.NumberUtil;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.domain.DecisionResultCheck;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionInquiry.constant.ElevatorApplyConstant;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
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
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateSetAsMemberDto;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.autonomy.publicityDecisionRel.domain.TPublicityDecisionRel;
import com.zhishu.autonomy.publicityDecisionRel.service.TPublicityDecisionRelService;
import com.zhishu.autonomy.regulation.constant.RegulationTypeConstant;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.Regulation;
import com.zhishu.autonomy.regulation.service.RegulationService;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.be.core.utils.SqlSessionUtilCom;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.log.enums.BusinessType;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentSimplifiedVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.maintenance.api.maintenance.RemoteMaintenanceService;
import com.zhishu.msg.api.RemoteMsgService;
import com.zhishu.msg.api.config.property.MsgTemplateProperties;
import com.zhishu.msg.api.constant.*;
import com.zhishu.msg.api.domain.DeptMsgSendDto;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.elevatorApply.RemoteElevatorApplyService;
import com.zhishu.property.api.elevatorApply.domain.ElevatorApplyUpdateDto;
import com.zhishu.property.api.elevatorApply.domain.ElevatorApplyVO;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeQuery;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeSimple;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import com.zhishu.system.api.msg.RemoteNoticeService;
import com.zhishu.system.api.msg.constant.PublishState;
import com.zhishu.system.api.msg.domain.SysMsgDto;
import com.zhishu.utils.code.CodeUtil;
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
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static com.zhishu.common.core.constant.CacheConstants.OWNER_APPLY_NO_KEY;

/**
 * 业主决策主表Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Slf4j
@Service
public class DecisionServiceImpl extends MPJBaseServiceImpl<DecisionMapper, DecisionEntity> implements DecisionService {

    @Autowired
    private DecisionWeightRangeService decisionWeightRangeService;

    @Autowired
    private OwnerCommitteeElectionService ownerCommitteeElectionService;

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

    @Autowired
    private SqlSessionUtilCom sqlSessionUtilCom;

    @Resource
    private RemoteElevatorApplyService remoteElevatorApplyService;

    @Autowired
    private OwnerCommitteeCandidateService ownerCommitteeCandidateService;
    @Autowired
    private RegulationService regulationService;
    @Autowired
    private MsgTemplateProperties msgTemplateProperties;
    @Autowired
    private PublicityService publicityService;
    @Autowired
    private AppDecisionChartService appDecisionChartService;
    @Resource
    private DecisionManageMapper decisionManageMapper;

    @Autowired
    private RemoteAttachmentService remoteAttachmentService;
   /* @Autowired
    private RemoteMaintenanceObjectService remoteMaintenanceObjectService;
    @Autowired
    private RemoteMaintenanceProjectConfService remoteMaintenanceProjectConfService;*/
    @Autowired
    private RemoteHouseService estateHouseService;
    @Autowired
    private RemoteMsgService remoteMsgService;
    @Autowired
    private RemoteComplexService complexService;
    @Autowired
    private RemoteComplexService remoteComplexService;
    @Autowired
    private RemoteNoticeService remoteNoticeService;
    @Resource
    private TPublicityDecisionRelService tPublicityDecisionRelService;

    @Resource
    private RemoteMaintenanceService remoteMaintenanceService;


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

    /**
     * 查询业主决策主表
     *
     * @param decisionId 业主决策主表主键
     * @return 业主决策主表
     */
    @Override
    public Decision getByDecisionId(Long decisionId) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (Objects.isNull(decision)) {
            return decision;
        }
        decision.setButtonShow("0");//重新发起表决不显示

        if (decision.getDecisionState().equals(DecisionState.NOT_START)
                || decision.getDecisionState().equals(DecisionState.IN_THE_ELECTION)) {
            int count = decisionWeightRangeMapper.selectCountByDecisionId(decisionId);

            Decision updateDecision = new Decision();
            updateDecision.setDecisionId(decisionId);
            updateDecision.setTotalWeight(Long.valueOf(count));

            Long count1 = decisionRangeMapper.selectCountByDecisionId(decisionId);

            BigDecimal bigDecimal = decisionRangeMapper.selectSumAreaByDecisionId(decisionId);
            updateDecision.setTotalArea(bigDecimal);
            updateDecision.setTotalHouse(count1);

            decisionMapper.updateTMfOwnerDecision(updateDecision);
        }

        decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);

        //TODO 维修资金相关查询
        /*if (RelBusinessTypeConstant.FIANL.getRelBusinessType().equals(decision.getRelBusinessType())
                || RelBusinessTypeConstant.BUDGET.getRelBusinessType().equals(decision.getRelBusinessType())) {
            Long relBusiness = decision.getRelBusiness();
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
            }
        }

        if (decisionWeightCalculateVersion.equals("v1")) {
            JsonResult<MaintenanceProjectConfVo> jsonResult = remoteMaintenanceProjectConfService.getEnabled();
            if (JsonResult.SUCCESS == jsonResult.getCode() && jsonResult.getData() != null) {
                String voteMsg = jsonResult.getData().getVoteMsg();
                decision.setVoteMsg(voteMsg);
            }
        }*/
        if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            //获取文件
            decision.setOwnerFileList(getAttachmentVoList(decisionId));
            //获取选项
            List<DecisionOption> tMfOptions = decisionOptionMapper.selectByDecisionIds(Collections.singletonList(decisionId));
            if (CollUtil.isNotEmpty(tMfOptions)) {
                decision.setDecisionOptionList(tMfOptions.stream().sorted(Comparator.comparingInt(DecisionOption::getOptionSort)).collect(Collectors.toList()));
            }
        }
        return decision;
    }

    /**
     * 查询业主决策主表列表
     *
     * @param decision 业主决策主表
     * @return 业主决策主表
     */
    @Override
    public List<Decision> list(Decision decision) {
        decision.setTheState(DataConstants.TheState.VALID);
        List<Decision> rtnDecisionList = decisionMapper.selectTMfOwnerDecisionList(decision);
        assembleOthers(rtnDecisionList,decision.getRelBusinessCodes());
        return rtnDecisionList;
    }

    private void assembleOthers(List<Decision> rtnDecisionList,String relBusinessCodes) {
        if (CollectionUtils.isEmpty(rtnDecisionList)) {
            return;
        }
        rtnDecisionList.forEach(decision -> {
            if (DecisionBusinessTypeConstant.BENEFIT_USE_MONEY_APPLY.equals(decision.getDecisionType())
                    ||StrUtil.isNotBlank(relBusinessCodes)) {
                DecisionChartVo decisionChartVo = this.calculationChart(decision.getDecisionId());
                decision.setVoteWeight(decisionChartVo.getVoteWeight());
                decision.setVoteWeightRate(decisionChartVo.getVoteWeightRate());
                decision.setAgreeWeight(decisionChartVo.getAgreeWeight());
                decision.setAgreeWeightRate(decisionChartVo.getAgreeWeightRate());
                decision.setVoteArea(decisionChartVo.getVoteArea());
                decision.setVoteAreaRate(decisionChartVo.getVoteAreaRate());
            }
        });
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
        Decision decision = new Decision();
        decision.setDecisionIdList(decisionIds);
        List<Decision> decisions = decisionMapper.selectTMfOwnerDecisionList(decision);
        return BeanUtil.copyToList(decisions, DecisionVo.class);
    }

    @Override
    public DecisionVo getVoByDecisionId(Long decisionId) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        return BeanUtil.copyProperties(decision, DecisionVo.class);
    }

    @Override
    public DecisionResultVo getDecisionResultByDecisionId(Long decisionId) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        com.zhishu.autonomy.decisionResult.domain.DecisionResult mfDecisionResult = new com.zhishu.autonomy.decisionResult.domain.DecisionResult();
        mfDecisionResult.setDecisionId(decision.getDecisionId());
        mfDecisionResult.setTheState(DataConstants.TheState.VALID);
        List<com.zhishu.autonomy.decisionResult.domain.DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(mfDecisionResult);
        if (decisionResults != null && decisionResults.size() > 0) {
            com.zhishu.autonomy.decisionResult.domain.DecisionResult decisionResult = decisionResults.get(0);
            DecisionResultVo ownerDecisionResultVo = BeanUtil.copyProperties(decisionResult, DecisionResultVo.class);
            ownerDecisionResultVo.setTotalWeight(decision.getTotalWeight());
            ownerDecisionResultVo.setRelBusinessType(decision.getRelBusinessType());
            ownerDecisionResultVo.setRelBusinessCode(decision.getRelBusinessCode());
            ownerDecisionResultVo.setResult(decision.getResult());

            DecisionRange decisionRange = new DecisionRange();
            decisionRange.setDecisionId(decision.getDecisionId());
            decisionRange.setTheState(DataConstants.TheState.VALID);
            List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(
                    decisionRange);
            List<DecisionRangeResultVo> decisionRangeResultVos = decisionRanges.stream().map(i -> {
                DecisionRangeResultVo result = BeanUtil.copyProperties(i, DecisionRangeResultVo.class);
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
     * @param decision 业主决策主表
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(Decision decision) {
        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        if (!DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            decisionTimeJY(decision, false);
        }

        //重新发起表决
        decision.setEndUser(null);
        //        decision.setDecisionEndTime(null);
        decision.setResult(null);
        decision.setResultUserName(null);
        decision.setResultTime(null);
        decision.setResultExplain(null);
        decision.setRecordTime(null);
        decision.setRecordUser(null);

        decision.setEndReason(null);

        if (RelBusinessTypeConstant.isMaintenanceDecision(decision.getRelBusinessType())) {
            int count = decisionMapper.selectCount(decision.getDecisionType(), decision.getRelBusinessType(), decision.getRelBusiness());
            if (count > 0) {
                throw new ServiceException("该业务已发起表决");
            }
        }


        log.info("开始执行insertTMfOwnerDecision方法，DecisionTitle: {}, 请求线程: {}, 请求时间: {}",
                decision.getDecisionTitle(),
                Thread.currentThread().getName(),
                System.currentTimeMillis());
        if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            if (StrUtil.isBlank(decision.getOptionType())) {
                throw new ServiceException("请选择选项类型");
            }
            if (StrUtil.isBlank(decision.getDecisionBusinessType())) {
                throw new ServiceException("请选择业务类型");
            }
            if (ObjectUtil.isNull(decision.getDecisionManageId())) {
                throw new ServiceException("多议题管理ID不能为空");
            }
            if (ObjectUtil.isNull(decision.getDecisionSort())) {
                throw new ServiceException("排序不能为空");
            }
            if (ObjectUtil.isNull(decision.getMinOptionNum())) {
                throw new ServiceException("最少选择项数不能为空");
            }
            if (ObjectUtil.isNull(decision.getMixOptionNum())) {
                throw new ServiceException("最多选择项数不能为空");
            }
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decision.getDecisionManageId());
            if (tMfOwnerDecisionManage == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecisionManage.getTheState())) {
                throw new ServiceException("多议题管理ID无效");
            }
            if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(tMfOwnerDecisionManage.getBizState())) {
                throw new ServiceException("多议题单据已提交不允许增加议题");
            }
            if (OptionType.RADIO.equals(decision.getOptionType())) {
                decision.setMinOptionNum(1);
                decision.setMixOptionNum(1);
            }
        }
        Long NO = serialNumber(OWNER_APPLY_NO_KEY);
        decision.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        decision.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        String code = CodeUtil.generate("TPBJ", "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<DecisionEntity> wrapper = new QueryWrapper<>();
            wrapper.like("decision_code", key + "%").select("max(decision_code) as decision_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("decision_code") != null) {
                return String.valueOf(map.get("decision_code"));
            }
            return null;
        });

        decision.setDecisionCode(code);
        decision.setTheState(DataConstants.TheState.VALID);
        decision.setCreateUser(SecurityUtils.getUsername());
        decision.setCreateTime(DateUtils.getNowDate());
        decision.setDecisionState(DecisionState.NOT_START);//设置表决未开始
        decision.setDecisionId(null);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(decision.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        decision.setDeptId(complex.getDeptId());
        decision.setRegion(complex.getRegion());
        decisionMapper.insertTMfOwnerDecision(decision);
        //一般表决
        if (decision.getDecisionType().equals(DecisionType.NORMAL)) {
            insertDefaultOption(decision);
        }
        if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            this.syncMainDecisionRange(decision);
            this.decisionOptionHandle(decision, BusinessType.INSERT);
            this.decisionFileHandle(decision);
        } else {
            insertRangeApply(decision);
        }

        //添加公示表决关系表
       if(StrUtil.isNotBlank(decision.getRelBusinessType())){
           RelBusinessTypeConstant byRelBusinessType = RelBusinessTypeConstant.getByRelBusinessType(decision.getRelBusinessType());
           if(ObjectUtil.isNotEmpty(byRelBusinessType) && ObjectUtil.isNotEmpty(byRelBusinessType.getPublicityDecisionTypeEnum())){
               savePublicityDecisionRel(decision, byRelBusinessType.getPublicityDecisionTypeEnum());
           }
       }

        return decision.getDecisionId();
    }



    private void savePublicityDecisionRel(Decision decision, PublicityDecisionTypeEnum publicityDecisionTypeEnum) {
        TPublicityDecisionRel publicityDecisionRel = new TPublicityDecisionRel();
        publicityDecisionRel.setDeptId(decision.getDeptId());
        publicityDecisionRel.setRelBusinessId(decision.getRelBusiness());
        publicityDecisionRel.setRelBusinessType(publicityDecisionTypeEnum.getType());
        publicityDecisionRel.setRelBusinessCode(decision.getRelBusinessCode());
        publicityDecisionRel.setPublicityDecisionRelId(decision.getDecisionId());
        publicityDecisionRel.setPublicityDecisionRelCode(decision.getDecisionCode());
        publicityDecisionRel.setTheState(DataConstants.TheState.VALID);
        tPublicityDecisionRelService.save(publicityDecisionRel);
    }


    /**
     * 修改业主决策主表
     *
     * @param decision 业主决策主表
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    @PreUpdateCheck
    public int update(Decision decision) {
        Long decisionId = decision.getDecisionId();
        DecisionEntity oldData = getById(decisionId);
        if (oldData == null) {
            throw new ServiceException("单据不存在");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(oldData.getBizState())) {
            throw new ServiceException("非待提交单据无法编辑");
        }

        // 决策起止时间校验
        if (!DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            decisionTimeJY(decision, false);
        } else {
            if (StrUtil.isBlank(decision.getOptionType())) {
                throw new ServiceException("请选择选项类型");
            }
            if (StrUtil.isBlank(decision.getDecisionBusinessType())) {
                throw new ServiceException("请选择业务类型");
            }
            if (ObjectUtil.isNull(decision.getDecisionManageId())) {
                throw new ServiceException("多议题管理ID不能为空");
            }
            if (ObjectUtil.isNull(decision.getDecisionSort())) {
                throw new ServiceException("排序不能为空");
            }
            if (ObjectUtil.isNull(decision.getMinOptionNum())) {
                throw new ServiceException("最少选择项数不能为空");
            }
            if (ObjectUtil.isNull(decision.getMixOptionNum())) {
                throw new ServiceException("最多选择项数不能为空");
            }
            DecisionManage tMfOwnerDecisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decision.getDecisionManageId());
            if (tMfOwnerDecisionManage == null || !DataConstants.TheState.VALID.equals(tMfOwnerDecisionManage.getTheState())) {
                throw new ServiceException("多议题管理ID无效");
            }
            if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(tMfOwnerDecisionManage.getBizState())) {
                throw new ServiceException("多议题单据已提交不允许修改议题");
            }
            if (OptionType.RADIO.equals(decision.getOptionType())) {
                decision.setMinOptionNum(1);
                decision.setMixOptionNum(1);
            }
        }
        decision.setDecisionState(DecisionState.NOT_START);
        decision.setUpdateUser(SecurityUtils.getUsername());
        decision.setUpdateTime(DateUtils.getNowDate());
        if (!oldData.getComplexId().equals(decision.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(decision.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            decision.setDeptId(complexResult.getData().getDeptId());
        }
        // 多议题表决，批量处理附件、选项数据
        if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            this.decisionOptionHandle(decision, BusinessType.UPDATE);
            this.decisionFileHandle(decision);
        }

        //更新公示表决关系表
        updatePublicityDecisionRel(decision);
        return decisionMapper.updateTMfOwnerDecision(decision);
    }

    private void updatePublicityDecisionRel(Decision decision) {
        if(StrUtil.isBlank(decision.getRelBusinessType())){
            return;
        }
        RelBusinessTypeConstant byRelBusinessType = RelBusinessTypeConstant.getByRelBusinessType(decision.getRelBusinessType());
        if(ObjectUtil.isEmpty(byRelBusinessType)){
            return;
        }

        PublicityDecisionTypeEnum publicityDecisionTypeEnum = byRelBusinessType.getPublicityDecisionTypeEnum();

        LambdaQueryWrapper<TPublicityDecisionRel> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TPublicityDecisionRel::getPublicityDecisionRelCode, decision.getDecisionCode());
        wrapper.last("LIMIT 1");
        TPublicityDecisionRel publicityDecisionRel = tPublicityDecisionRelService.getOne(wrapper);
        if(ObjectUtil.isEmpty(publicityDecisionRel)){
            if(ObjectUtil.isNotEmpty(publicityDecisionTypeEnum)){
                savePublicityDecisionRel(decision, publicityDecisionTypeEnum);
            }
        }else{
            if(ObjectUtil.isEmpty(publicityDecisionTypeEnum)){
                //删除公示表决关系表
                tPublicityDecisionRelService.removeById(publicityDecisionRel);
            }
            if(ObjectUtil.isNotEmpty(publicityDecisionTypeEnum) && !publicityDecisionRel.getRelBusinessType().equals(publicityDecisionTypeEnum.getType())){
                publicityDecisionRel.setRelBusinessType(publicityDecisionTypeEnum.getType());
                tPublicityDecisionRelService.updateById(publicityDecisionRel);
            }
        }
    }

    /**
     * 批量删除业主决策主表
     *
     * @param decisionIds 需要删除的业主决策主表主键
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    @PreUpdateCheck(tableNames = "t_decision")
    public int deleteByDecisionIds(Long[] decisionIds) {
        if (ArrayUtil.isEmpty(decisionIds)) {
            throw new ServiceException("参数不能为空");
        }
        List<Decision> decisionList = decisionMapper.selectListByDecisionIds(decisionIds);
        if (CollUtil.isEmpty(decisionList)) {
            throw new ServiceException("参数不能为空");
        }
        if (decisionList.stream().filter(x -> FlowableConstants.BizState.FINISHED.equals(x.getBizState())).count() > 0) {
            throw new ServiceException("无法删除已经备案决策，相关单据请走终止流程");
        }

        decisionOptionMapper.deleteTMfOptionByDecisionIds(decisionIds);
        decisionRangeMapper.deleteTMfDecisionRangeByDecisionIds(decisionIds);
        for (Decision decision : decisionList) {
//            decisionOptionMapper.deleteTMfOptionByDecisionId(decisionId);
//            decisionRangeMapper.deleteTMfDecisionRangeByDecisionId(decisionId);
//            Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
            if (DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
                continue;
            }
            recoverMainObjFeeDtl(decision);
        }

        //删除关联表
        List<String> decisionCodeList = decisionList.stream().map(Decision::getDecisionCode).collect(Collectors.toList());
        tPublicityDecisionRelService.remove(new LambdaQueryWrapper<TPublicityDecisionRel>()
                .in(TPublicityDecisionRel::getPublicityDecisionRelCode, decisionCodeList)
                .eq(TPublicityDecisionRel::getTheState, DataConstants.TheState.VALID));

        return decisionMapper.deleteTMfOwnerDecisionByDecisionIds(decisionIds);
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
        Decision decision = BeanUtil.copyProperties(decisionSaveDto, Decision.class);
        if (!RelBusinessTypeConstant.REGULATION.getRelBusinessType().equals(decision.getRelBusinessType())) {
            // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
            decisionTimeJY(decision, false);
        }

        int count = decisionMapper.selectCount(decision.getDecisionType(), decision.getRelBusinessType(), decision.getRelBusiness());
        if (count > 0) {
            throw new ServiceException("该业务已发起表决");
        }

        decision.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        decision.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        String code = CodeUtil.generate("TPBJ", "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<DecisionEntity> wrapper = new QueryWrapper<>();
            wrapper.like("decision_code", key + "%").select("max(decision_code) as decision_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("decision_code") != null) {
                return String.valueOf(map.get("decision_code"));
            }
            return null;
        });
        decision.setDecisionCode(code);
        decision.setTheState(DataConstants.TheState.VALID);
        decision.setCreateUser(SecurityUtils.getUsername());
        decision.setCreateTime(DateUtils.getNowDate());
        decision.setDecisionState(DecisionState.NOT_START);//设置表决未开始
        decision.setDecisionBusinessType(RelBusinessTypeConstant.getByRelBusinessType(decision.getRelBusinessType()).getDecisionBusinessType());

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(decision.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        decision.setDeptId(complex.getDeptId());
        decision.setRegion(complex.getRegion());
        decisionMapper.insertTMfOwnerDecision(decision);
        List<DecisionRangeDto> rangeList = decisionSaveDto.getRangeList();
        insertRange(decision, rangeList);

        //业委会选举
        if (decision.getRelBusinessType().equals(RelBusinessTypeConstant.OWNERS.getRelBusinessType())
                || decision.getRelBusinessType().equals(RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType())) {
            // 保存分组、选项
            insertGroupOption(decision, decisionSaveDto.getGroupList());
        } else if (decision.getDecisionType().equals(DecisionType.OPTION)
                || decision.getDecisionType().equals(DecisionType.SORT)) {
            //选项表决
            List<DecisionOptionDto> optionList = decisionSaveDto.getOptionList();
            insertOption(decision, optionList);
        } else {
            insertDefaultOption(decision);
        }

        //添加公示表决关系表
        if(StrUtil.isNotBlank(decision.getRelBusinessType())){
            RelBusinessTypeConstant byRelBusinessType = RelBusinessTypeConstant.getByRelBusinessType(decision.getRelBusinessType());
            if(ObjectUtil.isNotEmpty(byRelBusinessType) && ObjectUtil.isNotEmpty(byRelBusinessType.getPublicityDecisionTypeEnum())){
                savePublicityDecisionRel(decision, byRelBusinessType.getPublicityDecisionTypeEnum());
            }
        }

        return decision.getDecisionId();
    }

    /**
     * 保存选项
     *
     * @param decision
     * @param optionList
     */
    private void insertOption(Decision decision, List<DecisionOptionDto> optionList) {
        if (CollUtil.isEmpty(optionList)) {
            throw new ServiceException("表决项列表为空");
        }
        Long decisionId = decision.getDecisionId();
        optionList.forEach(i -> {
            com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOption = new com.zhishu.autonomy.decisionOption.domain.DecisionOption();
            decisionOption.setDecisionId(decisionId);
            decisionOption.setDecisionOptionName(i.getDecisionOptionName());
            decisionOption.setRemark(i.getRemark());
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setCreateUser(SecurityUtils.getUsername());
            decisionOption.setCreateTime(DateUtils.getNowDate());
            decisionOption.setDeptId(decision.getDeptId());
            decisionOptionMapper.insertTMfOption(decisionOption);
            insertOptionFile(decisionOption.getDecisionOptionId(), i.getAttachments());
        });

        Decision updateObj = new Decision();
        updateObj.setDecisionId(decisionId);
        updateObj.setOptionNum(optionList.size());
        decisionMapper.updateTMfOwnerDecision(updateObj);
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
     * @param decision
     * @param groupList
     */
    private void insertGroupOption(Decision decision, List<DecisionGroupDto> groupList) {
        if (CollUtil.isEmpty(groupList)) {
            throw new ServiceException("表决项分组不能为空");
        }
        Long decisionId = decision.getDecisionId();
        Integer optionNum = 0;
        for (DecisionGroupDto i : groupList) {
            List<OwnerDecisionOptionDto> optionList = i.getOptionList();
            DecisionOptionGroup decisionOptionGroup = BeanUtil.copyProperties(i, DecisionOptionGroup.class);
            decisionOptionGroup.setDecisionId(decisionId);
            decisionOptionGroup.setDeptId(decision.getDeptId());
            decisionOptionGroupMapper.insertTMfOptionGroup(decisionOptionGroup);
            optionNum += optionList.size();
            optionList.forEach(j -> {
                DecisionOption decisionOption = new DecisionOption();
                BeanUtils.copyProperties(j, decisionOption);
                decisionOption.setDecisionOptionGroupId(decisionOptionGroup.getDecisionOptionGroupId());
                decisionOption.setDecisionId(decisionId);
                decisionOption.setTheState(DataConstants.TheState.VALID);
                decisionOption.setPersonnelType(PersonalTypeConstant.DEFAULT);
                decisionOption.setDeptId(decision.getDeptId());
                decisionOptionMapper.insertTMfOption(decisionOption);
                insertOptionFile(decisionOption.getDecisionOptionId(), j.getAttachments());
            });
        }

        Decision updateObj = new Decision();
        updateObj.setDecisionId(decisionId);
        updateObj.setOptionNum(optionNum);
        decisionMapper.updateTMfOwnerDecision(updateObj);
    }

    public void insertRangeApply(Decision tMfOwnerApply) {
        Long complexId = tMfOwnerApply.getComplexId();//物业小区Id
        String complexName = tMfOwnerApply.getComplexName();
        Long decisionId = tMfOwnerApply.getDecisionId();

        //查出物业小区下所有户室
        JsonResult<List<HouseVo>> jsonResult = estateHouseService.listByComplexId(complexId);
        List<HouseVo> houseVos = jsonResult.getCheckedData();
        if (houseVos != null && houseVos.size() > 0) {
            List<DecisionRange> rangeApplyList = new ArrayList<>();
            BigDecimal totalArea = new BigDecimal(0.00);
            for (HouseVo externalHouseVO : houseVos) {
                DecisionRange tMfRangeApply = new com.zhishu.autonomy.decisionRange.domain.DecisionRange();
                BeanUtils.copyProperties(externalHouseVO, tMfRangeApply);
                tMfRangeApply.setConstructionNo(externalHouseVO.getBuildingNo());
                tMfRangeApply.setPoliceNo(externalHouseVO.getBuildingNo());
                tMfRangeApply.setComplexId(complexId);
                tMfRangeApply.setComplexName(complexName);
                tMfRangeApply.setDecisionId(decisionId);
                tMfRangeApply.setTheState(DataConstants.TheState.VALID);
                tMfRangeApply.setHouseId(externalHouseVO.getHouseId());
                tMfRangeApply.setHouseCode(externalHouseVO.getHouseCode());
                String position = BuildingUtil.genHousePosition(complexName, externalHouseVO.getBuildingNo(), externalHouseVO.getUnitName(), externalHouseVO.getHouseNo());
                tMfRangeApply.setPosition(position);
                BigDecimal area = BuildingUtil.calculateArea(externalHouseVO);
                tMfRangeApply.setActualarea(area);
                tMfRangeApply.setPurpose(externalHouseVO.getPurpose());
                tMfRangeApply.setVoteState(DecisionConstant.NOT_SEND);
                tMfRangeApply.setDeptId(tMfOwnerApply.getDeptId());
                rangeApplyList.add(tMfRangeApply);
                totalArea = totalArea.add(tMfRangeApply.getActualarea());
            }
            try {
                sqlSessionUtil.batchSave(rangeApplyList, DecisionRangeMapper.class.getName(),
                        "batchInsertObject");
            } catch (Exception e) {
                throw new ServiceException("新增状态失败:" + e.getMessage());
            }

            Decision tMfOwnerApplyFrom = new Decision();
            tMfOwnerApplyFrom.setTotalArea(totalArea);
            tMfOwnerApplyFrom.setDecisionId(decisionId);
            tMfOwnerApplyFrom.setTotalHouse(Long.valueOf(houseVos.size()));
            decisionMapper.updateTMfOwnerDecision(tMfOwnerApplyFrom);
        }
    }

    /**
     * 在单据新赠的时候表决项自动新增(同意、不同意、弃权)
     */
    public void insertDefaultOption(Decision decisionData) {
        for (int i = 0; i < 3; i++) {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setDecisionId(decisionData.getDecisionId());
            decisionOption.setScore("1");
            decisionOption.setAreaSocre("0");
            decisionOption.setWeightSocre("0");
            decisionOption.setCreateTime(DateUtils.getNowDate());
            decisionOption.setCreateUser(SecurityUtils.getUsername());
            decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            decisionOption.setDeptId(decisionData.getDeptId());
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

        Decision decision = new Decision();
        decision.setDecisionId(decisionData.getDecisionId());
        decision.setOptionNum(3);
        decision.setMinOptionNum(1);
        decision.setMixOptionNum(1);

        decisionMapper.updateTMfOwnerDecision(decision);
    }

    /**
     * 获取维修资金的分摊范围 新增决策范围
     */
    public void insertRange(Decision decision, List<DecisionRangeDto> rangeList) {
        Long decisionId = decision.getDecisionId();
        if (CollUtil.isEmpty(rangeList)) {
            throw new ServiceException("表决范围为空");
        }
        List<DecisionRange> decisionRangeList = rangeList.stream().map(i -> {
            DecisionRange range = BeanUtil.copyProperties(i, DecisionRange.class);
            range.setDecisionId(decisionId);
            range.setVoteState(DecisionConstant.NOT_SEND);
            range.setTheState(DataConstants.TheState.VALID);
            range.setComplexId(decision.getComplexId());
            range.setComplexCode(decision.getComplexCode());
            range.setComplexName(decision.getComplexName());
            range.setDeptId(decision.getDeptId());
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
        Decision decisionFrom = new Decision();
        decisionFrom.setTotalArea(totalArea);
        decisionFrom.setDecisionId(decisionId);
        decisionFrom.setTotalHouse(Long.valueOf(decisionRangeList.size()));
        decisionMapper.updateTMfOwnerDecision(decisionFrom);
    }

    /**
     * 删除业主决策主表信息
     *
     * @param decisionId 业主决策主表主键
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public int deleteByDecisionId(Long decisionId) {
        return decisionMapper.deleteTMfOwnerDecisionByDecisionId(decisionId);
    }

    /**
     * 完成备案
     */
    public AjaxResult finishFiled(Decision detail) {

        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());
        detail.setUpdateUser(SecurityUtils.getUsername());
        detail.setUpdateTime(DateUtils.getNowDate());

        decisionMapper.updateTMfOwnerDecision(detail);
        updateMainObjFeeDtlBizState(detail);

        //备案后增加表决项，决策范围
        Long decisionId = detail.getDecisionId();//决策ID
        //维修资金决策
        // 判断权数计算版本
        if (decisionWeightCalculateVersion.equals("v1")) {
            try {
                initializePlayer(detail, null);
                decisionWeightRangeService.initialize(detail.getDecisionId());
            } catch (Exception e) {
                log.error("异常：", e);
                throw new ServiceException("异常：" + e.getMessage());
            }
        }
        if (detail.getDecisionType().equals(DecisionType.OPTION)) {
            if (!RelBusinessTypeConstant.OWNERS.getRelBusinessType().equals(detail.getRelBusinessType())
                    && !RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType().equals(detail.getRelBusinessType())) {
                DecisionOptionGroup tMfGroupApply = new DecisionOptionGroup();
                tMfGroupApply.setDecisionId(detail.getDecisionId());
                tMfGroupApply.setDecisionOptionGroupName("默认分组");
                tMfGroupApply.setOptionNum(Long.valueOf(detail.getMixOptionNum()));
                tMfGroupApply.setTheState(DataConstants.TheState.VALID);
                tMfGroupApply.setDeptId(detail.getDeptId());
                decisionOptionGroupMapper.insertTMfOptionGroup(tMfGroupApply);
                com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOptionApply = new com.zhishu.autonomy.decisionOption.domain.DecisionOption();
                decisionOptionApply.setDecisionId(detail.getDecisionId());
                decisionOptionApply.setDecisionOptionGroupId(tMfGroupApply.getDecisionOptionGroupId());
                decisionOptionApply.setDeptId(detail.getDeptId());
                decisionOptionMapper.updateOptionByOwnerApplyId(decisionOptionApply);
            }
        }
        // 弃权选项
        if (detail.getDecisionType().equals(DecisionType.OPTION)
                || detail.getDecisionType().equals(DecisionType.SORT)) {
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setBizState(FlowableConstants.BizState.FINISHED);
            decisionOption.setCreateUser(SecurityUtils.getUsername());
            decisionOption.setCreateTime(DateUtils.getNowDate());
            decisionOption.setDecisionId(decisionId);
            decisionOption.setDecisionOptionName(DecisionConstant.WAIVER);
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setDeptId(detail.getDeptId());
            decisionOptionMapper.insertTMfOption(decisionOption);
        }
        com.zhishu.autonomy.decisionRange.domain.DecisionRange decisionRange = new com.zhishu.autonomy.decisionRange.domain.DecisionRange();
        decisionRange.setTheState(DataConstants.TheState.VALID);
        decisionRange.setDecisionId(decisionId);
        List<Long> longs = decisionRangeMapper.selectTMfDecisionRangeIdList(decisionRange);
        List<com.zhishu.autonomy.decisionRange.domain.DecisionRange> decisionRanges = new ArrayList<>();
        for (Long aLong : longs) {
            com.zhishu.autonomy.decisionRange.domain.DecisionRange mfDecisionRange = new DecisionRange();
            mfDecisionRange.setVoteState("2");
            mfDecisionRange.setDecisionRangeId(aLong);
            mfDecisionRange.setDeptId(detail.getDeptId());
            decisionRanges.add(mfDecisionRange);
        }
        try {
            sqlSessionUtil.batchUpdate(decisionRanges, DecisionRangeMapper.class.getName(), "batchUpdateObject");
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        Decision detail = decisionMapper.selectTMfOwnerDecisionByDecisionId(id);

        if (null == detail) {
            return JsonResult.fail("单据不存在！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            return JsonResult.fail("单据已提交！");
        }
        if (detail.getDecisionType().equals(DecisionType.OPTION)) {
            Integer count = decisionOptionMapper.selectCountByDecisionId(id);
            if (count == null || count == 0) {
                throw new ServiceException("请维护表决项");
            }
            Integer mixOptionNum = detail.getMixOptionNum();
            Integer optionNum = detail.getOptionNum();
            if (mixOptionNum > optionNum) {
                throw new ServiceException("最大选项数不能大于选项数！");
            }
        }
        com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOption = new com.zhishu.autonomy.decisionOption.domain.DecisionOption();
        decisionOption.setDecisionId(id);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        if (!detail.getDecisionType().equals(DecisionType.NORMAL)) {
            List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
            if (optionList == null || optionList.size() == 0) {
                return JsonResult.fail("请维护选项!");
            }
        }

        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        decisionTimeJY(detail, false);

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
            finishFiled(detail);

        } else {
            // 中间节点审批通过，只做状态修改
            detail.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            detail.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            detail.setUpdateUser(SecurityUtils.getUsername());
            detail.setUpdateTime(DateUtils.getNowDate());
            decisionMapper.updateTMfOwnerDecision(detail);
            updateMainObjFeeDtlBizState(detail);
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
        Decision detail = decisionMapper.selectTMfOwnerDecisionByDecisionId(dto.getDataId());
        if (null == detail) {
            return JsonResult.fail("单据不存在！");
        }

        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 同意时校验时间，驳回时不校验
            decisionTimeJY(detail, false);
        }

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
                finishFiled(detail);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<DecisionEntity> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(DecisionEntity::getDecisionId, detail.getDecisionId())
                        .set(DecisionEntity::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(DecisionEntity::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<DecisionEntity> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(DecisionEntity::getDecisionId, detail.getDecisionId())
                    .set(DecisionEntity::getBizState, approvalInfoVo.getBizState())
                    .set(DecisionEntity::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }

        return JsonResult.success();
    }

    /**
     * 如果是结果维护，那么需要传入type值为result 其他则传null
     *
     * @param decisionTitle
     * @param complexId
     * @param templateCode
     * @param decision
     * @param type
     */
    public void sendDeptMsg(String decisionTitle, Long complexId, String templateCode, Decision decision, String type) {
        try {
            if (StringUtils.isEmpty(templateCode)) {
                log.error("获取消息模板失败");
                return;
            }
            //发送消息提醒
            String msgBusCode = null;
            String msgUrl = null;
            if (DecisionBusinessTypeConstant.OWNER_COMMITTEE_ELECTION.equals(decision.getDecisionBusinessType())) {
                //选举
                if ("result".equals(type)) {
                    //结果维护
                    msgBusCode = BusCodeConstant.DECISON_SELECT_RESULT_BUS_CODE;
                    msgUrl = "/pages_owner/elect/ResultStatistics?id=" + decision.getDecisionId();
                } else {
                    msgBusCode = BusCodeConstant.DECISON_SELECT_BUS_CODE;
                    msgUrl = "/pages_owner/elect/detail?id=" + decision.getDecisionId();
                }
            } else {
                if (DecisionBusinessTypeConstant.PROPERTY_ESTATE.equals(decision.getDecisionBusinessType()) ||
                        DecisionBusinessTypeConstant.OWNER_AUTONOMY.equals(decision.getDecisionBusinessType()) ||
                        DecisionBusinessTypeConstant.OTHER.equals(decision.getDecisionBusinessType()) ||
                        DecisionType.SORT.equals(decision.getDecisionType())) {
                    //决策
                    if ("result".equals(type)) {
                        //结果维护
                        msgBusCode = BusCodeConstant.DECISON_RESULT_BUS_CODE;
                        if (DecisionType.NORMAL.equals(decision.getDecisionType())) {
                            msgUrl = "/pages_owner/decision/common/ResultStatistics?id=" + decision.getDecisionId();
                        } else if (DecisionType.SORT.equals(decision.getDecisionType())) {
                            msgUrl = "/pages_owner/decision/sort/ResultStatistics?id=" + decision.getDecisionId();
                        } else {
                            msgUrl = "/pages_owner/decision/optional/ResultStatistics?id=" + decision.getDecisionId();
                        }
                    } else {
                        msgBusCode = BusCodeConstant.DECISON_PUBLISH_BUS_CODE;
                        msgUrl = "/pages_owner/decision/detail?id=" + decision.getDecisionId();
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
            deptMsgSendDto.setMsgUrlSource(MsgUrlSourceConstant.C);
            remoteMsgService.sendDeptMsg(deptMsgSendDto).getCheckedData();
        } catch (Exception e) {
            log.error("模板{}发送提醒失败", templateCode, e);
        }
    }

    private void updateMainObjFeeDtlBizState(Decision detail) {
        if (RelBusinessTypeConstant.BUDGET.getRelBusinessType().equals(detail.getRelBusinessType())
                || RelBusinessTypeConstant.FIANL.getRelBusinessType().equals(detail.getRelBusinessType())) {
            //TODO 维修资金相关修改
           /* com.zhishu.maintenance.api.maintenanceObject.domain.Decision decision =
                    new com.zhishu.maintenance.api.maintenanceObject.domain.Decision();
            BeanUtil.copyProperties(detail, decision);
            JsonResult jsonResult = remoteMaintenanceObjectService.updateMainObjFeeDtlBizState(decision);
            jsonResult.getCheckedData();*/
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
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (decision.getDecisionState().equals(DecisionState.ELECTION_END)) {
            DecisionResult decisionResult = new DecisionResult();
            decisionResult.setDecisionId(decisionId);
            decisionResult.setTheState(DataConstants.TheState.VALID);
            List<com.zhishu.autonomy.decisionResult.domain.DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(
                    decisionResult);
            if (decisionResults != null && decisionResults.size() > 0) {
                com.zhishu.autonomy.decisionResult.domain.DecisionResult decisionResult1 = decisionResults.get(0);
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

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());//设置决策结束时间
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
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        //查询出选项数据
        com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOption = new com.zhishu.autonomy.decisionOption.domain.DecisionOption();
        decisionOption.setDecisionId(decisionId);
        decisionOption.setTheState(DataConstants.TheState.VALID);

        List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOption);

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());//设置决策结束时间

        // 结束后取结果表数据 230213
        boolean boo = false;

        List<DecisionWeightRange> decisionWeightRanges = new ArrayList<>();

        List<DecisionRange> decisionRangeList = new ArrayList<>();
        if (decision.getDecisionState().equals(DecisionState.ELECTION_END)) {
            com.zhishu.autonomy.decisionResult.domain.DecisionResult decisionResult = new com.zhishu.autonomy.decisionResult.domain.DecisionResult();
            decisionResult.setDecisionId(decisionId);
            decisionResult.setTheState(DataConstants.TheState.VALID);
            List<com.zhishu.autonomy.decisionResult.domain.DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(
                    decisionResult);
            if (decisionResults != null && decisionResults.size() > 0) {
                com.zhishu.autonomy.decisionResult.domain.DecisionResult decisionResult1 = decisionResults.get(0);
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
            List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> list = new ArrayList<>();
            for (com.zhishu.autonomy.decisionOption.domain.DecisionOption mfOption : decisionOptions) {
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
     * 计算出业主决策结果
     *
     * @param decisionId
     * @return
     */
    @Override
    public DecisionChartVo sortCalculationChart(Long decisionId) {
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
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        //查询出选项数据
        com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOption = new com.zhishu.autonomy.decisionOption.domain.DecisionOption();
        decisionOption.setDecisionId(decisionId);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOption);

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());

        decisionChartVo.setVoteEndDate(decision.getDecisionEndTime());//设置决策结束时间
        DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
        decisionWeightRange.setDecisionId(decisionId);
        decisionWeightRange.setTheState(DataConstants.TheState.VALID);
        //查询出权数范围表的数据
        List<DecisionWeightRange> decisionWeightRanges = decisionWeightRangeMapper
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
        }
        if (decisionOptions != null && decisionOptions.size() > 0) {
            for (com.zhishu.autonomy.decisionOption.domain.DecisionOption mfOption : decisionOptions) {
                BigDecimal totalArea = decisionChartVo.getTotalAreaAll();
                Long total = decisionChartVo.getActualTotalVote();
                Long decisionOptionId = mfOption.getDecisionOptionId();
                if (decisionRangeList != null && decisionRangeList.size() > 0) {
                    for (DecisionRange mfDecisionRange : decisionRangeList) {
                        mfDecisionRange.setVoteResult("," + mfDecisionRange.getVoteResult() + ",");
                    }
                    List<DecisionRange> range = decisionRangeList.stream()
                            .filter(x -> x.getVoteResult().contains("," + decisionOptionId + ",")).collect(Collectors.toList());
                    BigDecimal agreeArea = range.stream().map(DecisionRange::getActualarea)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    //                    BigDecimal multiply = agreeArea.multiply(BigDecimal.valueOf(100));
                    mfOption.setAreaSocreRatio(String.valueOf(BigDecimal.valueOf(100)
                            .multiply(agreeArea.divide(totalArea, 4, BigDecimal.ROUND_HALF_UP))));
                    mfOption.setAreaSocre(String.valueOf(agreeArea));
                }
                if (decisionWeightRanges != null && decisionWeightRanges.size() > 0) {
                    for (DecisionWeightRange mfDecisionWeightRange : decisionWeightRanges) {
                        mfDecisionWeightRange.setVoteResult("," + mfDecisionWeightRange.getVoteResult() + ",");
                    }
                    List<DecisionWeightRange> weightRanges = decisionWeightRanges.stream()
                            .filter(x -> x.getVoteResult().contains("," + decisionOptionId + ",")).collect(Collectors.toList());
                    Long count = Long.valueOf(weightRanges.size() * 100);
                    BigDecimal divide = BigDecimal.valueOf(count)
                            .divide(BigDecimal.valueOf(total), 2, BigDecimal.ROUND_HALF_UP);
                    mfOption.setWeightSocre(String.valueOf(weightRanges.size()));
                    mfOption.setWeightSocreRatio(String.valueOf(divide));
                }
            }
        }
        decisionChartVo.setDecisionOptionList(decisionOptions);
        return decisionChartVo;
    }


    /**
     * 初始化参与权利人
     *
     * @param detail
     */
    public void initializePlayer(Decision detail, List<Long> houseChangeList) throws Exception {
        long startTime = System.currentTimeMillis();
        Long decisionId = detail.getDecisionId();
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
     * @param decision
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult repeal(Decision decision) {
        String repealReason = decision.getRepealReason();
        if (repealReason == null) {
            throw new ServiceException("撤销说明不能为空");
        }
        decision.setRepealDate(DateUtils.getNowDate());
        decision.setRepealUser(SecurityUtils.getUsername());
        decision.setUpdateTime(DateUtils.getNowDate());
        decision.setUpdateUser(SecurityUtils.getUsername());
        decision.setDecisionState(DecisionState.REPEAL);
        decisionMapper.updateTMfOwnerDecision(decision);
        recoverMainObjFeeDtl(decision);
        return JsonResult.success();
    }


    /**
     * 延期
     *
     * @param decision
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult postpone(Decision decision) {
        String postponeReason = decision.getPostponeReason();
        if (postponeReason == null) {
            throw new ServiceException("延期说明不能为空");
        }
        decision.setDecisionEndTime(decision.getPostponeDate());
        decision.setPostponeDate(DateUtils.getNowDate());
        decision.setPostponeUser(SecurityUtils.getUsername());
        decision.setUpdateTime(DateUtils.getNowDate());
        decision.setUpdateUser(SecurityUtils.getUsername());
//        decision.setDecisionState(DecisionState.POSTPONE);
        decisionMapper.updateTMfOwnerDecision(decision);
        return JsonResult.success();
    }

    /**
     * 提前开始表决
     *
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult inAdvanceStart(Decision decision) {
        Long decisionId = decision.getDecisionId();
        Decision decision1 = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        decisionTimeJY(decision1, false);

        startDecision(decisionId);

        return JsonResult.success();
    }

    public int startDecision(Long decisionId) {
        Decision tMfOwnerDecision = new Decision();
        tMfOwnerDecision.setDecisionId(decisionId);
        tMfOwnerDecision.setDecisionStartTime(DateUtils.getNowDate());
        tMfOwnerDecision.setDecisionState(DecisionState.IN_THE_ELECTION);
        tMfOwnerDecision.setUpdateTime(DateUtils.getNowDate());
        return decisionMapper.updateTMfOwnerDecision(tMfOwnerDecision);
    }

    /**
     * 提前结束表决
     *
     * @param decision
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult inAdvanceEnd(Decision decision) {
        String endReason = decision.getEndReason();
        if (endReason == null) {
            return JsonResult.fail("提前结束说明不能为空");
        }

        Decision decision1 = decisionMapper
                .selectTMfOwnerDecisionByDecisionId(decision.getDecisionId());
        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        decisionTimeJY(decision1, true);

        decision.setDecisionState(DecisionState.ELECTION_END);
        decision.setEndUser(SecurityUtils.getUsername());
        decision.setUpdateTime(DateUtils.getNowDate());
        decision.setUpdateUser(SecurityUtils.getUsername());
        decision.setDecisionEndTime(DateUtils.getNowDate());
        if (decisionWeightCalculateVersion.equals("v1")) {
            calculateTheResult(decision.getDecisionId());
        } else {
            appDecisionChartService.computeTheResult(decision.getDecisionId(), SecurityUtils.getUsername());
        }
        decisionMapper.updateTMfOwnerDecision(decision);
        return JsonResult.success();
    }

    /**
     * 表决结果计算
     *
     * @param decisionId
     * @return
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public JsonResult calculateTheResult(Long decisionId) {
        if (decisionId == null) {
            throw new ServiceException("决策id不能为空");
        }

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (decision == null) {
            throw new ServiceException("决策数据不存在");
        }
        // 删除原结果数据，生成新结果数据
        decisionResultMapper.deleteTMfDecisionResultByDecisionId(decisionId);

        DecisionChartVo decisionChartVo = new DecisionChartVo();
        if (decision.getDecisionType().equals(DecisionType.NORMAL)) {
            decisionChartVo = calculationChart(decisionId);
        }

        if (decision.getDecisionType().equals(DecisionType.OPTION) || DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            decisionChartVo = ownerCalculationChart(decisionId);
        }

        if (decision.getDecisionType().equals(DecisionType.SORT)) {
            decisionChartVo = calculationChartSort(decision);

            List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> optionList = decisionChartVo.getDecisionOptionList();

            BigDecimal areaSocreSum = optionList.stream().map(e -> BigDecimal.valueOf(Double.valueOf(e.getAreaSocre())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);//表决项总得分（按面积）
            BigDecimal weightSocreSum = optionList.stream()
                    .map(e -> BigDecimal.valueOf(Double.valueOf(e.getWeightSocre())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);//表决项总得分（按权数）
            for (com.zhishu.autonomy.decisionOption.domain.DecisionOption decisionOption : optionList) {
                BigDecimal areaSocre = BigDecimal.valueOf(Double.valueOf(decisionOption.getAreaSocre()));

                BigDecimal weightSocre = BigDecimal.valueOf(Double.valueOf(decisionOption.getWeightSocre()));

                BigDecimal areaSocreRatio = areaSocre.subtract(areaSocreSum).multiply(BigDecimal.valueOf(100));

                BigDecimal weightSocreRatio = weightSocre.subtract(weightSocreSum).multiply(BigDecimal.valueOf(100));

                decisionOption.setAreaActorRatio(String.valueOf(areaSocreRatio));
                decisionOption.setWeightSocreRatio(String.valueOf(weightSocreRatio));
            }
            decisionChartVo.setDecisionOptionList(optionList);
        }

        com.zhishu.autonomy.decisionResult.domain.DecisionResult decisionResult = new com.zhishu.autonomy.decisionResult.domain.DecisionResult();
        BeanUtils.copyProperties(decisionChartVo, decisionResult);
        decisionResult.setNotvoteNum(decisionChartVo.getNotvoteNum());
        decisionResult.setNotvoteArea(decisionChartVo.getNotVoteArea());
        decisionResult.setDecisionId(decisionId);
        decisionResult.setTheState(DataConstants.TheState.VALID);
        decisionResult.setTotalHouse(decisionChartVo.getTotal());
        UserLoginInfo loginUserWithNoCheck = SecurityUtils.getUserLoginInfoWithNoCheck();
        if (loginUserWithNoCheck != null) {
            decisionResult.setCreateUser(loginUserWithNoCheck.getUserName());
        }
        decisionResult.setCreateTime(DateUtils.getNowDate());
        decisionResultMapper.insertTMfDecisionResult(decisionResult);
        if (decision.getDecisionType().equals(DecisionType.OPTION)
                || decision.getDecisionType().equals(DecisionType.SORT) ||
                DecisionType.MULTIPLE_ISSUES.equals(decision.getDecisionType())) {
            List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> optionList = decisionChartVo.getDecisionOptionList();

            if (optionList != null && optionList.size() > 0) {
                try {
                    sqlSessionUtilCom.batchUpdate(optionList, DecisionOptionMapper.class.getName(), "batchUpdateObject");
                } catch (Exception e) {
                    log.error("表决结束定时任务更新选项数据异常：", e);
                    throw new ServiceException("表决结束定时任务更新选项数据异常");
                }
            }
        }
        return JsonResult.success();
    }

    /**
     * 维护表决结果
     *
     * @param decision
     * @return
     */
    @GlobalTransactional(rollbackFor = Exception.class)
    @Override
    public JsonResult maintainResult(Decision decision) {
        String endReason = decision.getResult();
        if (endReason == null) {
            return JsonResult.fail("表决结果不能为空");
        }
        Decision previous = decisionMapper.selectTMfOwnerDecisionByDecisionId(decision.getDecisionId());

        decision.setUpdateTime(DateUtils.getNowDate());
        decision.setUpdateUser(SecurityUtils.getUsername());
        //修复覆盖决策状态覆盖问题
        decision.setDecisionState(null);
        decision.setDecisionEndTime(null);
        decision.setDecisionStartTime(null);
        decision.setDecisionType(null);
        decisionMapper.updateTMfOwnerDecision(decision);
        List<DecisionOption> optionList = decision.getDecisionOptionList();
        Decision current = decisionMapper.selectTMfOwnerDecisionByDecisionId(
                decision.getDecisionId());

        // 业委会
        if (CollUtil.isNotEmpty(optionList)) {
            if ((RelBusinessTypeConstant.OWNERS.getRelBusinessType().equals(previous.getRelBusinessType())
                    || RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType().equals(previous.getRelBusinessType()))) {
                OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionService.getByCommitteeElectionId(previous.getRelBusiness());
                ownerCommitteeElection.setDecisionResult(endReason);
                ownerCommitteeElectionService.updateByDecisionResult(ownerCommitteeElection);

                for (DecisionOption decisionOption : optionList) {
                    decisionOption.setPersonnelType(PersonalTypeConstant.COMMITTEE_MEMBER);//变更为委员
                    decisionOptionMapper.updateTMfOption(decisionOption);
                }
                OwnerCommitteeCandidateSetAsMemberDto ownerCommitteeCandidateSetAsMemberDto = new OwnerCommitteeCandidateSetAsMemberDto();
                ownerCommitteeCandidateSetAsMemberDto.setCommitteeElectionId(current.getRelBusiness());
                List<String> ids = optionList.stream().map(com.zhishu.autonomy.decisionOption.domain.DecisionOption::getIdNumber).filter(Objects::nonNull).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(ids)) {
                    ownerCommitteeCandidateSetAsMemberDto.setIdNumberList(ids);
                    ownerCommitteeCandidateService.updatePersonnelTypeById(ownerCommitteeCandidateSetAsMemberDto);
                }
                if (RelBusinessTypeConstant.OWNERS.getRelBusinessType().equals(previous.getRelBusinessType())) {
                    //生成公示
                    Publicity publicity = getPublicityByOwnerCommitteeElection(ownerCommitteeElection);
                    publicityService.addFinishedPublicity(publicity);
                    //生成公告
                    SysMsgDto msg = getMsgByPublicity(publicity, decision.getDecisionMatter(), ownerCommitteeElection.getComplexId());
                    String msgUrl = "/pages_owner/elect/detail?id=" + decision.getDecisionId();
                    msg.setMsgUrl(msgUrl);
                    JsonResult<Long> jsonResult = remoteNoticeService.addFinishedMsg(msg);
                    jsonResult.getCheckedData();
                }
            } else if (DecisionType.OPTION.equals(previous.getDecisionType()) || DecisionType.MULTIPLE_ISSUES.equals(previous.getDecisionType())) {
                // 更新勾选记录
                for (DecisionOption decisionOption : optionList) {
                    decisionOption.setPersonnelType(PersonalTypeConstant.COMMITTEE_MEMBER);//变更为委员
                    decisionOptionMapper.updateTMfOption(decisionOption);
                }
            }
        }
        // 维修资金表决
        if ((RelBusinessTypeConstant.isMaintenanceDecision(previous.getRelBusinessType()))
                && previous.getRelBusiness() != null) {
            DecisionResultVo decisionResultVo = getDecisionResultByDecisionId(previous.getDecisionId());
            if (decisionResultVo != null) {
                decisionResultVo.setRelBusinessType(previous.getRelBusinessType());
                remoteMaintenanceService.decisionResultCallback(decisionResultVo);
            }
        }
        if (RelBusinessTypeConstant.REGULATION.getRelBusinessType().equals(previous.getRelBusinessType()) && previous.getRelBusiness() != null) {
            Long regulationId = previous.getRelBusiness();
            Regulation regulation = regulationService.getById(regulationId);
            if (null != regulation && previous.getDecisionId().equals(regulation.getDecisionId())) {
                if (DecisionResultConstant.PASS.equals(decision.getResult())) {
                    //生成公示
                    Publicity publicity = getPublicityByRegulation(regulation);
                    publicityService.addFinishedPublicity(publicity);
                    //生成公告
                    SysMsgDto msg = getMsgByPublicity(publicity, decision.getDecisionMatter(), regulation.getComplexId());
                    JsonResult<Long> jsonResult = remoteNoticeService.addFinishedMsg(msg);
                    jsonResult.getCheckedData();
                    regulation.setPublicityId(publicity.getPublicityId());
                }
                regulation.setDecisionResult(endReason);
                regulationService.updateById(regulation);
            }
        }

        //加梯申请处理结果
        if (RelBusinessTypeConstant.ELEVATOR_APPLY.getRelBusinessType().equals(previous.getRelBusinessType()) && previous.getRelBusiness() != null) {
            Long regulationId = previous.getRelBusiness();
            JsonResult<ElevatorApplyVO> voResult = remoteElevatorApplyService.getByElevatorApplyId(regulationId);

            ElevatorApplyUpdateDto elevatorApplyUpdateDto = new ElevatorApplyUpdateDto();
            elevatorApplyUpdateDto.setDecisionId(decision.getDecisionId());
            ElevatorApplyVO checkedData = voResult.getCheckedData();
            if (DecisionResultConstant.PASS.equals(decision.getResult())) {
                elevatorApplyUpdateDto.setApplyState(ElevatorApplyConstant.PROJECT_CONSTRUCT);
                //生成公示
                Publicity publicity = getPublicityByElevatorApply(checkedData);
                publicityService.addFinishedPublicity(publicity);
                //生成公告
                SysMsgDto msg = getMsgByPublicity(publicity, decision.getDecisionMatter(), checkedData.getComplexId());
                JsonResult<Long> jsonResult = remoteNoticeService.addFinishedMsg(msg);
                jsonResult.getCheckedData();
                elevatorApplyUpdateDto.setPublicityId(publicity.getPublicityId());
            } else {
                elevatorApplyUpdateDto.setApplyState(ElevatorApplyConstant.DECISION_FAIL);
            }
            elevatorApplyUpdateDto.setElevatorApplyId(checkedData.getElevatorApplyId());
            JsonResult<Boolean> updateResult = remoteElevatorApplyService.decisionUpdate(elevatorApplyUpdateDto);
            updateResult.getCheckedData();
        }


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
        JsonResult<ComplexDto> complex = remoteComplexService.getById(complexId);
        msg.setRangeList(Collections.singletonList(complex.getCheckedData().getDeptId()));
        msg.setPublishState(PublishState.PUBLISH);
        return msg;
    }

    public synchronized Long serialNumber(String key) {

        Boolean hsaKey = redisTemplate.hasKey(key);
        if (hsaKey) {
            return redisTemplate.opsForValue().increment(key);
        } else {
            long i = decisionMapper.selectSerialNumber();

            redisTemplate.opsForValue().set(key, i);
            return Long.valueOf(i);
        }
    }

    /**
     * 排序表决结果查看
     *
     * @param decision
     * @return
     */
    @Override
    public DecisionChartVo calculationChartSort(Decision decision) {
        Long decisionId = decision.getDecisionId();//业主决策ID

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
        Decision previous = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);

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
    public DecisionVo queryDecisionByIdNumber(Long decisionId, String idNumber) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (decision == null) {
            throw new ServiceException("决策数据不存在");
        }
        DecisionVo decisionVo = BeanUtil.copyProperties(decision, DecisionVo.class);

        DecisionPlayer player = new DecisionPlayer();
        player.setDecisionId(decisionId);
        player.setIdNumber(idNumber);
        List<DecisionPlayer> decisionPlayerList = decisionPlayerMapper.selectTMfDecisionPlayerList(player);
        if (ObjectUtil.isNotEmpty(decisionPlayerList)) {
            decisionVo.setDecisionRangeId(decisionPlayerList.get(0).getDecisionRangeId());
        }
        return decisionVo;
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
        com.zhishu.autonomy.decisionResult.domain.DecisionResult searchDto = new com.zhishu.autonomy.decisionResult.domain.DecisionResult();
        searchDto.setDecisionId(decisionResultCheck.getDecisionId());
        searchDto.setTheState(DataConstants.TheState.VALID);
        List<com.zhishu.autonomy.decisionResult.domain.DecisionResult> decisionResults = decisionResultMapper.selectTMfDecisionResultList(searchDto);
        if (decisionResults == null || decisionResults.size() == 0) {
            return JsonResult.fail("表决结果不存在");
        }
        com.zhishu.autonomy.decisionResult.domain.DecisionResult tmfDecisionR = decisionResults.get(0);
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
//                errorMsg = "本次表决结果满足双" + NumberUtil.toChineseIncludeUnit(stdTotalArea) + "分之" + NumberUtil
//                        .toChineseIncludeUnit(stdArea) + "参与且双" + NumberUtil.toChineseIncludeUnit(stdActualTotal) + "分之"
//                        + NumberUtil.toChineseIncludeUnit(stdAgree) + "同意条件,已符合通过要求,是否确认维护结果为" + midMsg
//                        + ",确认后将无法进行修改?";
                return JsonResult.fail("本次表决结果满足双" + NumberUtil.toChineseIncludeUnit(stdTotalArea) + "分之" + NumberUtil
                        .toChineseIncludeUnit(stdArea) + "参与且双" + NumberUtil.toChineseIncludeUnit(stdActualTotal) + "分之"
                        + NumberUtil.toChineseIncludeUnit(stdAgree) + "同意条件,已符合通过要求,是否确认维护结果为" + midMsg
                        + ",确认后将无法进行修改?");
            }
        }
        return JsonResult.success();
//        else {
//            if ("0".equals(decisionResultCheck.getResult())) {
//                log.info("此次表决结果未满足要求,选择通过");
//                errorMsg = "本次表决结果不满足双" + NumberUtil.toChineseIncludeUnit(stdTotalArea) + "分之" + NumberUtil
//                        .toChineseIncludeUnit(stdArea) + "参与且双" + NumberUtil.toChineseIncludeUnit(stdActualTotal) + "分之"
//                        + NumberUtil.toChineseIncludeUnit(stdAgree) + "同意条件，不符合通过要求，是否确认维护结果为通过，确认后将无法进行修改?";
//            } else {
//                log.info("此次表决结果未满足要求,未选择通过,不提示");
//                return JsonResult.success();
//            }
//        }
//        return JsonResult.fail(errorMsg);
    }

    @Override
    public List<JSONObject> getCategoryData(int year) {
        List<JSONObject> resList = new ArrayList<>();
        BigDecimal ownersNum = BigDecimal.ZERO;
        BigDecimal supervisoryNum = BigDecimal.ZERO;
        BigDecimal normalNum = BigDecimal.ZERO;
        BigDecimal optionNum = BigDecimal.ZERO;
        BigDecimal sortNum = BigDecimal.ZERO;
        List<DecisionEntity> decisionList = list(getScreenQueryWrapper(year));
        for (DecisionEntity decisionEntity : decisionList) {
            if (ObjectUtil.equals(decisionEntity.getRelBusinessType(), RelBusinessTypeConstant.OWNERS.getRelBusinessType())) {
                ownersNum = ownersNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getRelBusinessType(), RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType())) {
                supervisoryNum = supervisoryNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionType(), DecisionType.NORMAL)) {
                normalNum = normalNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionType(), DecisionType.OPTION)) {
                optionNum = optionNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionType(), DecisionType.SORT)) {
                sortNum = sortNum.add(BigDecimal.ONE);
            }
        }
        resList.add(JSONObject.parseObject("{\"name\":\"一般表决\",\"type\":\"normal\",\"num\":" + normalNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"选项表决\",\"type\":\"option\",\"num\":" + optionNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"排序表决\",\"type\":\"sort\",\"num\":" + sortNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"业委会选举\",\"type\":\"owners\",\"num\":" + ownersNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"监委会选举\",\"type\":\"supervisory\",\"num\":" + supervisoryNum.intValue() + "}"));
        return resList;
    }

    @Override
    public List<JSONObject> getProgressData(int year) {
        List<JSONObject> resList = new ArrayList<>();
        BigDecimal notStartNum = BigDecimal.ZERO;
        BigDecimal inTheElectionNum = BigDecimal.ZERO;
        BigDecimal electionEndNum = BigDecimal.ZERO;
        BigDecimal repealNum = BigDecimal.ZERO;
        BigDecimal postponeNum = BigDecimal.ZERO;
        List<DecisionEntity> decisionList = list(getScreenQueryWrapper(year));
        for (DecisionEntity decisionEntity : decisionList) {
            if (ObjectUtil.equals(decisionEntity.getDecisionState(), DecisionState.NOT_START)) {
                notStartNum = notStartNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionState(), DecisionState.IN_THE_ELECTION)) {
                inTheElectionNum = inTheElectionNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionState(), DecisionState.ELECTION_END)) {
                electionEndNum = electionEndNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionState(), DecisionState.REPEAL)) {
                repealNum = repealNum.add(BigDecimal.ONE);
                continue;
            }
            if (ObjectUtil.equals(decisionEntity.getDecisionState(), DecisionState.POSTPONE)) {
                postponeNum = postponeNum.add(BigDecimal.ONE);
            }
        }
        resList.add(JSONObject.parseObject("{\"name\":\"表决总数\",\"type\":\"total\",\"num\":" + notStartNum.add(inTheElectionNum).add(electionEndNum).add(repealNum).add(postponeNum).intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"表决完成\",\"type\":\"electionEnd\",\"num\":" + electionEndNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"表决中\",\"type\":\"inTheElection\",\"num\":" + inTheElectionNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"未开始\",\"type\":\"notStart\",\"num\":" + notStartNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"撤销\",\"type\":\"repeal\",\"num\":" + repealNum.intValue() + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"延期\",\"type\":\"postpone\",\"num\":" + postponeNum.intValue() + "}"));
        return resList;
    }

    @Override
    public List<JSONObject> getRegionData(int year) {
        List<JSONObject> resList = new ArrayList<>();
        LambdaQueryWrapper<DecisionEntity> queryWrapper = getScreenQueryWrapper(year);
        queryWrapper.isNotNull(DecisionEntity::getRegion);
        List<DecisionEntity> decisionList = list(queryWrapper);
        Map<String, Long> regionCountMap = decisionList.stream()
                .collect(Collectors.groupingBy(DecisionEntity::getRegion, Collectors.counting()));
        resList.add(JSONObject.parseObject("{\"name\":\"高新区\",\"type\":\"320505\",\"num\":" + regionCountMap.getOrDefault("320505", 0L) + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"吴中区\",\"type\":\"320506\",\"num\":" + regionCountMap.getOrDefault("320506", 0L) + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"相城区\",\"type\":\"320507\",\"num\":" + regionCountMap.getOrDefault("320507", 0L) + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"姑苏区\",\"type\":\"320508\",\"num\":" + regionCountMap.getOrDefault("320508", 0L) + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"吴江区\",\"type\":\"320509\",\"num\":" + regionCountMap.getOrDefault("320509", 0L) + "}"));
        resList.add(JSONObject.parseObject("{\"name\":\"工业园区\",\"type\":\"320513\",\"num\":" + regionCountMap.getOrDefault("320513", 0L) + "}"));
        resList.sort(Comparator.comparingLong(o -> (o.getLong("num"))));
        Collections.reverse(resList);
        return resList;
    }

    @Override
    public List<JSONObject> getResultData(int year) {
        List<JSONObject> resList = new ArrayList<>();
        LambdaQueryWrapper<DecisionEntity> queryWrapper = getScreenQueryWrapper(year);
        queryWrapper.isNotNull(DecisionEntity::getResult);
        queryWrapper.in(DecisionEntity::getRelBusinessType,
                RelBusinessTypeConstant.OWNERS.getRelBusinessType(),
                RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType());
        List<DecisionEntity> decisionList = list(queryWrapper);
        // 按月份分组，然后在每个分组中按 voteWay 分组并统计数量
        Map<Integer, Map<String, Long>> result = decisionList.stream()
                .collect(Collectors.groupingBy(
                        decision -> {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(decision.getUpdateTime());
                            return calendar.get(Calendar.MONTH) + 1; // 月份从 0 开始，加 1 转换为常规月份
                        },
                        Collectors.groupingBy(
                                DecisionEntity::getResult,
                                Collectors.counting()
                        )
                ));
        // 初始化两个列表，分别存储 voteWay 为 1 和 2 的数量
        List<Long> passNums = new ArrayList<>(Collections.nCopies(12, 0L));
        List<Long> unPassNums = new ArrayList<>(Collections.nCopies(12, 0L));
        // 遍历 result，填充两个列表
        for (Map.Entry<Integer, Map<String, Long>> entry : result.entrySet()) {
            int month = entry.getKey();
            Map<String, Long> voteWayCounts = entry.getValue();

            // 获取 voteWay 为 1 和 2 的数量
            passNums.set(month - 1, voteWayCounts.getOrDefault(DecisionResultConstant.PASS, 0L));
            unPassNums.set(month - 1, voteWayCounts.getOrDefault(DecisionResultConstant.NO_PASS, 0L) + voteWayCounts.getOrDefault(DecisionResultConstant.INVALID, 0L));
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("valid", passNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("noValid", unPassNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("month", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12});
        return Collections.singletonList(jsonObject);
    }

    @Override
    public Map<Integer, Long> getOwnersData(int year, String relBusinessType) {
        LambdaQueryWrapper<DecisionEntity> queryWrapper = getScreenQueryWrapper(year);
        queryWrapper.eq(DecisionEntity::getRelBusinessType, relBusinessType);
        List<DecisionEntity> decisionList = list(queryWrapper);
        return decisionList.stream()
                .collect(Collectors.groupingBy(
                        decision -> {
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(decision.getUpdateTime());
                            return calendar.get(Calendar.MONTH) + 1; // 月份从 0 开始，加 1 转换为常规月份
                        },
                        Collectors.counting()
                ));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResult decisionPostpone(Decision decision) {
        //获取表决主数据
        Decision previous = decisionMapper.selectTMfOwnerDecisionByDecisionId(decision.getDecisionId());
        if(ObjectUtil.isEmpty(previous)){
            throw new ServiceException("表决数据不存在");
        }
        if (!previous.getDecisionState().equals(DecisionState.ELECTION_END)) {
            throw new ServiceException("表决未完成不允许延期");
        }
        if(StrUtil.isNotBlank(previous.getResult())){
            throw new ServiceException("表决结果已维护,不允许延期");
        }
        String postponeReason = decision.getPostponeReason();
        if (postponeReason == null) {
            throw new ServiceException("延期说明不能为空");
        }
        decision.setDecisionEndTime(decision.getPostponeDate());
        decision.setPostponeDate(DateUtils.getNowDate());
        decision.setPostponeReason(postponeReason);
        decision.setPostponeUser(SecurityUtils.getUsername());
        decision.setUpdateTime(DateUtils.getNowDate());
        decision.setUpdateUser(SecurityUtils.getUsername());
        decision.setDecisionState(DecisionState.IN_THE_ELECTION);
        decisionMapper.updateTMfOwnerDecision(decision);

        //发送消息
        sendDeptMsg(previous.getDecisionTitle(), previous.getComplexId(),
                msgTemplateProperties.getDecisonResult(), previous, null);
        return JsonResult.success();
    }

    private Map<String, String> dealData(com.zhishu.autonomy.decisionResult.domain.DecisionResult tmfDecisionR) {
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

    public void recoverMainObjFeeDtl(Decision decision) {
        Long decisionId = decision.getDecisionId();
        Decision previous = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (RelBusinessTypeConstant.BUDGET.getRelBusinessType().equals(previous.getRelBusinessType())
                || RelBusinessTypeConstant.FIANL.getRelBusinessType().equals(previous.getRelBusinessType())) {
            //TODO 维修资金相关修改
            /*com.zhishu.maintenance.api.maintenanceObject.domain.Decision maintenanceObjectDecision =
                    BeanUtil.copyProperties(previous, com.zhishu.maintenance.api.maintenanceObject.domain.Decision.class);
            JsonResult<Boolean> jsonResult = remoteMaintenanceObjectService.recoverMainObjFeeDtl(maintenanceObjectDecision);
            jsonResult.getCheckedData();*/
        }
        //加梯申请
        if (RelBusinessTypeConstant.ELEVATOR_APPLY.getRelBusinessType().equals(previous.getRelBusinessType())) {
            ElevatorApplyUpdateDto elevatorApplyUpdateDto = new ElevatorApplyUpdateDto();
            elevatorApplyUpdateDto.setElevatorApplyId(previous.getRelBusiness());
            elevatorApplyUpdateDto.setDecisionId(null);
            elevatorApplyUpdateDto.setApplyState(ElevatorApplyConstant.ACCEPT_SUCCESS);
            JsonResult<Boolean> decisionResult = remoteElevatorApplyService.decisionUpdate(elevatorApplyUpdateDto);
            decisionResult.getCheckedData();
        }
    }

    /**
     * 选项占比计算
     */
    public void tMfOptionsRatioCom(List<com.zhishu.autonomy.decisionOption.domain.DecisionOption> decisionOptions, DecisionChartVo decisionChartVo,
                                   List<DecisionWeightRange> decisionWeightRanges
            , List<DecisionRange> decisionRangeList, boolean boo) {
        if (decisionOptions != null && decisionOptions.size() > 0) {
            for (com.zhishu.autonomy.decisionOption.domain.DecisionOption mfOption : decisionOptions) {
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
    public void decisionTimeJY(Decision decision, boolean boo) {
        // bug15038 【维修资金】从项目结算中的，结算表决发起多对象表决，表决时间选择已过去的时间，还能提交和提前表决
        Date decisionStartTime = decision.getDecisionStartTime();
        Date decisionEndTime = decision.getDecisionEndTime();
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
    public int updateDecisionPlayerAndWeight(Decision decision) {
        log.info("ks updateDecisionPlayerAndWeight start >>>>>>>>>>>");
        Decision previous = decisionMapper.selectTMfOwnerDecisionByDecisionId(
                decision.getDecisionId());

        String key = "decision" + previous.getDecisionId();
        Boolean aBoolean = redisTemplate.hasKey(key);

        if (aBoolean) {
            throw new ServiceException("该表决权数更新正在进行中");
        } else {
            redisTemplate.opsForValue().set(key, previous.getDecisionId(), 24, TimeUnit.HOURS);
        }

        int i = 0;
        try {
            i = updateDecisionPlayerAndWeight(decision, key);
        } catch (Exception e) {
            if (redisTemplate.hasKey(key)) {
                redisTemplate.delete(key);
            }
            log.error("异常：", e);
            throw new ServiceException("该表决权数更新异常" + e.getMessage());
        }

        return i;
    }

    private int updateDecisionPlayerAndWeight(Decision decision, String key) throws Exception {
        log.info("ks updateDecisionPlayerAndWeight start >>>>>>>>>>>");
        long startTime = System.currentTimeMillis();
        Long decisionId = decision.getDecisionId();
        if (decisionId == null) {
            return 0;
        }

        decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);

        // 比较有变化的房屋
        List<Long> houseChangeList = compareHouseNum(decisionId);
        if (houseChangeList != null && houseChangeList.size() > 0) {
            decisionPlayerMapper.deleteByHouseIdDecisionId(decisionId, houseChangeList);
        } else {
            //删除决策下所有的决策参与人
            //            decisionPlayerMapper.deleteByDecisionId(decisionId);
        }

        //删出决策下所有的权数范围
        decisionWeightRangeMapper.deleteByDecisionId(decision.getDecisionId());
        long beforInitialTime = System.currentTimeMillis();
        log.info("权数更新 初始化之前耗时,time:{}", beforInitialTime - startTime);
        //初始化权利人
        if (houseChangeList != null && houseChangeList.size() > 0) {
            initializePlayer(decision, houseChangeList);
        }

        long beforeInRange = System.currentTimeMillis();
        decisionWeightRangeService.initialize(decision.getDecisionId());
        log.info("初始化权利人,初始化权数范围总耗时耗时:{}", System.currentTimeMillis() - beforeInRange);

        long afterInitialTime = System.currentTimeMillis();
        log.info("权数更新 初始化共计耗时,time:{}", afterInitialTime - beforInitialTime);
        //将之前的结果重新的放进权数范围表
        updateWeight(decision);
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
    public void updateWeight(Decision decision) throws Exception {
        Long decisionId = decision.getDecisionId();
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
                            if (decision.getDecisionType().equals(DecisionType.OPTION)) {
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
                //            log.debug("表决方式："+voteMethod);
                //            log.info("表决方式："+voteMethod);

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

    private LambdaQueryWrapper<DecisionEntity> getScreenQueryWrapper(int year) {
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);
        Date startDate = Date.from(startOfYear.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfYear.atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant());
        return new LambdaQueryWrapper<DecisionEntity>()
                .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
                .ge(DecisionEntity::getDecisionStartTime, startDate)
                .le(DecisionEntity::getDecisionStartTime, endDate);
    }

    /**
     * 同步主决策范围
     *
     * @param tMfOwnerDecision 议题信息
     */
    private void syncMainDecisionRange(Decision tMfOwnerDecision) {
        Long decisionManageId = tMfOwnerDecision.getDecisionManageId();
        if (ObjectUtil.isNull(decisionManageId)) {
            return;
        }
        List<DecisionRange> tMfDecisionRanges = decisionRangeMapper.selectDecisionRangeListByDecisionManageIds(Collections.singletonList(decisionManageId));
        if (CollUtil.isEmpty(tMfDecisionRanges)) {
            return;
        }
        List<DecisionRange> insertList = tMfDecisionRanges.stream()
                .filter(x -> DataConstants.TheState.VALID.equals(x.getTheState()))
                .map(x -> {
                    DecisionRange tMfDecisionRange = BeanUtil.copyProperties(x, DecisionRange.class);
                    tMfDecisionRange.setDecisionId(tMfOwnerDecision.getDecisionId());
                    tMfDecisionRange.setDecisionRangeId(null);
                    tMfDecisionRange.setDecisionManageId(null);
                    tMfDecisionRange.setDeptId(tMfOwnerDecision.getDeptId());
                    return tMfDecisionRange;
                }).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(insertList)) {
            List<List<DecisionRange>> partitions = CollUtil.split(insertList, 200);
            for (List<DecisionRange> batch : partitions) {
                decisionRangeMapper.batchInsertObject(batch);
            }
            tMfOwnerDecision.setTotalHouse((long) tMfDecisionRanges.size());
            tMfOwnerDecision.setTotalArea(tMfDecisionRanges.stream().map(DecisionRange::getActualarea).reduce(BigDecimal.ZERO, BigDecimal::add));
            decisionMapper.updateHouseInfo(tMfOwnerDecision);
        }
    }

    /**
     * 处理议题选项
     *
     * @param ownerDecision 议题信息
     * @param businessType  业务类型
     */
    private void decisionOptionHandle(Decision ownerDecision, BusinessType businessType) {
        //先清空议题下的选项
        decisionOptionMapper.deleteTMfOptionByDecisionId(ownerDecision.getDecisionId());
        //如果选项不为空，则处理新增
        List<DecisionOption> tMfOptionList = ownerDecision.getDecisionOptionList();
        if (CollUtil.isNotEmpty(tMfOptionList)) {
            tMfOptionList.forEach(x -> {
                x.setDecisionOptionId(null);
                x.setDecisionId(ownerDecision.getDecisionId());
                x.setCreateTime(DateUtils.getNowDate());
                x.setCreateUser(SecurityUtils.getUsername());
                x.setBizState(FlowableConstants.BizState.READ_COMMITTED);
                x.setTheState(DataConstants.TheState.VALID);
                x.setDeptId(ownerDecision.getDeptId());
            });
            if (BusinessType.INSERT.equals(businessType)) {
                if (OptionType.RADIO.equals(ownerDecision.getOptionType())) {
                    tMfOptionList.forEach(x -> {
                        x.setScore("1");
                        x.setAreaSocre("0");
                        x.setWeightSocre("0");
                    });
                }
            }
            decisionOptionMapper.batchInsertObject(tMfOptionList);
            ownerDecision.setOptionNum(tMfOptionList.size());
        } else {
            ownerDecision.setOptionNum(0);
        }
        //更新议题选项数据
        decisionMapper.updateTMfOwnerDecision(ownerDecision);
    }

    private List<AttachmentVo> getAttachmentVoList(Long decisionId) {
        AttachmentRequestVo attachmentRequestVo = new AttachmentRequestVo();
        attachmentRequestVo.setBusId(String.valueOf(decisionId));
        attachmentRequestVo.setBusCode(AttachmentBusCode.OPTION);
        JsonResult<List<AttachmentVo>> jsonResult = remoteAttachmentService.list(attachmentRequestVo);
        if (jsonResult.isSuccess()) {
            return jsonResult.getData();
        }
        return null;
    }

    private void decisionFileHandle(Decision ownerDecision) {
        //先清空议题下的附件
        List<AttachmentVo> ownerFiles2 = remoteAttachmentService.list(AttachmentRequestVo.builder()
                .busId(String.valueOf(ownerDecision.getDecisionId()))
                .busCode(AttachmentBusCode.OPTION)
                .build()).getCheckedData();
        if (CollUtil.isNotEmpty(ownerFiles2)) {
            ownerFiles2.forEach(item -> remoteAttachmentService.deleteById(item.getAttachmentId()));
        }
        //附件处理
        List<AttachmentVo> attachmentVos = ownerDecision.getOwnerFileList();
        if (attachmentVos != null) {
            for (AttachmentVo attachmentVo : attachmentVos) {
                attachmentVo.setBusId(String.valueOf(ownerDecision.getDecisionId()));
                attachmentVo.setBusCode(AttachmentBusCode.OPTION);
                attachmentVo.setCreateUser(SecurityUtils.getUsername());
                attachmentVo.setCreateTime(DateUtils.getNowDate());
                attachmentVo.setAttachmentId(null);
                remoteAttachmentService.add(attachmentVo);
            }
        }
    }
}
