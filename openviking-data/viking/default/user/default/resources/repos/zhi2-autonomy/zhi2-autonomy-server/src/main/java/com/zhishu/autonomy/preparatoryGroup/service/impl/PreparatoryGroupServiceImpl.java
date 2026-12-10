package com.zhishu.autonomy.preparatoryGroup.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.publicity.constant.PublicityConclusion;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollect;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmQueryDto;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmVo;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.preparatoryGroup.constant.PreparatoryGroupStateConstant;
import com.zhishu.autonomy.preparatoryGroup.constant.PreparatoryGroupTypeConstant;
import com.zhishu.autonomy.preparatoryGroup.domain.*;
import com.zhishu.autonomy.preparatoryGroup.mapper.PreparatoryGroupMapper;
import com.zhishu.autonomy.preparatoryGroup.service.PreparatoryGroupService;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberVo;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
import com.zhishu.common.core.constant.HttpStatus;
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
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 筹备组Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Service
public class PreparatoryGroupServiceImpl extends ServiceImpl<PreparatoryGroupMapper, PreparatoryGroup> implements PreparatoryGroupService {

    @Autowired
    PreparatoryApplyService preparatoryApplyService;

    @Autowired
    PreparatoryMemberService preparatoryMemberService;

    @Autowired
    OwnerCandidateConfirmService ownerCandidateConfirmService;

    @Autowired
    RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    RemoteComplexService remoteComplexService;

    private static LambdaQueryWrapper<PreparatoryGroup> createWrapper(PreparatoryGroupQueryDto queryDto) {
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), PreparatoryGroup::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), PreparatoryGroup::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getPreparatoryApplyId()), PreparatoryGroup::getPreparatoryApplyId, queryDto.getPreparatoryApplyId())
                .like(StrUtil.isNotBlank(queryDto.getPreparatoryGroupName()), PreparatoryGroup::getPreparatoryGroupName, queryDto.getPreparatoryGroupName())
                .eq(ObjectUtil.isNotNull(queryDto.getEstablishmentDate()), PreparatoryGroup::getEstablishmentDate, queryDto.getEstablishmentDate())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), PreparatoryGroup::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), PreparatoryGroup::getComplexCode, queryDto.getComplexCode())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), PreparatoryGroup::getComplexName, queryDto.getComplexName())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexBuildYear()), PreparatoryGroup::getComplexBuildYear, queryDto.getComplexBuildYear())
                .eq(StrUtil.isNotBlank(queryDto.getRegionCode()), PreparatoryGroup::getRegionCode, queryDto.getRegionCode())
                .eq(StrUtil.isNotBlank(queryDto.getCommunityCode()), PreparatoryGroup::getCommunityCode, queryDto.getCommunityCode())
                .like(StrUtil.isNotBlank(queryDto.getCommunityName()), PreparatoryGroup::getCommunityName, queryDto.getCommunityName())
                .eq(StrUtil.isNotBlank(queryDto.getSubdistrictCode()), PreparatoryGroup::getSubdistrictCode, queryDto.getSubdistrictCode())
                .like(StrUtil.isNotBlank(queryDto.getSubdistrictName()), PreparatoryGroup::getSubdistrictName, queryDto.getSubdistrictName())
                .eq(ObjectUtil.isNotNull(queryDto.getOwnerNumber()), PreparatoryGroup::getOwnerNumber, queryDto.getOwnerNumber())
                .eq(ObjectUtil.isNotNull(queryDto.getApplyTime()), PreparatoryGroup::getApplyTime, queryDto.getApplyTime())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), PreparatoryGroup::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), PreparatoryGroup::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), PreparatoryGroup::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), PreparatoryGroup::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), PreparatoryGroup::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), PreparatoryGroup::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), PreparatoryGroup::getRecordTime, queryDto.getRecordTime());
        return queryWrapper;
    }

    /**
     * 查询筹备组列表
     *
     * @param queryDto 筹备组
     * @return 筹备组列表
     */
    @Override
    public List<PreparatoryGroupVo> list(PreparatoryGroupQueryDto queryDto) {
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = createWrapper(queryDto);
        List<PreparatoryGroup> list = list(queryWrapper);
        return list.stream().map(this::preparatoryGroup2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询筹备组列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 筹备组
     * @return 筹备组列表
     */
    @Override
    @DataScope
    public IPage<PreparatoryGroupListVo> page(Integer pageNum, Integer pageSize, PreparatoryGroupQueryDto queryDto) {
        Page<PreparatoryGroup> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = createWrapper(queryDto);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, PreparatoryGroupListVo.class));
    }

    /**
     * 获取筹备组详细信息
     *
     * @param preparatoryGroupId 主键
     * @return 筹备组详细信息
     */
    @Override
    public PreparatoryGroupVo getByPreparatoryGroupId(Long preparatoryGroupId) {
        if (preparatoryGroupId == null) {
            return new PreparatoryGroupVo();
        }
        PreparatoryGroup preparatoryGroup = baseMapper.selectById(preparatoryGroupId);
        return preparatoryGroup2Vo(preparatoryGroup);
    }

    @Override
    public PreparatoryGroupVo getByComplexId(Long complexId) {
        if (complexId == null) {
            return null;
        }
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryGroup::getComplexId, complexId)
                .eq(PreparatoryGroup::getPreparatoryGroupState, PreparatoryGroupStateConstant.ENABLE)
                .eq(PreparatoryGroup::getBizState, FlowableConstants.BizState.FINISHED);
        PreparatoryGroup preparatoryGroup = getOne(queryWrapper);
        if (null == preparatoryGroup) {
            return null;
        }
        return preparatoryGroup2Vo(preparatoryGroup);
    }

    @Override
    public PreparatoryGroupVo getByPreparatoryApplyId(Long preparatoryApplyId) {
        if (preparatoryApplyId == null) {
            return null;
        }
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryGroup::getPreparatoryApplyId, preparatoryApplyId)
                .eq(PreparatoryGroup::getPreparatoryGroupState, PreparatoryGroupStateConstant.ENABLE)
                .eq(PreparatoryGroup::getBizState, FlowableConstants.BizState.FINISHED);
        PreparatoryGroup preparatoryGroup = getOne(queryWrapper);
        if (null == preparatoryGroup) {
            return null;
        }
        return preparatoryGroup2Vo(preparatoryGroup);
    }

    /**
     * 新增筹备组
     *
     * @param preparatoryGroupDto 筹备组
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(PreparatoryGroupDto preparatoryGroupDto) {
        PreparatoryApply apply = preparatoryApplyService.getById(preparatoryGroupDto.getPreparatoryApplyId());
        if (null == apply) {
            throw new ServiceException("筹建申请不存在");
        }
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryGroup::getPreparatoryApplyId, preparatoryGroupDto.getPreparatoryApplyId());
        PreparatoryGroup exist = getOne(queryWrapper);
        if (null != exist) {
            throw new ServiceException("筹建申请已存在筹备组备案信息");
        }
        OwnerCandidateConfirmQueryDto confirmQueryDto = new OwnerCandidateConfirmQueryDto();
        confirmQueryDto.setPreparatoryApplyId(preparatoryGroupDto.getPreparatoryApplyId());
        confirmQueryDto.setBusinessType(CollectBusinessTypeConstant.PREPARATORY_GROUP);
        List<OwnerCandidateConfirmVo> confirmVos = ownerCandidateConfirmService.list(confirmQueryDto);
        if (CollectionUtils.isEmpty(confirmVos)) {
            throw new ServiceException("筹建申请尚未完成筹备组征集确认单！");
        }
        Optional<OwnerCandidateConfirmVo> latestConfirm = confirmVos.stream().max((c1, c2) -> c1.getCreateTime().compareTo(c2.getCreateTime()));
        if (!latestConfirm.isPresent()) {
            throw new ServiceException("筹建申请尚未完成筹备组征集确认单！");
        }
        if (!FlowableConstants.BizState.FINISHED.equals(latestConfirm.get().getBizState())) {
            throw new ServiceException("筹备组征集确认单未备案！");
        }
        if (!PublicityConclusion.PASS.equals(latestConfirm.get().getPublicityConclusion())) {
            throw new ServiceException("筹备组征集确认单未公示通过！");
        }

        PreparatoryGroup preparatoryGroup = BeanUtil.copyProperties(preparatoryGroupDto, PreparatoryGroup.class);
        if (null == preparatoryGroupDto.getApplyTime()) {
            preparatoryGroup.setApplyTime(new Date());
        }
        preparatoryGroup.setCandidateConfirmId(latestConfirm.get().getCandidateConfirmId());
        preparatoryGroup.setComplexName(apply.getComplexName());
        preparatoryGroup.setComplexId(apply.getComplexId());
        preparatoryGroup.setPreparatoryGroupType(PreparatoryGroupTypeConstant.APPLYING);
        preparatoryGroup.setPreparatoryGroupState(PreparatoryGroupStateConstant.DISABLE);

        List<PreparatoryMemberVo> members = preparatoryMemberService.listByCandidateConfirmIds(Collections.singletonList(preparatoryGroup.getCandidateConfirmId()));
        preparatoryGroup.setOwnerNumber((long) members.size());

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(preparatoryGroup.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        preparatoryGroup.setDeptId(complex.getDeptId());

        save(preparatoryGroup);
        OwnerCandidateConfirm candidateConfirm = ownerCandidateConfirmService.getById(preparatoryGroup.getCandidateConfirmId());
        candidateConfirm.setBusinessId(preparatoryGroup.getPreparatoryGroupId());
        ownerCandidateConfirmService.updateById(candidateConfirm);
        return preparatoryGroup.getPreparatoryGroupId();
    }

    /**
     * 修改筹备组
     *
     * @param preparatoryGroupDto 筹备组
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck(tableNames = "t_preparatory_group")
    public Boolean update(PreparatoryGroupDto preparatoryGroupDto) {
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryGroup::getComplexId, preparatoryGroupDto.getComplexId())
                .in(PreparatoryGroup::getBizState, FlowableConstants.BizState.PENDING_SUBMIT, FlowableConstants.BizState.READ_COMMITTED);
        PreparatoryGroup exist = getOne(queryWrapper);
        if (null != exist && !preparatoryGroupDto.getPreparatoryGroupId().equals(exist.getPreparatoryGroupId())) {
            throw new ServiceException("当前小区筹备组已存在");
        }
        PreparatoryGroup preparatoryGroup = BeanUtil.copyProperties(preparatoryGroupDto, PreparatoryGroup.class);
        JsonResult<ComplexDto> jsonResult = remoteComplexService.getById(preparatoryGroup.getComplexId());
        ComplexDto complex = jsonResult.getCheckedData();
        preparatoryGroup.setComplexName(complex.getComplexName());
        preparatoryGroup.setComplexCode(complex.getComplexCode());

        PreparatoryGroup oldData = getById(preparatoryGroup.getPreparatoryGroupId());
        Boolean isComplexIdChange = !oldData.getComplexId().equals(preparatoryGroupDto.getComplexId());
        if (isComplexIdChange) {
            preparatoryGroup.setDeptId(complex.getDeptId());
        }

        //确认单关联状态修改
        OwnerCandidateConfirm oldCandidateConfirm = ownerCandidateConfirmService.getByBusinessId(preparatoryGroup.getPreparatoryGroupId());
        if (null != oldCandidateConfirm && !oldCandidateConfirm.getCandidateConfirmId().equals(preparatoryGroup.getCandidateConfirmId())) {
            oldCandidateConfirm.setBusinessId(null);
            ownerCandidateConfirmService.updateById(oldCandidateConfirm);
        }
        if (null != preparatoryGroup.getCandidateConfirmId()) {
            OwnerCandidateConfirm candidateConfirm = ownerCandidateConfirmService.getById(preparatoryGroup.getCandidateConfirmId());
            if (null != candidateConfirm) {
                if (null != candidateConfirm.getBusinessId() && !candidateConfirm.getBusinessId().equals(preparatoryGroup.getPreparatoryGroupId())) {
                    throw new ServiceException("当前确认单已经被关联");
                }
                candidateConfirm.setBusinessId(preparatoryGroup.getPreparatoryGroupId());
                ownerCandidateConfirmService.updateById(candidateConfirm);
            }
        }
        return updateById(preparatoryGroup);
    }

    /**
     * 删除筹备组
     *
     * @param preparatoryGroupIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck(tableNames = "t_preparatory_group")
    public Boolean deleteByIds(List<Long> preparatoryGroupIds) {
        List<OwnerCandidateConfirm> candidateConfirms = ownerCandidateConfirmService.listByBusinessIds(preparatoryGroupIds);
        if (CollectionUtils.isNotEmpty(candidateConfirms)) {
            candidateConfirms.forEach(c -> {
                c.setBusinessId(null);
            });
            ownerCandidateConfirmService.updateBatchById(candidateConfirms);
        }
        return removeBatchByIds(preparatoryGroupIds);
    }

    /**
     * 审批流提交方法
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        // 根据主键id查询数据是否存在
        Long id = dto.getId();
        if (null == id) {
            throw new ServiceException("请选择单据！");
        }
        PreparatoryGroup detail = getById(id);
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            throw new ServiceException("单据已提交！");
        }
        if (ObjectUtils.isEmpty(detail.getCandidateConfirmId())) {
            throw new ServiceException("筹备组成员不能为空！");
        }
        List<PreparatoryMemberVo> memberVos = preparatoryMemberService.listByCandidateConfirmIds(Collections.singletonList(detail.getCandidateConfirmId()));
        if (CollectionUtils.isEmpty(memberVos)) {
            throw new ServiceException("筹备组成员不能为空！");
        }

        dto.setDeptId(detail.getDeptId());

        String submitTittle = "筹备组：" + detail.getPreparatoryGroupName();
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
            updateById(detail);
        }
    }

    /**
     * 审批监管项目备案
     *
     * @param dto 审批对象
     * @return 结果
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        PreparatoryGroup detail = getById(dto.getDataId());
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
                LambdaUpdateWrapper<PreparatoryGroup> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(PreparatoryGroup::getPreparatoryGroupId, detail.getPreparatoryGroupId())
                        .set(PreparatoryGroup::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(PreparatoryGroup::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<PreparatoryGroup> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(PreparatoryGroup::getPreparatoryGroupId, detail.getPreparatoryGroupId())
                    .set(PreparatoryGroup::getBizState, approvalInfoVo.getBizState())
                    .set(PreparatoryGroup::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }


    /**
     * 完成备案
     */
    public void finishFiled(PreparatoryGroup detail) {
        LambdaQueryWrapper<PreparatoryGroup> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryGroup::getComplexId, detail.getComplexId())
                .eq(PreparatoryGroup::getPreparatoryGroupState, PreparatoryGroupStateConstant.ENABLE);
        List<PreparatoryGroup> list = list(queryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            //0-成立  1-换届
            detail.setPreparatoryGroupType(PreparatoryGroupTypeConstant.CREATE);
            //0-停用 1-启用
            detail.setPreparatoryGroupState(PreparatoryGroupStateConstant.ENABLE);
        } else {
            PreparatoryGroup old = list.get(0);
            old.setPreparatoryGroupState(PreparatoryGroupStateConstant.DISABLE);
            //更新上届状态
            updateById(old);
            detail.setPreparatoryGroupType(PreparatoryGroupTypeConstant.CHANGE);
            //0-停用 1-启用
            detail.setPreparatoryGroupState(PreparatoryGroupStateConstant.ENABLE);
        }
        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());

        //绑定
        updateById(detail);
    }


    private PreparatoryGroupVo preparatoryGroup2Vo(PreparatoryGroup preparatoryGroup) {
        PreparatoryGroupVo preparatoryGroupVo = new PreparatoryGroupVo();
        BeanUtil.copyProperties(preparatoryGroup, preparatoryGroupVo);
        return preparatoryGroupVo;
    }
}
