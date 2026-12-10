package com.zhishu.autonomy.ownerCommitteeElectionRange.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.zhishu.autonomy.ownerCommitteeElection.domain.OwnerCommitteeElection;
import com.zhishu.autonomy.ownerCommitteeElection.mapper.OwnerCommitteeElectionMapper;
import com.zhishu.autonomy.ownerCommitteeElectionRange.domain.OwnerCommitteeElectionRange;
import com.zhishu.autonomy.ownerCommitteeElectionRange.mapper.OwnerCommitteeElectionRangeMapper;
import com.zhishu.autonomy.ownerCommitteeElectionRange.service.OwnerCommitteeElectionRangeService;
import com.zhishu.be.core.utils.SqlSessionUtil;
import com.zhishu.building.api.house.domain.ExternalHouseVO;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.common.utils.BuildingUtil;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.BuildingFloor;
import com.zhishu.property.api.house.domain.HouseVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 业委会决策户室范围Service业务层处理
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class OwnerCommitteeElectionRangeServiceImpl implements OwnerCommitteeElectionRangeService {


    @Autowired
    private SqlSessionUtil sqlSessionUtil;

    @Autowired
    private OwnerCommitteeElectionMapper ownerCommitteeElectionMapper;

    @Resource
    private OwnerCommitteeElectionRangeMapper ownerCommitteeElectionRangeMapper;

    @Autowired
    private RemoteHouseService remoteHouseService;

    /**
     * 查询业委会决策户室范围列表
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 业委会决策户室范围
     */
    @Override
    public List<OwnerCommitteeElectionRange> list(OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        ownerCommitteeElectionRange.setTheState(DataConstants.TheState.VALID);
        return ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(ownerCommitteeElectionRange);
    }

    @Override
    public List<OwnerCommitteeElectionRange> listByIdOrBuildingIdOrUnitId(OwnerCommitteeElectionRange ownerCommitteeElectionRange) {

        List<OwnerCommitteeElectionRange> ownerCommitteeElectionRangeList = new ArrayList<>();
        Long committeeElectionId = ownerCommitteeElectionRange.getCommitteeElectionId();
        Long buildingId = ownerCommitteeElectionRange.getBuildingId();
        Long unitId = ownerCommitteeElectionRange.getUnitId();
        OwnerCommitteeElectionRange mfRangeApply = new OwnerCommitteeElectionRange();
        mfRangeApply.setTheState(DataConstants.TheState.VALID);
        if (committeeElectionId != null) {
            mfRangeApply.setCommitteeElectionId(committeeElectionId);
            ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(
                    mfRangeApply);
            ownerCommitteeElectionRangeList.stream().distinct().collect(Collectors.toList());
            Set set = new HashSet(ownerCommitteeElectionRangeList);
            ownerCommitteeElectionRangeList = (List) set.stream().collect(Collectors.toList());
            ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeList.stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(distBuildingId()))), ArrayList::new));

        }
        if (buildingId != null) {
            mfRangeApply.setBuildingId(buildingId);
            ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(
                    mfRangeApply);

            ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeList.stream()
                    .collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(
                            Comparator.comparing(distUnitId()))), ArrayList::new));
        }
        if (unitId != null) {
            mfRangeApply.setUnitId(unitId);
            ownerCommitteeElectionRangeList = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(
                    mfRangeApply);
        }

        return ownerCommitteeElectionRangeList;
    }

    @Override
    public List<BuildingFloor> listBuildingFloorById(Long committeeElectionId) {
        OwnerCommitteeElection ownerApply = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);
        if (ownerApply == null) {
            throw new ServiceException("单据不存在");
        }
        OwnerCommitteeElectionRange ownerCommitteeElectionRange = new OwnerCommitteeElectionRange();
        ownerCommitteeElectionRange.setCommitteeElectionId(ownerApply.getCommitteeElectionId());
        ownerCommitteeElectionRange.setTheState(DataConstants.TheState.VALID);
        List<OwnerCommitteeElectionRange> tMfRangeApplies = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeList(ownerCommitteeElectionRange);
        List<Long> houseIds = tMfRangeApplies.stream().map(OwnerCommitteeElectionRange::getHouseId).filter(Objects::nonNull).collect(Collectors.toList());

        JsonResult<List<HouseVo>> houseListResult = remoteHouseService.listByComplexId(ownerApply.getComplexId());
        if (houseListResult.isError()) {
            throw new ServiceException("通过小区ID查询房屋失败");
        }
        List<HouseVo> houseList = houseListResult.getData();
        if ( ObjectUtil.isEmpty(houseList) ) {
            return new ArrayList<>();
        }
        houseList = houseList.stream().map(houseVo -> {
            houseVo.setChecked(DataConstants.WhetherStatus.NO);
            houseVo.setExist(DataConstants.WhetherStatus.NO);
            if (houseIds.contains(houseVo.getHouseId())) {
                houseVo.setExist(DataConstants.WhetherStatus.YES);
            }
            return houseVo;
        }).collect(Collectors.toList());
        return BuildingUtil.getBuildingFloor(houseList);
    }

    /**
     * 查询业委会决策户室范围
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 业委会决策户室范围
     */
    @Override
    public OwnerCommitteeElectionRange getByCommitteeElectionRangeId(Long committeeElectionRangeId) {
        return ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeByDecisionRangeId(committeeElectionRangeId);
    }

    /**
     * 新增业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    @Override
    public int add(OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        Long committeeElectionId = ownerCommitteeElectionRange.getCommitteeElectionId();
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);
        if (ownerCommitteeElection == null) {
            throw new ServiceException("单据不存在");
        }
        List<ExternalHouseVO> externalHouseVOS = ownerCommitteeElectionRange.getRangeApplyList();
        if (externalHouseVOS == null || externalHouseVOS.size() == 0) {
            throw new ServiceException("所选户室不能为空");
        }
        Long[] houseIds = externalHouseVOS.stream().map(ExternalHouseVO::getHouseId).toArray(Long[]::new);
        JsonResult<List<HouseVo>> houseListResult = remoteHouseService.listByIds(houseIds);
        if (houseListResult.isError() ) {
            throw new ServiceException("通过ID列表查询房屋失败");
        }
        List<HouseVo> houseList = houseListResult.getData();
        if ( ObjectUtil.isEmpty(houseList) ) {
            throw new ServiceException("未查询到房屋信息");
        }

        List<OwnerCommitteeElectionRange> ownerCommitteeElectionRangeList = listByHouseVo(ownerCommitteeElection, houseList);
        try {
            sqlSessionUtil.batchSave(ownerCommitteeElectionRangeList, OwnerCommitteeElectionRangeMapper.class.getName(), "batchInsertObject");
        } catch (Exception e) {
            throw new ServiceException("新增状态失败:" + e.getMessage());
        }
        updateOwner(committeeElectionId);
        return 1;
    }

    @Override
    public List<OwnerCommitteeElectionRange> listByHouseVo(OwnerCommitteeElection ownerCommitteeElection, List<HouseVo> houseVos) {
        List<OwnerCommitteeElectionRange> ownerCommitteeElectionRangeList = new ArrayList<>();
        String position = null;
        BigDecimal area = null;
        OwnerCommitteeElectionRange ownerCommitteeElectionRange = null;
        for (HouseVo externalHouseVO : houseVos) {
            ownerCommitteeElectionRange = new OwnerCommitteeElectionRange();
            BeanUtils.copyProperties(externalHouseVO, ownerCommitteeElectionRange);
            ownerCommitteeElectionRange.setConstructionNo(externalHouseVO.getBuildingNo());
            ownerCommitteeElectionRange.setPoliceNo(externalHouseVO.getBuildingNo());
            ownerCommitteeElectionRange.setHouseCode(externalHouseVO.getHouseCode());
            ownerCommitteeElectionRange.setCommitteeElectionId(ownerCommitteeElection.getCommitteeElectionId());
            ownerCommitteeElectionRange.setHouseId(externalHouseVO.getHouseId());
            position = BuildingUtil.genHousePosition(ownerCommitteeElection.getComplexName(), externalHouseVO.getBuildingNo(), externalHouseVO.getUnitName(), externalHouseVO.getHouseNo());
            ownerCommitteeElectionRange.setPosition(position);
            area = BuildingUtil.calculateArea(externalHouseVO);
            ownerCommitteeElectionRange.setActualarea(area);
            ownerCommitteeElectionRange.setPurpose(externalHouseVO.getPurpose());
            ownerCommitteeElectionRange.setCreateUser(SecurityUtils.getUsername());
            ownerCommitteeElectionRange.setCreateTime(new Date());
            ownerCommitteeElectionRange.setTheState(DataConstants.TheState.VALID);
            ownerCommitteeElectionRangeList.add(ownerCommitteeElectionRange);
        }
        return ownerCommitteeElectionRangeList;
    }

    public void updateOwner(Long committeeElectionId) {
        OwnerCommitteeElection ownerCommitteeElection = ownerCommitteeElectionMapper.selectCommitteeElectionById(committeeElectionId);

        Long count = ownerCommitteeElectionRangeMapper.selectCountByOwnerApplyId(committeeElectionId);

        BigDecimal bigDecimal = ownerCommitteeElectionRangeMapper.selectSumAreaByOwnerApplyId(committeeElectionId);

        ownerCommitteeElection.setTotalHouse(count);
        ownerCommitteeElection.setTotalArea(bigDecimal);
        ownerCommitteeElectionMapper.updateCommitteeElection(ownerCommitteeElection);
    }

    /**
     * 修改业委会决策户室范围
     *
     * @param ownerCommitteeElectionRange 业委会决策户室范围
     * @return 结果
     */
    @Override
    public int update(OwnerCommitteeElectionRange ownerCommitteeElectionRange) {
        ownerCommitteeElectionRange.setUpdateUser(SecurityUtils.getUsername());
        ownerCommitteeElectionRange.setUpdateTime(DateUtils.getNowDate());
        return ownerCommitteeElectionRangeMapper.updateCommitteeElectionRange(ownerCommitteeElectionRange);
    }

    /**
     * 批量删除业委会决策户室范围
     *
     * @param decisionRangeIds 需要删除的业委会决策户室范围主键
     * @return 结果
     */
    @Override
    public int deleteByIds(Long[] decisionRangeIds) {
        int i = ownerCommitteeElectionRangeMapper.deleteCommitteeElectionRangeByDecisionRangeIds(decisionRangeIds);

        OwnerCommitteeElectionRange ownerCommitteeElectionRange = ownerCommitteeElectionRangeMapper.selectCommitteeElectionRangeByDecisionRangeId(decisionRangeIds[0]);

        updateOwner(ownerCommitteeElectionRange.getCommitteeElectionId());

        return i;
    }

    /**
     * 删除业委会决策户室范围信息
     *
     * @param committeeElectionRangeId 业委会决策户室范围主键
     * @return 结果
     */
    @Override
    public int deleteById(Long committeeElectionRangeId) {
        return ownerCommitteeElectionRangeMapper.deleteCommitteeElectionRangeByDecisionRangeId(committeeElectionRangeId);
    }


    public static Function<OwnerCommitteeElectionRange, String> distBuildingId() {

        return (OwnerCommitteeElectionRange tMfDecisionRange) -> tMfDecisionRange.getBuildingId().toString();
    }

    public static Function<OwnerCommitteeElectionRange, String> distUnitId() {
        return (OwnerCommitteeElectionRange tMfDecisionRange) -> tMfDecisionRange.getUnitId().toString();
    }
}
