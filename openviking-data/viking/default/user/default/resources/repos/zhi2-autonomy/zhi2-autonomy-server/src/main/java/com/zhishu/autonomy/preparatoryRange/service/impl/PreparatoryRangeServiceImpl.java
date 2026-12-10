package com.zhishu.autonomy.preparatoryRange.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.zhishu.autonomy.common.utils.BuildingUtil;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decisionRange.domain.BuildingFloorVo;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.common.web.domain.PageResult;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.property.api.building.RemoteBuildingService;
import com.zhishu.property.api.building.domain.BuildingMenuVo;
import com.zhishu.property.api.building.domain.BuildingQueryDto;
import com.zhishu.property.api.building.domain.BuildingVo;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import cn.hutool.core.util.ObjectUtil;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.autonomy.preparatoryRange.domain.*;
import com.zhishu.autonomy.preparatoryRange.mapper.PreparatoryRangeMapper;
import com.zhishu.autonomy.preparatoryRange.service.PreparatoryRangeService;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 筹建范围;(t_preparatory_range)表服务实现类
 *
 * @author : zhishu
 * @date : 2025-1-15
 */
@Service
public class PreparatoryRangeServiceImpl extends ServiceImpl<PreparatoryRangeMapper, PreparatoryRange> implements PreparatoryRangeService {
    @Autowired
    private PreparatoryRangeMapper preparatoryRangeMapper;

    @Autowired
    private PreparatoryApplyService preparatoryApplyService;

    @Autowired
    private RemoteHouseService remoteHouseService;

    @Autowired
    private RemoteBuildingService remoteBuildingService;

    /**
     * 查询筹建范围款列表
     *
     * @param queryDto 筹建范围
     * @return 筹建范围列表
     */
    @Override
    public List<PreparatoryRangeListDto> list(PreparatoryRangeQueryDto queryDto) {
        LambdaQueryWrapper<PreparatoryRange> queryWrapper = createWrapper(queryDto);
        List<PreparatoryRange> list = list(queryWrapper);
        return list.stream().map(i -> BeanUtil.copyProperties(i, PreparatoryRangeListDto.class)).collect(Collectors.toList());
    }

    /**
     * 分页查询筹建范围列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 筹建范围
     * @return 筹建范围列表
     */
    @Override
    public IPage<PreparatoryRangeListDto> page(Integer pageNum, Integer pageSize, PreparatoryRangeQueryDto queryDto) {
        Page<PreparatoryRange> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PreparatoryRange> queryWrapper = createWrapper(queryDto);
        if(StringUtils.hasText(queryDto.getKeyWord())){
            queryWrapper.and( q -> q.like(PreparatoryRange::getBuildingNo, queryDto.getKeyWord()).or()
                    .like(PreparatoryRange::getUnitName, queryDto.getKeyWord()).or()
                    .like(PreparatoryRange::getHouseNo, queryDto.getKeyWord()).or()
                    .like(PreparatoryRange::getPosition, queryDto.getKeyWord())
            );
        }
        queryWrapper.orderByAsc(PreparatoryRange::getBuildingNo).orderByAsc(PreparatoryRange::getUnitName).orderByAsc(PreparatoryRange::getHouseNo);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, PreparatoryRangeListDto.class));
    }

    private static LambdaQueryWrapper<PreparatoryRange> createWrapper(PreparatoryRangeQueryDto queryDto) {
        LambdaQueryWrapper<PreparatoryRange> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), PreparatoryRange::getComplexCode, queryDto.getComplexCode())
                .eq(StrUtil.isNotBlank(queryDto.getComplexName()), PreparatoryRange::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getBuildingNo()), PreparatoryRange::getBuildingNo, queryDto.getBuildingNo())
                .eq(StrUtil.isNotBlank(queryDto.getUnitName()), PreparatoryRange::getUnitName, queryDto.getUnitName())
                .eq(StrUtil.isNotBlank(queryDto.getHouseCode()), PreparatoryRange::getHouseCode, queryDto.getHouseCode())
                .like(StrUtil.isNotBlank(queryDto.getHouseNo()), PreparatoryRange::getHouseNo, queryDto.getHouseNo())
                .eq(StrUtil.isNotBlank(queryDto.getPosition()), PreparatoryRange::getPosition, queryDto.getPosition())
                .eq(StrUtil.isNotBlank(queryDto.getPurpose()), PreparatoryRange::getPurpose, queryDto.getPurpose())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), PreparatoryRange::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), PreparatoryRange::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), PreparatoryRange::getRecordUser, queryDto.getRecordUser())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), PreparatoryRange::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), PreparatoryRange::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), PreparatoryRange::getUpdateUser, queryDto.getUpdateUser())

                .eq(ObjectUtil.isNotNull(queryDto.getPreparatoryApplyId()), PreparatoryRange::getPreparatoryApplyId, queryDto.getPreparatoryApplyId())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), PreparatoryRange::getComplexId, queryDto.getComplexId())
                .eq(ObjectUtil.isNotNull(queryDto.getBuildingId()), PreparatoryRange::getBuildingId, queryDto.getBuildingId())
                .eq(ObjectUtil.isNotNull(queryDto.getUnitId()), PreparatoryRange::getUnitId, queryDto.getUnitId())
                .eq(ObjectUtil.isNotNull(queryDto.getHouseId()), PreparatoryRange::getHouseId, queryDto.getHouseId())
                .eq(ObjectUtil.isNotNull(queryDto.getActualArea()), PreparatoryRange::getActualArea, queryDto.getActualArea())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), PreparatoryRange::getRecordTime, queryDto.getRecordTime())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), PreparatoryRange::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getCreateTime()), PreparatoryRange::getCreateTime, queryDto.getCreateTime())
                .eq(ObjectUtil.isNotNull(queryDto.getUpdateTime()), PreparatoryRange::getUpdateTime, queryDto.getUpdateTime());
        return queryWrapper;
    }

    /**
     * 获取筹建范围详细信息
     *
     * @param preparatoryRangeId 主键
     * @return 筹建范围详细信息
     */
    @Override
    public PreparatoryRangeDto getByPreparatoryRangeId(Long preparatoryRangeId) {
        if (preparatoryRangeId == null) {
            return new PreparatoryRangeDto();
        }
        PreparatoryRange preparatoryRange = baseMapper.selectById(preparatoryRangeId);
        return preparatoryRange2Dto(preparatoryRange);
    }

    /**
     * 新增筹建范围
     *
     * @param preparatoryRangeSaveDto
     * @return 主键
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Long add(PreparatoryRangeSaveDto preparatoryRangeSaveDto) {
        PreparatoryRange preparatoryRange = BeanUtil.copyProperties(preparatoryRangeSaveDto, PreparatoryRange.class);
        check(preparatoryRange);
        preparatoryRange.setTheState(DataConstants.TheState.VALID);
        preparatoryRange.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        save(preparatoryRange);
        return preparatoryRange.getPreparatoryRangeId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void batchAdd(PreparatoryRangeBatchSaveDto batchSaveDto) {
        PreparatoryApply preparatoryApply = preparatoryApplyService.getById(batchSaveDto.getPreparatoryApplyId());
        if(null == preparatoryApply) {
            throw new ServiceException("筹建申请不存在");
        }
        List<Long> houseIds = batchSaveDto.getHouseIds();
        if(CollectionUtils.isEmpty(houseIds)){
            throw new ServiceException("请选择房屋");
        }

        // 逻辑删除该筹建申请下所有已有的范围
        update(new LambdaUpdateWrapper<PreparatoryRange>()
                .set(PreparatoryRange::getTheState, DataConstants.TheState.DELETED)
                .eq(PreparatoryRange::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                .eq(PreparatoryRange::getTheState, DataConstants.TheState.VALID));

        // 查询要新增的房屋信息
        Long[] houseIdArray = houseIds.toArray(new Long[0]);
        List<HouseVo> houseVos = remoteHouseService.listByIds(houseIdArray).getCheckedData();
        if(CollectionUtils.isEmpty(houseVos)){
            throw new ServiceException("选择的房屋不存在");
        }
        
        List<PreparatoryRange> preparatoryRangeList = new ArrayList<>();
        for (HouseVo externalHouseVO : houseVos) {
            PreparatoryRange preparatoryRange = new PreparatoryRange();
            preparatoryRange.setPreparatoryApplyId(preparatoryApply.getPreparatoryApplyId());
            preparatoryRange.setComplexId(preparatoryApply.getComplexId());
            preparatoryRange.setComplexName(preparatoryApply.getComplexName());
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
            saveBatch(preparatoryRangeList);
        } catch (Exception e) {
            throw new ServiceException("新增范围失败:" + e.getMessage());
        }
    }

    private void check(PreparatoryRange preparatoryRange) {
        if(null == preparatoryRange.getPreparatoryApplyId()) {
            throw new ServiceException("筹建申请id不能为空");
        }
    }

    /**
     * 修改筹建范围
     *
     * @param preparatoryRangeSaveDto
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean update(PreparatoryRangeSaveDto preparatoryRangeSaveDto) {
        PreparatoryRange preparatoryRange = BeanUtil.copyProperties(preparatoryRangeSaveDto, PreparatoryRange.class);
        check(preparatoryRange);
        return updateById(preparatoryRange);
    }

    /**
     * 删除筹建范围
     *
     * @param preparatoryRangeIds 主键列表
     * @return true:成功；false:失败
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteByIds(List<Long> preparatoryRangeIds) {
        return removeBatchByIds(preparatoryRangeIds);
    }

    @Override
    public List<BuildingFloorVo> listBuildingFloorVoForPreparatoryRange(Long preparatoryApplyId) {
        PreparatoryApply preparatoryApply = preparatoryApplyService.getById(preparatoryApplyId);
        if(null == preparatoryApply) {
            throw new ServiceException("筹建申请不存在");
        }
        List<PreparatoryRange> preparatoryRanges = list(new LambdaQueryWrapper<PreparatoryRange>()
                .eq(PreparatoryRange::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                .eq(PreparatoryRange::getTheState, DataConstants.TheState.VALID));
        List<Long> houseIds = preparatoryRanges.stream().map(PreparatoryRange::getHouseId).filter(Objects::nonNull).collect(Collectors.toList());
        JsonResult<List<HouseVo>> jsonResult = remoteHouseService.listByComplexId(preparatoryApply.getComplexId());
        List<HouseVo> houseVos = jsonResult.getCheckedData();
        return BuildingUtil.getBuildingFloor(houseVos, (house) -> {
            house.setChecked(DataConstants.WhetherStatus.NO);
            house.setExist(DataConstants.WhetherStatus.NO);
            if (houseIds.contains(house.getHouseId())) {
                house.setExist(DataConstants.WhetherStatus.YES);
            }
        });
    }

    /**
     * 根据筹建申请 获取筹建范围-楼幢信息
     * @param preparatoryApplyId
     * @param keyWord
     * @return
     */
    @Override
    public Page<BuildingMenuVo> applyBuildTreeList(Integer pageNum, Integer pageSize, Long preparatoryApplyId, String keyWord) {
        PreparatoryApply preparatoryApply = preparatoryApplyService.getById(preparatoryApplyId);
        if(null == preparatoryApply) {
            throw new ServiceException("筹建申请不存在");
        }
        Page<BuildingMenuVo> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PreparatoryRange> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.select(PreparatoryRange::getBuildingId);
        lambdaQueryWrapper.eq(PreparatoryRange::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                .like(StrUtil.isNotBlank(keyWord), PreparatoryRange::getBuildingNo, keyWord);
        List<PreparatoryRange> preparatoryRanges = list(lambdaQueryWrapper);
        if(CollUtil.isEmpty(preparatoryRanges)){
            return page;
        }

        List<Long> buildingIdList = preparatoryRanges.stream().map(PreparatoryRange::getBuildingId)
                    .filter(Objects::nonNull).distinct().collect(Collectors.toList());
        JsonResult<List<BuildingVo>> buildingListResult = remoteBuildingService.listByIds(buildingIdList.toArray(new Long[0]));

        if (buildingListResult.isError() || ObjectUtil.isEmpty(buildingListResult.getData())) {
            throw new ServiceException("通过ID列表查询楼栋失败");
        }
        List<Long> buildingVIdList =  buildingListResult.getData().stream().map(BuildingVo::getBuildingVId)
                .filter(Objects::nonNull).distinct().collect(Collectors.toList());
        PageResult<BuildingVo> buildingVoPageResult = remoteBuildingService.pageByVIds(pageNum, pageSize, buildingVIdList.toArray(new Long[0]));
        if (Objects.isNull(buildingVoPageResult)) {
            throw new ServiceException("通过VID列表查询楼栋失败");
        }
        List<BuildingMenuVo> list = new ArrayList<>();
        for (BuildingVo buildingVo : buildingVoPageResult.getRows()) {
            BuildingMenuVo buildingMenuVo = new BuildingMenuVo();
            buildingMenuVo.setGrade("1");
            buildingMenuVo.setBuildingVId(buildingVo.getBuildingVId());
            buildingMenuVo.setBuildingId(buildingVo.getBuildingId());
            buildingMenuVo.setName(buildingVo.getBuildingNo());
            buildingMenuVo.setBuildingType(buildingVo.getBuildingType());
            buildingMenuVo.setParentId(preparatoryApply.getComplexId());
            list.add(buildingMenuVo);
        }
        page.setTotal(buildingVoPageResult.getTotal());
        page.setRecords(list);
        return page;
    }

    private PreparatoryRangeDto preparatoryRange2Dto(PreparatoryRange preparatoryRange) {
        PreparatoryRangeDto preparatoryRangeDto = new PreparatoryRangeDto();
        BeanUtil.copyProperties(preparatoryRange, preparatoryRangeDto);
        return preparatoryRangeDto;
    }
}