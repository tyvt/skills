package com.zhishu.autonomy.preparatoryMember.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.ownerCandidateApply.domain.OwnerCandidateApply;
import com.zhishu.autonomy.ownerCandidateApply.service.OwnerCandidateApplyService;
import com.zhishu.autonomy.ownerCandidateCollect.service.OwnerCandidateCollectService;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirm;
import com.zhishu.autonomy.ownerCandidateConfirm.domain.OwnerCandidateConfirmApplyDto;
import com.zhishu.autonomy.ownerCandidateConfirm.service.OwnerCandidateConfirmService;
import com.zhishu.autonomy.preparatoryMember.domain.*;
import com.zhishu.autonomy.preparatoryMember.mapper.PreparatoryMemberMapper;
import com.zhishu.autonomy.preparatoryMember.service.PreparatoryMemberService;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 筹备组成员Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Service
public class PreparatoryMemberServiceImpl extends ServiceImpl<PreparatoryMemberMapper, PreparatoryMember>  implements PreparatoryMemberService{

    @Autowired
    OwnerCandidateConfirmService candidateConfirmService;
    @Autowired
    OwnerCandidateApplyService candidateApplyService;
    @Autowired
    OwnerCandidateCollectService candidateCollectService;

    /**
     * 查询筹备组成员列表
     * @param queryDto 筹备组成员
     * @return 筹备组成员列表
     */
    @Override
    public List<PreparatoryMemberVo> list(PreparatoryMemberQueryDto queryDto){
       LambdaQueryWrapper<PreparatoryMember> queryWrapper=createWrapper(queryDto);
       List<PreparatoryMember> list = list(queryWrapper);
       return list.stream().map(this::preparatoryMember2Vo).collect(Collectors.toList());
    }

    @Override
    public List<PreparatoryMemberVo> listByCandidateConfirmIds(List<Long> candidateConfirmIds){
        if(CollectionUtils.isEmpty(candidateConfirmIds)){
            return new ArrayList<>();
        }
        LambdaQueryWrapper<PreparatoryMember> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(PreparatoryMember::getCandidateConfirmId, candidateConfirmIds);
        List<PreparatoryMember> list = list(queryWrapper);
        return list.stream().map(this::preparatoryMember2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询筹备组成员列表
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @param queryDto 筹备组成员
     * @return 筹备组成员列表
     */
    @Override
    public IPage<PreparatoryMemberListVo> page(Integer pageNum,Integer pageSize,PreparatoryMemberQueryDto queryDto){
        Page<PreparatoryMember> page = new Page<>(pageNum,pageSize);
        if(ObjectUtils.isNull(queryDto.getCandidateConfirmId())){
            return new Page<>();
        }
        LambdaQueryWrapper<PreparatoryMember> queryWrapper=createWrapper(queryDto);
        page = page(page,queryWrapper);
        return page.convert(i-> BeanUtil.copyProperties(i, PreparatoryMemberListVo.class));
    }

    private static LambdaQueryWrapper<PreparatoryMember> createWrapper(PreparatoryMemberQueryDto queryDto) {
       LambdaQueryWrapper<PreparatoryMember> queryWrapper = new LambdaQueryWrapper<>();
       queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()),PreparatoryMember::getPlatformTenantId,queryDto.getPlatformTenantId())
               .eq(ObjectUtil.isNotNull(queryDto.getDeptId()),PreparatoryMember::getDeptId,queryDto.getDeptId())
               .eq(ObjectUtil.isNotNull(queryDto.getPreparatoryGroupId()),PreparatoryMember::getPreparatoryGroupId,queryDto.getPreparatoryGroupId())
               .eq(ObjectUtil.isNotNull(queryDto.getCandidateConfirmId()),PreparatoryMember::getCandidateConfirmId,queryDto.getCandidateConfirmId())
               .eq(ObjectUtil.isNotNull(queryDto.getCandidateApplyId()),PreparatoryMember::getCandidateApplyId,queryDto.getCandidateApplyId())
               .like(StrUtil.isNotBlank(queryDto.getName()),PreparatoryMember::getName,queryDto.getName())
               .eq(ObjectUtil.isNotNull(queryDto.getSex()),PreparatoryMember::getSex,queryDto.getSex())
               .eq(StrUtil.isNotBlank(queryDto.getPosition()),PreparatoryMember::getPosition,queryDto.getPosition())
               .eq(StrUtil.isNotBlank(queryDto.getMobile()),PreparatoryMember::getMobile,queryDto.getMobile())
               .eq(StrUtil.isNotBlank(queryDto.getWorkCompany()),PreparatoryMember::getWorkCompany,queryDto.getWorkCompany())
               .eq(StrUtil.isNotBlank(queryDto.getApproveState()),PreparatoryMember::getApproveState,queryDto.getApproveState())
               .eq(StrUtil.isNotBlank(queryDto.getBizState()),PreparatoryMember::getBizState,queryDto.getBizState())
               .eq(StrUtil.isNotBlank(queryDto.getTheState()),PreparatoryMember::getTheState,queryDto.getTheState())
               .eq(StrUtil.isNotBlank(queryDto.getCreateUser()),PreparatoryMember::getCreateUser,queryDto.getCreateUser())
               .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()),PreparatoryMember::getUpdateUser,queryDto.getUpdateUser())
               .eq(StrUtil.isNotBlank(queryDto.getRecordUser()),PreparatoryMember::getRecordUser,queryDto.getRecordUser())
               .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()),PreparatoryMember::getRecordTime,queryDto.getRecordTime());
       return queryWrapper;
    }

    /**
     * 获取筹备组成员详细信息
     * @param preparatoryMemberId 主键
     * @return 筹备组成员详细信息
     */
    @Override
    public PreparatoryMemberVo getByPreparatoryMemberId(Long preparatoryMemberId) {
        if (preparatoryMemberId == null) {
            return new PreparatoryMemberVo();
        }
        PreparatoryMember preparatoryMember = baseMapper.selectById(preparatoryMemberId);
        return preparatoryMember2Vo(preparatoryMember);
    }

    /**
     * 新增筹备组成员
     * @param preparatoryMemberDto 筹备组成员
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(PreparatoryMemberDto preparatoryMemberDto){
       PreparatoryMember preparatoryMember = BeanUtil.copyProperties(preparatoryMemberDto, PreparatoryMember.class);
       save(preparatoryMember);
       return preparatoryMember.getPreparatoryMemberId();
    }

    @Override
    public void addByApply(OwnerCandidateConfirmApplyDto dto) {
        OwnerCandidateConfirm candidateConfirm = candidateConfirmService.getById(dto.getCandidateConfirmId());
        if(null == candidateConfirm){
            throw new ServiceException("候选人征集确认单不存在");
        }
        List<OwnerCandidateApply> applyList = candidateApplyService.listByIds(dto.getCandidateApplyIds());
        List<PreparatoryMember> preparatoryMembers = new ArrayList<>();
        applyList.forEach(a -> {
            PreparatoryMember preparatoryMember = new PreparatoryMember();
            preparatoryMember.setCandidateConfirmId(candidateConfirm.getCandidateConfirmId());
            preparatoryMember.setCandidateApplyId(a.getCandidateApplyId());
            preparatoryMember.setName(a.getApplyUserName());
            preparatoryMember.setMobile(a.getPhone());
            preparatoryMember.setPosition(a.getPosition());
            preparatoryMember.setSex(a.getSex());
            preparatoryMember.setWorkCompany(a.getWorkCompany());
            preparatoryMember.setPoliticsStatus(a.getPoliticsStatus());
            preparatoryMember.setApplyType(a.getApplyType());
            preparatoryMember.setYearOfBirth(a.getYearOfBirth());
            preparatoryMember.setEducation(a.getEducation());
            preparatoryMember.setIdentityFlag(a.getIdentityFlag());
            if(null != a.getYearOfBirth()) {
                int age = Integer.parseInt(DateUtils.parseDateToStr("yyyy", new Date())) - Integer.parseInt(DateUtils.parseDateToStr("yyyy", a.getYearOfBirth()));
                preparatoryMember.setAge(age);
            }
            preparatoryMembers.add(preparatoryMember);
        });
        saveBatch(preparatoryMembers);
    }

    /**
     * 修改筹备组成员
     * @param preparatoryMemberDto 筹备组成员
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(PreparatoryMemberDto preparatoryMemberDto){
        PreparatoryMember preparatoryMember = BeanUtil.copyProperties(preparatoryMemberDto, PreparatoryMember.class);
        return updateById(preparatoryMember);
    }

    /**
     * 删除筹备组成员
     * @param preparatoryMemberIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> preparatoryMemberIds){
       return removeBatchByIds(preparatoryMemberIds);
    }

    @Override
    public void deleteByApply(OwnerCandidateConfirmApplyDto dto) {
        OwnerCandidateConfirm candidateConfirm = candidateConfirmService.getById(dto.getCandidateConfirmId());
        if(null == candidateConfirm){
            throw new ServiceException("候选人征集确认单不存在");
        }
        LambdaQueryWrapper<PreparatoryMember> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryMember::getCandidateConfirmId, dto.getCandidateConfirmId())
                    .in(PreparatoryMember::getCandidateApplyId, dto.getCandidateApplyIds());
        remove(queryWrapper);
    }

    private PreparatoryMemberVo preparatoryMember2Vo(PreparatoryMember preparatoryMember) {
        PreparatoryMemberVo preparatoryMemberVo = new PreparatoryMemberVo();
        BeanUtil.copyProperties(preparatoryMember, preparatoryMemberVo);
        return preparatoryMemberVo;
    }
}
