package com.zhishu.autonomy.ownerCandidateApply.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.ownerCandidateApply.constant.CandidateApplyIdentityFlagConstant;
import com.zhishu.autonomy.ownerCandidateApply.constant.CandidateApplyTypeConstant;
import com.zhishu.autonomy.ownerCandidateApply.domain.*;
import com.zhishu.autonomy.ownerCandidateApply.mapper.OwnerCandidateApplyMapper;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateCollect.constant.CollectBusinessTypeConstant;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollect;
import com.zhishu.autonomy.ownerCandidateCollect.domain.OwnerCandidateCollectVo;
import com.zhishu.autonomy.ownerCandidateCollect.service.OwnerCandidateCollectService;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberQueryDto;
import com.zhishu.autonomy.preparatoryMember.domain.PreparatoryMemberVo;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
import com.zhishu.autonomy.preparatoryRange.domain.PreparatoryRange;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 业代报名Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Service
public class OwnerCandidateApplyServiceImpl extends ServiceImpl<OwnerCandidateApplyMapper, OwnerCandidateApply> implements OwnerCandidateApplyService {

    @Autowired
    OwnerCandidateCollectService candidateCollectService;

    @Autowired
    OwnerCandidateConfirmService candidateConfirmService;

    @Autowired
    OwnerCommitteeCandidateService ownerCommitteeCandidateService;

    @Autowired
    PreparatoryMemberService preparatoryMemberService;

    @Autowired
    RemoteHouseService remoteHouseService;

    @Autowired
    RemoteHouseObligeeService remoteHouseObligeeService;

    @Autowired
    RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Resource
    private RemoteAttachmentService remoteAttachmentService;

    @Autowired
    private EncryptionService encryptionService;



    /**
     * 查询业代报名列表
     *
     * @param queryDto 业代报名
     * @return 业代报名列表
     */
    @Override
    public List<OwnerCandidateApplyVo> list(OwnerCandidateApplyQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = createWrapper(queryDto);
        List<OwnerCandidateApply> list = list(queryWrapper);
        return list.stream().map(this::ownerCandidateApply2Vo).collect(Collectors.toList());
    }

    @Override
    public List<OwnerCandidateApplyVo> listByCollectIds(List<Long> collectIds) {
        if (CollectionUtils.isEmpty(collectIds)) {
            return new ArrayList<>();
        }
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(OwnerCandidateApply::getCandidateCollectId, collectIds);
        List<OwnerCandidateApply> list = list(queryWrapper);
        return list.stream().map(this::ownerCandidateApply2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询业代报名列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业代报名
     * @return 业代报名列表
     */
    @Override
    public IPage<OwnerCandidateApplyListVo> page(Integer pageNum, Integer pageSize, OwnerCandidateApplyQueryDto queryDto) {
        Page<OwnerCandidateApply> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = createWrapper(queryDto);
        List<String> selectPhones = new ArrayList<>();
        //确认单号不为空， 过滤已经选择的
        if (ObjectUtils.isNotNull(queryDto.getCandidateCollectId()) && ObjectUtils.isNotNull(queryDto.getCandidateConfirmId())) {
            Long collectId = queryDto.getCandidateCollectId();
            OwnerCandidateCollect ownerCandidateCollect = candidateCollectService.getById(collectId);
            if (null == ownerCandidateCollect) {
                throw new ServiceException("候选人征集不存在");
            }
            if (CollectBusinessTypeConstant.COMMITTEE.equals(ownerCandidateCollect.getBusinessType())) {
                OwnerCommitteeCandidate queryCandidateDto = new OwnerCommitteeCandidate();
                queryCandidateDto.setCandidateConfirmId(queryDto.getCandidateConfirmId());
                List<OwnerCommitteeCandidate> committeeCandidates = ownerCommitteeCandidateService.list(queryCandidateDto);
                List<String> phones = committeeCandidates.stream().map(OwnerCommitteeCandidate::getPhone).collect(Collectors.toList());
                selectPhones.addAll(phones);
            } else if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(ownerCandidateCollect.getBusinessType())) {
                PreparatoryMemberQueryDto queryCandidateDto = new PreparatoryMemberQueryDto();
                queryCandidateDto.setCandidateConfirmId(queryDto.getCandidateConfirmId());
                List<PreparatoryMemberVo> committeeCandidates = preparatoryMemberService.list(queryCandidateDto);
                List<String> phones = committeeCandidates.stream().map(PreparatoryMemberVo::getMobile).collect(Collectors.toList());
                selectPhones.addAll(phones);
            }
            if (CollectionUtils.isNotEmpty(selectPhones)) {
                queryWrapper.notIn(OwnerCandidateApply::getPhone, selectPhones);
            }
        }
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCandidateApplyListVo.class));
    }

    @Override
    public IPage<OwnerCandidateApplyListVo> pageByIds(Integer pageNum, Integer pageSize, List<Long> applyIds) {
        Page<OwnerCandidateApply> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        if (CollectionUtils.isNotEmpty(applyIds)) {
            queryWrapper.in(OwnerCandidateApply::getCandidateApplyId, applyIds);
        } else {
            return new Page<>();
        }
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCandidateApplyListVo.class));
    }

    @Override
    public List<OwnerCandidateApplyListVo> listAllByIds(List<Long> applyIds) {
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        if (CollectionUtils.isNotEmpty(applyIds)) {
            queryWrapper.in(OwnerCandidateApply::getCandidateApplyId, applyIds);
        } else {
            return Collections.emptyList();
        }
        return list(queryWrapper).stream().map(i -> BeanUtil.copyProperties(i, OwnerCandidateApplyListVo.class)).collect(Collectors.toList());
    }

    /**
     * 获取业代报名详细信息
     *
     * @param candidateApplyId 主键
     * @return 业代报名详细信息
     */
    @Override
    public OwnerCandidateApplyVo getByCandidateApplyId(Long candidateApplyId) {
        if (candidateApplyId == null) {
            return new OwnerCandidateApplyVo();
        }
        OwnerCandidateApply ownerCandidateApply = baseMapper.selectById(candidateApplyId);
        OwnerCandidateApplyVo vo = ownerCandidateApply2Vo(ownerCandidateApply);
        AttachmentRequestVo requestVo = new AttachmentRequestVo();
        requestVo.setBusId(String.valueOf(ownerCandidateApply.getCandidateApplyId()));
        requestVo.setBusCode(AttachmentBusCode.APPLY);
        List<AttachmentVo> ownerFileList = remoteAttachmentService.list(requestVo).getCheckedData();
        vo.setOwnerFileList(ownerFileList);
        return vo;
    }

    /**
     * 获取业主候选人征集详细信息
     *
     * @param msgId 主键
     * @return 业主候选人征集详细信息
     */
    @Override
    public OwnerCandidateApplyVo getByMsgId(Long msgId) {
        if (msgId == null) {
            throw new ServiceException("公告id不能为空");
        }
        OwnerCandidateCollectVo collectVo = candidateCollectService.getByMsgId(msgId);
        if (null == collectVo) {
            throw new ServiceException("公告的候选人征集不存在");
        }
        OwnerCandidateApplyVo vo = new OwnerCandidateApplyVo();
        vo.setCandidateCollectId(collectVo.getCandidateCollectId());
        vo.setBusinessType(collectVo.getBusinessType());
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateApply::getCandidateCollectId, collectVo.getCandidateCollectId())
                .eq(OwnerCandidateApply::getApplyUserId, SecurityUtils.getUserId());
        OwnerCandidateApply apply = getOne(queryWrapper);
        if (null != apply) {
            BeanUtil.copyProperties(apply, vo);
        }
        return vo;
    }

    /**
     * 新增业代报名
     *
     * @param ownerCandidateApplyDto 业代报名
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCandidateApplyDto ownerCandidateApplyDto) {
        OwnerCandidateCollectVo collect = candidateCollectService.getByCandidateCollectId(ownerCandidateApplyDto.getCandidateCollectId());
        if (null == collect || null == collect.getCandidateCollectId()) {
            throw new ServiceException("征集单不存在");
        }
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OwnerCandidateApply::getIdNumber, ownerCandidateApplyDto.getIdNumber())
                .eq(OwnerCandidateApply::getCandidateCollectId, ownerCandidateApplyDto.getCandidateCollectId());
        if (CollectionUtils.isNotEmpty(list(queryWrapper))) {
            throw new ServiceException("不能添加同一身份证号的候选业主！");
        }
        OwnerCandidateApply ownerCandidateApply = BeanUtil.copyProperties(ownerCandidateApplyDto, OwnerCandidateApply.class);
        ownerCandidateApply.setApplyState("0");
        if (StringUtils.isBlank(ownerCandidateApplyDto.getApplyType()) || CandidateApplyTypeConstant.APPLY.equals(ownerCandidateApplyDto.getApplyType())) {
            LambdaQueryWrapper<OwnerCandidateApply> existQueryWrapper = new LambdaQueryWrapper<>();
            existQueryWrapper.eq(OwnerCandidateApply::getApplyUserId, SecurityUtils.getUserId())
                    .eq(OwnerCandidateApply::getCandidateCollectId, ownerCandidateApplyDto.getCandidateCollectId());
            if (CollectionUtils.isNotEmpty(list(existQueryWrapper))) {
                throw new ServiceException("业主已经报名，请勿重复提交");
            }
            ownerCandidateApply.setApplyUserId(SecurityUtils.getUserId());
            ownerCandidateApply.setApplyUserName(SecurityUtils.getCtUserLoginInfo().getRealName());
            ownerCandidateApply.setApplyType(CandidateApplyTypeConstant.APPLY);
            //添加身份标识
            if (CollectBusinessTypeConstant.PREPARATORY_GROUP.equals(collect.getBusinessType())) {
                ownerCandidateApply.setIdentityFlag(CandidateApplyIdentityFlagConstant.OWNER);
            }
        } else {
            //业委会征集，推荐做房产校验
            if (CandidateApplyIdentityFlagConstant.OWNER.equals(ownerCandidateApplyDto.getIdentityFlag())) {
                isHouseObligee(ownerCandidateApplyDto);
            }
            LambdaQueryWrapper<OwnerCandidateApply> existQueryWrapper = new LambdaQueryWrapper<>();
            existQueryWrapper.eq(OwnerCandidateApply::getPhone, ownerCandidateApplyDto.getPhone())
                    .eq(OwnerCandidateApply::getCandidateCollectId, ownerCandidateApplyDto.getCandidateCollectId());
            if (CollectionUtils.isNotEmpty(list(existQueryWrapper))) {
                throw new ServiceException("业主已经报名，请勿重复提交");
            }
        }
        getHouseInfo(ownerCandidateApplyDto.getHouseId(), ownerCandidateApply);
        save(ownerCandidateApply);
        List<AttachmentVo> ownerFiles = ownerCandidateApplyDto.getOwnerFileList();
        if (CollectionUtils.isNotEmpty(ownerFiles)) {
            ownerFiles.forEach(o -> {
                o.setBusId(String.valueOf(ownerCandidateApply.getCandidateApplyId()));
                o.setBusCode(AttachmentBusCode.APPLY);
            });
            remoteAttachmentService.addBatch(ownerFiles);
        }
        return ownerCandidateApply.getCandidateApplyId();
    }

    /**
     * 修改业代报名
     *
     * @param ownerCandidateApplyDto 业代报名
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean update(OwnerCandidateApplyDto ownerCandidateApplyDto) {
        OwnerCandidateCollectVo collect = candidateCollectService.getByCandidateCollectId(ownerCandidateApplyDto.getCandidateCollectId());
        if (null == collect || null == collect.getCandidateCollectId()) {
            throw new ServiceException("征集单不存在");
        }
        OwnerCandidateApply ownerCandidateApply = BeanUtil.copyProperties(ownerCandidateApplyDto, OwnerCandidateApply.class);
        ownerCandidateApply.setApplyState("0");
        if (CandidateApplyTypeConstant.RECOMMEND.equals(ownerCandidateApply.getApplyType())) {
            if (CollectBusinessTypeConstant.COMMITTEE.equals(collect.getBusinessType())
                    || CandidateApplyIdentityFlagConstant.OWNER.equals(ownerCandidateApplyDto.getIdentityFlag())) {
                isHouseObligee(ownerCandidateApplyDto);
            }
            LambdaQueryWrapper<OwnerCandidateApply> existQueryWrapper = new LambdaQueryWrapper<>();
            existQueryWrapper.eq(OwnerCandidateApply::getPhone, ownerCandidateApplyDto.getPhone())
                    .eq(OwnerCandidateApply::getCandidateCollectId, ownerCandidateApplyDto.getCandidateCollectId());
            List<OwnerCandidateApply> phoneExistApplies = list(existQueryWrapper);
            if (CollectionUtils.isNotEmpty(phoneExistApplies)) {
                if (phoneExistApplies.size() > 1 || !phoneExistApplies.get(0).getCandidateApplyId().equals(ownerCandidateApplyDto.getCandidateApplyId())) {
                    throw new ServiceException("业主已经报名，请勿重复提交");
                }
            }
            List<AttachmentVo> deleteOwnerFiles = remoteAttachmentService.list(AttachmentRequestVo.builder()
                    .busId(String.valueOf(ownerCandidateApply.getCandidateApplyId()))
                    .busCode(AttachmentBusCode.APPLY)
                    .build()).getCheckedData();
            if (CollectionUtils.isNotEmpty(deleteOwnerFiles)) {
                deleteOwnerFiles.forEach(item -> remoteAttachmentService.deleteById(item.getAttachmentId()));
            }
            List<AttachmentVo> ownerFiles = ownerCandidateApplyDto.getOwnerFileList();
            if (CollectionUtils.isNotEmpty(ownerCandidateApplyDto.getOwnerFileList())) {
                ownerFiles.forEach(o -> {
                    o.setAttachmentId(null);
                    o.setBusId(String.valueOf(ownerCandidateApply.getCandidateApplyId()));
                    o.setBusCode(AttachmentBusCode.APPLY);
                });
                remoteAttachmentService.addBatch(ownerFiles);
            }
        }
        getHouseInfo(ownerCandidateApplyDto.getHouseId(), ownerCandidateApply);
        return updateById(ownerCandidateApply);
    }

    private void getHouseInfo(Long houseId, OwnerCandidateApply ownerCandidateApply) {
        if (ObjectUtils.isNull(houseId)) {
            return;
        }
        JsonResult<HouseVo> jsonResult = remoteHouseService.getById(houseId);
        HouseVo houseVo = jsonResult.getCheckedData();
        if (ObjectUtils.isNotNull(houseVo)) {
            ownerCandidateApply.setBuildingId(houseVo.getBuildingId());
            ownerCandidateApply.setConstructionNo(houseVo.getBuildingNo());
            ownerCandidateApply.setUnitId(houseVo.getUnitId());
            ownerCandidateApply.setUnitName(houseVo.getUnitName());
            ownerCandidateApply.setHouseNo(houseVo.getHouseNo());
            ownerCandidateApply.setActualArea(BuildingUtil.calculateArea(houseVo));
            ownerCandidateApply.setPosition(
                houseVo.getBuildingNo() + 
                (StringUtils.isNotBlank(houseVo.getUnitName()) ? "-" + houseVo.getUnitName() : "") + 
                "-" + houseVo.getHouseNo()
            );

        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean updateApplyState(OwnerCandidateApplyDto dto) {
        OwnerCandidateApply apply = getById(dto.getCandidateApplyId());
        if (null == apply) {
            throw new ServiceException("报名不存在");
        }
        apply.setApplyState(dto.getApplyState());
        return updateById(apply);
    }

    /**
     * 删除业代报名
     *
     * @param candidateApplyIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean deleteByIds(List<Long> candidateApplyIds) {
        return removeBatchByIds(candidateApplyIds);
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        OwnerCandidateApply apply = getById(dto.getId());
        if (null == apply) {
            throw new ServiceException("未查询到申请信息");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(apply.getBizState())) {
            throw new ServiceException("申请已经提交");
        }

        dto.setDeptId(apply.getDeptId());

        String submitTittle = "编号：" + apply.getConstructionNo();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitResult = remoteFlowDefinitionService.startProcessInstance(dto,
                SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();

        if (submitInfoVo.getEndTime() != null) {
            finish(apply);
        } else {
            // 中间节点审批通过，只做状态修改
            apply.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            apply.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            apply.setUpdateTime(new Date());
            apply.setUpdateUser(SecurityUtils.getUserLoginInfo().getUserName());
            updateById(apply);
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
        OwnerCandidateApply apply = getById(dto.getDataId());
        if (null == apply) {
            throw new ServiceException("未查询到申请信息");
        }
        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(apply);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<OwnerCandidateApply> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(OwnerCandidateApply::getCandidateApplyId, apply.getCandidateApplyId())
                        .set(OwnerCandidateApply::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(OwnerCandidateApply::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<OwnerCandidateApply> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(OwnerCandidateApply::getCandidateApplyId, apply.getCandidateApplyId())
                    .set(OwnerCandidateApply::getBizState, approvalInfoVo.getBizState())
                    .set(OwnerCandidateApply::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    @Override
    public List<BuildingFloorVo> listBuildingFloorVo(Long candidateCollectId) {
        OwnerCandidateCollect collect = candidateCollectService.getById(candidateCollectId);
        if (null == collect) {
            throw new ServiceException("未查询到筹建信息");
        }
        // 2. 查询筹建范围内的有效房屋信息
        List<OwnerCandidateApply> candidateApplyList = list(new LambdaQueryWrapper<OwnerCandidateApply>()
                .eq(OwnerCandidateApply::getCandidateCollectId, candidateCollectId)
                .eq(OwnerCandidateApply::getTheState, DataConstants.TheState.VALID));

        // 3. 提取房屋ID列表
        List<Long> houseIds = candidateApplyList.stream()
                .map(OwnerCandidateApply::getHouseId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        // 4. 查询小区下的所有房屋信息
        JsonResult<List<HouseVo>> jsonResult = remoteHouseService.listByComplexId(collect.getComplexId());
        List<HouseVo> houseVos = jsonResult.getCheckedData();

        // 5. 构建楼栋楼层结构，并标记房屋是否在筹建范围内
        return BuildingUtil.getBuildingFloor(houseVos, (house) -> {
            house.setChecked(DataConstants.WhetherStatus.NO); // 默认未选中
            house.setExist(DataConstants.WhetherStatus.NO);   // 默认不在范围内
            if (houseIds.contains(house.getHouseId())) {
                house.setExist(DataConstants.WhetherStatus.YES); // 标记为在范围内
            }
        });
    }


    private void finish(OwnerCandidateApply apply) {
        apply.setBizState(FlowableConstants.BizState.FINISHED);
        apply.setApproveState(FlowableConstants.ApproveState.FINISHED);
        updateById(apply);
    }


    private void isHouseObligee(OwnerCandidateApplyDto applyDto) {
        JsonResult<List<HouseObligeeVo>> houseObligeeListResult = remoteHouseObligeeService.queryByHouseId(applyDto.getHouseId());
        if (houseObligeeListResult.isError()) {
            throw new ServiceException("通过房屋ID查询权利人失败");
        }
        List<HouseObligeeVo> houseObligeeList = houseObligeeListResult.getData().stream()
                .filter(houseObligeeVo -> org.apache.commons.lang3.StringUtils.isNotEmpty(houseObligeeVo.getObligeeIdNumber()) && (houseObligeeVo.getObligeeIdNumber().equals(applyDto.getIdNumber()) || houseObligeeVo.getObligeeIdNumber().equals(encryptionService.encrypt(applyDto.getIdNumber(), EncryptionAlgorithm.SM4))))
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(houseObligeeList)) {
            throw new ServiceException("当前提交业主信息非当前房屋权利人，无法提交候选人信息。需请先通知业主本人登录小程序进行业主身份认证，认证通过后即可继续后续操作！");
        }
    }

    private static LambdaQueryWrapper<OwnerCandidateApply> createWrapper(OwnerCandidateApplyQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCandidateApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), OwnerCandidateApply::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), OwnerCandidateApply::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getCandidateCollectId()), OwnerCandidateApply::getCandidateCollectId, queryDto.getCandidateCollectId())
                .eq(ObjectUtil.isNotNull(queryDto.getApplyUserId()), OwnerCandidateApply::getApplyUserId, queryDto.getApplyUserId())
                .eq(ObjectUtil.isNotNull(queryDto.getBuildingId()), OwnerCandidateApply::getBuildingId, queryDto.getBuildingId())
                .eq(StrUtil.isNotBlank(queryDto.getConstructionNo()), OwnerCandidateApply::getConstructionNo, queryDto.getConstructionNo())
                .eq(ObjectUtil.isNotNull(queryDto.getUnitId()), OwnerCandidateApply::getUnitId, queryDto.getUnitId())
                .like(StrUtil.isNotBlank(queryDto.getUnitName()), OwnerCandidateApply::getUnitName, queryDto.getUnitName())
                .eq(ObjectUtil.isNotNull(queryDto.getHouseId()), OwnerCandidateApply::getHouseId, queryDto.getHouseId())
                .eq(StrUtil.isNotBlank(queryDto.getHouseNo()), OwnerCandidateApply::getHouseNo, queryDto.getHouseNo())
                .eq(StrUtil.isNotBlank(queryDto.getPurpose()), OwnerCandidateApply::getPurpose, queryDto.getPurpose())
                .eq(StrUtil.isNotBlank(queryDto.getPosition()), OwnerCandidateApply::getPosition, queryDto.getPosition())
                .eq(ObjectUtil.isNotNull(queryDto.getActualArea()), OwnerCandidateApply::getActualArea, queryDto.getActualArea())
                .eq(StrUtil.isNotBlank(queryDto.getIdType()), OwnerCandidateApply::getIdType, queryDto.getIdType())
                .eq(StrUtil.isNotBlank(queryDto.getIdNumber()), OwnerCandidateApply::getIdNumber, queryDto.getIdNumber())
                .eq(StrUtil.isNotBlank(queryDto.getNationality()), OwnerCandidateApply::getNationality, queryDto.getNationality())
                .eq(StrUtil.isNotBlank(queryDto.getPoliticsStatus()), OwnerCandidateApply::getPoliticsStatus, queryDto.getPoliticsStatus())
                .eq(StrUtil.isNotBlank(queryDto.getPartyOrganization()), OwnerCandidateApply::getPartyOrganization, queryDto.getPartyOrganization())
                .eq(StrUtil.isNotBlank(queryDto.getWorkCompany()), OwnerCandidateApply::getWorkCompany, queryDto.getWorkCompany())
                .eq(StrUtil.isNotBlank(queryDto.getJob()), OwnerCandidateApply::getJob, queryDto.getJob())
                .eq(ObjectUtil.isNotNull(queryDto.getYearOfBirth()), OwnerCandidateApply::getYearOfBirth, queryDto.getYearOfBirth())
                .eq(StrUtil.isNotBlank(queryDto.getSex()), OwnerCandidateApply::getSex, queryDto.getSex())
                .eq(StrUtil.isNotBlank(queryDto.getPhone()), OwnerCandidateApply::getPhone, queryDto.getPhone())
                .eq(StrUtil.isNotBlank(queryDto.getIntroduce()), OwnerCandidateApply::getIntroduce, queryDto.getIntroduce())
                .eq(StrUtil.isNotBlank(queryDto.getPersonnelType()), OwnerCandidateApply::getPersonnelType, queryDto.getPersonnelType())
                .eq(StrUtil.isNotBlank(queryDto.getPhoto()), OwnerCandidateApply::getPhoto, queryDto.getPhoto())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), OwnerCandidateApply::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), OwnerCandidateApply::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), OwnerCandidateApply::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), OwnerCandidateApply::getRecordTime, queryDto.getRecordTime())
                .eq(ObjectUtil.isNotNull(queryDto.getRevision()), OwnerCandidateApply::getRevision, queryDto.getRevision())
                .eq(OwnerCandidateApply::getApplyState, "0")
                .like(StrUtil.isNotBlank(queryDto.getApplyUserName()), OwnerCandidateApply::getApplyUserName, queryDto.getApplyUserName())
                .eq(StrUtil.isNotBlank(queryDto.getExternalId()), OwnerCandidateApply::getExternalId, queryDto.getExternalId());
        return queryWrapper;
    }

    private OwnerCandidateApplyVo ownerCandidateApply2Vo(OwnerCandidateApply ownerCandidateApply) {
        OwnerCandidateApplyVo ownerCandidateApplyVo = new OwnerCandidateApplyVo();
        BeanUtil.copyProperties(ownerCandidateApply, ownerCandidateApplyVo);
        return ownerCandidateApplyVo;
    }
}
