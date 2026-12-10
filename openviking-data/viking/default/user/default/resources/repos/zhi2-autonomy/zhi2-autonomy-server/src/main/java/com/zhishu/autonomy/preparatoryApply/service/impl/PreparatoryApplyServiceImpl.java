package com.zhishu.autonomy.preparatoryApply.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.preparatoryApply.constant.ProcessStateConstant;
import com.zhishu.autonomy.preparatoryApply.domain.*;
import com.zhishu.autonomy.preparatoryApply.mapper.PreparatoryApplyMapper;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.preparatoryRange.domain.PreparatoryRange;
import com.zhishu.autonomy.preparatoryRange.service.PreparatoryRangeService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.core.utils.StringUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.utils.code.CodeUtil;
import io.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 业主大会筹建申请Service业务层处理
 *
 * @author zhishu
 * @date 2023-12-12
 */
@Service
public class PreparatoryApplyServiceImpl
        extends ServiceImpl<PreparatoryApplyMapper, PreparatoryApply> implements PreparatoryApplyService {

    @Autowired
    private PreparatoryRangeService preparatoryRangeService;

    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;

    @Autowired
    private RemoteComplexService remoteComplexService;

    @Autowired
    private RemoteHouseService remoteHouseService;

    @Autowired
    private RedisTemplate redisTemplate;

    private static LambdaQueryWrapper<PreparatoryApply> createWrapper(PreparatoryApplyQueryDto queryDto) {
        if ((queryDto.getRecordTimeStart()!=null||queryDto.getRecordTimeEnd()!=null) && StringUtils.isBlank(queryDto.getBizState())){
            queryDto.setBizState(FlowableConstants.BizState.FINISHED);
        }
        if (queryDto.getRecordTimeEnd()!=null){
            queryDto.setRecordTimeEnd(
                    Date.from(queryDto.getRecordTimeEnd()
                            .toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                            .plusDays(1)
                            .atStartOfDay(ZoneId.systemDefault())
                            .toInstant()));
        }
        LambdaQueryWrapper<PreparatoryApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), PreparatoryApply::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), PreparatoryApply::getDeptId, queryDto.getDeptId())
                .like(StrUtil.isNotBlank(queryDto.getPreparatoryApplyCode()), PreparatoryApply::getPreparatoryApplyCode, queryDto.getPreparatoryApplyCode())
                .eq(StrUtil.isNotBlank(queryDto.getProcessState()), PreparatoryApply::getProcessState, queryDto.getProcessState())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), PreparatoryApply::getComplexId, queryDto.getComplexId())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), PreparatoryApply::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getRegionCode()), PreparatoryApply::getRegionCode, queryDto.getRegionCode())
                .like(StrUtil.isNotBlank(queryDto.getRegionName()), PreparatoryApply::getRegionName, queryDto.getRegionName())
                .eq(StrUtil.isNotBlank(queryDto.getSubdistrictCode()), PreparatoryApply::getSubdistrictCode, queryDto.getSubdistrictCode())
                .like(StrUtil.isNotBlank(queryDto.getSubdistrictName()), PreparatoryApply::getSubdistrictName, queryDto.getSubdistrictName())
                .eq(ObjectUtil.isNotNull(queryDto.getCommunityId()), PreparatoryApply::getCommunityId, queryDto.getCommunityId())
                .eq(StrUtil.isNotBlank(queryDto.getCommunityCode()), PreparatoryApply::getCommunityCode, queryDto.getCommunityCode())
                .like(StrUtil.isNotBlank(queryDto.getCommunityName()), PreparatoryApply::getCommunityName, queryDto.getCommunityName())
                .eq(StrUtil.isNotBlank(queryDto.getAddress()), PreparatoryApply::getAddress, queryDto.getAddress())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), PreparatoryApply::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), PreparatoryApply::getBizState, queryDto.getBizState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), PreparatoryApply::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), PreparatoryApply::getRecordUser, queryDto.getRecordUser())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), PreparatoryApply::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), PreparatoryApply::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), PreparatoryApply::getUpdateUser, queryDto.getUpdateUser())
                .eq(ObjectUtil.isNotNull(queryDto.getReversion()), PreparatoryApply::getReversion, queryDto.getReversion())
                .eq(StrUtil.isNotBlank(queryDto.getExternalId()), PreparatoryApply::getExternalId, queryDto.getExternalId())
                .ge(ObjectUtil.isNotNull(queryDto.getRecordTimeStart()), PreparatoryApply::getRecordTime, queryDto.getRecordTimeStart())
                .le(ObjectUtil.isNotNull(queryDto.getRecordTimeEnd()), PreparatoryApply::getRecordTime, queryDto.getRecordTimeEnd());
        return queryWrapper;
    }

    /**
     * 查询业主大会筹建申请列表
     *
     * @param queryDto 业主大会筹建申请
     * @return 业主大会筹建申请列表
     */
    @Override
    @DataScope
    public List<PreparatoryApplyListDto> list(PreparatoryApplyQueryDto queryDto) {
        LambdaQueryWrapper<PreparatoryApply> queryWrapper = createWrapper(queryDto);
        if (StrUtil.isNotBlank(queryDto.getKeyWord())) {
            queryWrapper.and(q -> q.like(PreparatoryApply::getPreparatoryApplyCode, queryDto.getKeyWord())
                    .or().like(PreparatoryApply::getComplexName, queryDto.getKeyWord()));
        }
        List<PreparatoryApply> list = list(queryWrapper);
        return list.stream().map(i -> BeanUtil.copyProperties(i, PreparatoryApplyListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询业主大会筹建申请列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 业主大会筹建申请
     * @return 业主大会筹建申请列表
     */
    @Override
//    @DataScope
    public IPage<PreparatoryApplyListDto> page(Integer pageNum, Integer pageSize, PreparatoryApplyQueryDto queryDto) {
        Page<PreparatoryApply> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PreparatoryApply> queryWrapper = createWrapper(queryDto);
        if (StrUtil.isNotBlank(queryDto.getKeyWord())) {
            queryWrapper.and(q -> q.like(PreparatoryApply::getPreparatoryApplyCode, queryDto.getKeyWord())
                    .or().like(PreparatoryApply::getComplexName, queryDto.getKeyWord()));
        }
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, PreparatoryApplyListDto.class));
    }

    /**
     * 获取业主大会筹建申请详细信息
     *
     * @param preparatoryApplyId 主键
     * @return 业主大会筹建申请详细信息
     */
    @Override
    @DataScope
    public PreparatoryApplyDto getByPreparatoryApplyId(Long preparatoryApplyId) {
        if (preparatoryApplyId == null) {
            return new PreparatoryApplyDto();
        }
        PreparatoryApply preparatoryApply = baseMapper.selectById(preparatoryApplyId);
        if (ObjectUtil.isEmpty(preparatoryApply)) {
            throw new ServiceException("未查询到筹建信息");
        }
        JsonResult<ComplexDto> jsonResult = remoteComplexService.getById(preparatoryApply.getComplexId());
        PreparatoryApplyDto dto = preparatoryApply2Dto(preparatoryApply);
        ComplexDto complexDto = jsonResult.getCheckedData();
        if(Objects.nonNull(complexDto)){
            dto.setAddress(complexDto.getAddress());
        }
        return dto;
    }

    /**
     * 新增业主大会筹建申请
     *
     * @param preparatoryApplySaveDto 业主大会筹建申请
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(PreparatoryApplySaveDto preparatoryApplySaveDto) {
        LambdaQueryWrapper<PreparatoryApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryApply::getComplexId, preparatoryApplySaveDto.getComplexId())
                .in(PreparatoryApply::getProcessState, ProcessStateConstant.DEFAULT, ProcessStateConstant.IN_PROCESS);
        List<PreparatoryApply> exists = list(queryWrapper);
        if (CollectionUtils.isNotEmpty(exists)) {
            throw new ServiceException("当前小区已存在未完成的筹建申请");
        }

        PreparatoryApply preparatoryApply = BeanUtil.copyProperties(preparatoryApplySaveDto, PreparatoryApply.class);
        //String code = "YW" + DateUtils.getDate().substring(0, 4) + RandomUtil.randomNumbers(3);
        String code = CodeUtil.generate("CJSQ", "", "yyyyMMdd", 6, null, redisTemplate, key -> {
            QueryWrapper<PreparatoryApply> wrapper = new QueryWrapper<>();
            wrapper.like("preparatory_apply_code", key + "%").select("max(preparatory_apply_code) as preparatory_apply_code");
            Map<String, Object> map = getMap(wrapper);
            if (map != null && map.get("preparatory_apply_code") != null) {
                return String.valueOf(map.get("preparatory_apply_code"));
            }
            return null;
        });

        preparatoryApply.setPreparatoryApplyCode(code);
        if (null != preparatoryApplySaveDto.getOccupancyHouse() && null != preparatoryApplySaveDto.getTotalHouse() && 0L != preparatoryApplySaveDto.getTotalHouse()) {
            BigDecimal occupancyRate = new BigDecimal(preparatoryApplySaveDto.getOccupancyHouse()).multiply(new BigDecimal(100)).divide(new BigDecimal(preparatoryApplySaveDto.getTotalHouse()), 2, RoundingMode.HALF_UP);
            preparatoryApply.setOccupancyRate(occupancyRate);
        }
        preparatoryApply.setApplyTime(new Date());
        preparatoryApply.setProcessState(ProcessStateConstant.DEFAULT);
        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(preparatoryApply.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        preparatoryApply.setDeptId(complex.getDeptId());
        preparatoryApply.setCreateTime(DateUtils.getNowDate());
        save(preparatoryApply);
        insertRange(preparatoryApply);
        return preparatoryApply.getPreparatoryApplyId();
    }

    public void insertRange(PreparatoryApply preparatoryApply) {
        Long complexId = preparatoryApply.getComplexId();//物业小区Id
        String complexName = preparatoryApply.getComplexName();
        Long preparatoryApplyId = preparatoryApply.getPreparatoryApplyId();

        //查出物业小区下所有户室
        JsonResult<List<HouseVo>> jsonResult = remoteHouseService.listByComplexId(complexId);
        List<HouseVo> houseVos = jsonResult.getCheckedData();
        if (CollectionUtils.isNotEmpty(houseVos)) {
            List<PreparatoryRange> preparatoryRangeList = new ArrayList<>();
            for (HouseVo externalHouseVO : houseVos) {
                PreparatoryRange preparatoryRange = new PreparatoryRange();
                preparatoryRange.setPreparatoryApplyId(preparatoryApplyId);
                preparatoryRange.setComplexId(complexId);
                preparatoryRange.setComplexName(complexName);
                preparatoryRange.setComplexCode(externalHouseVO.getComplexCode());
                preparatoryRange.setUnitId(externalHouseVO.getUnitId());
                preparatoryRange.setUnitName(externalHouseVO.getUnitName());
                preparatoryRange.setBuildingId(externalHouseVO.getBuildingId());
                preparatoryRange.setBuildingNo(externalHouseVO.getBuildingNo());
                preparatoryRange.setHouseId(externalHouseVO.getHouseId());
                preparatoryRange.setHouseCode(externalHouseVO.getHouseCode());
                preparatoryRange.setHouseNo(externalHouseVO.getHouseNo());
                preparatoryRange.setPosition(externalHouseVO.getPosition());
                BigDecimal area = BuildingUtil.calculateArea(externalHouseVO);
                preparatoryRange.setActualArea(area);
                preparatoryRange.setPurpose(externalHouseVO.getPurpose());
                preparatoryRange.setTheState(DataConstants.TheState.VALID);
                preparatoryRangeList.add(preparatoryRange);
            }
            try {
                preparatoryRangeService.saveBatch(preparatoryRangeList);
            } catch (Exception e) {
                throw new ServiceException("新增范围失败:" + e.getMessage());
            }
        }
    }

    /**
     * 修改业主大会筹建申请
     *
     * @param preparatoryApplySaveDto 业主大会筹建申请
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean update(PreparatoryApplySaveDto preparatoryApplySaveDto) {
        LambdaQueryWrapper<PreparatoryApply> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PreparatoryApply::getComplexId, preparatoryApplySaveDto.getComplexId())
                .in(PreparatoryApply::getProcessState, ProcessStateConstant.DEFAULT, ProcessStateConstant.IN_PROCESS);
        List<PreparatoryApply> exists = list(queryWrapper);
        if (CollectionUtils.isNotEmpty(exists)) {
            if (exists.size() > 1 || !exists.get(0).getPreparatoryApplyId().equals(preparatoryApplySaveDto.getPreparatoryApplyId())) {
                throw new ServiceException("当前小区已存在未完成的筹建申请");
            }
        }

        PreparatoryApply preparatoryApply = getById(preparatoryApplySaveDto.getPreparatoryApplyId());
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(preparatoryApply.getBizState())) {
            throw new ServiceException("单据已提交或已备案，无法提交！");
        }
        PreparatoryApply updatePreparatoryApply = BeanUtil.copyProperties(preparatoryApplySaveDto, PreparatoryApply.class);
        if (null != preparatoryApplySaveDto.getOccupancyHouse() && null != preparatoryApplySaveDto.getTotalHouse() && 0L != preparatoryApplySaveDto.getTotalHouse()) {
            BigDecimal occupancyRate = new BigDecimal(preparatoryApplySaveDto.getOccupancyHouse()).multiply(new BigDecimal(100)).divide(new BigDecimal(preparatoryApplySaveDto.getTotalHouse()), 2, RoundingMode.HALF_UP);
            updatePreparatoryApply.setOccupancyRate(occupancyRate);
        }

        Boolean isComplexIdChange = !preparatoryApply.getComplexId().equals(preparatoryApplySaveDto.getComplexId());
        if (isComplexIdChange) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(preparatoryApplySaveDto.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            ComplexDto complex = complexResult.getData();
            updatePreparatoryApply.setDeptId(complex.getDeptId());
        }
        updatePreparatoryApply.setUpdateTime(DateUtils.getNowDate());
        return updateById(updatePreparatoryApply);
    }

    /**
     * 删除业主大会筹建申请
     *
     * @param preparatoryApplyIds 主键列表
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteByIds(List<Long> preparatoryApplyIds) {
        return removeBatchByIds(preparatoryApplyIds);
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        PreparatoryApply preparatoryApply = getById(dto.getId());
        if (null == preparatoryApply) {
            throw new ServiceException("未查询到筹建信息");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(preparatoryApply.getBizState())) {
            throw new ServiceException("申请已经提交");
        }

        dto.setDeptId(preparatoryApply.getDeptId());

        String submitTittle = "业主大会筹建申请小区：" + preparatoryApply.getComplexName();
        dto.setSubmitTittle(submitTittle);

        JsonResult<SubmitInfoVo> submitResult = remoteFlowDefinitionService.startProcessInstance(dto,
                SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();

        if (submitInfoVo.getEndTime() != null) {
            finish(preparatoryApply);
        } else {
            // 中间节点审批通过，只做状态修改
            preparatoryApply.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            preparatoryApply.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            preparatoryApply.setUpdateTime(new Date());
            preparatoryApply.setUpdateUser(SecurityUtils.getUserLoginInfo().getUserName());
            updateById(preparatoryApply);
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
        PreparatoryApply preparatoryApply = getById(dto.getDataId());
        if (null == preparatoryApply) {
            throw new ServiceException("未查询到筹建信息");
        }

        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = remoteFlowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();
        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(preparatoryApply);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<PreparatoryApply> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(PreparatoryApply::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                        .set(PreparatoryApply::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(PreparatoryApply::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<PreparatoryApply> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(PreparatoryApply::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                    .set(PreparatoryApply::getBizState, approvalInfoVo.getBizState())
                    .set(PreparatoryApply::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }

    private void finish(PreparatoryApply preparatoryApply) {
        preparatoryApply.setBizState(FlowableConstants.BizState.FINISHED);
        preparatoryApply.setApproveState(FlowableConstants.ApproveState.FINISHED);
        preparatoryApply.setProcessState(ProcessStateConstant.IN_PROCESS);
        preparatoryApply.setRecordTime(DateUtils.getNowDate());
        preparatoryApply.setRecordUser(SecurityUtils.getUsername());
        updateById(preparatoryApply);
    }

    private PreparatoryApplyDto preparatoryApply2Dto(PreparatoryApply preparatoryApply) {
        PreparatoryApplyDto preparatoryApplyDto = new PreparatoryApplyDto();
        BeanUtil.copyProperties(preparatoryApply, preparatoryApplyDto);
        return preparatoryApplyDto;
    }
}
