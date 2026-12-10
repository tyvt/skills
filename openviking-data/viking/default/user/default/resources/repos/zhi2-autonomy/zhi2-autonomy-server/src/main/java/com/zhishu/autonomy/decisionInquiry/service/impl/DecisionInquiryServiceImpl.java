package com.zhishu.autonomy.decisionInquiry.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.api.decision.constant.RelBusinessTypeConstant;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionInquiry.constant.ElevatorApplyConstant;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryListDto;
import com.zhishu.autonomy.decisionInquiry.domain.DecisionInquiryQueryDto;
import com.zhishu.autonomy.decisionInquiry.service.DecisionInquiryService;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.common.utils.BuildingUtil;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexListVo;
import com.zhishu.property.api.complex.domain.ComplexQueryDto;
import com.zhishu.property.api.elevatorApply.RemoteElevatorApplyService;
import com.zhishu.property.api.elevatorApply.domain.ElevatorApplyUpdateDto;
import com.zhishu.property.api.elevatorApply.domain.ElevatorApplyVO;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DecisionInquiryServiceImpl implements DecisionInquiryService {

    @Resource
    private DecisionService decisionService;

    @Resource
    private RemoteElevatorApplyService remoteElevatorApplyService;

    @Resource
    private RemoteHouseService remoteHouseService;

    @Resource
    private RemoteComplexService remoteComplexService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long decision(DecisionInquiryDto dto) {
        JsonResult<ElevatorApplyVO> voResult = remoteElevatorApplyService.getByElevatorApplyId(dto.getBusinessId());
        if (voResult.isError()) {
            throw new ServiceException(voResult.getMsg());
        }
        ElevatorApplyVO vo = voResult.getData();
        if (ObjectUtils.isEmpty(vo)) {
            throw new ServiceException("未找到对应的加梯申请");
        }
        if (!ElevatorApplyConstant.DECISION_FAIL.equals(vo.getApplyState())
                && !ElevatorApplyConstant.ACCEPT_SUCCESS.equals(vo.getApplyState())) {
            throw new ServiceException("该申请已被处理，无法再次提交表决");
        }

        // 表决主表
        Long decisionId = saveDecision(dto, vo);
        //更新加梯申请
        ElevatorApplyUpdateDto updateDto = new ElevatorApplyUpdateDto();
        updateDto.setDecisionId(decisionId);
        updateDto.setApplyState(ElevatorApplyConstant.DECIDING);
        updateDto.setElevatorApplyId(vo.getElevatorApplyId());
        JsonResult<Boolean> updateResult = remoteElevatorApplyService.decisionUpdate(updateDto);
        updateResult.getCheckedData();
        return decisionId;
    }

    @Override
    @DataScope
    public IPage<DecisionInquiryListDto> page(Integer pageNum, Integer pageSize, DecisionInquiryQueryDto queryDto) {
        Set<Long> complexIds = new HashSet<>();
        if (ObjectUtils.isNotEmpty(queryDto.getRegionCode())) {
            ComplexQueryDto complexQueryDto = new ComplexQueryDto();
            complexQueryDto.setRegion(queryDto.getRegionCode());
            JsonResult<List<ComplexListVo>> complexListResult = remoteComplexService.list(complexQueryDto);
            List<ComplexListVo> checkedData = complexListResult.getCheckedData();
            if (ObjectUtils.isNotEmpty(checkedData)) {
                complexIds = checkedData.stream().map(ComplexListVo::getComplexId).collect(Collectors.toSet());
            } else {
                return new Page<>(pageNum, pageSize);
            }
        }
        Page<DecisionEntity> page = decisionService.page(new Page<>(pageNum, pageSize), getPageWrapper(queryDto, complexIds));
        return page.convert(this::toInquiryDTO);
    }

    private DecisionInquiryListDto toInquiryDTO(DecisionEntity decisionEntity) {
        DecisionInquiryListDto decisionInquiryListDto = BeanUtil.copyProperties(decisionEntity, DecisionInquiryListDto.class);
        JsonResult<ElevatorApplyVO> elevatorApplyResult = remoteElevatorApplyService.getByElevatorApplyId(decisionInquiryListDto.getRelBusiness());
        ElevatorApplyVO checkedData = elevatorApplyResult.getCheckedData();
        if (ObjectUtils.isNotEmpty(checkedData)) {
            decisionInquiryListDto.setBuildingNo(checkedData.getBuildingNo());
            decisionInquiryListDto.setRegionName(checkedData.getRegionName());
            decisionInquiryListDto.setSubdistrictName(checkedData.getSubdistrictName());
            decisionInquiryListDto.setUnitNo(checkedData.getUnitNo());
            decisionInquiryListDto.setRegionCode(checkedData.getRegionCode());
            decisionInquiryListDto.setRegionName(checkedData.getRegionName());
        }
        return decisionInquiryListDto;
    }

    private LambdaQueryWrapper<DecisionEntity> getPageWrapper(DecisionInquiryQueryDto queryDto, Set<Long> complexIds) {
        LambdaQueryWrapper<DecisionEntity> queryWrapper = new LambdaQueryWrapper<>();
        //这边暂时写死加梯申请 ，后期可能拓展
        queryWrapper.in(ObjectUtils.isNotEmpty(complexIds), DecisionEntity::getComplexId, complexIds)
                .eq(DecisionEntity::getRelBusinessType, RelBusinessTypeConstant.ELEVATOR_APPLY.getRelBusinessType())
                .eq(ObjectUtils.isNotEmpty(queryDto.getDecisionType()), DecisionEntity::getDecisionType, queryDto.getDecisionType())
                .in(ObjectUtils.isNotEmpty(queryDto.getDecisionStateList()), DecisionEntity::getDecisionState, queryDto.getDecisionStateList())
                .in(ObjectUtils.isNotEmpty(queryDto.getResultList()), DecisionEntity::getResult, queryDto.getResultList())
                .eq(ObjectUtils.isNotEmpty(queryDto.getBizState()), DecisionEntity::getBizState, queryDto.getBizState())
                .and(ObjectUtils.isNotEmpty(queryDto.getComplexName()), e -> e.like(ObjectUtils.isNotEmpty(queryDto.getComplexName()), DecisionEntity::getComplexName, queryDto.getComplexName()))
                .orderByAsc(DecisionEntity::getBizState)
                .orderByAsc(DecisionEntity::getDecisionState)
                .orderByDesc(DecisionEntity::getUpdateTime);
        return queryWrapper;
    }

    private Long saveDecision(DecisionInquiryDto dto, ElevatorApplyVO vo) {
        DecisionSaveDto decisionSaveDto = new DecisionSaveDto();
        decisionSaveDto.setDecisionMatter(dto.getDecisionMatter());
        decisionSaveDto.setDecisionTitle(dto.getDecisionTitle());
        decisionSaveDto.setDecisionType(DecisionType.NORMAL);
        decisionSaveDto.setDecisionEndTime(dto.getDecisionEndTime());
        decisionSaveDto.setDecisionStartTime(dto.getDecisionStartTime());

        decisionSaveDto.setRelBusiness(dto.getBusinessId());
        decisionSaveDto.setRelBusinessType(RelBusinessTypeConstant.ELEVATOR_APPLY.getRelBusinessType());
        decisionSaveDto.setRelBusinessName(RelBusinessTypeConstant.ELEVATOR_APPLY.getMessage());
        decisionSaveDto.setRelBusinessCode(vo.getElevatorApplyNo());

        decisionSaveDto.setComplexCode(vo.getComplexCode());
        decisionSaveDto.setComplexName(vo.getComplexName());
        decisionSaveDto.setComplexId(vo.getComplexId());
        decisionSaveDto.setDeptId(vo.getDeptId());
        List<DecisionRangeDto> rangeList = getDecisionRanges(vo);
        decisionSaveDto.setRangeList(rangeList);
        return decisionService.addByDecisionSaveDto(decisionSaveDto);

    }

    private List<DecisionRangeDto> getDecisionRanges(ElevatorApplyVO vo) {
        //根据楼幢查出物业小区下所有户室
        List<HouseVo> houseList;

        JsonResult<List<HouseVo>> houseListResult = remoteHouseService.listByUnitIds(new Long[]{vo.getUnitId()});
        if (houseListResult.isError()) {
            throw new ServiceException("通过楼栋单元Id列表查询房屋失败");
        }
        houseList = houseListResult.getData();
        if (ObjectUtil.isEmpty(houseList)) {
            throw new ServiceException("未查询到房屋信息");
        }
        List<DecisionRangeDto> rangeDtos = new ArrayList<>();
        houseList.forEach(h -> {
            DecisionRangeDto dto = new DecisionRangeDto();
            dto.setBuildingId(h.getBuildingId());
            dto.setConstructionNo(h.getBuildingNo());
            dto.setUnitId(h.getUnitId());
            dto.setUnitName(h.getUnitName());
            dto.setHouseId(h.getHouseId());
            dto.setHouseCode(h.getHouseCode());
            dto.setHouseNo(h.getHouseNo());
            dto.setPosition(BuildingUtil.genHousePosition(h.getComplexName(), h.getBuildingNo(), h.getUnitName(), h.getHouseNo()));
            dto.setPurpose(h.getPurpose());
            dto.setActualarea(BuildingUtil.calculateArea(h));
            rangeDtos.add(dto);
        });
        return rangeDtos;
    }
}
