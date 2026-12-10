package com.zhishu.autonomy.ownerCommitteeWorker.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.ownerCommitteeVersion.domain.OwnerCommitteeVersionVo;
import com.zhishu.autonomy.ownerCommitteeVersion.service.OwnerCommitteeVersionService;
import com.zhishu.autonomy.ownerCommitteeWorker.domain.*;
import com.zhishu.autonomy.ownerCommitteeWorker.mapper.OwnerCommitteeWorkerMapper;
import com.zhishu.autonomy.ownerCommitteeWorker.service.OwnerCommitteeWorkerService;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 业委会工作人员Service业务层处理
 *
 * @author zhishu
 * @date 2023-08-07
 */
@Service
public class OwnerCommitteeWorkerServiceImpl
        extends ServiceImpl<OwnerCommitteeWorkerMapper, OwnerCommitteeWorker> implements OwnerCommitteeWorkerService {

    @Resource
    private RemoteComplexService remoteComplexService;

    @Autowired
    private OwnerCommitteeVersionService ownerCommitteeVersionService;

    /**
     * 查询业委会工作人员列表
     *
     * @param queryDto 业委会工作人员
     * @return 业委会工作人员列表
     */
    @Override
    public List<OwnerCommitteeWorkerVo> list(OwnerCommitteeWorkerQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCommitteeWorker> queryWrapper = createWrapper(queryDto);
        List<OwnerCommitteeWorker> list = list(queryWrapper);
        return list.stream().map(this::ownersCommitteeWorker2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询业委会工作人员列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业委会工作人员
     * @return 业委会工作人员列表
     */
    @Override
    public IPage<OwnerCommitteeWorkerListVo> page(Integer pageNum, Integer pageSize, OwnerCommitteeWorkerQueryDto queryDto) {
        Page<OwnerCommitteeWorker> page = new Page<>(pageNum, pageSize);
        if (ObjectUtil.isNotEmpty(queryDto.getComplexName())){
            //查询物业小区
            JsonResult<List<ComplexDto>> complexResult = remoteComplexService.listByName(queryDto.getComplexName());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            Set<Long> complexIdList = complexResult.getData().stream().map(ComplexDto::getComplexId).collect(Collectors.toSet());
            queryDto.setComplexIdList(complexIdList);
        }
        if (ObjectUtil.isNotEmpty(queryDto.getOwnersCommitteeName())){
            Set<Long> list = ownerCommitteeVersionService.listIdsByName(queryDto.getOwnersCommitteeName());
            if(CollUtil.isEmpty(list)){
                return new Page<>();
            }
            queryDto.setOwnersCommitteeIdList(list);
        }
        if (ObjectUtil.isNotNull(queryDto.getCommitteeVersionId())){
            OwnerCommitteeVersionVo ownerCommitteeVersionVo = ownerCommitteeVersionService.getByCommitteeVersionId(queryDto.getCommitteeVersionId());
            if(ownerCommitteeVersionVo == null){
                return new Page<>();
            }
            queryDto.setOwnersCommitteeId(ownerCommitteeVersionVo.getCommitteeId());
        }

        String regionCode = queryDto.getRegionCode();
        if (StringUtils.isNotBlank(regionCode)) {
            List<Long> complexIdList = remoteComplexService.listComplexIdByRegionCode(regionCode).getCheckedData();
            if (CollUtil.isEmpty(complexIdList)){
                return new Page<>();
            }
            Set<Long> complexIds = queryDto.getComplexIdList() == null ? queryDto.getComplexIdList() : new HashSet<>();
            complexIds.addAll(complexIdList);
            queryDto.setComplexIdList(complexIds);
        }

        LambdaQueryWrapper<OwnerCommitteeWorker> queryWrapper = createWrapper(queryDto).orderByDesc(OwnerCommitteeWorker::getEmploymentDate)
                .orderByDesc(OwnerCommitteeWorker::getUpdateTime);
        page = page(page, queryWrapper);
        List<OwnerCommitteeWorker> records = page.getRecords();
        List<OwnerCommitteeWorkerListVo> resRecords = records.stream().map(item -> {
            OwnerCommitteeWorkerListVo vo = BeanUtil.toBean(item, OwnerCommitteeWorkerListVo.class);
            if (ObjectUtil.isNotEmpty(item.getComplexId())) {
                //查询物业小区
                JsonResult<ComplexDto> complexResult = remoteComplexService.getById(item.getComplexId());
                if (complexResult.isSuccess() && ObjectUtil.isNotEmpty(complexResult.getData())) {
                    ComplexDto complex = complexResult.getData();
                    vo.setComplexName(complex.getComplexName());
                    vo.setRegionCode(complex.getRegion());
                }
            }
            if (ObjectUtil.isNotEmpty(item.getCommitteeId())){
                OwnerCommitteeVersionVo ownerCommittee = ownerCommitteeVersionService.getByCommitteeId(item.getCommitteeId());
                if (ObjectUtil.isNotEmpty(ownerCommittee)){
                    vo.setOwnersCommitteeName(ownerCommittee.getCommitteeName());
                }
            }
            return vo;
        }).collect(Collectors.toList());

        return page.convert(i -> BeanUtil.copyProperties(i, OwnerCommitteeWorkerListVo.class)).setRecords(resRecords);
    }

    @Override
    public IPage<OwnerCommitteeWorkerListVo> pageByComplexId(Integer pageNum, Integer pageSize, Long complexId) {
        //查询当届业委会
        OwnerCommitteeVersionVo ownerCommittee = ownerCommitteeVersionService.getCurrentByComplexId(complexId);
        Long ownerCommitteeId = ownerCommittee.getCommitteeId();
        if (ObjectUtil.isEmpty(ownerCommitteeId)){
            return new Page<>();
        }
        OwnerCommitteeWorkerQueryDto queryDto = new OwnerCommitteeWorkerQueryDto();
        queryDto.setOwnersCommitteeId(ownerCommitteeId);
        return page(pageNum, pageSize, queryDto);
    }

    private LambdaQueryWrapper<OwnerCommitteeWorker> createWrapper(OwnerCommitteeWorkerQueryDto queryDto) {
        LambdaQueryWrapper<OwnerCommitteeWorker> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getOwnersCommitteeId()), OwnerCommitteeWorker::getCommitteeId, queryDto.getOwnersCommitteeId())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), OwnerCommitteeWorker::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getStatus()), OwnerCommitteeWorker::getStatus, queryDto.getStatus())
                .eq(StrUtil.isNotBlank(queryDto.getJobType()), OwnerCommitteeWorker::getJobType, queryDto.getJobType())
                .like(StrUtil.isNotBlank(queryDto.getJob()), OwnerCommitteeWorker::getJob, queryDto.getJob())
                .eq(ObjectUtil.isNotNull(queryDto.getEmploymentDate()), OwnerCommitteeWorker::getEmploymentDate, queryDto.getEmploymentDate())
                //时间段查询
                .le(ObjectUtil.isNotEmpty(queryDto.getEndTime()), OwnerCommitteeWorker::getEmploymentDate, queryDto.getEndTime())
                .ge(ObjectUtil.isNotEmpty(queryDto.getBeginTime()), OwnerCommitteeWorker::getEmploymentDate, queryDto.getBeginTime())
                .like(StrUtil.isNotBlank(queryDto.getName()), OwnerCommitteeWorker::getName, queryDto.getName())
                .eq(StrUtil.isNotBlank(queryDto.getSex()), OwnerCommitteeWorker::getSex, queryDto.getSex())
                .eq(StrUtil.isNotBlank(queryDto.getPhoto()), OwnerCommitteeWorker::getPhoto, queryDto.getPhoto())
                .eq(StrUtil.isNotBlank(queryDto.getIdType()), OwnerCommitteeWorker::getIdType, queryDto.getIdType())
                .eq(StrUtil.isNotBlank(queryDto.getIdNumber()), OwnerCommitteeWorker::getIdNumber, queryDto.getIdNumber())
                .eq(StrUtil.isNotBlank(queryDto.getIdPhoto()), OwnerCommitteeWorker::getIdPhoto, queryDto.getIdPhoto())
                .like(StrUtil.isNotBlank(queryDto.getPhone()), OwnerCommitteeWorker::getPhone, queryDto.getPhone())
                .eq(StrUtil.isNotBlank(queryDto.getAddress()), OwnerCommitteeWorker::getAddress, queryDto.getAddress())
                .eq(StrUtil.isNotBlank(queryDto.getDescription()), OwnerCommitteeWorker::getDescription, queryDto.getDescription())
                .eq(ObjectUtil.isNotEmpty(queryDto.getPoliticalStatus()), OwnerCommitteeWorker::getPoliticalStatus, queryDto.getPoliticalStatus())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), OwnerCommitteeWorker::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), OwnerCommitteeWorker::getUpdateUser, queryDto.getUpdateUser())
                //不需要审批流
//                .eq(StrUtil.isNotBlank(queryDto.getBizState()), OwnerCommitteeWorker::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), OwnerCommitteeWorker::getApproveState, queryDto.getApproveState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), OwnerCommitteeWorker::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), OwnerCommitteeWorker::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), OwnerCommitteeWorker::getDeptId, queryDto.getDeptId())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), OwnerCommitteeWorker::getTheState, queryDto.getTheState())
                .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), OwnerCommitteeWorker::getPlatformTenantId, queryDto.getPlatformTenantId())
                //增加模糊查询
                .in(ObjectUtil.isNotEmpty(queryDto.getComplexIdList()), OwnerCommitteeWorker::getComplexId, queryDto.getComplexIdList())
                .in(ObjectUtil.isNotEmpty(queryDto.getOwnersCommitteeIdList()), OwnerCommitteeWorker::getCommitteeId, queryDto.getOwnersCommitteeIdList());

        return queryWrapper;
    }

    /**
     * 获取业委会工作人员详细信息
     *
     * @param committeeWorkerId 主键
     * @return 业委会工作人员详细信息
     */
    @Override
    public OwnerCommitteeWorkerVo getByCommitteeWorkerId(Long committeeWorkerId) {
        if (committeeWorkerId == null) {
            return new OwnerCommitteeWorkerVo();
        }
        OwnerCommitteeWorker ownerCommitteeWorker = baseMapper.selectById(committeeWorkerId);
        OwnerCommitteeWorkerVo vo = ownersCommitteeWorker2Vo(ownerCommitteeWorker);
        if (ObjectUtil.isNotEmpty(ownerCommitteeWorker.getCommitteeId())){
            OwnerCommitteeVersionVo ownerCommittee = ownerCommitteeVersionService.getByCommitteeId(ownerCommitteeWorker.getCommitteeId());
            if (ObjectUtil.isNotEmpty(ownerCommittee)){
                vo.setOwnersCommitteeName(ownerCommittee.getCommitteeName());
                vo.setCommitteeVersionId(ownerCommittee.getCommitteeVersionId());
            }
        }
        //查询小区名称
        if (ObjectUtil.isNotEmpty(vo.getComplexId())){
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(vo.getComplexId());
            if (complexResult.isSuccess() && ObjectUtil.isNotEmpty(complexResult.getData())) {
                ComplexDto complex = complexResult.getData();
                vo.setComplexName(complex.getComplexName());
            }
        }
        return vo;
    }

    /**
     * 新增业委会工作人员
     *
     * @param ownerCommitteeWorkerDto 业委会工作人员
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(OwnerCommitteeWorkerDto ownerCommitteeWorkerDto) {
        OwnerCommitteeWorker ownerCommitteeWorker = BeanUtil.copyProperties(ownerCommitteeWorkerDto, OwnerCommitteeWorker.class);
        UserLoginInfo loginUser = SecurityUtils.getUserLoginInfo();
        ownerCommitteeWorker.setCreateUser(loginUser.getUserName());
        JsonResult<ComplexDto> complex = remoteComplexService.getById(ownerCommitteeWorker.getComplexId());
        if (complex == null) {
            throw new ServiceException("小区不存在");
        }
        ownerCommitteeWorker.setDeptId(complex.getData().getDeptId());
        save(ownerCommitteeWorker);
        return ownerCommitteeWorker.getCommitteeWorkerId();
    }

    /**
     * 修改业委会工作人员
     *
     * @param ownerCommitteeWorkerDto 业委会工作人员
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean update(OwnerCommitteeWorkerDto ownerCommitteeWorkerDto) {
        OwnerCommitteeWorker ownerCommitteeWorker = BeanUtil.copyProperties(ownerCommitteeWorkerDto, OwnerCommitteeWorker.class);
        UserLoginInfo loginUser = SecurityUtils.getUserLoginInfo();
        ownerCommitteeWorker.setUpdateUser(loginUser.getUserName());
        JsonResult<ComplexDto> complex = remoteComplexService.getById(ownerCommitteeWorker.getComplexId());
        if (complex == null) {
            throw new ServiceException("小区不存在");
        }
        ownerCommitteeWorker.setDeptId(complex.getData().getDeptId());
        return updateById(ownerCommitteeWorker);
    }

    /**
     * 删除业委会工作人员
     *
     * @param ownersCommitteeWorkerIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> ownersCommitteeWorkerIds) {
        return removeBatchByIds(ownersCommitteeWorkerIds);
    }

    private OwnerCommitteeWorkerVo ownersCommitteeWorker2Vo(OwnerCommitteeWorker ownerCommitteeWorker) {
        OwnerCommitteeWorkerVo ownerCommitteeWorkerVo = new OwnerCommitteeWorkerVo();
        BeanUtil.copyProperties(ownerCommitteeWorker, ownerCommitteeWorkerVo);
        return ownerCommitteeWorkerVo;
    }
}
