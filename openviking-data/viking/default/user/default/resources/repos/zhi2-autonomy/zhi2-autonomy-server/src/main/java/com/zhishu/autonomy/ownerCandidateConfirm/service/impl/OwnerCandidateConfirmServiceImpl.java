package com.zhishu.autonomy.ownerCandidateConfirm.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApplyListVo;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollect;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectVo;
import com.zhishu.autonomy.ownerCandidateCollect.service.OwnerCandidateCollectService;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.*;
import com.zhishu.autonomy.ownerCandidateConfirm.mapper.OwnerCandidateConfirmMapper;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberVo;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.houseObligee.domain.HouseObligee;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.msg.RemoteNoticeService;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 业主候选人征集确认Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-23
 */
@Service
public class OwnerCandidateConfirmServiceImpl extends ServiceImpl<OwnerCandidateConfirmMapper, OwnerCandidateConfirm> implements OwnerCandidateConfirmService {

    @Autowired
    PreparatoryApplyService preparatoryApplyService;

    @Autowired
    PublicityService publicityService;

    @Autowired
    OwnerCommitteeCandidateService ownerCommitteeCandidateService;

    @Autowired
    OwnerCandidateCollectService candidateCollectService;

    @Autowired
    OwnerCandidateApplyService candidateApplyService;

    @Autowired
    PreparatoryMemberService preparatoryMemberService;

    @Autowired
    RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    RemoteComplexService remoteComplexService;

    @Autowired
    RemoteNoticeService remoteNoticeService;

    private static LambdaQueryWrapper<OwnerCandidateConfirm> createWrapper(OwnerCandidateConfirmQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateConfirm> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), OwnerCandidateConfirm::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), OwnerCandidateConfirm::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getPreparatoryApplyId()), OwnerCandidateConfirm::getPreparatoryApplyId, queryDto.getPreparatoryApplyId())
                .eq(StrUtil.isNotBlank(queryDto.getPreparatoryApplyCode()), OwnerCandidateConfirm::getPreparatoryApplyCode, queryDto.getPreparatoryApplyCode())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCandidateConfirm::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getBusinessType()), OwnerCandidateConfirm::getBusinessType, queryDto.getBusinessType())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), OwnerCandidateConfirm::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getRegionCode()), OwnerCandidateConfirm::getRegionCode, queryDto.getRegionCode())
                .eq(StrUtil.isNotBlank(queryDto.getSubdistrictCode()), OwnerCandidateConfirm::getSubdistrictCode, queryDto.getSubdistrictCode())
                .eq(StrUtil.isNotBlank(queryDto.getCommunityCode()), OwnerCandidateConfirm::getCommunityCode, queryDto.getCommunityCode())
                .like(StrUtil.isNotBlank(queryDto.getTitle()), OwnerCandidateConfirm::getTitle, queryDto.getTitle())
                .eq(StrUtil.isNotBlank(queryDto.getContent()), OwnerCandidateConfirm::getContent, queryDto.getContent())
                .eq(ObjectUtil.isNotNull(queryDto.getStartDate()), OwnerCandidateConfirm::getStartDate, queryDto.getStartDate())
                .eq(ObjectUtil.isNotNull(queryDto.getEndDate()), OwnerCandidateConfirm::getEndDate, queryDto.getEndDate())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), OwnerCandidateConfirm::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), OwnerCandidateConfirm::getBizState, queryDto.getBizState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), OwnerCandidateConfirm::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), OwnerCandidateConfirm::getRecordUser, queryDto.getRecordUser())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), OwnerCandidateConfirm::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), OwnerCandidateConfirm::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), OwnerCandidateConfirm::getUpdateUser, queryDto.getUpdateUser())
                .eq(ObjectUtil.isNotNull(queryDto.getReversion()), OwnerCandidateConfirm::getReversion, queryDto.getReversion())
                .eq(StrUtil.isNotBlank(queryDto.getExternalId()), OwnerCandidateConfirm::getExternalId, queryDto.getExternalId())
                .eq(StrUtil.isNotBlank(queryDto.getPublicityConclusion()), OwnerCandidateConfirm::getPublicityConclusion, queryDto.getPublicityConclusion());
        return queryWrapper;
    }

    /**
     * 查询业主候选人征集确认列表
     *
     * @param queryDto 业主候选人征集确认
     * @return 业主候选人征集确认列表
     */
    @Override
    public List<OwnerCandidateConfirmVo> list(OwnerCandidateConfirmQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateConfirm> queryWrapper = createWrapper(queryDto);
        List<OwnerCandidateConfirm> list = list(queryWrapper);
        return list.stream().map(this::ownerCandidateConfirm2Vo).collect(Collectors.toList());
    }

    @Override
    public List<OwnerCandidateConfirm> listByBusinessIds(List<Long> businessIds) {
        if (CollectionUtils.isEmpty(businessIds)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<OwnerCandidateConfirm> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(OwnerCandidateConfirm::getBusinessId, businessIds);
        return list(queryWrapper);
    }

    /**
     * 分页查询业主候选人征集确认列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主候选人征集确认
     * @return 业主候选人征集确认列表
     */
    @Override
    @DataScope
    public IPage<OwnerCandidateConfirmListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateConfirmQueryDto queryDto) {
        Page<OwnerCandidateConfirm> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<OwnerCandidateConfirm> queryWrapper = createWrapper(queryDto);
        if (ObjectUtils.isNotNull(queryDto.getBusinessId())) {
            queryWrapper.and(q -> q.isNull(OwnerCandidateConfirm::getBusinessId).or().eq(OwnerCandidateConfirm::getBusinessId, queryDto.getBusinessId()));
        }
        page = page(page, queryWrapper);
        List<Long> confirmIds = page.getRecords().stream().map(OwnerCandidateConfirm::getCandidateConfirmId).collect(Collectors.toList());
        Map<Long, Long> applyCount = new HashMap<>();
        if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(queryDto.getBusinessType())) {
            List<PreparatoryMemberVo> preparatoryMemberVos = preparatoryMemberService.listByCandidateConfirmIds(confirmIds);
            Map<Long, Long> countMap = preparatoryMemberVos.stream().collect(Collectors.groupingBy(PreparatoryMemberVo::getCandidateConfirmId, Collectors.counting()));
            applyCount.putAll(countMap);
        } else if (CollectBusinessTypeConstant.COMMITTEE.equals(queryDto.getBusinessType())) {
            List<OwnerCommitteeCandidate> committeeCandidates = ownerCommitteeCandidateService.listByCandidateConfirmIds(confirmIds);
            Map<Long, Long> countMap = committeeCandidates.stream().collect(Collectors.groupingBy(OwnerCommitteeCandidate::getCandidateConfirmId, Collectors.counting()));
            applyCount.putAll(countMap);
        } else {
        }
        return page.convert(i -> {
            OwnerCandidateConfirmListVo vo = BeanUtil.copyProperties(i, OwnerCandidateConfirmListVo.class);
            vo.setApplyUserCount(applyCount.getOrDefault(vo.getCandidateConfirmId(), 0L));
            return vo;
        });
    }

    @Override
    @DataScope
    public IPage<OwnerCandidateApplyListVo> pageApply(Integer pageNum, Integer pageSize, Long candidateConfirmId) {
        OwnerCandidateConfirm candidateConfirm = getById(candidateConfirmId);
        if (null == candidateConfirm) {
            throw new ServiceException("候选人征集确认不存在");
        }
        List<Long> applyIds = new ArrayList<>();
        if (CollectBusinessTypeConstant.COMMITTEE.equals(candidateConfirm.getBusinessType())) {
            List<OwnerCommitteeCandidate> committeeCandidates = ownerCommitteeCandidateService.listByCandidateConfirmId(candidateConfirmId);
            applyIds = committeeCandidates.stream().map(OwnerCommitteeCandidate::getCandidateApplyId).collect(Collectors.toList());
        } else if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(candidateConfirm.getBusinessType())) {
            List<PreparatoryMemberVo> preparatoryMembers = preparatoryMemberService.listByCandidateConfirmIds(Collections.singletonList(candidateConfirmId));
            applyIds = preparatoryMembers.stream().map(PreparatoryMemberVo::getCandidateApplyId).collect(Collectors.toList());
        } else {
        }
        if (CollectionUtils.isEmpty(applyIds)) {
            return new Page<>();
        }
        return candidateApplyService.pageByIds(pageNum, pageSize, applyIds);
    }

    /**
     * 获取业主候选人征集确认详细信息
     *
     * @param candidateConfirmId 主键
     * @return 业主候选人征集确认详细信息
     */
    @Override
    public OwnerCandidateConfirmVo getByCandidateConfirmId(Long candidateConfirmId) {
        if (candidateConfirmId == null) {
            return new OwnerCandidateConfirmVo();
        }
        OwnerCandidateConfirm ownerCandidateConfirm = baseMapper.selectById(candidateConfirmId);
        OwnerCandidateConfirmVo vo = ownerCandidateConfirm2Vo(ownerCandidateConfirm);
        if (ObjectUtils.isNotNull(vo.getPublicityId())) {
            Publicity publicity = publicityService.getByPublicityId(vo.getPublicityId());
            if (null != publicity) {
                vo.setPublicityCode(publicity.getPublicityCode());
                vo.setPublicityBeginDate(publicity.getPublicityBeginDate());
                vo.setPublicityEndDate(publicity.getPublicityEndDate());
            }
        }
        if(ObjectUtil.isNotNull(vo.getPreparatoryApplyId())){
            PreparatoryApply preparatoryApply = preparatoryApplyService.getById(vo.getPreparatoryApplyId());
            if(ObjectUtil.isNotEmpty(preparatoryApply)){
                vo.setRemark(preparatoryApply.getRemark());
            }
        }
        return vo;
    }


    @Override
    public OwnerCandidateConfirm getByBusinessId(Long businessId) {
        if (businessId == null) {
            return null;
        }
        LambdaQueryWrapper<OwnerCandidateConfirm> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateConfirm::getBusinessId, businessId);
        return getOne(queryWrapper);
    }

    /**
     * 新增业主候选人征集确认
     *
     * @param ownerCandidateConfirmDto 业主候选人征集确认
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCandidateConfirmDto ownerCandidateConfirmDto) {
        PreparatoryApply apply = preparatoryApplyService.getById(ownerCandidateConfirmDto.getPreparatoryApplyId());
        if (null == apply) {
            throw new ServiceException("筹建申请不存在");
        }
        LambdaQueryWrapper<OwnerCandidateConfirm> queryProcessWrapper = new LambdaQueryWrapper<>();
        queryProcessWrapper.eq(OwnerCandidateConfirm::getPreparatoryApplyId, ownerCandidateConfirmDto.getPreparatoryApplyId());
        queryProcessWrapper.eq(OwnerCandidateConfirm::getBusinessType, ownerCandidateConfirmDto.getBusinessType());
        List<OwnerCandidateConfirm> exists = list(queryProcessWrapper).stream()
                .filter(c -> null == c.getPublicityConclusion() || PublicityConclusion.PASS.equals(c.getPublicityConclusion())).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(exists)) {
            throw new ServiceException("筹建申请已存在确认单，请勿重复提交");
        }
        OwnerCandidateCollectVo latestCollect = candidateCollectService.getLatestByPreparatoryApplyId(ownerCandidateConfirmDto.getPreparatoryApplyId(), ownerCandidateConfirmDto.getBusinessType());
        if (null == latestCollect || null == latestCollect.getEndDate() || DateUtils.getEndOfDay(latestCollect.getEndDate()).after(new Date())) {
            throw new ServiceException("筹建申请未完成征集");
        }
        //补充征集信息
        OwnerCandidateConfirm ownerCandidateConfirm = BeanUtil.copyProperties(ownerCandidateConfirmDto, OwnerCandidateConfirm.class);
        ownerCandidateConfirm.setTitle(latestCollect.getTitle());
        ownerCandidateConfirm.setContent(latestCollect.getContent());
        ownerCandidateConfirm.setStartDate(latestCollect.getStartDate());
        ownerCandidateConfirm.setEndDate(latestCollect.getEndDate());

        ownerCandidateConfirm.setBizState("0");
        ownerCandidateConfirm.setApproveState(null);
        ownerCandidateConfirm.setRecordTime(null);
        ownerCandidateConfirm.setRecordUser(null);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCandidateConfirm.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        ownerCandidateConfirm.setDeptId(complex.getDeptId());
        save(ownerCandidateConfirm);
        return ownerCandidateConfirm.getCandidateConfirmId();
    }

    @Override
    public Long addByApply(OwnerCandidateConfirmApplyDto addApplyDto) {
        OwnerCandidateConfirm candidateConfirm = getById(addApplyDto.getCandidateConfirmId());
        if (null == candidateConfirm) {
            throw new ServiceException("候选人征集确认不存在");
        }
        if (CollectBusinessTypeConstant.COMMITTEE.equals(candidateConfirm.getBusinessType())) {
            ownerCommitteeCandidateService.addByApply(addApplyDto);
        } else if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(candidateConfirm.getBusinessType())) {
            preparatoryMemberService.addByApply(addApplyDto);
        } else {
        }
        return candidateConfirm.getCandidateConfirmId();
    }

    /**
     * 修改业主候选人征集确认
     *
     * @param ownerCandidateConfirmDto 业主候选人征集确认
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean update(OwnerCandidateConfirmDto ownerCandidateConfirmDto) {
        OwnerCandidateConfirm ownerCandidateConfirm = BeanUtil.copyProperties(ownerCandidateConfirmDto, OwnerCandidateConfirm.class);
        OwnerCandidateConfirm oldData = getById(ownerCandidateConfirmDto.getCandidateConfirmId());
        Boolean isComplexIdChange = !ownerCandidateConfirmDto.getComplexId().equals(oldData.getComplexId());
        if (isComplexIdChange) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCandidateConfirmDto.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            ComplexDto complex = complexResult.getData();
            ownerCandidateConfirm.setDeptId(complex.getDeptId());
        }
        return updateById(ownerCandidateConfirm);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByPublicity(Long candidateConfirmId, PublicityInfo publicityInfo) {
        OwnerCandidateConfirm ownerCandidateConfirm = getById(candidateConfirmId);
        if (ObjectUtils.isNull(ownerCandidateConfirm)) {
            throw new ServiceException("未查询到确认单信息");
        }
        LambdaUpdateWrapper<OwnerCandidateConfirm> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(OwnerCandidateConfirm::getPublicityId, publicityInfo.getPublicityId())
                .set(OwnerCandidateConfirm::getPublicityConclusion, publicityInfo.getPublicityConclusion())
                .eq(OwnerCandidateConfirm::getCandidateConfirmId, candidateConfirmId);
        return update(updateWrapper);
    }

    /**
     * 删除业主候选人征集确认
     *
     * @param candidateConfirmIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean deleteByIds(List<Long> candidateConfirmIds) {
        return removeBatchByIds(candidateConfirmIds);
    }

    @Override
    public Boolean deleteApply(OwnerCandidateConfirmApplyDto deleteApplyDto) {
        OwnerCandidateConfirm candidateConfirm = getById(deleteApplyDto.getCandidateConfirmId());
        if (null == candidateConfirm) {
            throw new ServiceException("候选人征集确认不存在");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(candidateConfirm.getBizState())) {
            throw new ServiceException("单据已提交或已备案，无法操作！");
        }
        if (CollectBusinessTypeConstant.COMMITTEE.equals(candidateConfirm.getBusinessType())) {
            ownerCommitteeCandidateService.deleteByApply(deleteApplyDto);
        } else if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(candidateConfirm.getBusinessType())) {
            preparatoryMemberService.deleteByApply(deleteApplyDto);
        } else {
        }
        return true;
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        OwnerCandidateConfirm confirm = getById(dto.getId());
        if (null == confirm) {
            throw new ServiceException("未查询到征集确认信息");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(confirm.getBizState())) {
            throw new ServiceException("申请已经提交");
        }

        if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(confirm.getBusinessType())) {
            List<PreparatoryMemberVo> preparatoryMemberVos = preparatoryMemberService.listByCandidateConfirmIds(Collections.singletonList(confirm.getCandidateConfirmId()));
            if (CollectionUtils.isEmpty(preparatoryMemberVos)) {
                throw new ServiceException("征集确认人员不能为空");
            }
        } else if (CollectBusinessTypeConstant.COMMITTEE.equals(confirm.getBusinessType())) {
            List<OwnerCommitteeCandidate> committeeCandidates = ownerCommitteeCandidateService.listByCandidateConfirmIds(Collections.singletonList(confirm.getCandidateConfirmId()));
            if (CollectionUtils.isEmpty(committeeCandidates)) {
                throw new ServiceException("征集确认人员不能为空");
            }
        } else {
        }

        dto.setDeptId(confirm.getDeptId());
        String submitTittle = "标题：" + confirm.getTitle();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitResult = remoteFlowDefinitionService.startProcessInstance(dto,
                SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();

        if (submitInfoVo.getEndTime() != null) {
            finish(confirm);
        } else {
            // 中间节点审批通过，只做状态修改
            confirm.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            confirm.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            confirm.setUpdateTime(new Date());
            confirm.setUpdateUser(SecurityUtils.getUserLoginInfo().getUserName());
            updateById(confirm);
        }
    }

    /**
     * 审批项目
     *
     * @param dto 项目信息对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        OwnerCandidateConfirm confirm = getById(dto.getDataId());
        if (null == confirm) {
            throw new ServiceException("未查询到征集确认信息");
        }
        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(confirm);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<OwnerCandidateConfirm> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(OwnerCandidateConfirm::getCandidateConfirmId, confirm.getCandidateConfirmId())
                        .set(OwnerCandidateConfirm::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(OwnerCandidateConfirm::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<OwnerCandidateConfirm> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(OwnerCandidateConfirm::getCandidateConfirmId, confirm.getCandidateConfirmId())
                    .set(OwnerCandidateConfirm::getBizState, approvalInfoVo.getBizState())
                    .set(OwnerCandidateConfirm::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    private void finish(OwnerCandidateConfirm confirm) {
        confirm.setBizState(FlowableConstants.BizState.FINISHED);
        confirm.setApproveState(FlowableConstants.ApproveState.FINISHED);
        confirm.setRecordUser(SecurityUtils.getUserNickName());
        confirm.setRecordTime(DateUtils.getNowDate());
        updateById(confirm);
    }

    private OwnerCandidateConfirmVo ownerCandidateConfirm2Vo(OwnerCandidateConfirm ownerCandidateConfirm) {
        OwnerCandidateConfirmVo ownerCandidateConfirmVo = new OwnerCandidateConfirmVo();
        BeanUtil.copyProperties(ownerCandidateConfirm, ownerCandidateConfirmVo);
        return ownerCandidateConfirmVo;
    }
}
