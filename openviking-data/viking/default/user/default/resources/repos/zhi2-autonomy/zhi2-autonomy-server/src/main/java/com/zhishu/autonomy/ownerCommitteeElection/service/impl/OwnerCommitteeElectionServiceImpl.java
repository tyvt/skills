package com.zhishu.autonomy.ownerCommitteeElection.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.api.decision.constant.RelBusinessTypeConstant;
import com.zhishu.autonomy.api.decision.domain.DecisionGroupDto;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decision.domain.OwnerDecisionOptionDto;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmQueryDto;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmVo;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.mapper.OwnerCommitteeCandidateMapper;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain.OwnerCommitteeCandidateGroup;
import com.zhishu.autonomy.ownerCommitteeCandidateGroup.mapper.OwnerCommitteeCandidateGroupMapper;
import com.zhishu.autonomy.ownerCommitteeElection.constant.OwnerCommitteeElectionBusinessType;
import com.zhishu.autonomy.ownerCommitteeElection.constant.OwnerCommitteeElectionConstant;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElectionDecision;
import com.zhishu.autonomy.ownerCommitteeElection.mapper.OwnerCommitteeElectionMapper;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRange;
import com.zhishu.autonomy.ownerCommitteeElectionRange.mapper.OwnerCommitteeElectionRangeMapper;
import com.zhishu.autonomy.ownerCommitteeElectionRange.service.OwnerCommitteeElectionRangeService;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.preparatoryRange.domain.PreparatoryRange;
import com.zhishu.autonomy.preparatoryRange.service.PreparatoryRangeService;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.domain.AjaxResult;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.redis.service.RedisService;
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
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.complexRange.RemoteComplexRangeService;
import com.zhishu.property.api.complexRange.domain.ComplexRangeVo;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 业委会选举申请Service业务层处理
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class OwnerCommitteeElectionServiceImpl extends ServiceImpl<OwnerCommitteeElectionMapper, OwnerCommitteeElection> implements OwnerCommitteeElectionService {

    @Autowired
    private SqlSessionUtil sqlSessionUtil;

    @Autowired
    private RedisTemplate redisTemplate;

    @Resource
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    private OwnerCommitteeElectionRangeService rangeApplyService;

    @Resource
    private OwnerCommitteeElectionMapper ownerCommitteeElectionMapper;

    @Resource
    private OwnerCommitteeCandidateMapper ownerCommitteeCandidateMapper;

    @Resource
    private OwnerCommitteeCandidateGroupMapper ownerCommitteeCandidateGroupMapper;

    @Resource
    private OwnerCommitteeElectionRangeMapper ownerCommitteeElectionRangeMapper;

    @Autowired
    private OwnerCandidateConfirmService ownerCandidateConfirmService;

    @Autowired
    private RemoteComplexRangeService remoteComplexRangeService;

    @Autowired
    private RemoteHouseService remoteHouseService;

    @Autowired
    private DecisionService decisionService;

    @Autowired
    private RemoteAttachmentService remoteAttachmentService;

    @Autowired
    private PreparatoryApplyService preparatoryApplyService;

    @Autowired
    private PreparatoryRangeService preparatoryRangeService;

    @Autowired
    private RemoteComplexService remoteComplexService;

    @Autowired
    private RedisService redisService;

    /**
     * 查询业委会选举申请列表
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 业委会选举申请
     */
    @Override
    public List<OwnerCommitteeElection> list(OwnerCommitteeElection ownerCommitteeElection) {
        ownerCommitteeElection.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeElectionMapper.selectCommitteeElectionList(ownerCommitteeElection);
    }

    /**
     * 查询业委会选举申请
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 业委会选举申请
     */
    @Override
    public OwnerCommitteeElection getByCommitteeElectionId(Long committeeElectionId) {
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);
        if(Objects.isNull(ownerCommitteeElection)){
            return ownerCommitteeElection;
        }
        //分组
        if ("0".equals(ownerCommitteeElection.getDecisionWay())) {
            OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup = new OwnerCommitteeCandidateGroup();
            ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
            ownerCommitteeCandidateGroup.setCommitteeElectionId(committeeElectionId);
            List<OwnerCommitteeCandidateGroup> tMfGroupApplies = ownerCommitteeCandidateGroupMapper.selectCommitteeCandidateGroupList(ownerCommitteeCandidateGroup);
            Long num = 0L;
            if (tMfGroupApplies.size() > 0) {
                for (OwnerCommitteeCandidateGroup mfGroupApply : tMfGroupApplies) {
                    Long optionNum = mfGroupApply.getCommitteeCandidateNum();
                    num = num + optionNum;
                }
                ownerCommitteeElection.setMixOptionNum(num);
                ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
            }
        }
        OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
        ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeCandidate.setCommitteeElectionId(committeeElectionId);
        List<OwnerCommitteeCandidate> tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
        if (tMfOptionApplies.size() > 0) {
            ownerCommitteeElection.setOptionNum(Long.valueOf(tMfOptionApplies.size()));
            ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
        }
        return ownerCommitteeElection;
    }

    /**
     * 新增业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    /**
     * 校验最少/最多选举委员数：必填、正整数、min≤max、候选数≥最多。
     * decisionWay=="0"（分组模式）前端字段 disabled、非必填，沿用历史 null→0 兜底并跳过强校验。
     *
     * @param e 单据
     * @param candidateCount 候选人数，null 表示当前分支不校验候选数上限
     */
    private void checkOptionNum(OwnerCommitteeElection e, Integer candidateCount) {
        Long min = e.getMinOptionNum();
        Long max = e.getMixOptionNum();
        if ("0".equals(e.getDecisionWay())) {
            // 分组模式：字段非必填，沿用历史 null→0 兜底
            if (min == null) {
                e.setMinOptionNum(0L);
            }
            if (max == null) {
                e.setMixOptionNum(0L);
            }
            return;
        }
        if (min == null || min <= 0) {
            throw new ServiceException("最少选举委员数必须为正整数");
        }
        if (max == null || max <= 0) {
            throw new ServiceException("最多选举委员数必须为正整数");
        }
        if (min > max) {
            throw new ServiceException("最少选举委员数不能大于最多选举委员数");
        }
        if (candidateCount != null && max > candidateCount) {
            throw new ServiceException("最多选举委员数不能大于候选人数量【" + candidateCount + "】");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCommitteeElection ownerCommitteeElection) {
        if (ownerCommitteeElection.getComplexId() == null) {
            throw new ServiceException("物业管理区域不能为空");
        }
        OwnerCandidateConfirmQueryDto confirmQueryDto = new OwnerCandidateConfirmQueryDto();
        confirmQueryDto.setBusinessType(CollectBusinessTypeConstant.COMMITTEE);
        if(ownerCommitteeElection.getPreparatoryApplyId() != null) {
            confirmQueryDto.setPreparatoryApplyId(ownerCommitteeElection.getPreparatoryApplyId());
            List<OwnerCandidateConfirmVo> confirmVos = ownerCandidateConfirmService.list(confirmQueryDto);
            if (CollectionUtils.isEmpty(confirmVos)) {
                throw new ServiceException("筹建申请尚未完成业委会选举征集确认单！");
            }
            Optional<OwnerCandidateConfirmVo> latestConfirm = confirmVos.stream().max((c1, c2) -> c1.getCreateTime().compareTo(c2.getCreateTime()));
            if (!latestConfirm.isPresent()) {
                throw new ServiceException("筹建申请尚未完成业委会选举征集确认单！");
            }
            if (!FlowableConstants.BizState.FINISHED.equals(latestConfirm.get().getBizState())) {
                throw new ServiceException("业委会选举征集确认单未备案！");
            }
            if (!PublicityConclusion.PASS.equals(latestConfirm.get().getPublicityConclusion())) {
                throw new ServiceException("业委会选举征集确认单未公示通过！");
            }
            ownerCommitteeElection.setCandidateConfirmId(latestConfirm.get().getCandidateConfirmId());
            List<OwnerCommitteeCandidate> ownerCommitteeCandidates = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(ownerCommitteeElection.getCandidateConfirmId());
            checkOptionNum(ownerCommitteeElection, ownerCommitteeCandidates.size());
        }else {
            checkOptionNum(ownerCommitteeElection, null);
        }
        ownerCommitteeElection.setCommitteeElectionCode(getCode(ownerCommitteeElection));
        ownerCommitteeElection.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        ownerCommitteeElection.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        ownerCommitteeElection.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeElection.setCreateUser(SecurityUtils.getUsername());

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommitteeElection.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        ownerCommitteeElection.setDeptId(complex.getDeptId());
        ownerCommitteeElection.setCreateTime(DateUtils.getNowDate());
        ownerCommitteeElection.setRegion(complex.getRegion());
        ownerCommitteeElectionMapper.insertCommitteeElection(ownerCommitteeElection);
        insertRangeApply(ownerCommitteeElection);
        if (ownerCommitteeElection.getPreparatoryApplyId() != null) {
            //确认单关联状态修改
            OwnerCandidateConfirm candidateConfirm = ownerCandidateConfirmService.getById(ownerCommitteeElection.getCandidateConfirmId());
            candidateConfirm.setBusinessId(ownerCommitteeElection.getCommitteeElectionId());
            ownerCandidateConfirmService.updateById(candidateConfirm);
        }
        return ownerCommitteeElection.getCommitteeElectionId();
    }

    public void insertRangeApply(OwnerCommitteeElection ownerCommitteeElection) {
        List<HouseVo> houseList = new ArrayList<>();
        Long complexId = ownerCommitteeElection.getComplexId();//物业小区Id
        //查出物业小区下所有的楼幢
        JsonResult<List<ComplexRangeVo>> complexRangeListResult = remoteComplexRangeService.listByComplexId(complexId);
        if (complexRangeListResult.isError() || ObjectUtil.isEmpty(complexRangeListResult.getData())) {
            throw new ServiceException("小区范围查询失败");
        }
        List<ComplexRangeVo> complexRangeList = complexRangeListResult.getData();
        //根据楼幢查出物业小区下所有户室
        if (complexRangeList != null && complexRangeList.size() > 0) {
            Long[] buildingVIds = complexRangeList.stream()
                    .map(ComplexRangeVo::getBuildingVId)
                    .toArray(Long[]::new);
            JsonResult<List<HouseVo>> houseListResult = remoteHouseService.listByBuildingVIds(buildingVIds);
            if (houseListResult.isError()) {
                throw new ServiceException("通过楼栋版本ID列表查询房屋失败");
            }
            houseList = houseListResult.getData();
        }
        //根据楼幢查出物业小区下所有户室
        if (ObjectUtil.isEmpty(houseList)) {
            throw new ServiceException("未查询到房屋信息");
        }
        BigDecimal totalArea = BigDecimal.valueOf(0.00);
        List<OwnerCommitteeElectionRange> ownerCommitteeElectionRangeList = rangeApplyService.listByHouseVo(ownerCommitteeElection, houseList);
        if (CollUtil.isNotEmpty(ownerCommitteeElectionRangeList)) {
            totalArea = ownerCommitteeElectionRangeList.stream()
                    .map(OwnerCommitteeElectionRange::getActualarea)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        try {
            ownerCommitteeElectionRangeMapper.deleteCommitteeElectionRangeByOwnerApplyId(ownerCommitteeElection.getCommitteeElectionId());
            sqlSessionUtil.batchSave(ownerCommitteeElectionRangeList, OwnerCommitteeElectionRangeMapper.class.getName(), "batchInsertObject");
        } catch (Exception e) {
            throw new ServiceException("新增状态失败:" + e.getMessage());
        }

        OwnerCommitteeElection ownerCommitteeElectionFrom = new OwnerCommitteeElection();
        ownerCommitteeElectionFrom.setTotalArea(totalArea);
        ownerCommitteeElectionFrom.setCommitteeElectionId(ownerCommitteeElection.getCommitteeElectionId());
        ownerCommitteeElectionFrom.setTotalHouse(Long.valueOf(houseList.size()));
        ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElectionFrom);

    }


    /**
     * 修改业委会选举申请
     *
     * @param ownerCommitteeElection 业委会选举申请
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck(tableNames = "t_owner_committee_election")
    public int update(OwnerCommitteeElection ownerCommitteeElection) {
        ownerCommitteeElection.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeElection.setUpdateTime(DateUtils.getNowDate());
        if(ownerCommitteeElection.getPreparatoryApplyId()==null){
            ownerCommitteeElection.setCandidateConfirmId(null);
            checkOptionNum(ownerCommitteeElection, null);
        }else {
            OwnerCandidateConfirmQueryDto confirmQueryDto = new OwnerCandidateConfirmQueryDto();
            confirmQueryDto.setBusinessType(CollectBusinessTypeConstant.COMMITTEE);
            confirmQueryDto.setPreparatoryApplyId(ownerCommitteeElection.getPreparatoryApplyId());
            List<OwnerCandidateConfirmVo> confirmVos = ownerCandidateConfirmService.list(confirmQueryDto);
            if (CollectionUtils.isEmpty(confirmVos)) {
                throw new ServiceException("筹建申请尚未完成业委会选举征集确认单！");
            }
            Optional<OwnerCandidateConfirmVo> latestConfirm = confirmVos.stream().max((c1, c2) -> c1.getCreateTime().compareTo(c2.getCreateTime()));
            if (!latestConfirm.isPresent()) {
                throw new ServiceException("筹建申请尚未完成业委会选举征集确认单！");
            }
            if (!FlowableConstants.BizState.FINISHED.equals(latestConfirm.get().getBizState())) {
                throw new ServiceException("业委会选举征集确认单未备案！");
            }
            if (!PublicityConclusion.PASS.equals(latestConfirm.get().getPublicityConclusion())) {
                throw new ServiceException("业委会选举征集确认单未公示通过！");
            }
            ownerCommitteeElection.setCandidateConfirmId(latestConfirm.get().getCandidateConfirmId());
            List<OwnerCommitteeCandidate> ownerCommitteeCandidates = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(ownerCommitteeElection.getCandidateConfirmId());
            checkOptionNum(ownerCommitteeElection, ownerCommitteeCandidates.size());
        }
        OwnerCommitteeElection oldCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(ownerCommitteeElection.getCommitteeElectionId());
        if (oldCommitteeElection == null){
            throw new ServiceException("单据不存在");
        }
        // 已备案单据不允许改动最少/最多选举委员数（分组模式字段 disabled，非必填，不拦截）
        if (!"0".equals(ownerCommitteeElection.getDecisionWay())
                && FlowableConstants.BizState.FINISHED.equals(oldCommitteeElection.getBizState())
                && (ObjectUtil.notEqual(oldCommitteeElection.getMinOptionNum(), ownerCommitteeElection.getMinOptionNum())
                    || ObjectUtil.notEqual(oldCommitteeElection.getMixOptionNum(), ownerCommitteeElection.getMixOptionNum()))) {
            throw new ServiceException("单据已备案，不能修改最少/最多选举委员数");
        }
        //确认单关联状态修改
        OwnerCandidateConfirm oldCandidateConfirm = ownerCandidateConfirmService.getByBusinessId(ownerCommitteeElection.getCommitteeElectionId());

        if (!oldCommitteeElection.getComplexId().equals(ownerCommitteeElection.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommitteeElection.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            ownerCommitteeElection.setDeptId(complexResult.getData().getDeptId());
            ownerCommitteeElection.setRegion(complexResult.getData().getRegion());
        }
        if (oldCommitteeElection.getCandidateConfirmId()!=null && ObjectUtil.notEqual(ownerCommitteeElection.getCandidateConfirmId(),oldCommitteeElection.getCandidateConfirmId())){
            oldCandidateConfirm.setBusinessId(null);
            ownerCandidateConfirmService.updateById(oldCandidateConfirm);
        }
        if (null != ownerCommitteeElection.getCandidateConfirmId()) {
            OwnerCandidateConfirm candidateConfirm = ownerCandidateConfirmService.getById(ownerCommitteeElection.getCandidateConfirmId());
            if (null != candidateConfirm) {
                if (null != candidateConfirm.getBusinessId() && !candidateConfirm.getBusinessId().equals(ownerCommitteeElection.getCommitteeElectionId())) {
                    throw new ServiceException("当前确认单已经被关联");
                }
                candidateConfirm.setBusinessId(ownerCommitteeElection.getCommitteeElectionId());
                candidateConfirm.setDeptId(ownerCommitteeElection.getDeptId());
                ownerCandidateConfirmService.updateById(candidateConfirm);
            }
            List<OwnerCommitteeCandidate> ownerCommitteeCandidates = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(ownerCommitteeElection.getCandidateConfirmId());
            checkOptionNum(ownerCommitteeElection, ownerCommitteeCandidates.size());
            if (oldCommitteeElection.getCandidateConfirmId() == null){
                ownerCommitteeCandidateMapper.deleteCommitteeCandidateByCommitteeElectionId(ownerCommitteeElection.getCommitteeElectionId());
            }
        }else {
            // 直接关联物业管理区域
            if(oldCandidateConfirm != null){
                oldCandidateConfirm.setBusinessId(null);
                ownerCandidateConfirmService.updateById(oldCandidateConfirm);
            }
            if (!oldCommitteeElection.getComplexId().equals(ownerCommitteeElection.getComplexId())){
                //查询物业小区
                JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommitteeElection.getComplexId());
                if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                    throw new ServiceException("小区不存在");
                }
                ownerCommitteeElection.setDeptId(complexResult.getData().getDeptId());
                ownerCommitteeElection.setRegion(complexResult.getData().getRegion());
            }
        }
        if(!Objects.equals(oldCommitteeElection.getComplexId(), ownerCommitteeElection.getCommitteeElectionId())){
            insertRangeApply(ownerCommitteeElection);
        }
        return ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
    }

    @Override
    public int updateByDecisionResult(OwnerCommitteeElection ownerCommitteeElection) {
        return ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
    }

    /**
     * 获取 编号前缀
     * @param ownerCommitteeElection
     * @return
     */
    private String getCode(OwnerCommitteeElection ownerCommitteeElection) {
        String prefix = "YWSQ";
        if(StrUtil.isNotBlank(ownerCommitteeElection.getBusinessType())){
            if (ownerCommitteeElection.getBusinessType().equals(OwnerCommitteeElectionBusinessType.SUPERVISORY)) {
                prefix = "JWSQ";
            }
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        String date = dateFormat.format(new Date());
        String redisKey = OwnerCommitteeElectionConstant.CODE_REDIS_KEY + prefix + date;
        Long count = redisService.increment(redisKey);
        if (count == 1) {
            redisService.expire(redisKey, 24 * 60 * 60);
        }
        // 格式化为六位数字
        String sequence = String.format("%06d", count);
        if (count > 999999) {
            sequence = String.valueOf(count);
        }
        // 返回完整编号
        return prefix + date + sequence;
    }

    /**
     * 批量删除业委会选举申请
     *
     * @param ownerApplyIds 需要删除的业委会选举申请主键
     * @return 结果
     */
    @Override
    @PreUpdateCheck(tableNames = "t_owner_committee_election")
    public int deleteByIds(Long[] ownerApplyIds) {
        for (Long committeeElectionId : ownerApplyIds) {
            ownerCommitteeCandidateGroupMapper.deleteCommitteeCandidateGroupByCommitteeElectionId(committeeElectionId);
            ownerCommitteeCandidateMapper.deleteCommitteeCandidateByCommitteeElectionId(committeeElectionId);
            ownerCommitteeElectionRangeMapper.deleteCommitteeElectionRangeByOwnerApplyId(committeeElectionId);
        }
        List<OwnerCandidateConfirm> candidateConfirms = ownerCandidateConfirmService.listByBusinessIds(Arrays.asList(ownerApplyIds));
        if (CollectionUtils.isNotEmpty(candidateConfirms)) {
            candidateConfirms.forEach(c -> {
                c.setBusinessId(null);
            });
            ownerCandidateConfirmService.updateBatchById(candidateConfirms);
        }
        return ownerCommitteeElectionMapper.deleteCommitteeElectionByIds(ownerApplyIds);
    }

    /**
     * 删除业委会选举申请信息
     *
     * @param committeeElectionId 业委会选举申请主键
     * @return 结果
     */
    @Override
    public int deleteById(Long committeeElectionId) {
        OwnerCandidateConfirm candidateConfirm = ownerCandidateConfirmService.getByBusinessId(committeeElectionId);
        if (null != candidateConfirm) {
            candidateConfirm.setBusinessId(null);
            ownerCandidateConfirmService.updateById(candidateConfirm);
        }
        return ownerCommitteeElectionMapper.deleteCommitteeElectionById(committeeElectionId);
    }


    /**
     * 完成备案
     */
    public AjaxResult finishFiled(OwnerCommitteeElection detail) {

        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());
        detail.setUpdateUser(SecurityUtils.getUsername());
        detail.setUpdateTime(DateUtils.getNowDate());
        ownerCommitteeElectionMapper.updateCommitteeElection(detail);
        //非分组
        if ("1".equals(detail.getDecisionWay())) {
            OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup = new OwnerCommitteeCandidateGroup();
            ownerCommitteeCandidateGroup.setCommitteeElectionId(detail.getCommitteeElectionId());
            ownerCommitteeCandidateGroup.setCommitteeCandidateGroupName("默认分组");
            ownerCommitteeCandidateGroup.setCommitteeCandidateNum(detail.getMixOptionNum());
            ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
            ownerCommitteeCandidateGroupMapper.insertCommitteeCandidateGroup(ownerCommitteeCandidateGroup);
            OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
            ownerCommitteeCandidate.setCommitteeElectionId(detail.getCommitteeElectionId());
            ownerCommitteeCandidate.setCommitteeCandidateGroupId(ownerCommitteeCandidateGroup.getCommitteeCandidateGroupId());
            ownerCommitteeCandidateMapper.updateOptionByCommitteeCandidateId(ownerCommitteeCandidate);
        }
        return AjaxResult.success("提交成功");
    }

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    public void submit(SubmitInfoDto dto) {
        // 根据主键id查询数据是否存在
        Long id = dto.getId();

        OwnerCommitteeElection detail = ownerCommitteeElectionMapper.selectCommitteeElectionById(id);
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }
        // 校验候选人数量及委员数区间
        if (detail.getCandidateConfirmId() != null) {
            List<OwnerCommitteeCandidate> ownerCommitteeCandidates = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(detail.getCandidateConfirmId());
            checkOptionNum(detail, ownerCommitteeCandidates.size());
        }else {
            OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
            ownerCommitteeCandidate.setCommitteeElectionId(id);
            int candidateCount = ownerCommitteeCandidateMapper.selectCountByCommitteeCandidate(ownerCommitteeCandidate);
            checkOptionNum(detail, candidateCount);
        }
        List<OwnerCommitteeCandidate> tMfOptionApplies = null;
        if (OwnerCommitteeElectionBusinessType.SUPERVISORY.equals(detail.getBusinessType())) {
            // 监委会
            /*OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
            ownerCommitteeCandidate.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
            ownerCommitteeCandidate.setCommitteeElectionId(id);
            tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);*/
            tMfOptionApplies = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(detail.getCandidateConfirmId());
        } else {
            // 业委会
            tMfOptionApplies = ownerCommitteeCandidateMapper.selectListByCandidateConfirmId(detail.getCandidateConfirmId());
        }
        if (tMfOptionApplies == null || tMfOptionApplies.size() == 0) {
            throw new ServiceException("候选业主不能为空");
        }
        if (null == id) {
            throw new ServiceException("请选择单据！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            throw new ServiceException("单据已提交！");
        }
        if (!"1".equals(detail.getDecisionWay())) {
            for (OwnerCommitteeCandidate mfOptionApply : tMfOptionApplies) {
                if (mfOptionApply.getCommitteeCandidateGroupId() == null) {
                    throw new ServiceException("分组不能为空！");
                }
                mfOptionApply.setCommitteeElectionId(id);
            }
            OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup = new OwnerCommitteeCandidateGroup();
            ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
            ownerCommitteeCandidateGroup.setCommitteeElectionId(id);
            List<OwnerCommitteeCandidateGroup> tMfGroupApplies = ownerCommitteeCandidateGroupMapper.selectCommitteeCandidateGroupList(ownerCommitteeCandidateGroup);
            if (tMfGroupApplies == null || tMfGroupApplies.size() == 0) {
                throw new ServiceException("候选业主配置不能为空");
            }
        }
        tMfOptionApplies.forEach(s -> s.setCommitteeElectionId(id));
        ownerCommitteeCandidateMapper.batchUpdateCommitteeCandidate(tMfOptionApplies);

        dto.setDeptId(detail.getDeptId());
        Long deptId = SecurityUtils.getUserLoginInfo().getDeptId();
        if (dto.getDeptId() == null) {
            dto.setDeptId(deptId);
        }
        String submitTittle;
        if (OwnerCommitteeElectionBusinessType.SUPERVISORY.equals(detail.getBusinessType())) {
            submitTittle = "监委会选举：" + detail.getComplexName();
        } else {
            submitTittle = "业委会选举：" + detail.getComplexName();
        }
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
            ownerCommitteeElectionMapper.updateCommitteeElection(detail);
        }
    }


    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    public void approval(ApprovalInfoDto dto) {
        OwnerCommitteeElection detail = ownerCommitteeElectionMapper.selectCommitteeElectionById(dto.getDataId());
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finishFiled(detail);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<OwnerCommitteeElection> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(OwnerCommitteeElection::getCommitteeElectionId, detail.getCommitteeElectionId())
                        .set(OwnerCommitteeElection::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(OwnerCommitteeElection::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<OwnerCommitteeElection> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(OwnerCommitteeElection::getCommitteeElectionId, detail.getCommitteeElectionId())
                    .set(OwnerCommitteeElection::getBizState, approvalInfoVo.getBizState())
                    .set(OwnerCommitteeElection::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long decision(OwnerCommitteeElectionDecision dto) {
        Long committeeElectionId = dto.getCommitteeElectionId();
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);
        if (ownerCommitteeElection == null) {
            throw new ServiceException("选举申请不存在");
        }

        // 表决主表
        DecisionSaveDto decisionSaveDto = new DecisionSaveDto();
        decisionSaveDto.setDecisionMatter(ownerCommitteeElection.getDecisionMatter());
        decisionSaveDto.setDecisionTitle(ownerCommitteeElection.getDecisionTitle());
        decisionSaveDto.setDecisionType(DecisionType.OPTION);
        decisionSaveDto.setDecisionEndTime(dto.getDecisionEndTime());
        decisionSaveDto.setDecisionStartTime(dto.getDecisionStartTime());
        if (OwnerCommitteeElectionBusinessType.SUPERVISORY.equals(ownerCommitteeElection.getBusinessType())) {
            decisionSaveDto.setRelBusinessType(RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType());
        } else {
            decisionSaveDto.setRelBusinessType(RelBusinessTypeConstant.OWNERS.getRelBusinessType());
        }
        decisionSaveDto.setComplexCode(ownerCommitteeElection.getComplexCode());
        decisionSaveDto.setComplexName(ownerCommitteeElection.getComplexName());
        decisionSaveDto.setComplexId(ownerCommitteeElection.getComplexId());
        decisionSaveDto.setRemark(dto.getRemark());
        //增加选举的方式
        decisionSaveDto.setDecisionWay(ownerCommitteeElection.getDecisionWay());
        if (ownerCommitteeElection.getMinOptionNum() != null) {
            decisionSaveDto.setMinOptionNum(Integer.valueOf(String.valueOf(ownerCommitteeElection.getMinOptionNum())));
        }
        if (ownerCommitteeElection.getMixOptionNum() != null) {
            decisionSaveDto.setMixOptionNum(Integer.valueOf(String.valueOf(ownerCommitteeElection.getMixOptionNum())));
        }

        decisionSaveDto.setRelBusiness(committeeElectionId);
        decisionSaveDto.setRelBusinessName(ownerCommitteeElection.getCommitteeElectionCode());
        decisionSaveDto.setRelBusinessName(ownerCommitteeElection.getCommitteeElectionCode());
        decisionSaveDto.setDeptId(ownerCommitteeElection.getDeptId());

        //获取选项分组及选项
        List<DecisionGroupDto> groupList = getDecisionGroups(committeeElectionId);
        decisionSaveDto.setGroupList(groupList);

        //获取决策范围
        List<DecisionRangeDto> rangeList = getDecisionRanges(committeeElectionId);
        decisionSaveDto.setRangeList(rangeList);
        Long decisionId = decisionService.addByDecisionSaveDto(decisionSaveDto);
        ownerCommitteeElection.setDecisionId(decisionId);
        ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
        return decisionId;
    }

    @Override
    public List<JSONObject> getOwnersData(int year) {
        // 计算该年的开始时间和结束时间
        LocalDateTime startOfYear = LocalDateTime.of(year, 1, 1, 0, 0, 0);
        LocalDateTime endOfYear = LocalDateTime.of(year, 12, 31, 23, 59, 59);


        Date startDate = Date.from(startOfYear.atZone(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfYear.atZone(ZoneId.systemDefault()).toInstant());
        List<OwnerCommitteeElection> electionList = ownerCommitteeElectionMapper.selectRecordListInDate(startDate,endDate,null);
        Map<Integer, Long> electionData = electionList.stream().collect(Collectors.groupingBy(
                election -> {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(election.getUpdateTime());
                    return calendar.get(Calendar.MONTH) + 1; // 月份从 0 开始，加 1 转换为常规月份
                },
                Collectors.counting()
        ));
        Map<Integer, Long> ownersData = decisionService.getOwnersData(year, RelBusinessTypeConstant.OWNERS.getRelBusinessType());
        // 初始化两个列表，分别存储 voteWay 为 1 和 2 的数量
        List<Long> applyNums = new ArrayList<>(Collections.nCopies(12, 0L));
        List<Long> decisionNums = new ArrayList<>(Collections.nCopies(12, 0L));
        for (int i = 1; i <= 12; i++) {
            // 获取 voteWay 为 1 和 2 的数量
            applyNums.set(i-1, electionData.getOrDefault(i, 0L));
            decisionNums.set(i-1, ownersData.getOrDefault(i, 0L));        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("decision", decisionNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("apply", applyNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("month", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12});
        return Collections.singletonList(jsonObject);
    }

    @Override
    public List<JSONObject> getSupervisoryData(int year) {
        // 计算该年的开始时间和结束时间
        LocalDateTime startOfYear = LocalDateTime.of(year, 1, 1, 0, 0, 0);
        LocalDateTime endOfYear = LocalDateTime.of(year, 12, 31, 23, 59, 59);

        Date startDate = Date.from(startOfYear.atZone(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endOfYear.atZone(ZoneId.systemDefault()).toInstant());
        List<OwnerCommitteeElection> electionList = ownerCommitteeElectionMapper.selectRecordListInDate(startDate,endDate,"1");
        Map<Integer, Long> electionData = electionList.stream().collect(Collectors.groupingBy(
                election -> {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(election.getUpdateTime());
                    return calendar.get(Calendar.MONTH) + 1; // 月份从 0 开始，加 1 转换为常规月份
                },
                Collectors.counting()
        ));
        Map<Integer, Long> ownersData = decisionService.getOwnersData(year, RelBusinessTypeConstant.SUPERVISORY.getRelBusinessType());
        // 初始化两个列表，分别存储 voteWay 为 1 和 2 的数量
        List<Long> applyNums = new ArrayList<>(Collections.nCopies(12, 0L));
        List<Long> decisionNums = new ArrayList<>(Collections.nCopies(12, 0L));
        for (int i = 1; i <= 12; i++) {
            // 获取 voteWay 为 1 和 2 的数量
            applyNums.set(i-1, electionData.getOrDefault(i, 0L));
            decisionNums.set(i-1, ownersData.getOrDefault(i, 0L));        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("decision", decisionNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("apply", applyNums.stream().mapToLong(Long::longValue).toArray());
        jsonObject.put("month", new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12});
        return Collections.singletonList(jsonObject);
    }

    private ArrayList<DecisionRangeDto> getDecisionRanges(Long committeeElectionId) {
        OwnerCommitteeElectionRange ownerCommitteeElectionRange = new OwnerCommitteeElectionRange();
        ownerCommitteeElectionRange.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeElectionRange.setCommitteeElectionId(committeeElectionId);
        List<OwnerCommitteeElectionRange> ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(ownerCommitteeElectionRange);
        ArrayList<DecisionRangeDto> tMfDecisionRangeListDto = new ArrayList<>();
        if (ownerCommitteeElectionRangeList != null && ownerCommitteeElectionRangeList.size() > 0) {
            for (OwnerCommitteeElectionRange mfRangeApply : ownerCommitteeElectionRangeList) {
                DecisionRangeDto tMfDecisionRangeDto = new DecisionRangeDto();
                BeanUtils.copyProperties(mfRangeApply, tMfDecisionRangeDto);
                tMfDecisionRangeListDto.add(tMfDecisionRangeDto);
            }
        }
        return tMfDecisionRangeListDto;
    }

    private List<DecisionGroupDto> getDecisionGroups(Long committeeElectionId) {
        OwnerCommitteeCandidateGroup ownerCommitteeCandidateGroup = new OwnerCommitteeCandidateGroup();
        ownerCommitteeCandidateGroup.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeCandidateGroup.setCommitteeElectionId(committeeElectionId);
        List<OwnerCommitteeCandidateGroup> groups = ownerCommitteeCandidateGroupMapper.selectCommitteeCandidateGroupList(ownerCommitteeCandidateGroup);
        List<DecisionGroupDto> groupList = new ArrayList<>();
        if (groups != null && groups.size() > 0) {
            List<OwnerCommitteeCandidate> tMfOptionApplies = null;
            DecisionGroupDto decisionGroupDto = null;
            List<OwnerDecisionOptionDto> optionList = null;
            for (OwnerCommitteeCandidateGroup group : groups) {
                Long committeeCandidateGroupId = group.getCommitteeCandidateGroupId();
                OwnerCommitteeCandidate ownerCommitteeCandidate = new OwnerCommitteeCandidate();
                ownerCommitteeCandidate.setTheState(DataConstants.TheState.VALID);
                ownerCommitteeCandidate.setCommitteeElectionId(committeeElectionId);
                ownerCommitteeCandidate.setCommitteeCandidateGroupId(committeeCandidateGroupId);
                tMfOptionApplies = ownerCommitteeCandidateMapper.selectCommitteeCandidateList(ownerCommitteeCandidate);
                decisionGroupDto = new DecisionGroupDto();
                decisionGroupDto.setDecisionOptionGroupName(group.getCommitteeCandidateGroupName());
                decisionGroupDto.setOptionNum(group.getCommitteeCandidateNum());
                optionList = new ArrayList<>();
                for (OwnerCommitteeCandidate candidate : tMfOptionApplies) {
                    OwnerDecisionOptionDto decisionOption = new OwnerDecisionOptionDto();
                    BeanUtils.copyProperties(candidate, decisionOption);
                    decisionOption.setDecisionOptionName(candidate.getCommitteeCandidateName());
                    decisionOption.setIntroduction(candidate.getIntroduce());
                    decisionOption.setDecisionOptionApplyId(candidate.getCommitteeCandidateId());
                    List<AttachmentSimplifiedVo> ownerFileDtos = getOwnerFiles(candidate);
                    decisionOption.setAttachments(ownerFileDtos);
                    optionList.add(decisionOption);
                }
                decisionGroupDto.setOptionList(optionList);
                groupList.add(decisionGroupDto);
            }
        }
        return groupList;
    }

    private List<AttachmentSimplifiedVo> getOwnerFiles(OwnerCommitteeCandidate mfOptionApply) {
        AttachmentRequestVo attachmentRequestVo = new AttachmentRequestVo();
        attachmentRequestVo.setBusId(String.valueOf(mfOptionApply.getCommitteeCandidateId()));
        attachmentRequestVo.setBusCode(AttachmentBusCode.CANDIDATE);
        List<AttachmentVo> attachmentVos = remoteAttachmentService.list(attachmentRequestVo).getCheckedData();
        List<AttachmentSimplifiedVo> attachmentSimplifiedVos = BeanUtil.copyToList(attachmentVos, AttachmentSimplifiedVo.class);
        return attachmentSimplifiedVos;
    }

    public synchronized Long serialNumber(String key) {

        Boolean hsaKey = redisTemplate.hasKey(key);
        if (hsaKey) {
            return redisTemplate.opsForValue().increment(key);
        } else {
            long i = ownerCommitteeElectionMapper.selectSerialNumber();
            redisTemplate.opsForValue().set(key, i);
            return i;
        }
    }

}
