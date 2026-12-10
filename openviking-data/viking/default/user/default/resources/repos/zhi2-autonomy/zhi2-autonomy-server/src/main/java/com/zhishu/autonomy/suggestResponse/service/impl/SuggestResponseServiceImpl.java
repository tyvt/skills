package com.zhishu.autonomy.suggestResponse.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggest.domain.SuggestResponseIsOwnerDto;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggestResponse.domain.*;
import com.zhishu.autonomy.suggestResponse.mapper.SuggestResponseMapper;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecord;
import com.zhishu.autonomy.suggestResponseRecord.service.SuggestResponseRecordService;
import com.zhishu.autonomy.suggestWeightRange.service.SuggestWeightRangeService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListVo;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.security.api.ctUser.RemoteCtUserService;
import com.zhishu.security.api.ctUser.domain.CtUserVo;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 倡议响应Service业务层处理
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Service
@Slf4j
public class SuggestResponseServiceImpl extends ServiceImpl<SuggestResponseMapper, SuggestResponse> implements SuggestResponseService {

    @Autowired
    public SuggestService suggestService;

    @Autowired
    private SuggestWeightRangeService weightRangeService;

    @Autowired
    private SuggestResponseMapper suggestResponseMapper;
    @Autowired
    private RemoteCtUserService ctUserService;
    @Autowired
    private RemoteHouseService remoteHouseService;
    @Autowired
    private SuggestResponseRecordService suggestResponseRecordService;
    @Autowired
    private RemoteComplexService remoteComplexService;


    /**
     * 查询倡议响应列表
     *
     * @param queryDto 倡议响应
     * @return 倡议响应列表
     */
    @Override
    public List<SuggestResponseVo> list(SuggestResponseQueryDto queryDto) {
        LambdaQueryWrapper<SuggestResponse> queryWrapper = createWrapper(queryDto);
        List<SuggestResponse> list = list(queryWrapper);
        return list.stream().map(this::tSuggestReponse2Vo).collect(Collectors.toList());
    }

    /**
     * 分页查询倡议响应列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 倡议响应
     * @return 倡议响应列表
     */
    @Override
    public IPage<SuggestResponseListVo> page(Integer pageNum, Integer pageSize, SuggestResponseQueryDto queryDto) {
        Page<SuggestResponse> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<SuggestResponse> queryWrapper = createWrapper(queryDto);
        page = page(page, queryWrapper);
        return page.convert(i -> BeanUtil.copyProperties(i, SuggestResponseListVo.class));
    }

    private static LambdaQueryWrapper<SuggestResponse> createWrapper(SuggestResponseQueryDto queryDto) {
        LambdaQueryWrapper<SuggestResponse> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getSuggestId()), SuggestResponse::getSuggestId, queryDto.getSuggestId())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestResponseStatus()), SuggestResponse::getSuggestResponseStatus, queryDto.getSuggestResponseStatus())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), SuggestResponse::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), SuggestResponse::getComplexCode, queryDto.getComplexCode())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), SuggestResponse::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getResponserName()), SuggestResponse::getResponserName, queryDto.getResponserName())
                .eq(StrUtil.isNotBlank(queryDto.getResponserIdType()), SuggestResponse::getResponserIdType, queryDto.getResponserIdType())
                .eq(StrUtil.isNotBlank(queryDto.getResponserIdNumber()), SuggestResponse::getResponserIdNumber, queryDto.getResponserIdNumber())
                .eq(StrUtil.isNotBlank(queryDto.getResponserPhone()), SuggestResponse::getResponserPhone, queryDto.getResponserPhone())
                .eq(StrUtil.isNotBlank(queryDto.getResponserHouse()), SuggestResponse::getResponserHouse, queryDto.getResponserHouse())
                .eq(ObjectUtil.isNotNull(queryDto.getReponseTime()), SuggestResponse::getReponseTime, queryDto.getReponseTime())
                .eq(StrUtil.isNotBlank(queryDto.getRevocationUser()), SuggestResponse::getRevocationUser, queryDto.getRevocationUser())
                .eq(StrUtil.isNotBlank(queryDto.getRevocationReason()), SuggestResponse::getRevocationReason, queryDto.getRevocationReason())
                .eq(ObjectUtil.isNotNull(queryDto.getRevocationTime()), SuggestResponse::getRevocationTime, queryDto.getRevocationTime())
                .eq(StrUtil.isNotBlank(queryDto.getReponseSource()), SuggestResponse::getReponseSource, queryDto.getReponseSource())
                .eq(StrUtil.isNotBlank(queryDto.getSignatureUrl()), SuggestResponse::getSignatureUrl, queryDto.getSignatureUrl())
                .eq(StrUtil.isNotBlank(queryDto.getCreateUser()), SuggestResponse::getCreateUser, queryDto.getCreateUser())
                .eq(StrUtil.isNotBlank(queryDto.getUpdateUser()), SuggestResponse::getUpdateUser, queryDto.getUpdateUser())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), SuggestResponse::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), SuggestResponse::getApproveState, queryDto.getApproveState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), SuggestResponse::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), SuggestResponse::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), SuggestResponse::getDeptId, queryDto.getDeptId())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), SuggestResponse::getTheState, queryDto.getTheState())
                .eq(ObjectUtil.isNotNull(queryDto.getPlatformTenantId()), SuggestResponse::getPlatformTenantId, queryDto.getPlatformTenantId());
        return queryWrapper;
    }

    /**
     * 获取倡议响应详细信息
     *
     * @param suggestResponseId 主键
     * @return 倡议响应详细信息
     */
    @Override
    public SuggestResponseVo getBySuggestResponseId(Long suggestResponseId) {
        if (suggestResponseId == null) {
            return new SuggestResponseVo();
        }
        SuggestResponse suggestReponse = baseMapper.selectById(suggestResponseId);

        return tSuggestReponse2Vo(suggestReponse);
    }

    /**
     * 新增倡议响应
     *
     * @param suggestReponseDto 倡议响应
     * @return 主键
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long add(SuggestResponseSaveDto suggestReponseDto) {

        //校验是否业主
        SuggestResponseIsOwnerDto suggestResponseIsOwnerDto = new SuggestResponseIsOwnerDto(suggestReponseDto);
        suggestService.checkSuggestResponseIsOwner(suggestResponseIsOwnerDto);

        //校验同一房屋是否已进行倡议
        long count = this.count(new LambdaQueryWrapper<SuggestResponse>()
                .eq(SuggestResponse::getSuggestId, suggestReponseDto.getSuggestId())
                .eq(SuggestResponse::getHouseId, suggestReponseDto.getHouseId())
                .eq(SuggestResponse::getTheState, DataConstants.TheState.VALID));
        if(count > 0){
            throw new ServiceException("当前户室已存在响应信息!");
        }

        SuggestResponse suggestReponse = BeanUtil.copyProperties(suggestReponseDto, SuggestResponse.class);
        suggestReponse.setSuggestResponseStatus(DictConstant.SuggestResponseStatusType.RESPONSE);
        suggestReponse.setReponseTime(DateUtils.getNowDate());
        save(suggestReponse);

        //生成响应记录
        SuggestResponseRecord suggestResponseRecord = new SuggestResponseRecord();
        suggestResponseRecord.setSuggestResponseId(suggestReponse.getSuggestResponseId());
        suggestResponseRecord.setSuggestId(suggestReponse.getSuggestId());
        suggestResponseRecord.setComplexId(suggestReponse.getComplexId());
        suggestResponseRecord.setResponserName(suggestReponseDto.getResponserName());
        suggestResponseRecord.setResponserIdType(suggestReponseDto.getResponserIdType());
        suggestResponseRecord.setResponserIdNumber(suggestReponseDto.getResponserIdNumber());
        suggestResponseRecord.setResponserPhone(suggestReponseDto.getResponserPhone());
        suggestResponseRecord.setSuggestResponseStatus(suggestReponse.getSuggestResponseStatus());
        suggestResponseRecord.setVerifyType(suggestReponse.getVerifyType());
        suggestResponseRecord.setVerifyFileUrl(suggestReponse.getVerifyFileUrl());
        suggestResponseRecord.setReponseSource(suggestReponse.getReponseSource());
        suggestResponseRecord.setPaperCode(suggestReponse.getPaperCode());
        suggestResponseRecord.setPaperYear(suggestReponse.getPaperYear());
        suggestResponseRecord.setPaperNumber(suggestReponse.getPaperNumber());
        suggestResponseRecord.setIdentityMethod(suggestReponse.getIdentityMethod());
        suggestResponseRecord.setDeptId(suggestReponse.getDeptId());
        suggestResponseRecordService.save(suggestResponseRecord);

        // 更新响应权数
        suggestService.updateSuggestResult(Collections.singletonList(suggestReponse.getSuggestId()));
        return suggestReponse.getSuggestResponseId();
    }

    /**
     * 查询是否是业主
     *
     * @param certNumber
     * @param complexId
     * @return
     */
    public Boolean checkResponseIsOwner(String certNumber, Long complexId, String responserName) {

        AtomicReference<Boolean> flag = new AtomicReference<>(false);

        List<CtUserIdentityByConfirmUserIdNumberListVo> ownerHouseAuthenticationResponseDtoList = suggestService.getOwnerHouse(certNumber);

        ownerHouseAuthenticationResponseDtoList = CollectionUtils.isEmpty(ownerHouseAuthenticationResponseDtoList) ? new ArrayList<>() : ownerHouseAuthenticationResponseDtoList;
        // 过滤小区为当前小区

        ownerHouseAuthenticationResponseDtoList =
                ownerHouseAuthenticationResponseDtoList.stream()
                        .filter(item -> Objects.equals(complexId, Long.valueOf(item.getComplexId()))).collect(Collectors.toList());

        //防止同一个小区有相同的房屋
        Map<String, CtUserIdentityByConfirmUserIdNumberListVo> ownerHouseAuthenticationResponseMap = ownerHouseAuthenticationResponseDtoList.stream()
                .collect(Collectors.toMap(
                        item -> item.getComplexId(), item -> item
                        , (existingValue, newValue) -> existingValue));

        CtUserIdentityByConfirmUserIdNumberListVo ownerHouseAuthenticationResponseDto = ownerHouseAuthenticationResponseMap.get(String.valueOf(complexId));

        if (null != ownerHouseAuthenticationResponseDto) {
            Long userId = ownerHouseAuthenticationResponseDto.getUserId();
            JsonResult<CtUserVo> jsonResult = ctUserService.getByUserId(String.valueOf(userId));
            CtUserVo ctUserVo = jsonResult.getCheckedData();
            if (ObjectUtil.isNull(ctUserVo)) {
                throw new ServiceException("未查询到响应人账号信息");
            }
            if (!responserName.equals(ctUserVo.getRealName())) {
                throw new ServiceException("响应人名字和证件不一致！");
            }
            flag.set(true);
        }

        return flag.get();

    }

    /**
     * App倡议响应
     *
     * @param appSuggestResponseDto 倡议响应
     * @return 主键
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean appSuggestResponse(AppSuggestResponseDto appSuggestResponseDto) {

        UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
        log.info("当前登录用户信息：{}", userLoginInfo);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        if (CollUtil.isEmpty(extensions)) {
            return null;
        }
        String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
        if(StrUtil.isBlank(idNumber)){
            throw new ServiceException("获取当前登录用户证件信息失败!");
        }

        Long complexId = appSuggestResponseDto.getComplexId();
      //  Long houseId = suggestReponseDto.getHouseId();
        //判断是否已经响应过,判断最近一条数据是否为已响应且未撤回
        SuggestResponseRecord responseRecord = suggestResponseRecordService.getOne(new LambdaQueryWrapper<SuggestResponseRecord>()
                .eq(SuggestResponseRecord::getSuggestId, appSuggestResponseDto.getSuggestId())
                .eq(SuggestResponseRecord::getResponserIdNumber, idNumber)
                .orderByDesc(SuggestResponseRecord::getCreateTime)
                .last("limit 1"));
        if (appSuggestResponseDto.getSuggestResponseStatus().equals(DictConstant.SuggestResponseStatusType.RESPONSE)
                && ObjectUtil.isNotEmpty(responseRecord) && responseRecord.getSuggestResponseStatus().equals(DictConstant.SuggestResponseStatusType.RESPONSE)) {
            throw new ServiceException("你已经响应过该倡议！");
        }
        if (appSuggestResponseDto.getSuggestResponseStatus().equals(DictConstant.SuggestResponseStatusType.CANCEL)
                && ObjectUtil.isNotEmpty(responseRecord) && responseRecord.getSuggestResponseStatus().equals(DictConstant.SuggestResponseStatusType.CANCEL)) {
            throw new ServiceException("你已经撤销过该倡议！");
        }

        List<CtUserIdentityByConfirmUserIdNumberListVo> responseByConfirmUserIdNumberList = suggestService.getOwnerHouse(idNumber);
        responseByConfirmUserIdNumberList = CollectionUtils.isEmpty(responseByConfirmUserIdNumberList) ? new ArrayList<>() : responseByConfirmUserIdNumberList;
        // 过滤小区为当前小区
        responseByConfirmUserIdNumberList =
                responseByConfirmUserIdNumberList.stream()
                        .filter(item -> Objects.equals(complexId, Long.valueOf(item.getComplexId()))).collect(Collectors.toList());

        //依据小区分组
        Map<String, List<CtUserIdentityByConfirmUserIdNumberListVo>> ownerHouseAuthenticationResponseMap =
                responseByConfirmUserIdNumberList.stream().collect(Collectors.groupingBy(CtUserIdentityByConfirmUserIdNumberListVo::getComplexId));

        List<CtUserIdentityByConfirmUserIdNumberListVo> ctUserIdentityByConfirmUserIdNumberList = ownerHouseAuthenticationResponseMap.get(String.valueOf(complexId));
        if (CollectionUtils.isEmpty(ctUserIdentityByConfirmUserIdNumberList)) {
            throw new ServiceException("响应人不是当前小区业主");
        }
        Long userId = ctUserIdentityByConfirmUserIdNumberList.get(0).getUserId();
        JsonResult<CtUserVo> jsonResult = ctUserService.getByUserId(String.valueOf(userId));
        CtUserVo ctUserVo = jsonResult.getCheckedData();
        if (ObjectUtil.isNull(ctUserVo)) {
            throw new ServiceException("未查询到响应人账号信息");
        }
        if (null == ctUserVo.getIdNumber()
                || null == ctUserVo.getIdType()) {
            throw new ServiceException("未获取到响应人证件号码");
        }

        //获取房屋信息
        List<Long> houseIdList = ctUserIdentityByConfirmUserIdNumberList.stream().map(CtUserIdentityByConfirmUserIdNumberListVo::getHouseId).filter(Objects::nonNull).collect(Collectors.toList());
        if(CollUtil.isEmpty(houseIdList)){
            throw new ServiceException("业主信息未查询到房屋信息");
        }

        JsonResult<List<HouseVo>> houseVoJsonResult = remoteHouseService.listByIds(houseIdList.toArray(new Long[houseIdList.size()]));
        List<HouseVo> houseVoList = houseVoJsonResult.getCheckedData();
        if (CollUtil.isEmpty(houseVoList)) {
            throw new ServiceException("未查询到房屋信息");
        }

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(complexId);
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complexDto = complexResult.getCheckedData();

        //获取响应信息
        List<SuggestResponse> suggestResponseList = list(new LambdaQueryWrapper<SuggestResponse>()
                .eq(SuggestResponse::getSuggestId, appSuggestResponseDto.getSuggestId())
                .in(SuggestResponse::getHouseId, houseIdList)
                .eq(SuggestResponse::getTheState, DataConstants.TheState.VALID));
        //转Map
        Map<Long, SuggestResponse> suggestResponseMap = suggestResponseList.stream().collect(Collectors.toMap(SuggestResponse::getHouseId, Function.identity(), (o1, o2)->o2));

        for (HouseVo houseVo : houseVoList) {
            SuggestResponse suggestResponse = suggestResponseMap.get(houseVo.getHouseId());
            if (ObjectUtil.isNotNull(suggestResponse)) {
                //更新响应信息
                suggestResponse.setResponserName(ctUserVo.getRealName());
                suggestResponse.setResponserIdType(ctUserVo.getIdType());
                suggestResponse.setResponserIdNumber(ctUserVo.getIdNumber());
                suggestResponse.setResponserPhone(ctUserVo.getPhone());
                suggestResponse.setReponseTime(new Date());
                suggestResponse.setReponseSource(DictConstant.SuggestSourceType.ONLINE);
                suggestResponse.setVerifyType(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM);
                suggestResponse.setVerifyFileUrl(StrUtil.EMPTY);
                suggestResponse.setSuggestResponseStatus(appSuggestResponseDto.getSuggestResponseStatus());

            } else {
                suggestResponse = new SuggestResponse();
                suggestResponse.setSuggestId(appSuggestResponseDto.getSuggestId());
                suggestResponse.setSuggestResponseStatus(appSuggestResponseDto.getSuggestResponseStatus());
                suggestResponse.setComplexId(complexDto.getComplexId());
                suggestResponse.setComplexCode(complexDto.getComplexCode());
                suggestResponse.setComplexName(complexDto.getComplexName());
                suggestResponse.setResponserName(ctUserVo.getRealName());
                suggestResponse.setResponserIdType(ctUserVo.getIdType());
                suggestResponse.setResponserIdNumber(ctUserVo.getIdNumber());
                suggestResponse.setResponserPhone(ctUserVo.getPhone());
                //suggestReponse.setResponserHouse();
                suggestResponse.setReponseTime(new Date());
                suggestResponse.setReponseSource(DictConstant.SuggestSourceType.ONLINE);
                suggestResponse.setBuildingId(houseVo.getBuildingId());
                suggestResponse.setBuildingNo(houseVo.getBuildingNo());
                suggestResponse.setUnitId(houseVo.getUnitId());
                suggestResponse.setUnitName(houseVo.getUnitName());
                // suggestReponse.setUnitCode();
                suggestResponse.setHouseId(houseVo.getHouseId());
                suggestResponse.setHouseNo(houseVo.getHouseNo());
                suggestResponse.setHouseCode(houseVo.getHouseCode());
                suggestResponse.setPurpose(houseVo.getPurpose());
                suggestResponse.setPosition(houseVo.getPosition());
                suggestResponse.setActualarea(houseVo.getActualFloorArea());
                suggestResponse.setVerifyType(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM);
                //suggestReponse.setVerifyFileUrl();
                suggestResponse.setDeptId(complexDto.getDeptId());
            }
            if(suggestResponse.getSuggestResponseStatus().equals(DictConstant.SuggestResponseStatusType.CANCEL)){
                suggestResponse.setRevocationUser(ctUserVo.getRealName());
                suggestResponse.setRevocationTime(new Date());
                suggestResponse.setRevocationReason(appSuggestResponseDto.getRevocationReason());
            }
            //新增或更新
            saveOrUpdate(suggestResponse);

            //生成响应记录
            SuggestResponseRecord suggestResponseRecord = new SuggestResponseRecord();
            suggestResponseRecord.setSuggestResponseId(suggestResponse.getSuggestResponseId());
            suggestResponseRecord.setSuggestId(suggestResponse.getSuggestId());
            suggestResponseRecord.setComplexId(houseVo.getComplexId());
            //suggestResponseRecord.setPlayerId();
            suggestResponseRecord.setResponserName(ctUserVo.getRealName());
            suggestResponseRecord.setResponserIdType(ctUserVo.getIdType());
            suggestResponseRecord.setResponserIdNumber(ctUserVo.getIdNumber());
            suggestResponseRecord.setResponserPhone(ctUserVo.getPhone());
            suggestResponseRecord.setSuggestResponseStatus(appSuggestResponseDto.getSuggestResponseStatus());
            suggestResponseRecord.setVerifyType(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM);
            suggestResponseRecord.setVerifyFileUrl(StrUtil.EMPTY);
            suggestResponseRecord.setReponseSource(DictConstant.SuggestSourceType.ONLINE);
            suggestResponseRecord.setDeptId(suggestResponse.getDeptId());
            suggestResponseRecordService.save(suggestResponseRecord);
        }

        // 更新响应权数
        suggestService.updateSuggestResult(Collections.singletonList(appSuggestResponseDto.getSuggestId()));
        return true;
    }

    /**
     * 删除倡议响应
     *
     * @param suggestResponseIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> suggestResponseIds) {
        //获取响应信息
        List<SuggestResponse> suggestReponseList = listByIds(suggestResponseIds);
        if(CollUtil.isEmpty(suggestReponseList)){
            throw new ServiceException("未找到倡议响应信息");
        }

        // 撤销响应权数
       // suggestResponseIds.forEach(i -> weightRangeService.cancelWeight(i));
        removeBatchByIds(suggestResponseIds);

        // 更新响应权数
        List<Long> suggestIdList = suggestReponseList.stream().map(SuggestResponse::getSuggestId).distinct().collect(Collectors.toList());
        suggestService.updateSuggestResult(suggestIdList);

        return true;
    }

    private SuggestResponseVo tSuggestReponse2Vo(SuggestResponse suggestReponse) {
        SuggestResponseVo suggestReponseVo = new SuggestResponseVo();
        BeanUtil.copyProperties(suggestReponse, suggestReponseVo);
        if (null != suggestReponse) {
            Suggest suggest = suggestService.getById(suggestReponse.getSuggestId());
            suggestReponseVo.setSuggestTopicName(suggest.getSuggestTopicName());
            suggestReponseVo.setSuggestStartDate(suggest.getSuggestStartDate());
            suggestReponseVo.setSuggestEndDate(suggest.getSuggestEndDate());
            suggestReponseVo.setInitiatorHouse(suggest.getInitiatorHouse());
            suggestReponseVo.setFileUrl(suggest.getFileUrl());
        }
        return suggestReponseVo;
    }

    /**
     * 撤回倡议响应
     *
     * @param suggestReponseDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public int cancelSuggestResponse(SuggestResponseDto suggestReponseDto) {
        //获取响应信息
        SuggestResponse suggestResponse = getById(suggestReponseDto.getSuggestResponseId());
        if(ObjectUtil.isEmpty(suggestResponse)){
            throw new ServiceException("未找到倡议响应信息");
        }

        suggestReponseDto.setRevocationTime(DateUtils.getNowDate());
        suggestReponseDto.setSuggestResponseStatus(DictConstant.SuggestResponseStatusType.CANCEL);
        if (StringUtils.isNotBlank(suggestReponseDto.getRevocationReasonDesc())) {
            suggestReponseDto.setRevocationReason(suggestReponseDto.getRevocationReasonDesc());
        }

        int i = suggestResponseMapper.cancelTSuggestResponse(suggestReponseDto);
        // 撤销响应权数
        //weightRangeService.cancelWeight(suggestReponseDto.getSuggestResponseId());
        // 更新响应权数
        suggestService.updateSuggestResult(Collections.singletonList(suggestResponse.getSuggestId()));
        return i;
    }
}
