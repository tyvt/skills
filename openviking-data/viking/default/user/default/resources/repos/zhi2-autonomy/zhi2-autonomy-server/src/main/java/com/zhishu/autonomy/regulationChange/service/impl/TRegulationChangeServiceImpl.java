package com.zhishu.autonomy.regulationChange.service.impl;

import java.util.*;
import java.util.stream.Collectors;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.ObjectUtil;
import com.zhishu.autonomy.common.enums.VersionStatusEnum;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.regulation.constant.RegulationTypeConstant;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.Regulation;
import com.zhishu.autonomy.regulation.domain.RegulationListVo;
import com.zhishu.autonomy.regulation.service.RegulationService;
import com.zhishu.autonomy.regulationChange.domain.*;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.utils.Base64Utils;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.property.api.complex.domain.ComplexDto;
import org.springframework.stereotype.Service;
import com.zhishu.autonomy.regulationChange.mapper.TRegulationChangeMapper;

import com.zhishu.autonomy.regulationChange.service.TRegulationChangeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.security.utils.SecurityUtils;

import javax.annotation.Resource;

/**
 * 规则/规约变更Service业务层处理
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Service
public class TRegulationChangeServiceImpl
        extends ServiceImpl<TRegulationChangeMapper, TRegulationChange>  implements TRegulationChangeService{

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;
    @Resource
    private RegulationService regulationService;

    /**
     * 查询规则/规约变更列表
     * @param queryDto 规则/规约变更
     * @return 规则/规约变更列表
     */
    @Override
    public List<TRegulationChangeListDto> list(TRegulationChangeQueryDto queryDto){
       LambdaQueryWrapper<TRegulationChange> queryWrapper=createWrapper(queryDto);
       List<TRegulationChange> list = list(queryWrapper);
       return list.stream().map(i -> BeanUtil.copyProperties(i, TRegulationChangeListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询规则/规约变更列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 规则/规约变更
     * @return 规则/规约变更列表
     */
    @Override
    public IPage<TRegulationChangeListDto> page(Integer pageNum,Integer pageSize,TRegulationChangeQueryDto queryDto){
        Page<TRegulationChange> page=new Page<>(pageNum,pageSize);

        LambdaQueryWrapper<TRegulationChange> queryWrapper=createWrapper(queryDto);
        page = page(page,queryWrapper);
        return page.convert(i-> BeanUtil.copyProperties(i, TRegulationChangeListDto.class));
    }

    private static LambdaQueryWrapper<TRegulationChange> createWrapper(TRegulationChangeQueryDto queryDto) {
       LambdaQueryWrapper<TRegulationChange> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper
             .eq(ObjectUtil.isNotNull(queryDto.getRegulationType()),TRegulationChange::getRegulationType,queryDto.getRegulationType())
             .eq(StrUtil.isNotBlank(queryDto.getBizState()),TRegulationChange::getBizState,queryDto.getBizState())
             .like(StrUtil.isNotBlank(queryDto.getPreparatoryGroupName()), TRegulationChange::getPreparatoryGroupName, queryDto.getPreparatoryGroupName())
             .like(StrUtil.isNotBlank(queryDto.getPreparatoryApplyCode()), TRegulationChange::getPreparatoryApplyCode, queryDto.getPreparatoryApplyCode())
             .like(StrUtil.isNotBlank(queryDto.getComplexName()), TRegulationChange::getComplexName, queryDto.getComplexName())
             .eq(StrUtil.isNotBlank(queryDto.getRegionCode()),TRegulationChange::getRegionCode,queryDto.getRegionCode());
        if (ObjectUtil.isNotNull(queryDto.getDraftStartTime())) {
            queryWrapper.ge(ObjectUtil.isNotNull(queryDto.getDraftStartTime()), TRegulationChange::getDraftTime, DateUtils.getStartDate(queryDto.getDraftStartTime()));
        }
        if (ObjectUtil.isNotNull(queryDto.getDraftEndTime())) {
            queryWrapper.le(ObjectUtil.isNotNull(queryDto.getDraftEndTime()), TRegulationChange::getDraftTime, DateUtils.getEndDate(queryDto.getDraftEndTime()));
        }
       return queryWrapper;
    }

    /**
     * 获取规则/规约变更详细信息
     * @param platformTenantId 主键
     * @return 规则/规约变更详细信息
     */
    @Override
    public TRegulationChangeDto getByPlatformTenantId(Long platformTenantId) {
        if (platformTenantId == null) {
            return new TRegulationChangeDto();
        }
        TRegulationChange tRegulationChange = baseMapper.selectById(platformTenantId);
        return tRegulationChange2Dto(tRegulationChange);
    }

    /**
     * 新增规则/规约变更
     * @param tRegulationChangeSaveDto 规则/规约变更
     * @return 主键
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(TRegulationChangeSaveDto tRegulationChangeSaveDto){
        TRegulationChange tRegulationChange = BeanUtil.copyProperties(tRegulationChangeSaveDto, TRegulationChange.class);

        //获取规约信息
        Regulation regulation = regulationService.getById(tRegulationChangeSaveDto.getRegulationId());
        if(ObjectUtil.isEmpty( regulation)){
            throw new ServiceException("未找到对应的"+ RegulationTypeConstant.getByValue(tRegulationChangeSaveDto.getRegulationType()).getMessage()+"信息");
        }
        if(!FlowableConstants.BizState.FINISHED.equals(regulation.getBizState())){
            throw new ServiceException(RegulationTypeConstant.getByValue(tRegulationChangeSaveDto.getRegulationType()).getMessage()+"信息未备案!");
        }
        tRegulationChange.setContent(Base64Utils.getBase64Decode(tRegulationChangeSaveDto.getContent()));
        tRegulationChange.setComplexId(regulation.getComplexId());
        tRegulationChange.setComplexName(regulation.getComplexName());
        tRegulationChange.setComplexCode(regulation.getComplexCode());
        tRegulationChange.setRelBusinessType(regulation.getRelBusinessType());
        tRegulationChange.setRelBusinessId(regulation.getRelBusinessId());
        tRegulationChange.setRelBusinessName(regulation.getRelBusinessName());
        tRegulationChange.setPreparatoryApplyCode(regulation.getPreparatoryApplyCode());
        tRegulationChange.setPreparatoryGroupId(regulation.getPreparatoryGroupId());
        tRegulationChange.setPreparatoryGroupName(regulation.getPreparatoryGroupName());
        tRegulationChange.setRegionCode(regulation.getRegionCode());
        tRegulationChange.setSubdistrictCode(regulation.getSubdistrictCode());
        tRegulationChange.setCommunityCode(regulation.getCommunityCode());
        tRegulationChange.setDeptId(regulation.getDeptId());
        save(tRegulationChange);

        return tRegulationChange.getRegulationChangeId();
    }

    /**
     * 修改规则/规约变更
     * @param tRegulationChangeSaveDto 规则/规约变更
     * @return true:成功；false:失败
     */
     @Transactional(rollbackFor = Exception.class)
     @Override
     public Boolean update(TRegulationChangeSaveDto tRegulationChangeSaveDto){
         TRegulationChange tRegulationChange = BeanUtil.copyProperties(tRegulationChangeSaveDto, TRegulationChange.class);
         //获取规约信息
         Regulation regulation = regulationService.getById(tRegulationChangeSaveDto.getRegulationId());
         if(ObjectUtil.isEmpty( regulation)){
             throw new ServiceException("未找到对应的"+ RegulationTypeConstant.getByValue(tRegulationChangeSaveDto.getRegulationType()).getMessage()+"信息");
         }
         if(!FlowableConstants.BizState.FINISHED.equals(regulation.getBizState())){
             throw new ServiceException(RegulationTypeConstant.getByValue(tRegulationChangeSaveDto.getRegulationType()).getMessage()+"信息未备案!");
         }

         tRegulationChange.setContent(Base64Utils.getBase64Decode(tRegulationChangeSaveDto.getContent()));
         tRegulationChange.setComplexId(regulation.getComplexId());
         tRegulationChange.setComplexName(regulation.getComplexName());
         tRegulationChange.setComplexCode(regulation.getComplexCode());
         tRegulationChange.setRelBusinessType(regulation.getRelBusinessType());
         tRegulationChange.setRelBusinessId(regulation.getRelBusinessId());
         tRegulationChange.setRelBusinessName(regulation.getRelBusinessName());
         tRegulationChange.setPreparatoryApplyCode(regulation.getPreparatoryApplyCode());
         tRegulationChange.setPreparatoryGroupId(regulation.getPreparatoryGroupId());
         tRegulationChange.setPreparatoryGroupName(regulation.getPreparatoryGroupName());
         tRegulationChange.setRegionCode(regulation.getRegionCode());
         tRegulationChange.setSubdistrictCode(regulation.getSubdistrictCode());
         tRegulationChange.setCommunityCode(regulation.getCommunityCode());
         tRegulationChange.setDeptId(regulation.getDeptId());

         return updateById(tRegulationChange);
     }

    /**
     * 删除规则/规约变更
     * @param platformTenantIds 主键列表
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteByIds(List<Long> platformTenantIds){
        return removeBatchByIds(platformTenantIds);
    }

    /**
     * 提交
     * @param dto
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        Long id = dto.getId();
        if (id == null) {
            throw new ServiceException("请选择一条单据");
        }
        TRegulationChange detail = baseMapper.selectById(id);
        if (detail == null) {
            throw new ServiceException("单据不存在");
        }

        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            throw new ServiceException("单据已提交或已备案，无法提交！");
        }
        dto.setDeptId(detail.getDeptId());
        //标题
        String submitTittle = RegulationTypeConstant.getByValue(detail.getRegulationType()).getMessage()+"变更"+":"+detail.getComplexName();
        dto.setSubmitTittle(submitTittle);

        // 启动审批流
        JsonResult<SubmitInfoVo> submitResult = remoteFlowDefinitionService.startProcessInstance(dto, SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();
        if (submitInfoVo.getEndTime() != null) {
            // 终审通过业务处理(提交即备案)
            finish(detail);
        } else {
            // 中间节点审批通过，只做状态修改
            LambdaUpdateWrapper<TRegulationChange> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(TRegulationChange::getRegulationChangeId, detail.getRegulationChangeId())
                    .set(TRegulationChange::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                    .set(TRegulationChange::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
            update(updateWrapper);
        }
    }

    /**
     * 审批
     * @param dto
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        Long id = dto.getDataId();
        if (id == null) {
            throw new ServiceException("请选择一条单据");
        }
        TRegulationChange detail = baseMapper.selectById(id);
        if (detail == null) {
            throw new ServiceException("单据不存在");
        }

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();

        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(detail);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<TRegulationChange> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(TRegulationChange::getPlatformTenantId, detail.getPlatformTenantId())
                        .set(TRegulationChange::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(TRegulationChange::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批通过，只做状态修改
            LambdaUpdateWrapper<TRegulationChange> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(TRegulationChange::getPlatformTenantId, detail.getPlatformTenantId())
                    .set(TRegulationChange::getBizState, approvalInfoVo.getBizState())
                    .set(TRegulationChange::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    @Override
    public IPage<RegulationListVo> finishedRegulationPage(Integer pageNum, Integer pageSize, FinishedRegulationQueryDto queryDto) {
        Page<Regulation> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Regulation::getRegulationType, queryDto.getRegulationType())
                .eq(Regulation::getVersionType, VersionTypeConstant.FORMAL.getValue())
                .eq(Regulation::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(Regulation::getTheState, DataConstants.TheState.VALID);

        if (StrUtil.isNotBlank(queryDto.getKeyWord())) {
            queryWrapper.and(
                    i -> i.like(Regulation::getComplexName, queryDto.getKeyWord())
                            .or()
                            .like(Regulation::getRegulationCode, queryDto.getKeyWord())
                            .or()
                            .like(Regulation::getPreparatoryApplyCode, queryDto.getKeyWord()));
        }

        page = regulationService.page(page, queryWrapper);

        return page.convert(i -> BeanUtil.copyProperties(i, RegulationListVo.class));
    }

    /**
     * 备案项目
     *
     * @param detail 项目信息
     */
    private void finish(TRegulationChange detail) {
        //TODO 备案后操作
        LambdaUpdateWrapper<TRegulationChange> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(TRegulationChange::getRegulationChangeId, detail.getRegulationChangeId())
                .set(TRegulationChange::getBizState, FlowableConstants.BizState.FINISHED)
                .set(TRegulationChange::getApproveState, FlowableConstants.ApproveState.FINISHED)
                .set(TRegulationChange::getRecordTime, new Date())
                .set(TRegulationChange::getRecordUser, SecurityUtils.getUsername());
        update(updateWrapper);

        //更新原变更版本状态
        this.update(new LambdaUpdateWrapper<TRegulationChange>()
                .set(TRegulationChange::getVersionStatus, VersionStatusEnum.HISTORY.getCode())
                .eq(TRegulationChange::getRegulationId, detail.getRegulationId())
                .ne(TRegulationChange::getRegulationChangeId, detail.getRegulationChangeId())
                .eq(TRegulationChange::getVersionStatus, VersionStatusEnum.PRESENT.getCode()));

        //更新原规约版本状态
        Regulation regulation = regulationService.getById(detail.getRegulationId());
        if(ObjectUtil.isNotEmpty(regulation) && regulation.getVersionStatus().equals(VersionStatusEnum.PRESENT.getCode())){
            regulation.setVersionStatus(VersionStatusEnum.HISTORY.getCode());
            regulationService.updateById(regulation);
        }
    }

    private TRegulationChangeDto tRegulationChange2Dto(TRegulationChange tRegulationChange) {
        TRegulationChangeDto tRegulationChangeDto = new TRegulationChangeDto();
        BeanUtil.copyProperties(tRegulationChange, tRegulationChangeDto);
        return tRegulationChangeDto;
    }
}
