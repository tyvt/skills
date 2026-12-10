package com.zhishu.autonomy.regulation.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.*;
import com.zhishu.autonomy.api.decision.domain.DecisionSaveDto;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.autonomy.common.utils.PDFUtils;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.preparatoryApply.domain.PreparatoryApply;
import com.zhishu.autonomy.preparatoryApply.service.PreparatoryApplyService;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroup;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupQueryDto;
import com.zhishu.autonomy.preparatoryGroup.domain.PreparatoryGroupVo;
import com.zhishu.autonomy.preparatoryGroup.service.PreparatoryGroupService;
import com.zhishu.autonomy.preparatoryRange.domain.PreparatoryRange;
import com.zhishu.autonomy.preparatoryRange.service.PreparatoryRangeService;
import com.zhishu.autonomy.publicity.domain.Publicity;
import com.zhishu.autonomy.publicity.service.PublicityService;
import com.zhishu.autonomy.regulation.constant.RegulationTypeConstant;
import com.zhishu.autonomy.regulation.constant.VersionTypeConstant;
import com.zhishu.autonomy.regulation.domain.*;
import com.zhishu.autonomy.regulation.mapper.RegulationMapper;
import com.zhishu.autonomy.regulation.service.RegulationService;
import com.zhishu.autonomy.regulationChange.domain.TRegulationChange;
import com.zhishu.autonomy.regulationChange.service.TRegulationChangeService;
import com.zhishu.autonomy.common.enums.VersionStatusEnum;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.Base64Utils;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.appendix.RemoteAppendixService;
import com.zhishu.file.api.appendix.domain.AppendixPackageListVo;
import com.zhishu.file.api.appendix.domain.AppendixPackageRequestVo;
import com.zhishu.file.api.appendix.domain.AppendixUploadParam;
import com.zhishu.file.api.appendixConfig.RemoteAppendixConfigService;
import com.zhishu.file.api.appendixConfig.domain.AppendixConfigVo;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.autonomy.publicity.domain.PublicityInfo;
import com.zhishu.property.api.common.utils.BuildingUtil;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.complexRange.RemoteComplexRangeService;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.system.api.user.RemoteUserService;
import com.zhishu.system.api.user.domain.LoginUser;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 规则/规约Service业务层处理
 *
 * @author zhishu
 * @date 2023-11-09
 */
@Service
public class RegulationServiceImpl extends ServiceImpl<RegulationMapper, Regulation> implements RegulationService {

    @Autowired
    private DecisionService decisionService;
    @Autowired
    private PublicityService publicityService;
    @Autowired
    private PreparatoryApplyService preparatoryApplyService;
    @Autowired
    private PreparatoryRangeService preparatoryRangeService;
    @Autowired
    private PreparatoryGroupService preparatoryGroupService;
    @Autowired
    private RemoteFlowDefinitionService remoteFlowDefinitionService;
    @Autowired
    private RemoteComplexService remoteComplexService;
    @Autowired
    private RemoteComplexRangeService remoteComplexRangeService;
    @Autowired
    private RemoteHouseService remoteHouseService;
    @Autowired
    private RemoteAppendixConfigService remoteAppendixConfigService;
    @Autowired
    private RemoteAppendixService remoteAppendixService;
    @Autowired
    private TRegulationChangeService tRegulationChangeService;
    @Autowired
    private RemoteUserService remoteUserService;

    @Value("${richText.image.url:http://localhost:8080}")
    private String imgBaseUrl;

    private LambdaQueryWrapper<Regulation> createWrapper(RegulationQueryDto queryDto) {
        LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), Regulation::getPlatformTenantId, queryDto.getPlatformTenantId())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), Regulation::getDeptId, queryDto.getDeptId())
                .eq(ObjectUtil.isNotNull(queryDto.getRegulationType()), Regulation::getRegulationType, queryDto.getRegulationType())
                .eq(ObjectUtil.isNotNull(queryDto.getVersionType()), Regulation::getVersionType, queryDto.getVersionType())
                .eq(ObjectUtil.isNotNull(queryDto.getVersion()), Regulation::getVersion, queryDto.getVersion())
                .eq(StrUtil.isNotBlank(queryDto.getRelBusinessType()), Regulation::getRelBusinessType, queryDto.getRelBusinessType())
                .eq(ObjectUtil.isNotNull(queryDto.getRelBusinessId()), Regulation::getRelBusinessId, queryDto.getRelBusinessId())
                .like(StrUtil.isNotBlank(queryDto.getRelBusinessName()), Regulation::getRelBusinessName, queryDto.getRelBusinessName())
                .eq(ObjectUtil.isNotNull(queryDto.getPublicityId()), Regulation::getPublicityId, queryDto.getPublicityId())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), Regulation::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), Regulation::getComplexCode, queryDto.getComplexCode())
                .like(StrUtil.isNotBlank(queryDto.getPreparatoryGroupName()), Regulation::getPreparatoryGroupName, queryDto.getPreparatoryGroupName())
                .like(StrUtil.isNotBlank(queryDto.getPreparatoryApplyCode()), Regulation::getPreparatoryApplyCode, queryDto.getPreparatoryApplyCode())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), Regulation::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getFileType()), Regulation::getFileType, queryDto.getFileType())
                .eq(StrUtil.isNotBlank(queryDto.getFileSite()), Regulation::getFileSite, queryDto.getFileSite())
                .eq(StrUtil.isNotBlank(queryDto.getContent()), Regulation::getContent, queryDto.getContent())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), Regulation::getApproveState, queryDto.getApproveState())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), Regulation::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), Regulation::getTheState, queryDto.getTheState())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), Regulation::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), Regulation::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), Regulation::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), Regulation::getRecordTime, queryDto.getRecordTime())
                .eq(ObjectUtil.isNotNull(queryDto.getRegionCode()), Regulation::getRegionCode, queryDto.getRegionCode());
        if (ObjectUtil.isNotNull(queryDto.getDraftStartTime())) {
            queryWrapper.ge(ObjectUtil.isNotNull(queryDto.getDraftStartTime()), Regulation::getDraftTime, DateUtils.getStartDate(queryDto.getDraftStartTime()));
        }
        if (ObjectUtil.isNotNull(queryDto.getDraftEndTime())) {
            queryWrapper.le(ObjectUtil.isNotNull(queryDto.getDraftEndTime()), Regulation::getDraftTime, DateUtils.getEndDate(queryDto.getDraftEndTime()));
        }
//        String regionCode = queryDto.getRegionCode();
//        if (StringUtils.isNotBlank(regionCode)){
//            List<Long> complexIdList = remoteComplexService.listComplexIdByRegionCode(regionCode).getCheckedData();
//            if(CollUtil.isEmpty(complexIdList)){
//                queryWrapper.eq(Regulation::getComplexId, -1);
//            }else {
//                queryWrapper.in(CollUtil.isNotEmpty(complexIdList), Regulation::getComplexId, complexIdList);
//            }
//        }
        return queryWrapper;
    }

    /**
     * 查询规则/规约列表
     *
     * @param queryDto 规则/规约
     * @return 规则/规约列表
     */
    @Override
    public List<RegulationVo> list(RegulationQueryDto queryDto) {
        LambdaQueryWrapper<Regulation> queryWrapper = createWrapper(queryDto);
        List<Regulation> list = list(queryWrapper);
        return list.stream().map(this::regulation2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询规则/规约列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 规则/规约
     * @return 规则/规约列表
     */
    @Override
    @DataScope
    public IPage<RegulationListVo> page(Integer pageNum, Integer pageSize, RegulationQueryDto queryDto) {
        Page<Regulation> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Regulation> queryWrapper = createWrapper(queryDto);
        page = page(page, queryWrapper);
        //设置表决结果
        page.getRecords().forEach(regulation -> {
            if (null != regulation.getDecisionId()) {
                Decision decision = decisionService.getByDecisionId(regulation.getDecisionId());
                if (null != decision) {
                    regulation.setDecisionResult(decision.getResult());
                }
            }
        });
        Long[] complexIds = page.getRecords().stream()
                .map(Regulation::getComplexId)
                .filter(Objects::nonNull)
                .distinct()
                .toArray(Long[]::new);
        Map<Long, String> complexIdAddMap = new HashMap<>();
        if (complexIds != null && complexIds.length > 0) {
            JsonResult<List<ComplexDto>> jsonResult = remoteComplexService.listByIds(complexIds);
            if (jsonResult.isSuccess() && CollUtil.isNotEmpty(jsonResult.getData())) {
                complexIdAddMap = jsonResult.getData().stream()
                        .filter(Objects::nonNull)
                        .filter(d -> d.getComplexId() != null)
                        .collect(Collectors.toMap(
                                ComplexDto::getComplexId,
                                d -> Optional.ofNullable(d.getAddress()).orElse(""),
                                (k1, k2) -> k1
                        ));
            }
        }
        Map<Long, String> finalComplexIdAddMap = complexIdAddMap;
        List<Long> publicityIds = page.getRecords().stream().filter(r -> null != r.getPublicityId()).map(Regulation::getPublicityId).collect(Collectors.toList());
        List<Publicity> publicities = publicityService.listByIds(publicityIds);
        Map<Long, List<Publicity>> publicityMap = publicities.stream().collect(Collectors.groupingBy(Publicity::getPublicityId));
        return page.convert(i -> {
            RegulationListVo listVo = BeanUtil.copyProperties(i, RegulationListVo.class);
            listVo.setAddress(finalComplexIdAddMap.get(i.getComplexId()));
            if (null != i.getPublicityId() && publicityMap.containsKey(i.getPublicityId())) {
                Publicity publicity = publicityMap.get(i.getPublicityId()).get(0);
                listVo.setPublicityBeginDate(publicity.getPublicityBeginDate());
                listVo.setPublicityEndDate(publicity.getPublicityEndDate());
            }
            return listVo;
        });
    }

    /**
     * 获取规则/规约详细信息
     *
     * @param regulationId 主键
     * @return 规则/规约详细信息
     */
    @Override
    public RegulationVo getByRegulationId(Long regulationId) {
        if (regulationId == null) {
            return new RegulationVo();
        }
        Regulation regulation = baseMapper.selectById(regulationId);
        RegulationVo vo = regulation2Vo(regulation);
        if (ObjectUtils.isNotNull(vo.getPublicityId())) {
            Publicity publicity = publicityService.getByPublicityId(vo.getPublicityId());
            if (ObjectUtils.isNotNull(publicity)) {
                vo.setPublicityCode(publicity.getPublicityCode());
                vo.setPublicityBeginDate(publicity.getPublicityBeginDate());
                vo.setPublicityEndDate(publicity.getPublicityEndDate());
            }
        }
        if (ObjectUtils.isNotNull(vo.getDecisionId())) {
            Decision decision = decisionService.getByDecisionId(vo.getDecisionId());
            if (ObjectUtils.isNotNull(decision)) {
                vo.setDecisionCode(decision.getDecisionCode());
                vo.setDecisionStartTime(decision.getDecisionStartTime());
                vo.setDecisionEndTime(decision.getDecisionEndTime());
                vo.setDecisionResult(decision.getResult());
            }
        }
        if(StrUtil.isNotBlank(vo.getPreparatoryApplyCode())){
            List<PreparatoryApply> applyList = preparatoryApplyService.list(new LambdaQueryWrapper<PreparatoryApply>().eq(PreparatoryApply::getPreparatoryApplyCode, vo.getPreparatoryApplyCode()));
            if(CollUtil.isNotEmpty(applyList)){
                vo.setPreparatoryApplyId(applyList.get(0).getPreparatoryApplyId());
            }
        }

        if (StrUtil.isNotBlank(vo.getCreateUser())) {
            JsonResult<LoginUser> userResult = remoteUserService.getUserInfo(vo.getCreateUser(), SecurityConstants.INNER);
            if (userResult.isSuccess() && userResult.getData() != null) {
                vo.setCreateUser(userResult.getData().getSysUser().getNickName());
            }
        }
        if (StrUtil.isNotBlank(vo.getUpdateUser())) {
            JsonResult<LoginUser> userResult = remoteUserService.getUserInfo(vo.getUpdateUser(), SecurityConstants.INNER);
            if (userResult.isSuccess() && userResult.getData() != null) {
                vo.setUpdateUser(userResult.getData().getSysUser().getNickName());
            }
        }
        if (StrUtil.isNotBlank(vo.getRecordUser())) {
            JsonResult<LoginUser> userResult = remoteUserService.getUserInfo(vo.getRecordUser(), SecurityConstants.INNER);
            if (userResult.isSuccess() && userResult.getData() != null) {
                vo.setRecordUser(userResult.getData().getSysUser().getNickName());
            }
        }

        return vo;
    }

    @Override
    public RegulationVo getByComplexIdAndRegulationType(Long complexId, String regulationType) {
        // 先查询t_regulation规约表中的当前版本
        RegulationVo vo = queryRegulationFromMainTable(complexId, regulationType);
        if (vo != null) {
            return vo;
        }
        
        // 如果规约表中没有当前版本，则查询t_regulation_change规约变更表中的当前版本
        return queryRegulationFromChangeTable(complexId, regulationType);
    }
    
    /**
     * 从主表查询规约信息
     */
    private RegulationVo queryRegulationFromMainTable(Long complexId, String regulationType) {
        LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Regulation::getComplexId, complexId)
                .eq(Regulation::getRegulationType, regulationType)
                .eq(Regulation::getVersionType, VersionTypeConstant.FORMAL.getValue())
                .eq(Regulation::getVersionStatus, VersionStatusEnum.PRESENT.getCode())
                .eq(Regulation::getTheState, DataConstants.TheState.VALID)
                .eq(Regulation::getBizState, FlowableConstants.BizState.FINISHED);
        List<Regulation> regulations = list(queryWrapper);
        
        if (CollectionUtils.isEmpty(regulations)) {
            return null;
        }
        
        Optional<Regulation> latestOptional = regulations.stream()
                .max((c1, c2) -> c1.getCreateTime().compareTo(c2.getCreateTime()));
        
        if (!latestOptional.isPresent()) {
            return null;
        }
        
        Regulation regulation = latestOptional.get();
        // 填充附件信息
        fillAttachmentInfo(regulation.getRegulationId(), regulation);
        
        return regulation2Vo(regulation);
    }
    
    /**
     * 从变更表查询规约信息
     */
    private RegulationVo queryRegulationFromChangeTable(Long complexId, String regulationType) {
        LambdaQueryWrapper<TRegulationChange> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(TRegulationChange::getComplexId, complexId)
                .eq(TRegulationChange::getRegulationType, regulationType)
                .eq(TRegulationChange::getVersionStatus, VersionStatusEnum.PRESENT.getCode())
                .eq(TRegulationChange::getTheState, DataConstants.TheState.VALID)
                .eq(TRegulationChange::getBizState, FlowableConstants.BizState.FINISHED);
        List<TRegulationChange> changes = tRegulationChangeService.list(queryWrapper);
        
        if (CollectionUtils.isEmpty(changes)) {
            return null;
        }
        
        Optional<TRegulationChange> latestOptional = changes.stream()
                .max((c1, c2) -> c1.getCreateTime().compareTo(c2.getCreateTime()));
        
        if (!latestOptional.isPresent()) {
            return null;
        }
        
        TRegulationChange change = latestOptional.get();
        // 填充附件信息
        fillAttachmentInfo(change.getRegulationChangeId(), change);
        
        // 将TRegulationChange转换为RegulationVo
        return convertChangeToVo(change);
    }
    
    /**
     * 填充附件信息（支持Regulation和TRegulationChange）
     */
    private <T> void fillAttachmentInfo(Long busId, T target) {
        AppendixPackageRequestVo requestVo = new AppendixPackageRequestVo();
        requestVo.setBusId(busId);
        requestVo.setBusCode(AttachmentBusCode.ATTACHMENT_BUS_CODE);
        JsonResult<List<AppendixPackageListVo>> jsonResult = remoteAppendixService.listAppendixPackage(requestVo);
        
        if (!jsonResult.isSuccess() || CollUtil.isEmpty(jsonResult.getData())) {
            return;
        }
        
        Optional.ofNullable(jsonResult.getData())
                .filter(list -> !list.isEmpty())
                .map(list -> list.get(0).getAppendices())
                .filter(appendices -> !appendices.isEmpty())
                .map(appendices -> appendices.get(0))
                .ifPresent(firstAppendix -> {
                    if (target instanceof Regulation) {
                        ((Regulation) target).setFileType(firstAppendix.getFileType());
                        ((Regulation) target).setFileSite(firstAppendix.getFileSite());
                    } else if (target instanceof TRegulationChange) {
                        ((TRegulationChange) target).setFileType(firstAppendix.getFileType());
                        ((TRegulationChange) target).setFileSite(firstAppendix.getFileSite());
                    }
                });
    }
    
    /**
     * 将TRegulationChange转换为RegulationVo
     */
    private RegulationVo convertChangeToVo(TRegulationChange change) {
        RegulationVo vo = BeanUtil.copyProperties(change, RegulationVo.class);
        // 设置版本类型为正式版本
        vo.setVersionType(VersionTypeConstant.FORMAL.getValue());
        return vo;
    }

    /**
     * 获取规则/规约详细信息
     *
     * @param queryDto
     * @return 规则/规约详细信息
     */
    @Override
    public RegulationVo getLatest(RegulationQueryDto queryDto) {
        LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtils.isNotNull(queryDto.getComplexId()), Regulation::getComplexId, queryDto.getComplexId())
                .eq(ObjectUtils.isNotNull(queryDto.getRelBusinessType()), Regulation::getRelBusinessType, queryDto.getRegulationType())
                .eq(ObjectUtils.isNotNull(queryDto.getRelBusinessId()), Regulation::getRelBusinessId, queryDto.getRelBusinessId())
                .eq(Regulation::getVersionType, VersionTypeConstant.FORMAL.getValue())
                .isNotNull(Regulation::getDecisionId)
                .isNotNull(Regulation::getPublicityId);
        List<Regulation> regulations = list(queryWrapper);
        if (CollectionUtils.isNotEmpty(regulations)) {
            Optional<Regulation> latestOptional = regulations.stream()
                    .max(java.util.Comparator.comparing(Regulation::getVersion));
            if (latestOptional.isPresent()) {
                return regulation2Vo(latestOptional.get());
            }
        }
        return null;
    }

    /**
     * 新增规则/规约
     *
     * @param regulationDto 规则/规约
     * @return 主键
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long add(RegulationDto regulationDto) {
        PreparatoryApply apply = preparatoryApplyService.getById(regulationDto.getRelBusinessId());
        if (null == apply) {
            throw new ServiceException("筹建申请不存在");
        }
        LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Regulation::getRelBusinessId, regulationDto.getRelBusinessId());
        queryWrapper.eq(Regulation::getRegulationType, regulationDto.getRegulationType());
        queryWrapper.ne(Regulation::getBizState, FlowableConstants.BizState.TERMINATION);
        if (count(queryWrapper)>0) {
            throw new ServiceException("筹建申请已存在" + RegulationTypeConstant.getByValue(regulationDto.getRegulationType()).getMessage() + "草案");
        }
        PreparatoryGroupQueryDto groupQueryDto = new PreparatoryGroupQueryDto();
        groupQueryDto.setPreparatoryApplyId(regulationDto.getRelBusinessId());
        groupQueryDto.setBizState(FlowableConstants.BizState.FINISHED);
        List<PreparatoryGroupVo> groupVos = preparatoryGroupService.list(groupQueryDto);
        if (CollectionUtils.isEmpty(groupVos)) {
            throw new ServiceException("筹建申请尚未完成筹备组备案！");
        }
        //防止xss拦截 做base64编码处理
        regulationDto.setContent(Base64Utils.getBase64Decode(regulationDto.getContent()));
        Regulation regulation = BeanUtil.copyProperties(regulationDto, Regulation.class);
       // regulation.setVersionType(VersionTypeConstant.DRAFT.getValue());
        regulation.setVersionType(VersionTypeConstant.FORMAL.getValue());
        regulation.setVersion(0L);
        String code = "GYCN" + DateUtils.dateTime().substring(2, 6) + RandomUtil.randomNumbers(3);
        regulation.setRegulationCode(code);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(regulationDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complex = complexResult.getData();
        regulation.setDeptId(complex.getDeptId());

        save(regulation);
        return regulation.getRegulationId();
    }

    /**
     * 修改规则/规约
     *
     * @param regulationDto 规则/规约
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long update(RegulationDto regulationDto) {
        LambdaQueryWrapper<Regulation> existQueryWrapper = new LambdaQueryWrapper<>();
        existQueryWrapper.eq(Regulation::getRelBusinessId, regulationDto.getRelBusinessId());
        existQueryWrapper.eq(Regulation::getRegulationType, regulationDto.getRegulationType());
        existQueryWrapper.eq(Regulation::getVersionType, regulationDto.getVersionType());
        existQueryWrapper.ne(Regulation::getBizState, FlowableConstants.BizState.TERMINATION);
        existQueryWrapper.ne(ObjectUtil.isNotNull(regulationDto.getRegulationId()),Regulation::getRegulationId, regulationDto.getRegulationId());
        if (count(existQueryWrapper)>0) {
            throw new ServiceException("筹建申请已存在" + RegulationTypeConstant.getByValue(regulationDto.getRegulationType()).getMessage() + "草案");
        }
        //防止xss拦截 做base64编码处理
        regulationDto.setContent(Base64Utils.getBase64Decode(regulationDto.getContent()));
        Regulation regulation = getById(regulationDto.getRegulationId());
        if (ObjectUtils.isNull(regulation)) {
            throw new ServiceException("未查询到规则信息");
        }
        Long regulationId = regulation.getRegulationId();

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(regulationDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }

//        if (FlowableConstants.BizState.FINISHED.equals(regulation.getBizState())) {
//            if (VersionTypeConstant.DRAFT.getValue().equals(regulation.getVersionType())) {
//                //生成修订记录
//                LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
//                queryWrapper.eq(Regulation::getOriginalId, regulation.getRegulationId());
//                List<Regulation> list = list(queryWrapper);
//                Long version = regulation.getVersion();
//                if (CollectionUtils.isNotEmpty(list)) {
//                    version = list.stream().max(Comparator.comparing(Regulation::getVersion)).map(Regulation::getVersion).orElse(1L);
//                }
//                Regulation reviseRegulation = new Regulation();
//                reviseRegulation.setOriginalId(regulationDto.getRegulationId());
//                reviseRegulation.setRegulationType(regulationDto.getRegulationType());
//                reviseRegulation.setRelBusinessType(regulationDto.getRelBusinessType());
//                reviseRegulation.setRelBusinessId(regulationDto.getRelBusinessId());
//                reviseRegulation.setRelBusinessName(regulationDto.getRelBusinessName());
//                reviseRegulation.setPreparatoryApplyCode(regulationDto.getPreparatoryApplyCode());
//                reviseRegulation.setPreparatoryGroupId(regulationDto.getPreparatoryGroupId());
//                reviseRegulation.setPreparatoryGroupName(regulationDto.getPreparatoryGroupName());
//                reviseRegulation.setComplexId(regulationDto.getComplexId());
//                reviseRegulation.setComplexCode(regulationDto.getComplexCode());
//                reviseRegulation.setComplexName(regulationDto.getComplexName());
//                reviseRegulation.setRegionCode(regulationDto.getRegionCode());
//                reviseRegulation.setSubdistrictCode(regulationDto.getSubdistrictCode());
//                reviseRegulation.setCommunityCode(regulationDto.getCommunityCode());
//                reviseRegulation.setContent(regulationDto.getContent());
//                reviseRegulation.setReviseTime(regulationDto.getReviseTime());
//                reviseRegulation.setRegulationId(null);
//                reviseRegulation.setVersion(version + 1);
//                reviseRegulation.setDraftTime(regulation.getDraftTime());
//                reviseRegulation.setVersionType(VersionTypeConstant.REVISE.getValue());
//                reviseRegulation.setBizState("0");
//                reviseRegulation.setApproveState(null);
//                reviseRegulation.setRecordTime(null);
//                reviseRegulation.setRecordUser(null);
//                reviseRegulation.setDeptId(complexResult.getData().getDeptId());
//                String code = "GYXD" + DateUtils.dateTime().substring(2, 6) + RandomUtil.randomNumbers(3);
//                regulation.setRegulationCode(code);
//                save(reviseRegulation);
//                regulationId = reviseRegulation.getRegulationId();
//            } else if (VersionTypeConstant.REVISE.getValue().equals(regulation.getVersionType())) {
//                if (!DecisionResultConstant.PASS.equals(regulation.getDecisionResult())) {
//                    throw new ServiceException(RegulationTypeConstant.getByValue(regulation.getRegulationType()).getMessage() + "表决未通过");
//                }
//                LambdaQueryWrapper<Regulation> queryWrapper = new LambdaQueryWrapper<>();
//                queryWrapper.eq(Regulation::getRelBusinessId, regulationDto.getRelBusinessId());
//                queryWrapper.eq(Regulation::getRegulationType, regulationDto.getRegulationType());
//                queryWrapper.eq(Regulation::getVersionType, VersionTypeConstant.FORMAL.getValue());
//                queryWrapper.ne(Regulation::getBizState, FlowableConstants.BizState.TERMINATION);
//                List<Regulation> exists = list(queryWrapper);
//                if (CollectionUtils.isNotEmpty(exists)) {
//                    throw new ServiceException("筹建申请已存在" + RegulationTypeConstant.getByValue(regulationDto.getRegulationType()).getMessage() + "备案");
//                }
//                //生成备案记录
//                Regulation formalRegulation = new Regulation();
//                formalRegulation.setOriginalId(regulationDto.getRegulationId());
//                formalRegulation.setRegulationType(regulationDto.getRegulationType());
//                formalRegulation.setRelBusinessType(regulationDto.getRelBusinessType());
//                formalRegulation.setRelBusinessId(regulationDto.getRelBusinessId());
//                formalRegulation.setRelBusinessName(regulationDto.getRelBusinessName());
//                formalRegulation.setPreparatoryApplyCode(regulationDto.getPreparatoryApplyCode());
//                formalRegulation.setPreparatoryGroupId(regulationDto.getPreparatoryGroupId());
//                formalRegulation.setPreparatoryGroupName(regulationDto.getPreparatoryGroupName());
//                formalRegulation.setComplexId(regulationDto.getComplexId());
//                formalRegulation.setComplexCode(regulationDto.getComplexCode());
//                formalRegulation.setComplexName(regulationDto.getComplexName());
//                formalRegulation.setRegionCode(regulationDto.getRegionCode());
//                formalRegulation.setSubdistrictCode(regulationDto.getSubdistrictCode());
//                formalRegulation.setCommunityCode(regulationDto.getCommunityCode());
//                formalRegulation.setContent(regulationDto.getContent());
//                formalRegulation.setRegulationId(null);
//                formalRegulation.setVersion(regulation.getVersion() + 1);
//                formalRegulation.setDraftTime(regulation.getDraftTime());
//                formalRegulation.setReviseTime(regulation.getReviseTime());
//                formalRegulation.setVersionType(VersionTypeConstant.FORMAL.getValue());
//                formalRegulation.setDecisionId(regulation.getDecisionId());
//                formalRegulation.setDecisionResult(regulation.getDecisionResult());
//                formalRegulation.setDeptId(complexResult.getData().getDeptId());
//                formalRegulation.setBizState("0");
//                formalRegulation.setApproveState(null);
//                formalRegulation.setRecordTime(null);
//                formalRegulation.setRecordUser(null);
//                save(formalRegulation);
//                regulationId = formalRegulation.getRegulationId();
//            } else {
//                throw new ServiceException("单据已提交或已备案，无法修改");
//            }
//        } else if (FlowableConstants.BizState.READ_COMMITTED.equals(regulation.getBizState())) {
//            throw new ServiceException("单据已提交或已备案，无法修改");
//        } else {
//            BeanUtil.copyProperties(regulationDto, regulation);
//
//            Boolean isComplexIdChange = !regulation.getComplexId().equals(regulationDto.getComplexId());
//            if (isComplexIdChange) {
//                regulation.setDeptId(complexResult.getData().getDeptId());
//            }
//
//            updateById(regulation);
//        }

        BeanUtil.copyProperties(regulationDto, regulation);

        Boolean isComplexIdChange = !regulation.getComplexId().equals(regulationDto.getComplexId());
        if (isComplexIdChange) {
            regulation.setDeptId(complexResult.getData().getDeptId());
        }

        updateById(regulation);

        return regulationId;
    }

    /**
     * 修改规则/规约
     *
     * @param regulationId  规则/规约
     * @param publicityInfo 规则/规约
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByPublicity(Long regulationId, PublicityInfo publicityInfo) {
        Regulation regulation = getById(regulationId);
        if (ObjectUtils.isNull(regulation)) {
            throw new ServiceException("未查询到规约/规则信息");
        }
        regulation.setPublicityId(publicityInfo.getPublicityId());
        return updateById(regulation);
    }

    /**
     * 删除规则/规约
     *
     * @param regulationIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> regulationIds) {
        return removeBatchByIds(regulationIds);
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
        Regulation detail = getById(id);
        if (null == detail) {
            throw new ServiceException("单据不存在！");
        }
        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(detail.getBizState())) {
            throw new ServiceException("单据已提交！");
        }

        dto.setDeptId(detail.getDeptId());

        dto.setSubmitTittle(RegulationTypeConstant.getByValue(detail.getRegulationType()).getMessage()+"备案:"+detail.getComplexName());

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
        Regulation detail = getById(dto.getDataId());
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
                LambdaUpdateWrapper<Regulation> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(Regulation::getRegulationId, detail.getRegulationId())
                        .set(Regulation::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(Regulation::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<Regulation> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Regulation::getRegulationId, detail.getRegulationId())
                    .set(Regulation::getBizState, approvalInfoVo.getBizState())
                    .set(Regulation::getApproveState, approvalInfoVo.getApproveState());
            update(updateWrapper);
        }
    }


    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long decision(RegulationDecision dto) {
        Long regulationId = dto.getRegulationId();
        Regulation regulation = getById(regulationId);
        if (regulation == null) {
            throw new ServiceException("规约/规则不存在");
        }
        if (ObjectUtils.isNotNull(regulation.getDecisionId())) {
            DecisionEntity decision = decisionService.getById(regulation.getDecisionId());
            if(Objects.nonNull(decision) && Objects.nonNull(decision.getDecisionId())
                    && !DecisionState.REPEAL.equals(decision.getDecisionState()) ){
                if (StringUtils.isBlank(regulation.getDecisionResult()) || DecisionResultConstant.PASS.equals(regulation.getDecisionResult())) {
                    throw new ServiceException("表决已存在");
                }
            }
        }

        // 表决主表
        DecisionSaveDto decisionSaveDto = new DecisionSaveDto();
        decisionSaveDto.setDecisionMatter(dto.getDecisionMatter());
        decisionSaveDto.setDecisionTitle(dto.getDecisionTitle());
        decisionSaveDto.setDecisionType(DecisionType.NORMAL);
        decisionSaveDto.setDecisionEndTime(dto.getDecisionEndTime());
        decisionSaveDto.setDecisionStartTime(dto.getDecisionStartTime());

        decisionSaveDto.setRelBusiness(regulationId);
        decisionSaveDto.setRelBusinessType(RelBusinessTypeConstant.REGULATION.getRelBusinessType());
        decisionSaveDto.setRelBusinessName(dto.getRelBusinessName());
        decisionSaveDto.setRelBusinessCode(regulation.getPreparatoryApplyCode());

        decisionSaveDto.setComplexCode(regulation.getComplexCode());
        decisionSaveDto.setComplexName(regulation.getComplexName());
        decisionSaveDto.setComplexId(regulation.getComplexId());
        decisionSaveDto.setDeptId(regulation.getDeptId());

        List<DecisionRangeDto> rangeList = getDecisionRanges(regulation);
        decisionSaveDto.setRangeList(rangeList);
        Long decisionId = decisionService.addByDecisionSaveDto(decisionSaveDto);
        regulation.setDecisionId(decisionId);
        updateById(regulation);
        String content = regulation.getContent();
//        String content2 = regulation.getContent2();
        //TODO生成pdf
        JsonResult<List<AppendixConfigVo>> jsonResult = remoteAppendixConfigService.listByBusCode(DecisionBusCodeConstant.BUS_CODE);
        List<AppendixConfigVo> appendixConfigVos = jsonResult.getCheckedData();
        if (CollectionUtils.isNotEmpty(appendixConfigVos)) {
            AppendixConfigVo appendixConfigVo = appendixConfigVos.get(0);
            contentToPdf(content, RegulationTypeConstant.getByValue(regulation.getRegulationType()).getMessage(),
                    appendixConfigVo.getAppendixConfigId(), decisionId);
//            if (StringUtils.isNotBlank(content2)) {
//                contentToPdf(content2, RegulationTypeConstant.WORK_REGULATION.getMessage(),
//                        appendixConfigVo.getAppendixConfigId(), decisionId);
//            }
        }
        return decisionId;
    }

    private void contentToPdf(String content, String fileName, Long appendixConfigId, Long decisionId) {
        try {
            fileName = fileName + ".pdf";
            content = "<html><head><meta charset=\"UTF-8\"/></head><body>" + content + "</body></html>";
            content = processImgSrc(content);
            content = content.replaceAll("&nbsp;", " ");
            content = content.replaceAll("<br>", "\n");
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PDFUtils.htmlToPdf(content, outputStream);
            ByteArrayInputStream inputStream = new ByteArrayInputStream(outputStream.toByteArray());
            MultipartFile file = getMultipartFile(inputStream, fileName);
            AppendixUploadParam appendixUploadParam = new AppendixUploadParam();
            appendixUploadParam.setBusCode(DecisionBusCodeConstant.BUS_CODE);
            appendixUploadParam.setBusId(decisionId);
            appendixUploadParam.setAppendixConfigId(appendixConfigId);
            remoteAppendixService.upload(file, appendixUploadParam);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("规约/规则生成表决附件失败");
        }
    }

    public String processImgSrc(String html) {
        // 正则匹配 <img> 标签的 src 属性
        String imgTagPattern = "<img\\s+[^>]*src=\"([^\"]*)\"";
        Pattern pattern = Pattern.compile(imgTagPattern);
        Matcher matcher = pattern.matcher(html);
        StringBuffer result = new StringBuffer();
        while (matcher.find()) {
            String src = matcher.group(1);
            if (!src.startsWith("http")) {
                src = imgBaseUrl + src;
            }
            // 替换原始的 src 值
            matcher.appendReplacement(result, matcher.group(0).replace(matcher.group(1), src));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    public List<DecisionRangeDto> getDecisionRanges(Regulation regulation) {
        Long preparatoryGroupId = regulation.getPreparatoryGroupId();
        PreparatoryGroup preparatoryGroup = preparatoryGroupService.getById(preparatoryGroupId);
        PreparatoryApply preparatoryApply = preparatoryApplyService.getById(preparatoryGroup.getPreparatoryApplyId());
        List<PreparatoryRange> preparatoryRanges = preparatoryRangeService.list(new LambdaQueryWrapper<PreparatoryRange>()
                .eq(PreparatoryRange::getPreparatoryApplyId, preparatoryApply.getPreparatoryApplyId())
                .eq(PreparatoryRange::getTheState, DataConstants.TheState.VALID));
        List<Long> houseIds = preparatoryRanges.stream().map(PreparatoryRange::getHouseId).filter(Objects::nonNull).collect(Collectors.toList());
        //根据楼幢查出物业小区下所有户室
        if (!CollectionUtils.isNotEmpty(houseIds)) {
            throw new ServiceException("筹建范围不能为空!");
        }
        Long[] houseIdArray = houseIds.toArray(new Long[0]);
        JsonResult<List<HouseVo>> houseListResult = remoteHouseService.listByIds(houseIdArray);
        List<HouseVo> houseList = houseListResult.getData();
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

    /**
     * 完成备案
     */
    public void finishFiled(Regulation detail) {
        detail.setBizState(FlowableConstants.BizState.FINISHED);
        detail.setApproveState(FlowableConstants.ApproveState.FINISHED);
        // 备案人和备案时间
        detail.setRecordUser(SecurityUtils.getUsername());
        detail.setRecordTime(DateUtils.getNowDate());
        updateById(detail);
    }

    private MultipartFile getMultipartFile(ByteArrayInputStream inputStream, String fileName) {
        try {
            DiskFileItemFactory diskFileItemFactory = new DiskFileItemFactory(16, null);
            FileItem fileItem = diskFileItemFactory.createItem(fileName, "application/zip", true, fileName);
            OutputStream outputStream = fileItem.getOutputStream();

            // 设置缓冲区大小，可以根据需要调整
            byte[] buffer = new byte[1024];
            int bytesRead;

            // 从输入流读取数据到缓冲区，然后写入输出流
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            inputStream.close();
            outputStream.close();
            return new CommonsMultipartFile(fileItem);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ServiceException("内容转MultipartFile失败");
        }
    }

    private RegulationVo regulation2Vo(Regulation regulation) {
        RegulationVo regulationVo = new RegulationVo();
        BeanUtil.copyProperties(regulation, regulationVo);
        return regulationVo;
    }
}
