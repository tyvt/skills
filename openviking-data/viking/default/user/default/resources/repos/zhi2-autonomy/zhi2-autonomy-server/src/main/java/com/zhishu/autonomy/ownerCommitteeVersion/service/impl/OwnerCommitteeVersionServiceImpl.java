package com.zhishu.autonomy.ownerCommitteeVersion.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionResultConstant;
import com.zhishu.autonomy.api.decision.constant.RelBusinessTypeConstant;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionApiVo;
import com.zhishu.autonomy.api.ownerCommitteeVersion.domain.OwnerCommitteeVersionStatisticsDto;
import com.zhishu.autonomy.common.constant.CommonConstants;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.autonomy.decisionOption.constant.PersonalTypeConstant;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.autonomy.ownerCommittee.constant.OwnerCommitteeConstants;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.service.OwnerCommitteeElectionService;
import com.zhishu.autonomy.ownerCommitteeMember.constant.CommitteeMemberConstant;
import com.zhishu.autonomy.ownerCommitteeMember.constant.CommitteeMemberTypeConstant;
import com.zhishu.autonomy.ownerCommitteeMember.domain.OwnerCommitteeMember;
import com.zhishu.autonomy.ownerCommitteeMember.service.OwnerCommitteeMemberService;
import com.zhishu.autonomy.ownerCommitteeVersion.constant.CommitteeStateConstant;
import com.zhishu.autonomy.ownerCommitteeVersion.constant.CommitteeTypeConstant;
import com.zhishu.autonomy.ownerCommitteeVersion.constant.OwnerCommitteeVersionConstant;
import com.zhishu.autonomy.ownerCommitteeVersion.constant.SourceTypeConstant;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.*;
import com.zhishu.autonomy.ownerCommitteeVersion.mapper.OwnerCommitteeVersionMapper;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.autonomy.preparatoryApply.constant.ProcessStateConstant;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApplyDto;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.be.core.constant.SysConstants;
import com.zhishu.be.core.utils.RedisUtil;
import com.zhishu.be.flowable.service.ApprovalService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.external.api.unifiedBusiness.RemoteExternalUnifiedBusinessService;
import com.zhishu.external.api.unifiedBusiness.constant.UnifiedBusinessTypeConstant;
import com.zhishu.external.api.unifiedBusiness.domain.UnifiedBusinessUploadRequestDto;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import com.zhishu.mybatis.domain.BaseDO;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.system.api.region.RemoteRegionService;
import com.zhishu.system.api.user.RemoteUserService;
import com.zhishu.system.api.user.domain.SysUser;
import com.zhishu.utils.code.CodeUtil;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 业主委员会版本Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Service
public class OwnerCommitteeVersionServiceImpl extends ServiceImpl<OwnerCommitteeVersionMapper, OwnerCommitteeVersion> implements OwnerCommitteeVersionService {

    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private OwnerCommitteeVersionMapper ownerCommitteeVersionMapper;

    @Autowired
    PreparatoryApplyService preparatoryApplyService;
    @Autowired
    DecisionService decisionService;

    @Autowired
    DecisionManageService decisionManageService;
    @Autowired
    DecisionOptionService decisionOptionService;
    @Autowired
    OwnerCommitteeMemberService ownerCommitteeMemberService;
    @Autowired
    OwnerCommitteeElectionService ownerCommitteeElectionService;
    @Autowired
    PublicityService publicityService;
    @Autowired
    private ApprovalService approvalService;
    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;
    @Autowired
    private RemoteComplexService remoteComplexService;
    @Autowired
    private RemoteUserService remoteUserService;
    @Autowired
    private RemoteExternalUnifiedBusinessService remoteExternalUnifiedBusinessService;
    @Resource
    private RemoteRegionService remoteRegionService;
    /**
     * 查询业主委员会版本列表
     *
     * @param queryDto 业主委员会版本
     * @return 业主委员会版本列表
     */
    @Override
    public List<OwnerCommitteeVersionVo> list(OwnerCommitteeVersionQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), OwnerCommitteeVersion::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), OwnerCommitteeVersion::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getCommitteeId()), OwnerCommitteeVersion::getCommitteeId, queryDto.getCommitteeId())
                .eq(ObjectUtil.isNotNull(queryDto.getCommitteeElectionId()), OwnerCommitteeVersion::getCommitteeElectionId, queryDto.getCommitteeElectionId())
                .eq(ObjectUtil.isNotNull(queryDto.getPreparatoryApplyId()), OwnerCommitteeVersion::getPreparatoryApplyId, queryDto.getPreparatoryApplyId())
                .eq(StrUtil.isNotBlank(queryDto.getPreparatoryApplyCode()), OwnerCommitteeVersion::getPreparatoryApplyCode, queryDto.getPreparatoryApplyCode())
                .eq(StrUtil.isNotBlank(queryDto.getCommitteeVersionCode()), OwnerCommitteeVersion::getCommitteeVersionCode, queryDto.getCommitteeVersionCode())
                .eq(StrUtil.isNotBlank(queryDto.getCommitteeType()), OwnerCommitteeVersion::getCommitteeType, queryDto.getCommitteeType())
                .like(StrUtil.isNotBlank(queryDto.getCommitteeName()), OwnerCommitteeVersion::getCommitteeName, queryDto.getCommitteeName())
                .like(StrUtil.isNotBlank(queryDto.getCommitteeShortName()), OwnerCommitteeVersion::getCommitteeShortName, queryDto.getCommitteeShortName())
                .eq(StrUtil.isNotBlank(queryDto.getCommitteeState()), OwnerCommitteeVersion::getCommitteeState, queryDto.getCommitteeState())
                .eq(StrUtil.isNotBlank(queryDto.getRegistrationCode()), OwnerCommitteeVersion::getRegistrationCode, queryDto.getRegistrationCode())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCommitteeVersion::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), OwnerCommitteeVersion::getComplexCode, queryDto.getComplexCode())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), OwnerCommitteeVersion::getComplexName, queryDto.getComplexName())
                .eq(ObjectUtil.isNotNull(queryDto.getDateOfEstablishment()), OwnerCommitteeVersion::getDateOfEstablishment, queryDto.getDateOfEstablishment())
                .eq(ObjectUtil.isNotNull(queryDto.getTermStartDate()), OwnerCommitteeVersion::getTermStartDate, queryDto.getTermStartDate())
                .eq(ObjectUtil.isNotNull(queryDto.getTermEndDate()), OwnerCommitteeVersion::getTermEndDate, queryDto.getTermEndDate())
                .eq(StrUtil.isNotBlank(queryDto.getOfficeAddress()), OwnerCommitteeVersion::getOfficeAddress, queryDto.getOfficeAddress())
                .eq(StrUtil.isNotBlank(queryDto.getOfficePhone()), OwnerCommitteeVersion::getOfficePhone, queryDto.getOfficePhone())
                .like(StrUtil.isNotBlank(queryDto.getContactName()), OwnerCommitteeVersion::getContactName, queryDto.getContactName())
                .eq(StrUtil.isNotBlank(queryDto.getContactPhone()), OwnerCommitteeVersion::getContactPhone, queryDto.getContactPhone())
                .like(StrUtil.isNotBlank(queryDto.getSecretaryName()), OwnerCommitteeVersion::getSecretaryName, queryDto.getSecretaryName())
                .eq(StrUtil.isNotBlank(queryDto.getSecretaryPhone()), OwnerCommitteeVersion::getSecretaryPhone, queryDto.getSecretaryPhone())
                .eq(StrUtil.isNotBlank(queryDto.getCancellationUser()), OwnerCommitteeVersion::getCancellationUser, queryDto.getCancellationUser())
                .eq(StrUtil.isNotBlank(queryDto.getCancellationReason()), OwnerCommitteeVersion::getCancellationReason, queryDto.getCancellationReason())
                .eq(ObjectUtil.isNotNull(queryDto.getCancellationDate()), OwnerCommitteeVersion::getCancellationDate, queryDto.getCancellationDate())
                .eq(StrUtil.isNotBlank(queryDto.getBusinessType()), OwnerCommitteeVersion::getBusinessType, queryDto.getBusinessType())
                .eq(ObjectUtil.isNotNull(queryDto.getCurrentFlag()), OwnerCommitteeVersion::getCurrentFlag, queryDto.getCurrentFlag())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), OwnerCommitteeVersion::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), OwnerCommitteeVersion::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), OwnerCommitteeVersion::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), OwnerCommitteeVersion::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), OwnerCommitteeVersion::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), OwnerCommitteeVersion::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), OwnerCommitteeVersion::getRecordTime, queryDto.getRecordTime())
                .eq(ObjectUtil.isNotNull(queryDto.getRevision()), OwnerCommitteeVersion::getRevision, queryDto.getRevision())
                .eq(StrUtil.isNotBlank(queryDto.getExternalId()), OwnerCommitteeVersion::getExternalId, queryDto.getExternalId());
        List<OwnerCommitteeVersion> list = list(queryWrapper);
        return list.stream().map(this::ownerCommitteeVersion2Vo).collect(Collectors.toList());
    }

    @Override
    public Set<Long> listIdsByName(String committeeName) {
        if (StringUtils.isBlank(committeeName)) {
            return new HashSet<>();
        }
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(OwnerCommitteeVersion::getCommitteeName, committeeName).eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED);
        List<OwnerCommitteeVersion> list = list(queryWrapper);
        return list.stream().map(OwnerCommitteeVersion::getCommitteeId).collect(Collectors.toSet());
    }

    /**
     * 分页查询业主委员会版本列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本
     * @return 业主委员会版本列表
     */
    @Override
    @DataScope
    public IPage<OwnerCommitteeVersionListVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto) {
        return queryPage(pageNum, pageSize, queryDto);
    }

    /**
     * 分页查询业主委员会版本列表（忽略部门过滤）
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本
     * @return 业主委员会版本列表
     */
    @Override
    public IPage<OwnerCommitteeVersionListVo> noScopePage(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto) {
        return queryPage(pageNum, pageSize, queryDto);
    }

    /**
     * 分页查询业主委员会版本列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本
     * @return 业主委员会版本列表
     */
    private IPage<OwnerCommitteeVersionListVo> queryPage(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto) {
        Page<OwnerCommitteeVersion> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(OwnerCommitteeVersion::getCurrentFlag, 1L)
                .eq(queryDto.getDateOfEstablishment()!= null, OwnerCommitteeVersion::getDateOfEstablishment, queryDto.getDateOfEstablishment())
                .eq(StringUtils.isNotBlank(queryDto.getBizState()), OwnerCommitteeVersion::getBizState, queryDto.getBizState())
                .eq(queryDto.getComplexId() != null, OwnerCommitteeVersion::getComplexId, queryDto.getComplexId())
                .eq(StringUtils.isNotBlank(queryDto.getCommitteeState()), OwnerCommitteeVersion::getCommitteeState, queryDto.getCommitteeState())
                .eq(StringUtils.isNotBlank(queryDto.getCommitteeType()), OwnerCommitteeVersion::getCommitteeType, queryDto.getCommitteeType())
                .like(StrUtil.isNotBlank(queryDto.getCommitteeName()), OwnerCommitteeVersion::getCommitteeName, queryDto.getCommitteeName())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), OwnerCommitteeVersion::getComplexName, queryDto.getComplexName())
                .orderByAsc(BaseApprovalDO::getBizState)
                .orderByDesc(OwnerCommitteeVersion::getDateOfEstablishment);
        if (StringUtils.isNotBlank(queryDto.getBusinessType())) {
            queryWrapper.eq(OwnerCommitteeVersion::getBusinessType, queryDto.getBusinessType());
        }else if (CollectionUtil.isNotEmpty(queryDto.getBusinessTypes())){
            queryWrapper.in(OwnerCommitteeVersion::getBusinessType, queryDto.getBusinessTypes());
        } else {
            queryWrapper.isNull(OwnerCommitteeVersion::getBusinessType);
        }

        String keyword = queryDto.getKeyWord();
        if (StringUtils.isNotBlank(keyword)) {
            queryWrapper.like(OwnerCommitteeVersion::getCommitteeName, keyword)
                    .or()
                    .like(OwnerCommitteeVersion::getCommitteeVersionCode, keyword);
        }
        String regionCode = queryDto.getRegionCode();
        if (StringUtils.isNotBlank(regionCode)) {
            List<Long> complexIdList = remoteComplexService.listComplexIdByRegionCode(regionCode).getCheckedData();
            if (CollUtil.isEmpty(complexIdList)){
                return new Page<>();
            }
            queryWrapper.in(OwnerCommitteeVersion::getComplexId, complexIdList);
        }
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCommitteeVersionListVo.class));
    }

    @Override
    public IPage<OwnerCommitteeVersionListVo> pageNoScope(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto) {
        Page<OwnerCommitteeVersion> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCommitteeVersion::getComplexId, queryDto.getComplexId())
                .eq(StringUtils.isNotBlank(queryDto.getBizState()), OwnerCommitteeVersion::getBizState, queryDto.getBizState())
                .eq(StringUtils.isNotBlank(queryDto.getBusinessType()), OwnerCommitteeVersion::getBusinessType, queryDto.getBusinessType())
                .like(StrUtil.isNotBlank(queryDto.getCommitteeName()), OwnerCommitteeVersion::getCommitteeName, queryDto.getCommitteeName())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), OwnerCommitteeVersion::getComplexName, queryDto.getComplexName());
        queryWrapper.eq(OwnerCommitteeVersion::getCurrentFlag, 1L);
        queryWrapper.orderByDesc(BaseApprovalDO::getBizState);
        queryWrapper.orderByDesc(OwnerCommitteeVersion::getCommitteeState);
        String keyword = queryDto.getKeyWord();
        if (StringUtils.isNotBlank(keyword)) {
            queryWrapper.like(OwnerCommitteeVersion::getCommitteeName, keyword)
                    .or()
                    .like(OwnerCommitteeVersion::getCommitteeVersionCode, keyword);
        }
        queryWrapper.orderByDesc(OwnerCommitteeVersion::getDateOfEstablishment);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCommitteeVersionListVo.class));
    }

    /**
     * 分页查询业主委员会版本列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主委员会版本
     * @return 业主委员会版本列表
     */
    @Override
    @DataScope
    public IPage<OwnerCommitteeVersionListVo> pageLog(Integer pageNum, Integer pageSize, OwnerCommitteeVersionQueryDto queryDto) {
        Page<OwnerCommitteeVersion> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), OwnerCommitteeVersion::getBizState, queryDto.getBizState())
                .eq(StringUtils.isNotBlank(queryDto.getBusinessType()), OwnerCommitteeVersion::getBusinessType, queryDto.getBusinessType())
                .like(StrUtil.isNotBlank(queryDto.getCommitteeName()), OwnerCommitteeVersion::getCommitteeName, queryDto.getCommitteeName())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCommitteeVersion::getComplexId, queryDto.getComplexId())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), OwnerCommitteeVersion::getComplexName, queryDto.getComplexName());
        queryWrapper.isNotNull(OwnerCommitteeVersion::getOriginalId);
        queryWrapper.orderByAsc(BaseApprovalDO::getBizState)
                .orderByDesc(BaseDO::getCreateTime);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCommitteeVersionListVo.class));
    }

    @Override
    public IPage<OwnerCommitteeVersionVo> pagePreviousByComplexId(Integer pageNum, Integer pageSize, Long complexId) {
        Page<OwnerCommitteeVersionVo> page = new Page<>(pageNum, pageSize);
        IPage<OwnerCommitteeVersionVo> res = ownerCommitteeVersionMapper.selectPreviousSession(page, complexId);
        List<OwnerCommitteeVersionVo> records = res.getRecords();
        records.forEach(this::getMemberInfo);
        return res.setRecords(records);
    }

    /**
     * 获取业主委员会版本详细信息
     *
     * @param committeeVersionId 主键
     * @return 业主委员会版本详细信息
     */
    @Override
    public OwnerCommitteeVersionVo getByCommitteeVersionId(Long committeeVersionId) {
        if (committeeVersionId == null) {
            return new OwnerCommitteeVersionVo();
        }
        OwnerCommitteeVersion ownerCommitteeVersion = baseMapper.selectById(committeeVersionId);
        OwnerCommitteeVersionVo vo = ownerCommitteeVersion2Vo(ownerCommitteeVersion);
        getMemberInfo(vo);
        if (vo.getPublicityId()!=null) {
            Publicity publicity = publicityService.getByPublicityId(vo.getPublicityId());
            if (com.baomidou.mybatisplus.core.toolkit.ObjectUtils.isNotNull(publicity)) {
                vo.setPublicityCode(publicity.getPublicityCode());
                vo.setPublicityConclusion(publicity.getPublicityConclusion());
                vo.setPublicityBeginDate(publicity.getPublicityBeginDate());
                vo.setPublicityEndDate(publicity.getPublicityEndDate());
            }
        }
        return vo;
    }

    @Override
    public OwnerCommitteeVersionVo getCurrentByComplexId(Long complexId) {
        OwnerCommitteeVersionVo item = ownerCommitteeVersionMapper.selectCurrentSession(complexId);
        if (ObjectUtil.isEmpty(item)) {
            throw new ServiceException("未查询到业委会备案信息");
        }
        getMemberInfo(item);
        return item;
    }

    @Override
    public OwnerCommitteeVersionVo getOwnerCommitteeInfo(OwnerCommitteeQueryDto queryDto) {
        // 根据 SQL 逻辑查询当届业委/物管会信息
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCommitteeVersion::getComplexId, queryDto.getComplexId())
                .le(OwnerCommitteeVersion::getTermStartDate, new Date())  // term_start_date <= CURDATE()
                .ge(OwnerCommitteeVersion::getTermEndDate, new Date())    // term_end_date >= CURDATE()
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED)  // biz_state = '2' (已备案)
                .eq(OwnerCommitteeVersion::getCommitteeState, CommitteeStateConstant.ENABLE)  // committee_state = '1' (启用状态)
                .in(OwnerCommitteeVersion::getBusinessType, OwnerCommitteeConstants.business_type.OWNER,OwnerCommitteeConstants.business_type.MANAGEMENT)  // business_type = '2' (业委会)
                .eq(OwnerCommitteeVersion::getCurrentFlag, 1)  // current_flag = 1
                .last("limit 1");
            
        OwnerCommitteeVersion ownerCommitteeVersion = getOne(queryWrapper);
        if (ObjectUtil.isEmpty(ownerCommitteeVersion)) {
            throw new ServiceException("未查询到业委/物管会备案信息");
        }

        OwnerCommitteeVersionVo vo = ownerCommitteeVersion2Vo(ownerCommitteeVersion);
        getMemberInfo(vo);
        return vo;
    }

    @Override
    public List<OwnerCommitteeVersionVo> listByComplexName(String complexName) {
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .like(StringUtils.isNotBlank(complexName), OwnerCommitteeVersion::getComplexName, complexName)
                .eq(OwnerCommitteeVersion::getCurrentFlag, "1")
                .eq(OwnerCommitteeVersion::getCommitteeState, CommitteeStateConstant.ENABLE)
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED);
        List<OwnerCommitteeVersion> list = list(queryWrapper);
        return list.stream().map(this::ownerCommitteeVersion2Vo).collect(Collectors.toList());
    }

    @Override
    public OwnerCommitteeVersionVo getByCommitteeId(Long committeeId) {
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(OwnerCommitteeVersion::getCommitteeId, committeeId)
                .eq(OwnerCommitteeVersion::getCurrentFlag, "1")
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED);
        OwnerCommitteeVersion ownerCommitteeVersion = getOne(queryWrapper);
        return BeanUtil.copyProperties(ownerCommitteeVersion, OwnerCommitteeVersionVo.class);
    }

    /**
     * 新增业主委员会版本
     *
     * @param ownerCommitteeVersionDto 业主委员会版本
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCommitteeVersionDto ownerCommitteeVersionDto) {
        if (!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersionDto.getSourceType()) && null == ownerCommitteeVersionDto.getPreparatoryApplyId()) {
            throw new ServiceException("筹建申请id不能为空");
        }
        OwnerCommitteeElection election = null;
        PreparatoryApplyDto preparatoryApplyDto = null;
        Decision decision = new Decision();
        if(!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersionDto.getSourceType())){//选举数据
            preparatoryApplyDto = preparatoryApplyService.getByPreparatoryApplyId(ownerCommitteeVersionDto.getPreparatoryApplyId());
            if (!ProcessStateConstant.IN_PROCESS.equals(preparatoryApplyDto.getProcessState())) {
                throw new ServiceException("筹建申请不是进行中状态");
            }
            //验证是否存在
            checkOwnerCommitteeExistByPreparatoryApplyId(ownerCommitteeVersionDto);

            OwnerCommitteeElection queryElection = new OwnerCommitteeElection();
            queryElection.setPreparatoryApplyId(ownerCommitteeVersionDto.getPreparatoryApplyId());
            queryElection.setBizState(FlowableConstants.BizState.FINISHED);
            if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(ownerCommitteeVersionDto.getBusinessType())) {
                // 监委会
                queryElection.setBusinessType(OwnerCommitteeConstants.business_type.SUPERVISORY);
            } else if(OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersionDto.getBusinessType())) {
                // 业委会
                queryElection.setBusinessType(null);
            }
            List<OwnerCommitteeElection> ownerCommitteeElections = ownerCommitteeElectionService.list(queryElection);
            List<OwnerCommitteeElection> finishElections = ownerCommitteeElections.stream().filter(e -> null != e.getDecisionId())
                    .filter(e -> StringUtils.isNotBlank(e.getDecisionResult()))
                    .filter(e -> e.getDecisionResult().equals(DecisionResultConstant.PASS)).collect(Collectors.toList());
            if (CollectionUtils.isEmpty(finishElections)) {
                if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 监委会
                    throw new ServiceException("筹建申请未完成监委会选举");
                } else if(OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 业委会
                    throw new ServiceException("筹建申请未完成业委会选举");
                } else if(OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 物管会
                    throw new ServiceException("筹建申请未完成业委会选举");
                }
            }
            election = finishElections.get(0);
            //选举通过的候选人添加到业委会备案委员
            decision = decisionService.getByDecisionId(election.getDecisionId());
            if (null == decision) {
                if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 监委会
                    throw new ServiceException("监委会选举表决不存在");
                } else if(OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 业委会
                    throw new ServiceException("业委会选举表决不存在");
                } else if(OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersionDto.getBusinessType())) {
                    // 物管会
                    throw new ServiceException("业委会选举表决不存在");
                }
            }
        }else{
            checkOwnerCommitteeExistByComplexId(ownerCommitteeVersionDto);
        }

        OwnerCommitteeVersion ownerCommitteeVersion = BeanUtil.copyProperties(ownerCommitteeVersionDto, OwnerCommitteeVersion.class);
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommitteeVersion.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        if(!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersionDto.getSourceType())){
            ownerCommitteeVersion.setCommitteeElectionId(election.getCommitteeElectionId());
        }
        ownerCommitteeVersion.setDeptId(complex.getDeptId());
        //注册编号
        ownerCommitteeVersion.setRegistrationCode(this.getTheUniqueNo(OwnerCommitteeConstants.HOMEOWNERSASSOCIA_PREFIX,
                OwnerCommitteeConstants.HOMEOWNERSASSOCIA_REDIS_KEY));
        //2-申请中
        ownerCommitteeVersion.setCommitteeType(CommitteeTypeConstant.APPLYING);
        ownerCommitteeVersion.setTheState(DataConstants.TheState.VALID);
        ownerCommitteeVersion.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        ownerCommitteeVersion.setCreateUser(SecurityUtils.getUsername());
        ownerCommitteeVersion.setCreateTime(DateUtils.getNowDate());
        ownerCommitteeVersion.setCommitteeId(new DefaultIdentifierGenerator().nextId(ownerCommitteeVersion));
        ownerCommitteeVersion.setCurrentFlag(1L);

        String code = getOwnerCommitteeVersionCode(ownerCommitteeVersionDto);
        ownerCommitteeVersion.setCommitteeVersionCode(code);
        save(ownerCommitteeVersion);

        if(!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersionDto.getSourceType())){
            DecisionOption decisionOptionQueryDto = new DecisionOption();
            decisionOptionQueryDto.setDecisionId(decision.getDecisionId());
            List<DecisionOption> decisionOptions = decisionOptionService.list(decisionOptionQueryDto);
            List<OwnerCommitteeMember> members = new ArrayList<>();
            decisionOptions.forEach(d -> {
                if (PersonalTypeConstant.COMMITTEE_MEMBER.equals(d.getPersonnelType())) {
                    OwnerCommitteeMember member = new OwnerCommitteeMember();
                    if(OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersionDto.getBusinessType())){
                        member.setIdentifyLabel(CommitteeMemberConstant.IdentifyLabel.OWNER);
                    }
                    member.setCommitteeVersionId(ownerCommitteeVersion.getCommitteeVersionId());
                    member.setCommitteeId(ownerCommitteeVersion.getCommitteeId());
                    member.setAddress(d.getPosition());
                    member.setCommitteeMemberName(d.getDecisionOptionName());
                    member.setCompany(d.getWorkCompany());
                    member.setGender(d.getSex());
                    member.setIdType(d.getIdType());
                    member.setIdNumber(d.getIdNumber());
                    member.setPhone(d.getPhone());
                    member.setPhoto(d.getPhoto());
                    member.setPoliticalStatus(d.getPoliticsStatus());
                    member.setRemark(d.getRemark());
                    member.setTheState("0");
                    member.setHouseId(d.getHouseId());
                    member.setHouseNo(d.getHouseNo());
                    member.setBuildingId(d.getBuildingId());
                    member.setConstructionNo(d.getConstructionNo());
                    member.setUnitId(d.getUnitId());
                    member.setUnitName(d.getUnitName());
                    member.setDeptId(ownerCommitteeVersion.getDeptId());
                    members.add(member);
                }
            });
            ownerCommitteeMemberService.addBatch(members);
        }
        return ownerCommitteeVersion.getCommitteeVersionId();
    }

    /**
     * 修改业主委员会版本
     *
     * @param ownerCommitteeVersionDto 业主委员会版本
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long update(OwnerCommitteeVersionDto ownerCommitteeVersionDto) {
        OwnerCommitteeVersion ownerCommittee = getById(ownerCommitteeVersionDto.getCommitteeVersionId());
        if (com.baomidou.mybatisplus.core.toolkit.ObjectUtils.isNull(ownerCommittee)) {
            throw new ServiceException("业委会信息不存在");
        }

        Boolean isComplexIdChange = !ownerCommittee.getComplexId().equals(ownerCommitteeVersionDto.getComplexId());
        if (isComplexIdChange) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(ownerCommitteeVersionDto.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            ownerCommittee.setDeptId(complexResult.getData().getDeptId());
        }

        Long versionId = ownerCommittee.getCommitteeVersionId();
        BeanUtil.copyProperties(ownerCommitteeVersionDto, ownerCommittee);

        //备案登记录入的编号需要验证唯一性 支持同时存在多个变更
/*        List<OwnerCommitteeVersion> existCheck = list(new LambdaQueryWrapper<OwnerCommitteeVersion>()
                .eq(OwnerCommitteeVersion::getCommitteeVersionCode, ownerCommitteeVersionDto.getCommitteeVersionCode())
                .ne(OwnerCommitteeVersion::getCommitteeVersionId, versionId));
        if(!CollectionUtils.isEmpty(existCheck)){
            throw new ServiceException("该编号已存在");
        }*/
        if (ownerCommittee.getBizState().equals(FlowableConstants.BizState.FINISHED)) {
            OwnerCommitteeVersion ownerCommitteeVersion = BeanUtil.copyProperties(ownerCommitteeVersionDto, OwnerCommitteeVersion.class);
            ownerCommitteeVersion.setCommitteeVersionId(null);
            ownerCommitteeVersion.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
            ownerCommitteeVersion.setCurrentFlag(0L);
            ownerCommitteeVersion.setOriginalId(versionId);
            String changeCode = null;
            if(!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersionDto.getSourceType())){
                PreparatoryApplyDto preparatoryApplyDto = preparatoryApplyService.getByPreparatoryApplyId(ownerCommitteeVersionDto.getPreparatoryApplyId());
                changeCode = "YWHBG" + preparatoryApplyDto.getRegionCode() + DateUtils.getDate().substring(2, 4) + RandomUtil.randomNumbers(3);
            }else{
                changeCode = "YWHBG" + CommonConstants.REGION_CODE + DateUtils.getDate().substring(2, 4) + RandomUtil.randomNumbers(3);
            }
            ownerCommitteeVersion.setCommitteeVersionChangeCode(changeCode);
            ownerCommitteeVersion.setDeptId(ownerCommittee.getDeptId());
            save(ownerCommitteeVersion);
            List<OwnerCommitteeMember> members = ownerCommitteeMemberService.listByCommitteeVersionId(versionId);
            versionId = ownerCommitteeVersion.getCommitteeVersionId();
            members.forEach(m -> {
                m.setOriginalId(m.getCommitteeMemberId());
                m.setCommitteeMemberId(null);
                m.setCommitteeVersionId(ownerCommitteeVersion.getCommitteeVersionId());
                m.setDeptId(ownerCommittee.getDeptId());
            });
            if(CollectionUtils.isNotEmpty(members)){
                ownerCommitteeMemberService.addBatch(members);
            }

        }
        updateById(ownerCommittee);
        return versionId;
    }

    /**
     * 获取 编号前缀
     * @param ownerCommitteeVersion
     * @return
     */
    public String getCodePrefix(OwnerCommitteeVersion ownerCommitteeVersion) {
        String prefix = "YWH";
        if(StrUtil.isNotBlank(ownerCommitteeVersion.getBusinessType())){
            if (ownerCommitteeVersion.getBusinessType().equals(OwnerCommitteeConstants.business_type.SUPERVISORY)) {
                prefix = "JWH";
            }
        }
        return prefix;
    }

    /**
     * 修改规则/规约
     *
     * @param committeeVersionId 规则/规约
     * @param publicityInfo      规则/规约
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByPublicity(Long committeeVersionId, PublicityInfo publicityInfo) {
        OwnerCommitteeVersion ownerCommitteeVersion = getById(committeeVersionId);
        if (ObjectUtils.isEmpty(ownerCommitteeVersion)) {
            throw new ServiceException("未查询到业委会信息");
        }
        //提交业务校验
        List<OwnerCommitteeMember> memberList = ownerCommitteeMemberService.listByCommitteeVersionId(committeeVersionId);
        if (CollectionUtils.isEmpty(memberList)) {
            if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(ownerCommitteeVersion.getBusinessType())) {
                throw new ServiceException("请维护监委会成员");
            } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersion.getBusinessType())) {
                throw new ServiceException("请维护物管会成员");
            } else {
                throw new ServiceException("请维护业委会成员");
            }
        }
        if (OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersion.getBusinessType())) {
            checkMemberInfo(memberList);
        }
        ownerCommitteeVersion.setPublicityId(publicityInfo.getPublicityId());
        return updateById(ownerCommitteeVersion);
    }

    /**
     * 删除业主委员会版本
     *
     * @param committeeVersionIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> committeeVersionIds) {
        return removeBatchByIds(committeeVersionIds);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void endTermById(Long committeeVersionId) {
        OwnerCommitteeVersion ownerCommitteeVersion = getById(committeeVersionId);
        if (ownerCommitteeVersion == null) {
            throw new ServiceException("单据不存在");
        }
        ownerCommitteeVersion.setCommitteeState(CommitteeStateConstant.DISABLE);
		ownerCommitteeVersion.setBizState(FlowableConstants.BizState.FINISHED);
        ownerCommitteeVersion.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeVersion.setUpdateTime(new Date());
        updateById(ownerCommitteeVersion);
    }

    @Override
    // 改为seata的全局事务
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        if (null == dto.getId()) {
            throw new ServiceException("请选择需要提交的数据！");
        }
        OwnerCommitteeVersion ownerCommitteeVersion = getById(dto.getId());
        if (null == ownerCommitteeVersion) {
            throw new ServiceException("数据不存在,请联系运维人员查看！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(ownerCommitteeVersion.getBizState())) {
            throw new ServiceException("当前数据已提交！");
        }

        // 校验任期是否重叠
        // 现在取消校验任期重叠 备案成功后 原物管会或者业委会自动停用
        //checkTerm(ownerCommitteeVersion);

        dto.setDeptId(ownerCommitteeVersion.getDeptId());

        //提交业务校验
        List<OwnerCommitteeMember> memberList = ownerCommitteeMemberService.listByCommitteeVersionId(dto.getId());
        String submitTittle = null;
        String businessType = ownerCommitteeVersion.getBusinessType();
        if (CollectionUtils.isEmpty(memberList)) {
            if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(businessType)) {
                throw new ServiceException("请维护监委会成员");
            } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
                throw new ServiceException("请维护物管会成员");
            } else {
                throw new ServiceException("请维护业委会成员");
            }
        }
        if (OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersion.getBusinessType())) {
            checkMemberInfo(memberList);
            if (null == ownerCommitteeVersion.getOriginalId()) {
                if(SourceTypeConstant.DECISION.equals(ownerCommitteeVersion.getSourceType())){
                    if (ObjectUtils.isEmpty(ownerCommitteeVersion.getPublicityId())) {
                        throw new ServiceException("业委会备案未公示，无法提交");
                    }
                    Publicity publicity = publicityService.getByPublicityId(ownerCommitteeVersion.getPublicityId());
                    if (ObjectUtils.isEmpty(publicity)) {
                        throw new ServiceException("业委会备案未公示，无法提交");
                    }
                    if (ObjectUtils.isEmpty(publicity.getPublicityEndDate()) && DateUtils.getEndOfDay(publicity.getPublicityEndDate()).after(new Date())) {
                        throw new ServiceException("业委会备案公示未到期");
                    }
                }
            }
        }

        if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(businessType)) {
            submitTittle = "监委会编号：" + ownerCommitteeVersion.getCommitteeVersionCode();
        } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
            submitTittle = "物管会编号：" + ownerCommitteeVersion.getCommitteeVersionCode();
        } else {
            submitTittle = "业委会编号：" + ownerCommitteeVersion.getCommitteeVersionCode();
        }

        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitInfoVoR = remoteFlowDefinitionService
                .startProcessInstance(dto, SecurityConstants.FROM_SOURCE);
        if (HttpStatus.SUCCESS != submitInfoVoR.getCode()) {
            throw new ServiceException(submitInfoVoR.getMsg());
        }

        if (ObjectUtils.isEmpty(submitInfoVoR.getData()) || submitInfoVoR.getData().getEndTime() != null) {
            // 终审通过业务处理(提交即备案)
            ownerCommitteeVersion.setApproveState(FlowableConstants.ApproveState.FINISHED);
            ownerCommitteeVersion.setBizState(FlowableConstants.BizState.FINISHED);
            ownerCommitteeVersion.setRecordUser(SecurityUtils.getUsername());
            ownerCommitteeVersion.setRecordTime(new Date());
        } else {
            // 中间节点审批通过，只做状态修改
            ownerCommitteeVersion.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            ownerCommitteeVersion.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        }

        // 备案后
        // 备案状态
        String bizState = ownerCommitteeVersion.getBizState() == null ? FlowableConstants.BizState.PENDING_SUBMIT
                : ownerCommitteeVersion.getBizState();
        if (bizState.equals(FlowableConstants.BizState.FINISHED)) {
            //备案后业务处理
            try {
                this.approvalHandle(ownerCommitteeVersion);
            } catch (ServiceException e) {
                e.printStackTrace();
                throw e;
            } catch (Exception e) {
                e.printStackTrace();
                throw new ServiceException("备案后业委会状态更新异常");
            }

        }

        ownerCommitteeVersion.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeVersion.setUpdateTime(DateUtils.getNowDate());
        updateById(ownerCommitteeVersion);
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)// 改为seata的全局事务
    public void approval(ApprovalInfoDto dto) {

        if (null == dto.getDataId()) {
            throw new ServiceException("请选择需要提交的数据！");
        }
        OwnerCommitteeVersion ownerCommitteeVersion = getById(dto.getDataId());
        if (null == ownerCommitteeVersion) {
            throw new ServiceException("数据不存在,请联系运维人员查看！");
        }

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                ownerCommitteeVersion.setApproveState(approvalInfoVo.getApproveState());
                ownerCommitteeVersion.setBizState(approvalInfoVo.getBizState());
                ownerCommitteeVersion.setRecordUser(approvalInfoVo.getRecordUser());
                ownerCommitteeVersion.setRecordTime(approvalInfoVo.getRecordDate());
            } else {
                // 中间节点审批通过，只做状态修改
                ownerCommitteeVersion.setApproveState(FlowableConstants.BizState.READ_COMMITTED);
                ownerCommitteeVersion.setBizState(FlowableConstants.ApproveState.IN_APPROVAL);
            }
        } else {
            // 中间节点审批，只做状态修改
            ownerCommitteeVersion.setApproveState(approvalInfoVo.getApproveState());
            ownerCommitteeVersion.setBizState(approvalInfoVo.getBizState());
        }

        // 备案后
        // 备案状态
        String bizState = ownerCommitteeVersion.getBizState() == null ? FlowableConstants.BizState.PENDING_SUBMIT
                : ownerCommitteeVersion.getBizState();
        if (bizState.equals(FlowableConstants.BizState.FINISHED)) {
            //备案后业务处理
            try {
                this.approvalHandle(ownerCommitteeVersion);
                //结束筹建流程
                if(!SourceTypeConstant.RECORDREGISTER.equals(ownerCommitteeVersion.getSourceType())){
                    PreparatoryApply preparatoryApply = preparatoryApplyService.getById(ownerCommitteeVersion.getPreparatoryApplyId());
                    preparatoryApply.setProcessState(ProcessStateConstant.FINISHED);
                    preparatoryApplyService.updateById(preparatoryApply);
                }

                //一网通办上送数据
//                unifiedBusinessUpload(ownerCommitteeVersion);
            } catch (ServiceException e) {
                e.printStackTrace();
                throw e;
            }catch (Exception e) {
                e.printStackTrace();
                throw new ServiceException("备案后业委会状态更新异常");
            }

        }
        ownerCommitteeVersion.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeVersion.setUpdateTime(DateUtils.getNowDate());
        updateById(ownerCommitteeVersion);
    }

    @Override
    public Boolean checkMemberInfo(Long committeeVersionId) {
        OwnerCommitteeVersion ownerCommitteeVersion = getById(committeeVersionId);
        if (ObjectUtils.isEmpty(ownerCommitteeVersion)) {
            throw new ServiceException("未查询到业委会信息");
        }
        //提交业务校验
        List<OwnerCommitteeMember> memberList = ownerCommitteeMemberService.listByCommitteeVersionId(committeeVersionId);
        if (CollectionUtils.isEmpty(memberList)) {
            if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(ownerCommitteeVersion.getBusinessType())) {
                throw new ServiceException("请维护监委会成员");
            } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersion.getBusinessType())) {
                throw new ServiceException("请维护物管会成员");
            } else {
                throw new ServiceException("请维护业委会成员");
            }
        }
        if (OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersion.getBusinessType())) {
            checkMemberInfo(memberList);
        }
        return true;
    }

    @Override
    public List<OwnerCommitteeVersionStatisticsDto> countByRegionCode(String region) {
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCommitteeVersion::getTheState, DataConstants.TheState.VALID)
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(OwnerCommitteeVersion::getCurrentFlag, "1")
                .eq(OwnerCommitteeVersion::getCommitteeState, "1");
        List<OwnerCommitteeVersion> versionList = list(queryWrapper);
        
        if (CollectionUtils.isEmpty(versionList)) {
            return new ArrayList<>();
        }

        Set<Long> complexIdSet = versionList.stream()
                .map(OwnerCommitteeVersion::getComplexId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        
        if (CollectionUtils.isEmpty(complexIdSet)) {
            return new ArrayList<>();
        }

        JsonResult<List<ComplexDto>> complexResult = remoteComplexService.listByIds(complexIdSet.toArray(new Long[0]));
        if (complexResult.isError() || CollectionUtils.isEmpty(complexResult.getData())) {
            return new ArrayList<>();
        }

        List<ComplexDto> filteredComplexList = complexResult.getData();
        if (StrUtil.isNotBlank(region)) {
            filteredComplexList = filteredComplexList.stream()
                    .filter(complex -> {
                        String complexRegion = complex.getRegion();
                        if (StrUtil.isBlank(complexRegion)) {
                            return false;
                        }
                        return complexRegion.contains(region) || 
                               (region.length() == 4 && complexRegion.startsWith(region));
                    })
                    .collect(Collectors.toList());
        }

        Map<Long, String> complexIdToRegionCodeMap = filteredComplexList.stream()
                .collect(Collectors.toMap(ComplexDto::getComplexId, ComplexDto::getRegion, (v1, v2) -> v2));

        Set<String> regionCodeSet = complexIdToRegionCodeMap.values().stream()
                .filter(StrUtil::isNotBlank)
                .collect(Collectors.toSet());
        
        if (CollectionUtils.isEmpty(regionCodeSet)) {
            return new ArrayList<>();
        }

        JsonResult<Map<String, String>> regionResult = remoteRegionService.listFullNameByCodes(new ArrayList<>(regionCodeSet));
        if (regionResult.isError() || CollectionUtils.isEmpty(regionResult.getData())) {
            return new ArrayList<>();
        }
        
        Map<String, String> regionCodeToNameMap = regionResult.getData();

        Map<String, OwnerCommitteeVersionStatisticsDto> regionStatsMap = new HashMap<>();
        
        for (OwnerCommitteeVersion version : versionList) {
            String regionCode = complexIdToRegionCodeMap.get(version.getComplexId());
            if (StrUtil.isBlank(regionCode)) {
                continue;
            }
            
            String regionName = regionCodeToNameMap.getOrDefault(regionCode, regionCode);
            OwnerCommitteeVersionStatisticsDto stats = regionStatsMap.computeIfAbsent(regionName, k -> {
                OwnerCommitteeVersionStatisticsDto newStats = new OwnerCommitteeVersionStatisticsDto();
                newStats.setRegionName(k);
                newStats.setOwnerCommitteeNum(0);
                newStats.setPropertyCommitteeNum(0);
                return newStats;
            });
            
            // 根据业务类型统计数量
            String businessType = version.getBusinessType();
            if ("2".equals(businessType)) {
                stats.setOwnerCommitteeNum(stats.getOwnerCommitteeNum() + 1);
            } else if ("3".equals(businessType)) {
                stats.setPropertyCommitteeNum(stats.getPropertyCommitteeNum() + 1);
            }
        }
        
        return new ArrayList<>(regionStatsMap.values());
    }

    @Override
    public List<OwnerCommitteeVersionApiVo> queryOwnerCommitteeVersionListByComplexId(Long complexId, String businessType) {
        OwnerCommitteeVersionQueryDto queryDto = new OwnerCommitteeVersionQueryDto();
        queryDto.setComplexId(complexId);
        queryDto.setBusinessType(businessType);
        List<OwnerCommitteeVersionVo> vos = list(queryDto);
        vos = vos.stream().filter(v ->ObjectUtil.isNotNull(v.getTermStartDate())).sorted(Comparator.comparing(OwnerCommitteeVersionVo::getTermStartDate).reversed()).collect(Collectors.toList());
        return vos.stream().map(v -> {
            OwnerCommitteeVersionApiVo apiVo = new OwnerCommitteeVersionApiVo();
            BeanUtils.copyProperties(v, apiVo);
            return apiVo;
        }).collect(Collectors.toList());
    }

    @Override
    public OwnerCommitteeVersionVo getCurrentByComplexIdAndBusinessType(Long complexId, String businessType) {
        Date nowDate = DateUtils.getNowDate();
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<OwnerCommitteeVersion>()
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(OwnerCommitteeVersion::getComplexId, complexId)
                .eq(OwnerCommitteeVersion::getBusinessType, businessType)
                .eq(OwnerCommitteeVersion::getCommitteeState, CommitteeStateConstant.ENABLE)
                .eq(OwnerCommitteeVersion::getCurrentFlag, 1L)
                .le(OwnerCommitteeVersion::getTermStartDate, nowDate)
                .ge(OwnerCommitteeVersion::getTermEndDate, nowDate);
        OwnerCommitteeVersion ownerCommitteeVersion = ownerCommitteeVersionMapper.selectOne(queryWrapper);
        if (ObjectUtil.isEmpty(ownerCommitteeVersion)) {
            throw new ServiceException("未查询到业委会备案信息");
        }
        OwnerCommitteeVersionVo result = BeanUtil.copyProperties(ownerCommitteeVersion, OwnerCommitteeVersionVo.class);
        getMemberInfo(result);
        return result;
    }

    @Override
    public OwnerCommitteeVersionStatisticsDto countByComplexIdList(List<Long> complexIdList) {
        OwnerCommitteeVersionStatisticsDto statisticsDto = new OwnerCommitteeVersionStatisticsDto();
        if (CollUtil.isEmpty(complexIdList)){
            return statisticsDto;
        }
        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .select(OwnerCommitteeVersion::getCommitteeVersionId, OwnerCommitteeVersion::getBusinessType)
                .eq(OwnerCommitteeVersion::getTheState, DataConstants.TheState.VALID)
                .eq(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(OwnerCommitteeVersion::getCurrentFlag, SysConstants.SYS_YES)
                .eq(OwnerCommitteeVersion::getCommitteeState, CommitteeStateConstant.ENABLE)
                .in(OwnerCommitteeVersion::getComplexId, complexIdList);
        List<OwnerCommitteeVersion> committeeList = list(queryWrapper)
                .stream().filter(Objects::nonNull).collect(Collectors.toList());
        // 业委会idList
        List<Long> ownerIdList = committeeList.stream().filter(i -> OwnerCommitteeConstants.business_type.OWNER.equals(i.getBusinessType())).map(OwnerCommitteeVersion::getCommitteeVersionId).collect(Collectors.toList());
        // 物管会idList
        List<Long> propertyIdList = committeeList.stream().filter(i -> OwnerCommitteeConstants.business_type.MANAGEMENT.equals(i.getBusinessType())).map(OwnerCommitteeVersion::getCommitteeVersionId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(ownerIdList)){
            statisticsDto.setOwnerCommitteeNum(ownerIdList.size());
            statisticsDto.setOwnerCommitteeMemberNum((int) ownerCommitteeMemberService.count(new LambdaQueryWrapper<OwnerCommitteeMember>()
                    .in(OwnerCommitteeMember::getCommitteeVersionId, ownerIdList)
                    .eq(OwnerCommitteeMember::getTheState, DataConstants.TheState.VALID)));
        }
        if (CollUtil.isNotEmpty(propertyIdList)){
            statisticsDto.setPropertyCommitteeNum(propertyIdList.size());
            statisticsDto.setPropertyCommitteeMemberNum((int) ownerCommitteeMemberService.count(new LambdaQueryWrapper<OwnerCommitteeMember>()
                    .in(OwnerCommitteeMember::getCommitteeVersionId, propertyIdList)
                    .eq(OwnerCommitteeMember::getTheState, DataConstants.TheState.VALID)));
        }
        List<DecisionEntity> decisionList = decisionService.list(new LambdaQueryWrapper<DecisionEntity>()
                .in(DecisionEntity::getComplexId, complexIdList)
                .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID));
        List<DecisionManageEntity> decisionManageList = decisionManageService.list(new LambdaQueryWrapper<DecisionManageEntity>()
                .in(DecisionManageEntity::getComplexId, complexIdList)
                .eq(DecisionManageEntity::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(DecisionManageEntity::getTheState, DataConstants.TheState.VALID));
        long ownerCommitteeCount = decisionList.stream().filter(d -> RelBusinessTypeConstant.OWNERS.getRelBusinessType().equals(d.getRelBusinessType())).count();
        long ownerCommitteeCount2 = decisionManageList.stream().filter(d -> RelBusinessTypeConstant.OWNERS.getRelBusinessType().equals(d.getRelBusinessType())).count();

        statisticsDto.setDecideNum(decisionList.size()+decisionManageList.size());
        statisticsDto.setOwnerCommitteeDecideNum((int) ownerCommitteeCount + (int) ownerCommitteeCount2);
        statisticsDto.setOtherDecideNum((int) (decisionList.size() + decisionManageList.size() - ownerCommitteeCount - ownerCommitteeCount2));
        return statisticsDto;
    }

    private void checkMemberInfo(List<OwnerCommitteeMember> memberList) {
        List<OwnerCommitteeMember> noJobMembers = memberList.stream()
                .filter(m -> StringUtils.isBlank(m.getJob())).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(noJobMembers)) {
            throw new ServiceException("存在委员未维护职位，无法提交");
        }
        List<OwnerCommitteeMember> noAppointmentMembers = memberList.stream()
                .filter(m -> !CommitteeMemberTypeConstant.ALTERNATE_COMMITTEE_MEMBER.equals(m.getJob()))
                .filter(m -> null == m.getAppointmentStartDate() || null == m.getAppointmentEndDate())
                .collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(noAppointmentMembers)) {
            throw new ServiceException("存在委员未维护任期，无法提交");
        }
    }

    private void unifiedBusinessUpload(OwnerCommitteeVersion ownerCommitteeVersion) {
        //获取用户的对应信息
        List<SysUser> sysUsers = remoteUserService.listByUserNames(Arrays.asList(ownerCommitteeVersion.getCreateUser(), ownerCommitteeVersion.getRecordUser())).getCheckedData();
        Map<String, SysUser> userMap = sysUsers.stream().collect(Collectors.toMap(SysUser::getUserName, item -> item));
        UnifiedBusinessUploadRequestDto request = new UnifiedBusinessUploadRequestDto();
        request.setRelBusId(ownerCommitteeVersion.getCommitteeId());
        request.setApplicantName(ownerCommitteeVersion.getCreateUser());
        if (ObjectUtil.isNotNull(userMap) && !userMap.isEmpty()) {
            request.setApplicantPaperType(userMap.get(ownerCommitteeVersion.getCreateUser()).getIdType());
            request.setApplicantPaperCode(userMap.get(ownerCommitteeVersion.getCreateUser()).getIdNumber());
            request.setLinkmanPaperType(userMap.get(ownerCommitteeVersion.getRecordUser()).getIdType());
            request.setLinkmanPaperCode(userMap.get(ownerCommitteeVersion.getRecordUser()).getIdNumber());
        }
        request.setLinkmanName(ownerCommitteeVersion.getRecordUser());
        request.setStartTime(ownerCommitteeVersion.getUpdateTime());
        request.setRecordTime(ownerCommitteeVersion.getRecordTime());
        request.setApproveState(ownerCommitteeVersion.getApproveState());
        request.setRelBusType(UnifiedBusinessTypeConstant.OWNER_COMMITTEE_VERSION);
        remoteExternalUnifiedBusinessService.upload(request);
    }

    /**
     * 备案后判断处理
     *
     * @param ownerCommitteeVersion
     * @return
     */
    private void approvalHandle(OwnerCommitteeVersion ownerCommitteeVersion) {
        LambdaQueryWrapper<OwnerCommitteeVersion> currentQueryWrapper = new LambdaQueryWrapper<>();
        currentQueryWrapper.eq(OwnerCommitteeVersion::getCommitteeId, ownerCommitteeVersion.getCommitteeId())
                .eq(OwnerCommitteeVersion::getCurrentFlag, 1L);
        if (count(currentQueryWrapper) > 0) {
            update(new LambdaUpdateWrapper<OwnerCommitteeVersion>()
                    .set(OwnerCommitteeVersion::getCurrentFlag, 0L)
                    .eq(OwnerCommitteeVersion::getCommitteeId, ownerCommitteeVersion.getCommitteeId())
                    .eq(OwnerCommitteeVersion::getCurrentFlag, 1L));
        }
        ownerCommitteeVersion.setCurrentFlag(1L);

        LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCommitteeVersion::getComplexId, ownerCommitteeVersion.getComplexId())
                .eq(OwnerCommitteeVersion::getCommitteeState, CommitteeStateConstant.ENABLE);
        //物管会 业委会作为一个整体，同一个物业管理区域只能有一个有效的物管会或业委会
        if (OwnerCommitteeConstants.business_type.OWNER.equals(ownerCommitteeVersion.getBusinessType())
                || OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersion.getBusinessType())){
            queryWrapper.in(OwnerCommitteeVersion::getBusinessType,OwnerCommitteeConstants.business_type.OWNER,OwnerCommitteeConstants.business_type.MANAGEMENT);
        }else{
            queryWrapper.eq(OwnerCommitteeVersion::getBusinessType, ownerCommitteeVersion.getBusinessType());
        }

        List<OwnerCommitteeVersion> list = list(queryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            //0-成立  1-换届
            ownerCommitteeVersion.setCommitteeType(CommitteeTypeConstant.CREATE);
            //0-停用 1-启用
            ownerCommitteeVersion.setCommitteeState(CommitteeStateConstant.ENABLE);
        } else {
            OwnerCommitteeVersion ownerCommitteeOld = list.get(0);
            Date termEndDate = ownerCommitteeOld.getTermEndDate();
            Date termStartDate = ownerCommitteeVersion.getTermStartDate();
            if (termEndDate == null || termStartDate == null) {
                throw new ServiceException("历届任期开始时间或结束时间不能为空");
            }
            if (termStartDate.before(termEndDate)) {
                ownerCommitteeOld.setTermEndDate(org.apache.commons.lang3.time.DateUtils.addDays(termStartDate, -1));
                ownerCommitteeOld.setCancellationDate(DateUtils.getNowDate());
            }
            ownerCommitteeOld.setCommitteeState(CommitteeStateConstant.DISABLE);
            //更新上届状态
            updateById(ownerCommitteeOld);

            ownerCommitteeVersion.setCommitteeType(CommitteeTypeConstant.CHANGE);
            //0-停用 1-启用
            ownerCommitteeVersion.setCommitteeState(CommitteeStateConstant.ENABLE);
        }

    }

    private void getMemberInfo(OwnerCommitteeVersionVo versionVo) {
        Long committeeVersionId = versionVo.getCommitteeVersionId();
        //查询主任，job=0
        String directorName = String.join(",", ownerCommitteeMemberService.listNameByCommitteeVersionId("0", committeeVersionId));

        //查询副主任姓名， job=1
        String deputyDirectorName = String.join(",", ownerCommitteeMemberService.listNameByCommitteeVersionId("1", committeeVersionId));
        versionVo.setDirectorName(directorName);
        versionVo.setDeputyDirectorName(deputyDirectorName);
        //查询委员数量
        List<OwnerCommitteeMember> members = ownerCommitteeMemberService.listByCommitteeVersionId(committeeVersionId);
        members = members.stream().filter(m -> StringUtils.isNotBlank(m.getJob())).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(members)) {
            List<OwnerCommitteeMember> memberList = members.stream().filter(m -> !m.getJob().equals("3")).collect(Collectors.toList());
            List<OwnerCommitteeMember> alternateMemberList = members.stream().filter(m -> m.getJob().equals("3")).collect(Collectors.toList());
            versionVo.setMemberCount((long) memberList.size());
            versionVo.setAlternateMemberCount((long) alternateMemberList.size());
        }
    }

    /**
     * 检查任期
     *
     * @param ownerCommittee
     */
    private void checkTerm(OwnerCommitteeVersion ownerCommittee) {
        String businessType = ownerCommittee.getBusinessType();
        Long complexId = ownerCommittee.getComplexId();
        Date termStartDate = ownerCommittee.getTermStartDate();
        Date termEndDate = ownerCommittee.getTermEndDate();
        OwnerCommitteeVersion query = new OwnerCommitteeVersion();
        query.setComplexId(complexId);
        query.setTermStartDate(termStartDate);
        query.setTermEndDate(termEndDate);
        if (OwnerCommitteeConstants.business_type.OWNER.equals(businessType) || businessType == null) {
            query.setBusinessType(OwnerCommitteeConstants.business_type.MANAGEMENT);
            long count = ownerCommitteeVersionMapper.countActiveInTerm(query);
            if (count > 0) {
                throw new ServiceException("当前所选任期内存在任期未结束的物管会");
            }
        } else if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(businessType)) {
            query.setBusinessType(OwnerCommitteeConstants.business_type.OWNER);
            long count = ownerCommitteeVersionMapper.countActiveInTerm(query);
            if (count > 0) {
                throw new ServiceException("当前所选任期内存在任期未结束的业委会");
            }
        }
    }

    private OwnerCommitteeVersionVo ownerCommitteeVersion2Vo(OwnerCommitteeVersion ownerCommitteeVersion) {
        OwnerCommitteeVersionVo ownerCommitteeVersionVo = new OwnerCommitteeVersionVo();
        BeanUtil.copyProperties(ownerCommitteeVersion, ownerCommitteeVersionVo);
        return ownerCommitteeVersionVo;
    }

    /**
     * 生成唯一编号
     *
     * @param prefix
     * @param redisKey
     * @return
     */
    private String getTheUniqueNo(String prefix, String redisKey) {
        //生成eCode 前缀+yyyymmdd+6位流水号
        StringBuilder sb = new StringBuilder();
        long serialNo = 0;
        String dateTime = DateUtils.dateTime();
        if (!redisUtil.hasKey(redisKey + dateTime)) {
            serialNo = ownerCommitteeVersionMapper.selectSerialNumber(prefix);
            redisUtil.set(redisKey + dateTime, serialNo - 1, 3600 * 24 * 2L);
        }
        long incr = redisUtil.incr(redisKey + dateTime, 1L);
        sb.append(prefix).append(dateTime).append(String.format("%06d", incr));

        return sb.toString();
    }

    private String getOwnerCommitteeVersionCode(OwnerCommitteeVersionDto ownerCommitteeVersionDto){
//        String code = null;
//        String codeSuffix = preparatoryApplyDto.getRegionCode() + DateUtils.getDate().substring(2, 4) + RandomUtil.randomNumbers(3);
//        switch (ownerCommitteeVersionDto.getBusinessType()){
//            case OwnerCommitteeConstants.business_type.MANAGEMENT:
//                code = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.MANAGEMENT + codeSuffix;
//                break;
//            case OwnerCommitteeConstants.business_type.SUPERVISORY:
//                code = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.SUPERVISORY + codeSuffix;
//                break;
//            default:
//                code = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.OWNER + codeSuffix;
//        }
//        return code;
        String type = ownerCommitteeVersionDto.getBusinessType();
        String prefix = "";
        if (OwnerCommitteeConstants.business_type.MANAGEMENT.equals(type)) {
            prefix = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.MANAGEMENT;
        } else if (OwnerCommitteeConstants.business_type.SUPERVISORY.equals(type)) {
            prefix = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.SUPERVISORY;
        } else if (OwnerCommitteeConstants.business_type.OWNER.equals(type)) {
            prefix = OwnerCommitteeVersionConstant.CommitteeVersionCodePrifix.OWNER;
        }
        return CodeUtil.generate(prefix, "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<OwnerCommitteeVersion> wrapper = new QueryWrapper<>();
            wrapper.like("committee_version_code", key + "%").select("max(committee_version_code) as committee_version_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("committee_version_code") != null) {
                return String.valueOf(map.get("committee_version_code"));
            }
            return null;
        });
    }

    private void checkOwnerCommitteeExistByPreparatoryApplyId(OwnerCommitteeVersionDto ownerCommitteeVersionDto){
        //businessType  业务类型,1监委会、空业委会、3物管会
        if(com.zhishu.common.core.utils.StringUtils.isBlank(ownerCommitteeVersionDto.getBusinessType())){
            //验证业委会
            LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(OwnerCommitteeVersion::getPreparatoryApplyId, ownerCommitteeVersionDto.getPreparatoryApplyId())
                    .notIn(OwnerCommitteeVersion::getBusinessType, Arrays.asList(OwnerCommitteeConstants.business_type.SUPERVISORY,OwnerCommitteeConstants.business_type.MANAGEMENT))
                    .ne(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.TERMINATION);
            List<OwnerCommitteeVersion> exists = list(queryWrapper);
            if (CollectionUtils.isNotEmpty(exists)) {
                throw new ServiceException("筹建申请已存在业委会备案信息");
            }
        }
        if(OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersionDto.getBusinessType())){
            //验证业委会
            LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(OwnerCommitteeVersion::getPreparatoryApplyId, ownerCommitteeVersionDto.getPreparatoryApplyId())
                    .eq(OwnerCommitteeVersion::getBusinessType, OwnerCommitteeConstants.business_type.MANAGEMENT)
                    .ne(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.TERMINATION);
            List<OwnerCommitteeVersion> exists = list(queryWrapper);
            if (CollectionUtils.isNotEmpty(exists)) {
                throw new ServiceException("筹建申请已存在物管会备案信息");
            }
        }
    }

    private void checkOwnerCommitteeExistByComplexId(OwnerCommitteeVersionDto ownerCommitteeVersionDto){
        //businessType  业务类型,1监委会、空业委会、3物管会
        if(com.zhishu.common.core.utils.StringUtils.isBlank(ownerCommitteeVersionDto.getBusinessType())){
            //验证业委会
            LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(OwnerCommitteeVersion::getComplexId, ownerCommitteeVersionDto.getComplexId())
                    .notIn(OwnerCommitteeVersion::getBusinessType, Arrays.asList(OwnerCommitteeConstants.business_type.SUPERVISORY,OwnerCommitteeConstants.business_type.MANAGEMENT))
                    .notIn(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.TERMINATION, FlowableConstants.BizState.FINISHED);
            List<OwnerCommitteeVersion> exists = list(queryWrapper);
            if (CollectionUtils.isNotEmpty(exists)) {
                throw new ServiceException("物业区域已存在业委会备案信息");
            }
        }
        if(OwnerCommitteeConstants.business_type.MANAGEMENT.equals(ownerCommitteeVersionDto.getBusinessType())){
            //验证业委会
            LambdaQueryWrapper<OwnerCommitteeVersion> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(OwnerCommitteeVersion::getComplexId, ownerCommitteeVersionDto.getComplexId())
                    .eq(OwnerCommitteeVersion::getBusinessType, OwnerCommitteeConstants.business_type.MANAGEMENT)
                    .notIn(OwnerCommitteeVersion::getBizState, FlowableConstants.BizState.TERMINATION, FlowableConstants.BizState.FINISHED);
            List<OwnerCommitteeVersion> exists = list(queryWrapper);
            if (CollectionUtils.isNotEmpty(exists)) {
                throw new ServiceException("物业区域已存在物管会备案信息");
            }
        }
    }
}
