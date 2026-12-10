package com.zhishu.autonomy.suggest.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.suggest.contant.DictConstant;
import com.zhishu.autonomy.suggest.domain.*;
import com.zhishu.autonomy.suggest.mapper.SuggestMapper;
import com.zhishu.autonomy.suggest.service.SuggestService;
import com.zhishu.autonomy.suggest.statistics.SuggestStatisticsService;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import com.zhishu.autonomy.suggestResponse.service.SuggestResponseService;
import com.zhishu.autonomy.suggestResponseRecord.domain.SuggestResponseRecord;
import com.zhishu.autonomy.suggestResponseRecord.service.SuggestResponseRecordService;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopic;
import com.zhishu.autonomy.suggestTopic.domain.SuggestTopicVo;
import com.zhishu.autonomy.suggestTopic.service.SuggestTopicService;
import com.zhishu.autonomy.suggestWeightRange.service.SuggestWeightRangeService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.HttpStatus;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.common.datascope.annotation.DataScope;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.flowable.api.RemoteFlowDefinitionService;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.flowable.api.domain.dto.ApprovalInfoDto;
import com.zhishu.flowable.api.domain.dto.SubmitInfoDto;
import com.zhishu.flowable.api.domain.vo.ApprovalInfoVo;
import com.zhishu.flowable.api.domain.vo.SubmitInfoVo;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import com.zhishu.mybatis.domain.BaseDO;
import com.zhishu.mybatis.update.PreUpdateCheck;
import com.zhishu.property.api.complex.RemoteComplexService;
import com.zhishu.property.api.complex.domain.ComplexDto;
import com.zhishu.property.api.ctUserIdentity.RemoteCtUserIdentityService;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListRequestVo;
import com.zhishu.property.api.ctUserIdentity.domain.CtUserIdentityByConfirmUserIdNumberListVo;
import com.zhishu.property.api.house.RemoteHouseService;
import com.zhishu.property.api.house.domain.HouseVo;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeServiceDto;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import com.zhishu.security.api.ctUser.RemoteCtUserService;
import com.zhishu.security.api.ctUser.domain.CtUserVo;
import com.zhishu.system.api.dictData.RemoteDictService;
import com.zhishu.system.api.dictData.domain.SysDictData;
import com.zhishu.system.api.user.RemoteUserService;
import com.zhishu.system.api.user.domain.SysUser;
import com.zhishu.utils.code.CodeUtil;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.validator.HibernateValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 倡议Service业务层处理
 *
 * @author zhishu
 * @date 2023-08-11
 */
@Slf4j
@Service
public class SuggestServiceImpl
        extends ServiceImpl<SuggestMapper, Suggest> implements SuggestService {

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private SuggestTopicService suggestTopicService;

    @Autowired
    private SuggestResponseService suggestResponseService;
    @Autowired
    private SuggestWeightRangeService weightRangeService;

    @Autowired
    private SuggestMapper suggestMapper;

    @Autowired
    private RemoteDictService remoteDictService;

    @Autowired
    private RemoteHouseObligeeService remoteHouseObligeeService;

    @Autowired
    private RemoteHouseService remoteHouseService;
    @Autowired
    private RemoteCtUserIdentityService ctUserIdentityService;

    @Autowired
    private RemoteFlowDefinitionService flowDefinitionService;
    @Autowired
    private RemoteComplexService remoteComplexService;
    @Autowired
    private RemoteCtUserService ctUserService;
    @Autowired
    private SuggestStatisticsService suggestStatisticsService;
    @Autowired
    private SuggestResponseRecordService suggestResponseRecordService;
    @Autowired
    private RemoteUserService remoteUserService;

    /**
     * 查询倡议列表
     *
     * @param queryDto 倡议
     * @return 倡议列表
     */
    @Override
    public List<SuggestVo> list(SuggestQueryDto queryDto) {
        LambdaQueryWrapper<Suggest> queryWrapper = createWrapper(queryDto);
        List<Suggest> list = list(queryWrapper);
        return list.stream().map(this::suggest2Vo).collect(Collectors.toList());
    }

    /**
     * 获取倡议议题列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<SuggestAppVo> listByComplexIdAndStatus(AppSuggestQueryDto queryDto) {

        UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
        log.info("当前登录用户信息：{}", userLoginInfo);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        if (CollUtil.isEmpty(extensions)) {
            return new ArrayList<>();
        }
        String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
        if(StrUtil.isBlank(idNumber)){
            throw new ServiceException("获取当前登录用户证件信息失败!");
        }
       // String userName = extensions.get(UserExtensionName.REAL_NAME);

        if(ObjectUtil.isEmpty(queryDto.getComplexId())){
            throw new ServiceException("物业管理区域ID不能为空!");
        }

        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
        if ("0".equals(queryDto.getSuggestFlag())) {
            //我的倡议
            queryWrapper.eq(Suggest::getInitiatorIdNumber, idNumber);
        }else{
            //我的响应
            // 查询当前用户响应的倡议ID列表
            LambdaQueryWrapper<SuggestResponseRecord> responseQueryWrapper = new LambdaQueryWrapper<>();
            responseQueryWrapper.eq(SuggestResponseRecord::getResponserIdNumber, idNumber)
                    .eq(SuggestResponseRecord::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.RESPONSE)
                    //.in(SuggestResponse::getComplexId, complexIds) // 增加小区权限过滤
                    .eq(SuggestResponseRecord::getComplexId, queryDto.getComplexId())
                    .eq(SuggestResponseRecord::getTheState, DataConstants.TheState.VALID);
            List<SuggestResponseRecord> suggestResponseRecords = suggestResponseRecordService.list(responseQueryWrapper);
            if (CollectionUtils.isEmpty(suggestResponseRecords)) {
                // 如果没有响应记录，返回空列表
                return new ArrayList<>();
            }
            List<Long> suggestIds = suggestResponseRecords.stream()
                    .map(SuggestResponseRecord::getSuggestId)
                    .filter(Objects::nonNull)
                    .distinct()
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(suggestIds)) {
                return new ArrayList<>();
            }
            queryWrapper.in(Suggest::getSuggestId, suggestIds);
        }

        queryWrapper.eq(Suggest::getComplexId, queryDto.getComplexId())
                .orderByDesc(Suggest::getSuggestEndDate)
                .orderByDesc(Suggest::getSuggestStartDate)
                .orderByDesc(BaseDO::getCreateTime);

        List<Suggest> list = list(queryWrapper);
        if(CollUtil.isEmpty(list)){
            return new ArrayList<>();
        }

        //获取物业管理区域信息
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(queryDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complexDto = complexResult.getData();

        //转换实体
        List<SuggestAppVo> tSuggestVoAppList = list.stream().map(this::suggestAppVo).collect(Collectors.toList());
        for (SuggestAppVo suggestAppVo : tSuggestVoAppList) {
            suggestAppVo.setComplexPhoto(complexDto.getComplexPhoto());
        }

        //判断是否由我发起
        tSuggestVoAppList = this.suggestAppIsIssueByMeVo(tSuggestVoAppList, idNumber);
        //异步线程处理
        List<SuggestAppVo> finalTSuggestVoAppList = tSuggestVoAppList;

        tSuggestVoAppList.stream().forEach(suggestAppVo -> {
            switch (suggestAppVo.getSuggestStatus()) {
                case DictConstant.SuggestStatusType.UNAUDITED:
                    suggestAppVo.setSuggestAuditMaxDate(auditDateConfig(suggestAppVo.getCreateTime()));
                    break;
                case DictConstant.SuggestStatusType.RESPONSEING:
                    suggestAppVo.setSuggestResponseMaxDate(responseDateConfig(suggestAppVo.getSuggestStartDate()));
                    break;
                default:
                    break;
            }
        });

        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            this.updateResult(finalTSuggestVoAppList);
        });
        return tSuggestVoAppList;
    }

    @Override
    public List<SuggestAppVo> listSuggestTopic() {
        List<SuggestTopic> suggestTopics = suggestTopicService.list(
                new LambdaQueryWrapper<SuggestTopic>()
                        .eq(SuggestTopic::getIsEnable, DataConstants.WhetherStatus.YES)
                        .isNull(SuggestTopic::getSuggestTopicParentId)
        );

        return suggestTopics.stream().map(this::suggestTopicApp2Vo).collect(Collectors.toList());
    }

    @Override
    @GlobalTransactional
    public Boolean addAppSuggest(AppSuggestDto suggestDto) {
        if(StrUtil.isBlank(suggestDto.getInitiatorIdNumber())){
            UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
            log.info("当前登录用户信息：{}", userLoginInfo);
            Map<String, String> extensions = userLoginInfo.getExtensions();
            if (CollUtil.isEmpty(extensions)) {
                throw new ServiceException("获取当前登录用户信息失败!");
            }
            String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
            if(StrUtil.isBlank(idNumber)){
                throw new ServiceException("获取当前登录用户证件信息失败!");
            }
            suggestDto.setInitiatorIdNumber(idNumber);
        }
        List<AppSuggestTopicMatterDto> appSuggestTopicMatterList = suggestDto.getAppSuggestTopicMatterList();
        if(CollUtil.isEmpty(appSuggestTopicMatterList)){
            throw new ServiceException("倡议议题事项信息列表不能为空!");
        }

        //校验是否业主
        checkAppSuggestResponseIsOwner(suggestDto);

        List<Long> suggestTopicMatterIdList = appSuggestTopicMatterList.stream().map(AppSuggestTopicMatterDto::getSuggestTopicMatterId).collect(Collectors.toList());
        //校验新增限制条件
        checkSaveCondition(suggestTopicMatterIdList, suggestDto.getComplexId());

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(suggestDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        ComplexDto complexDto = complexResult.getData();
        //获取房屋信息
        JsonResult<HouseVo> houseVoJsonResult = remoteHouseService.getById(suggestDto.getHouseId());
        HouseVo houseVo = houseVoJsonResult.getCheckedData();
        if(ObjectUtil.isEmpty(houseVo)){
            throw new ServiceException("未找到房屋信息!");
        }

        List<Suggest> suggestList = new ArrayList<>();
        for (AppSuggestTopicMatterDto appSuggestTopicMatterDto : appSuggestTopicMatterList) {
            Suggest suggest = new Suggest();
            suggest.setDeptId(complexDto.getDeptId());
            suggest.setSuggestTopicId(appSuggestTopicMatterDto.getSuggestTopicId());
            suggest.setComplexId(complexDto.getComplexId());
            suggest.setComplexCode(complexDto.getComplexCode());
            suggest.setComplexName(complexDto.getComplexName());
            suggest.setInitiatorName(suggestDto.getInitiatorName());
            suggest.setInitiatorIdType(suggestDto.getInitiatorIdType());
            suggest.setInitiatorIdNumber(suggestDto.getInitiatorIdNumber());
            suggest.setInitiatorPhone(suggestDto.getInitiatorPhone());
            //suggest.setInitiatorHouse();
            suggest.setHouseId(suggestDto.getHouseId());
            suggest.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
            suggest.setSuggestTopicInitTime(new Date());
            suggest.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
            suggest.setSuggestStatus(DictConstant.SuggestStatusType.UNSUBMIT);
            suggest.setCreateTime(new Date());
            suggest.setCreateUser(SecurityUtils.getUserLoginInfo().getUserName());
            suggest.setSuggestSourceType(DictConstant.SuggestSourceType.ONLINE);

            suggest.setDeptId(complexDto.getDeptId());
            suggest.setSuggestStartDate(DateUtils.getNowDate());
            suggest.setSuggestEndDate(dateConfig(DateUtils.getNowDate()));
            suggest.setSuggestDay((int) getSuggestApprvalNum());
            suggest.setSuggestTopicName(appSuggestTopicMatterDto.getSuggestTopicName());
            suggest.setSuggestDescription(appSuggestTopicMatterDto.getSuggestDescription());
            suggest.setFileUrl(appSuggestTopicMatterDto.getFileUrl());
            suggest.setSuggestTopicMatterId(appSuggestTopicMatterDto.getSuggestTopicMatterId());
            suggest.setSuggestTopicMatterName(appSuggestTopicMatterDto.getSuggestTopicMatterName());
            suggest.setRegionCode(complexDto.getRegion());
            suggest.setSubdistrictCode(complexDto.getSubdistrict());
            suggest.setCommunityCode(complexDto.getCommunity());
            suggest.setBuildingId(houseVo.getBuildingId());
            suggest.setBuildingNo(houseVo.getBuildingNo());
            suggest.setUnitId(houseVo.getUnitId());
            suggest.setUnitName(houseVo.getUnitName());
            //suggest.setUnitCode();
            suggest.setHouseNo(houseVo.getHouseNo());
            suggest.setHouseCode(houseVo.getHouseCode());
            suggest.setPurpose(houseVo.getPurpose());
            suggest.setPosition(houseVo.getPosition());
            suggest.setActualarea(houseVo.getActualFloorArea());
            suggest.setVerifyType(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM);
            //suggest.setVerifyFileUrl();
            suggestList.add(suggest);
        }
        //批量保存
        saveBatch(suggestList);

        //发起提交
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_BUSCODE_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为121312312
        String busCode = StringUtils.isBlank(deptCheckedData) ? "121312312" : deptCheckedData;
        for (Suggest suggest : suggestList) {
            SubmitInfoDto submitInfoDto = new SubmitInfoDto();
            submitInfoDto.setId(suggest.getSuggestId());
            submitInfoDto.setDeptId(suggest.getDeptId());
            submitInfoDto.setBusCode(busCode);
            submitInfoDto.setPath("/autonomy/ownersuggest/suggest/"+suggest.getSuggestId()+"?formMode=view");
            submit(submitInfoDto);
        }
        return true;
    }

    @Override
    public HasRespondInfo hasResponded(Long suggestId) {
        HasRespondInfo hasRespondInfo = new HasRespondInfo();

        UserLoginInfo userLoginInfo = SecurityUtils.getUserLoginInfo();
        log.info("当前登录用户信息：{}", userLoginInfo);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        if (CollUtil.isEmpty(extensions)) {
            throw new ServiceException("获取当前登录用户信息失败!");
        }
        String idNumber = extensions.get(UserExtensionName.ID_NUMBER);
        if(StrUtil.isBlank(idNumber)){
            throw new ServiceException("获取当前登录用户证件信息失败!");
        }

        //获取倡议信息
        Suggest suggest = suggestMapper.selectById(suggestId);
        if (ObjectUtil.isEmpty(suggest)) {
            throw new ServiceException("未找到倡议信息!");
        }

        //获取响应记录信息
        LambdaQueryWrapper<SuggestResponseRecord> responseQueryWrapper = new LambdaQueryWrapper<>();
        responseQueryWrapper.eq(SuggestResponseRecord::getResponserIdNumber, idNumber)
                .eq(SuggestResponseRecord::getSuggestId, suggest.getSuggestId())
                .eq(SuggestResponseRecord::getComplexId, suggest.getComplexId())
                .eq(SuggestResponseRecord::getTheState, DataConstants.TheState.VALID)
                .orderByDesc(SuggestResponseRecord::getCreateTime).last("limit 1");
        SuggestResponseRecord suggestResponseRecord = suggestResponseRecordService.getOne(responseQueryWrapper);
        if(ObjectUtil.isEmpty(suggestResponseRecord)){
            hasRespondInfo.setSuggestResponseStatus(DictConstant.SuggestResponseStatusType.UNRESPONSE);
        }else {
            hasRespondInfo.setSuggestResponseStatus(suggestResponseRecord.getSuggestResponseStatus());
            hasRespondInfo.setResponseTime(suggestResponseRecord.getCreateTime());
        }

        return hasRespondInfo;
    }

    private Long checkAppSuggestResponseIsOwner(AppSuggestDto suggestDto) {
        String certNumber = suggestDto.getInitiatorIdNumber();
        Long complexId = suggestDto.getComplexId();
        Long houseId = suggestDto.getHouseId();

        List<CtUserIdentityByConfirmUserIdNumberListVo> responseByConfirmUserIdNumberList = getOwnerHouse(certNumber);
        // 过滤小区为当前小区
        responseByConfirmUserIdNumberList = responseByConfirmUserIdNumberList.stream()
                .filter(item -> complexId.equals(item.getComplexId()) == false)
                .collect(Collectors.toList());
        //防止同一个小区有相同的房屋
        Map<String, CtUserIdentityByConfirmUserIdNumberListVo> ownerHouseAuthenticationResponseMap = responseByConfirmUserIdNumberList.stream()
                .collect(Collectors.toMap(
                        item -> item.getComplexId() + "-" + item.getHouseId()
                        , item -> item));

        CtUserIdentityByConfirmUserIdNumberListVo responseByConfirmUserIdNumber = ownerHouseAuthenticationResponseMap.get(String.valueOf(complexId) + "-" + houseId);
        if (null == responseByConfirmUserIdNumber) {
            throw new ServiceException("响应人不是当前小区业主");
        }

        Long userId = responseByConfirmUserIdNumber.getUserId();
        JsonResult<CtUserVo> jsonResult = ctUserService.getByUserId(String.valueOf(userId));
        CtUserVo ctUserVo = jsonResult.getCheckedData();
        if (ObjectUtil.isNull(ctUserVo)) {
            throw new ServiceException("未查询到响应人账号信息");
        }
        if (null == ctUserVo.getIdNumber()
                || null == ctUserVo.getIdType()) {
            throw new ServiceException("未获取到响应人证件号码");
        }
        return complexId;
    }

    private void checkSaveCondition(List<Long> suggestTopicMatterIdList, Long complexId) {
        LambdaQueryWrapper<Suggest> querySuggestWrapper = new LambdaQueryWrapper<>();
        //同一个小区是否存在已经发起的倡议,如果存在倡议默认不保存
        querySuggestWrapper.in(Suggest::getSuggestTopicMatterId, suggestTopicMatterIdList);
        querySuggestWrapper.eq(Suggest::getComplexId, complexId);
        querySuggestWrapper.in(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.RESPONSEING
                        , DictConstant.SuggestStatusType.UNSUBMIT
                        , DictConstant.SuggestStatusType.UNAUDITED
                        , DictConstant.SuggestStatusType.SUCCESS
                )
                .orderByDesc(BaseDO::getCreateTime);
        List<Suggest> suggests = list(querySuggestWrapper);
        //转Map
        Map<Long, List<Suggest>> suggestMap = suggests.stream().collect(Collectors.groupingBy(Suggest::getSuggestTopicMatterId));

        for (Long suggestTopicMatterId : suggestTopicMatterIdList) {
            List<Suggest> suggestList = suggestMap.get(suggestTopicMatterId);
            if (CollUtil.isEmpty(suggestList)) {
                continue;
            }

            //按创建时间排序后取第一个
            Suggest suggest = suggestList.stream()
                    .sorted(Comparator.comparing(BaseDO::getCreateTime).reversed())
                    .findFirst()
                    .orElse(null);
            if (suggest == null) {
                continue;
            }

            switch (suggest.getSuggestStatus()) {
                /**
                 * 是否存在已经发起的响应
                 *
                 * 0 不存在已发起的倡议
                 * 1 同小区有此分项的倡议正在响应中，提示“已经有业主发起了该倡议项，您可以响应该议题”，且可直接去响应，点击后进入此该倡议详情；
                 * 2 半年内已有人倡议成功，提示”此项半年内已通过倡议，请选择其他项“，半年是从居委会审批通过后开始计算；
                 * 3 当此时有人已发起倡议，但倡议未有审核结果，提示“当前有人正常申请该倡议，待产出倡议审核结果后再试”；
                 * 4 若本人的进行中列表存在该分项审核失败或已撤回的倡议，提示“您进行中的列表中已存在该倡议，你可返回列表重新发起“
                 */
                case DictConstant.SuggestStatusType.RESPONSEING:
                    throw new ServiceException("事项:"+suggest.getSuggestTopicMatterName()+",已经有业主发起了该倡议事项，您可以响应该议题");

                case DictConstant.SuggestStatusType.UNSUBMIT:
                case DictConstant.SuggestStatusType.UNAUDITED:
                    throw new ServiceException("当前有人正常申请该倡议，待产出倡议审核结果后再试");

                case DictConstant.SuggestStatusType.SUCCESS:
                    // true 默认重制时分秒为 00:00：00
                    long day = DateUtils.betweenDay(suggest.getSuggestEndDate(), DateUtils.getNowDate(), true);
                    if (180 > day) {
                        throw new ServiceException("此项半年内已通过倡议，请选择其他项");
                    }
                    //超过半年，可以重新发起
                    //saveSuggest(tSuggest, responseByConfirmUserIdNumber, houseId, tSuggestAppSaveVo, suggestTopicId, item, ctUserVo);
                    break;
                default:
//                    if (item.getInitiatorIdNumber().equals(suggest.getInitiatorIdNumber())) {
//                        throw new ServiceException("您进行中的列表中已存在该倡议，你可返回列表重新发起");
//                    }
                    break;
            }
        }
    }

    /**
     * 分页查询倡议列表
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @param queryDto 倡议
     * @return 倡议列表
     */
    @Override
    @DataScope
    public IPage<SuggestListVo> page(Integer pageNum, Integer pageSize, SuggestQueryDto queryDto) {
        Page<Suggest> page = new Page<>(pageNum, pageSize);
        String keyword = queryDto.getKeyWord();
        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.and(StringUtils.isNotEmpty(keyword), q -> q.like(Suggest::getSuggestCode, keyword)
                .or()
                .like(Suggest::getSuggestTopicName, keyword)
                .or()
                .like(Suggest::getSuggestTopicMatterName, keyword)
                .or()
                .like(Suggest::getComplexName, keyword)
        );
        queryWrapper.like(StrUtil.isNotBlank(queryDto.getComplexName()), Suggest::getComplexName, queryDto.getComplexName());
        queryWrapper.eq(StrUtil.isNotBlank(queryDto.getSuggestStatus()), Suggest::getSuggestStatus, queryDto.getSuggestStatus());
        if (null != queryDto.getSuggestStartDate() && null != queryDto.getSuggestEndDate()) {
            queryWrapper.between(Suggest::getSuggestTopicInitTime, queryDto.getSuggestStartDate(), queryDto.getSuggestEndDate());
        }
        // 列表状态排序规则：待提交 > 审核中 > 响应中 > 已撤回 > 审核不通过 > 倡议成功 > 倡议失败
        // 使用CASE WHEN实现自定义排序，同状态下按创建时间降序
        queryWrapper.last("ORDER BY create_time DESC," +
                "CASE suggest_status " +
                "WHEN '" + DictConstant.SuggestStatusType.UNSUBMIT + "' THEN 0 " +
                "WHEN '" + DictConstant.SuggestStatusType.UNAUDITED + "' THEN 1 " +
                "WHEN '" + DictConstant.SuggestStatusType.RESPONSEING + "' THEN 2 " +
                "WHEN '" + DictConstant.SuggestStatusType.CANCEL + "' THEN 3 " +
                "WHEN '" + DictConstant.SuggestStatusType.AUDIT_FAILED + "' THEN 4 " +
                "WHEN '" + DictConstant.SuggestStatusType.SUCCESS + "' THEN 5 " +
                "WHEN '" + DictConstant.SuggestStatusType.FAILED + "' THEN 6 " +
                "ELSE 7 END ASC");
                
        page = page(page, queryWrapper);

        return page.convert(i -> BeanUtil.copyProperties(i, SuggestListVo.class));
    }

    @Override
    public List<CtUserIdentityByConfirmUserIdNumberListVo> getOwnerHouse(String certNumber) {
        CtUserIdentityByConfirmUserIdNumberListRequestVo requestVo = new CtUserIdentityByConfirmUserIdNumberListRequestVo();
        requestVo.setConfirmIdNumber(certNumber);
        requestVo.setIdentityStatus("2");//已认证的房屋
        requestVo.setIdentityType("1");//业主

        JsonResult<List<CtUserIdentityByConfirmUserIdNumberListVo>> jsonResult = ctUserIdentityService.listByConfirmUserIdNumber(requestVo);
        return jsonResult.getData();
    }

    /**
     * 获取倡议详细信息
     *
     * @param suggestId 主键
     * @return 倡议详细信息
     */
    @Override
    public SuggestVo getBySuggestId(Long suggestId) {
        if (suggestId == null) {
            return new SuggestVo();
        }
        Suggest suggest = baseMapper.selectById(suggestId);
        SuggestVo suggestVo = suggest2Vo(suggest);
        return suggestVo;
    }

    /**
     * 新增倡议
     *
     * @param suggestDto 倡议
     * @return 主键
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Long add(SuggestDto suggestDto) {

        //校验
        SuggestResponseIsOwnerDto suggestResponseIsOwnerDto = BeanUtil.copyProperties(suggestDto, SuggestResponseIsOwnerDto.class);
        checkSuggestResponseIsOwner(suggestResponseIsOwnerDto);

        //校验新增限制条件
        checkSaveCondition(Collections.singletonList(suggestDto.getSuggestTopicMatterId()), suggestDto.getComplexId());

        Suggest suggest = BeanUtil.copyProperties(suggestDto, Suggest.class);
        suggest.setBizState(FlowableConstants.BizState.PENDING_SUBMIT);
        suggest.setSuggestTopicInitTime(new Date());
        suggest.setApproveState(FlowableConstants.ApproveState.PENDING_APPROVAL);
        suggest.setSuggestStatus(DictConstant.SuggestStatusType.UNSUBMIT);
        suggest.setCreateTime(new Date());
        suggest.setCreateUser(SecurityUtils.getUserLoginInfo().getUserName());
        suggest.setSuggestSourceType(DictConstant.SuggestSourceType.OFFLINE);

        //查询物业小区
        JsonResult<ComplexDto> complexResult = remoteComplexService.getById(suggestDto.getComplexId());
        if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
            throw new ServiceException("小区不存在");
        }
        suggest.setDeptId(complexResult.getData().getDeptId());
        save(suggest);
        return suggest.getSuggestId();
    }


    public void checkSuggestResponseIsOwner(SuggestResponseIsOwnerDto responseIsOwnerDto) {
        //校验
        String verifyType = responseIsOwnerDto.getVerifyType();
        if(verifyType.equals(DictConstant.VerifyTypeType.MANUAL_VERIFY)){
            String verifyFileUrl = responseIsOwnerDto.getVerifyFileUrl();
            if(StrUtil.isBlank(verifyFileUrl)){
                throw new ServiceException("人工核验请上传核验附件!");
            }
        }
        if(verifyType.equals(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM)){
            String initiatorIdType = responseIsOwnerDto.getInitiatorIdType();
            if(StrUtil.isBlank(initiatorIdType)){
                throw new ServiceException("请选择证件类型!");
            }
            String initiatorIdNumber = responseIsOwnerDto.getInitiatorIdNumber();
            if(StrUtil.isBlank(initiatorIdNumber)){
                throw new ServiceException("请填写证件号码!");
            }
        }
        if(verifyType.equals(DictConstant.VerifyTypeType.AUTO_VERIFY_PROPERTY)){
            String identityMethod = responseIsOwnerDto.getIdentityMethod();
            if(StrUtil.isBlank(identityMethod)){
                throw new ServiceException("请选择产证类型!");
            }
            String paperCode = responseIsOwnerDto.getPaperCode();
            String paperYear = responseIsOwnerDto.getPaperYear();
            String paperNumber = responseIsOwnerDto.getPaperNumber();
            if(StrUtil.isBlank(paperCode) && StrUtil.isBlank(paperYear) && StrUtil.isBlank(paperNumber)){
                throw new ServiceException("请填写产证号!");
            }
        }

        //校验业主信息
        //自动核验-证件号
        if(verifyType.equals(DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM)){
            //1.先校验C端业主卡本地
            String certNumber = responseIsOwnerDto.getInitiatorIdNumber();
            String initiatorName = responseIsOwnerDto.getInitiatorName();
            Long complexId = responseIsOwnerDto.getComplexId();
            Long houseId = responseIsOwnerDto.getHouseId();
            boolean b = checkCtUserIdentityInfo(certNumber, complexId, houseId);

            //2.三方接口校验,暂时无

            //3.最后校验G端权利人信息
            if(!b){
                isHouseObligee(complexId, houseId, certNumber, initiatorName);
            }
        }
        //自动核验-产证
        if(verifyType.equals(DictConstant.VerifyTypeType.AUTO_VERIFY_PROPERTY)){
            //三方接口校验 目前没有
            throw new ServiceException("接口尚未完成对接，当前操作无法执行");
        }
    }

    private boolean checkCtUserIdentityInfo(String certNumber, Long complexId, Long houseId) {
        List<CtUserIdentityByConfirmUserIdNumberListVo> responseByConfirmUserIdNumberList = getOwnerHouse(certNumber);
        if(CollUtil.isEmpty(responseByConfirmUserIdNumberList)){
            return false;
        }
        // 过滤小区为当前小区
        responseByConfirmUserIdNumberList = responseByConfirmUserIdNumberList.stream()
                .filter(item -> complexId.equals(item.getComplexId()) == false)
                .collect(Collectors.toList());
        //防止同一个小区有相同的房屋
        Map<String, CtUserIdentityByConfirmUserIdNumberListVo> ownerHouseAuthenticationResponseMap = responseByConfirmUserIdNumberList.stream()
                .collect(Collectors.toMap(
                        item -> item.getComplexId() + "-" + item.getHouseId()
                        , item -> item));

        CtUserIdentityByConfirmUserIdNumberListVo responseByConfirmUserIdNumber = ownerHouseAuthenticationResponseMap.get(String.valueOf(complexId) + "-" + houseId);
        if (null == responseByConfirmUserIdNumber) {
            //响应人未绑定业主卡,直接出去
            return false;
            //throw new ServiceException("响应人不是当前小区业主");
        }

        Long userId = responseByConfirmUserIdNumber.getUserId();
        JsonResult<CtUserVo> jsonResult = ctUserService.getByUserId(String.valueOf(userId));
        CtUserVo ctUserVo = jsonResult.getCheckedData();
        if (ObjectUtil.isNull(ctUserVo)) {
            throw new ServiceException("未查询到响应人账号信息");
        }
        if (null == ctUserVo.getIdNumber()
                || null == ctUserVo.getIdType()) {
            throw new ServiceException("未获取到响应人证件号码");
        }

        return true;
    }

    private void isHouseObligee(Long complexId,Long houseId,String initiatorIdNumber,String initiatorName) {
;
        HouseObligeeServiceDto dto = new HouseObligeeServiceDto();
        dto.setCertNumber(initiatorIdNumber);
        dto.setRealName(initiatorName);
        JsonResult<List<HouseObligeeVo>> jsonResult = remoteHouseObligeeService.queryByCertNumber(dto);
        if (jsonResult.isError()) {
            throw new ServiceException("查询权利人失败");
        }
        List<HouseObligeeVo> obligeeVos = jsonResult.getData();
        if (obligeeVos == null || obligeeVos.isEmpty()) {
            throw new ServiceException("业主核验不通过！");
        }
        
        // 从权利人数据中提取房屋ID列表
        Long[] houseIds = obligeeVos
                .stream()
                .map(HouseObligeeVo::getHouseId)
                .filter(Objects::nonNull)
                .distinct()
                .toArray(Long[]::new);
        if (houseIds == null || houseIds.length == 0) {
            throw new ServiceException("业主核验不通过！");
        }
        
        // 校验传入的houseId是否在权利人的房屋列表中
        boolean isHouseOwner = Arrays.asList(houseIds).contains(houseId);
        if (!isHouseOwner) {
            throw new ServiceException("业主核验不通过！");
        }
        
        // 查询房屋详细信息，校验小区ID是否匹配
        JsonResult<List<HouseVo>> listJsonResult = remoteHouseService.listByIds(houseIds);
        List<HouseVo> houseVos = listJsonResult.getCheckedData();
        if (houseVos == null || houseVos.isEmpty()) {
            throw new ServiceException("业主核验不通过！");
        }
        
        // 校验传入的complexId是否在权利人的房屋所属小区中
        boolean match = houseVos.stream()
                .map(HouseVo::getComplexId)
                .filter(Objects::nonNull)
                .anyMatch(i -> i.compareTo(complexId) == 0);
        if (!match) {
            throw new ServiceException("业主核验不通过！");
        }
    }

    /**
     * 修改倡议
     *
     * @param suggestDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    @PreUpdateCheck
    public Boolean update(SuggestDto suggestDto) {

        //校验
        SuggestResponseIsOwnerDto suggestResponseIsOwnerDto = BeanUtil.copyProperties(suggestDto, SuggestResponseIsOwnerDto.class);
        checkSuggestResponseIsOwner(suggestResponseIsOwnerDto);

        Suggest suggest = BeanUtil.copyProperties(suggestDto, Suggest.class);
        Suggest oldData = baseMapper.selectById(suggestDto.getSuggestId());
        if (oldData != null && !oldData.getComplexId().equals(suggestDto.getComplexId())) {
            //查询物业小区
            JsonResult<ComplexDto> complexResult = remoteComplexService.getById(suggestDto.getComplexId());
            if (complexResult.isError() || ObjectUtil.isEmpty(complexResult.getData())) {
                throw new ServiceException("小区不存在");
            }
            suggest.setDeptId(complexResult.getData().getDeptId());
        }

        return updateById(suggest);
    }

    /**
     * 关闭倡议
     *
     * @param suggestCloseDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public int closeSuggest(SuggestCloseDto suggestCloseDto) {
        suggestCloseDto.setSuggestStatus(DictConstant.SuggestStatusType.FAILED);
        return suggestMapper.updateSuggestById(suggestCloseDto);
    }

    /**
     * 撤回倡议
     *
     * @param suggestCancelDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public int cancelSuggest(SuggestCancelDto suggestCancelDto) {
        //校验是否允许撤回
        //获取倡议信息
        Suggest suggest = baseMapper.selectById(suggestCancelDto.getSuggestId());
        if (!DictConstant.SuggestStatusType.UNAUDITED.equals(suggest.getSuggestStatus()) && !DictConstant.SuggestStatusType.RESPONSEING.equals(suggest.getSuggestStatus())) {
            throw new ServiceException("当前状态不允许撤回!");
        }

        //判断是否24小时之内创建的倡议，否则不允许撤销
        Date suggestTopicInitTime = suggest.getSuggestTopicInitTime();
        if (suggestTopicInitTime != null) {
            long diffMillis = System.currentTimeMillis() - suggestTopicInitTime.getTime();
            long hours = diffMillis / (1000 * 60 * 60);
            if (hours >= 24) {
                throw new ServiceException("倡议创建已超过24小时，不允许撤回!");
            }
        }

        //核验类型为0(自动核验-证件号)时,才校验是否存在非自己的响应人
        if (DictConstant.VerifyTypeType.AUTO_VERIFY_ID_NUM.equals(suggest.getVerifyType())) {
            //获取响应信息
            List<SuggestResponse> suggestResponseList = suggestResponseService.list(new LambdaQueryWrapper<>(SuggestResponse.class)
                    .eq(SuggestResponse::getTheState, DataConstants.TheState.VALID)
                    .eq(SuggestResponse::getSuggestId, suggestCancelDto.getSuggestId()));
            boolean b = suggestResponseList != null && suggestResponseList.stream().anyMatch(i -> !i.getResponserIdNumber().equals(suggest.getInitiatorIdNumber()));
            if (b) {
                throw new ServiceException("存在发起人以外的响应人数据,不允许撤回!");
            }
        }

        //判断是否超过响应截止日期不允许撤回
        Date responseDate = responseDateConfig(suggest.getSuggestStartDate());
        if (DateUtils.getNowDate().compareTo(responseDate) > 0) {
            throw new ServiceException("超过响应截止日期不允许撤回!");
        }

        //判断是否在审核中，在审核中需调用审批流接口关闭审批流
        cancelFlowable(suggest);

        suggestCancelDto.setSuggestStatus(DictConstant.SuggestStatusType.CANCEL);
        suggestCancelDto.setRevocationTime(new Date());
        if (StringUtils.isNotBlank(suggestCancelDto.getRevocationReasonDesc())) {
            suggestCancelDto.setRevocationReason(suggestCancelDto.getRevocationReasonDesc());
        }
        return suggestMapper.cancelTSuggest(suggestCancelDto);
    }

    /**
     * 一键撤回倡议
     *
     * @param suggestCancelDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean oneKeyCancelSuggest(SuggestCancelDto suggestCancelDto) {
        //获取倡议信息
        Suggest suggest = baseMapper.selectById(suggestCancelDto.getSuggestId());
        if(ObjectUtil.isEmpty(suggest)){
            throw new ServiceException("未找到倡议信息!");
        }

        //判断是否在审核中，在审核中需调用审批流接口关闭审批流
        cancelFlowable(suggest);

        LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Suggest::getSuggestId, suggest.getSuggestId())
                .set(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.CANCEL)
                .set(Suggest::getBizState, FlowableConstants.BizState.PENDING_SUBMIT)
                .set(Suggest::getApproveState, FlowableConstants.ApproveState.PENDING_APPROVAL)
                .set(Suggest::getRevocationUser,SecurityUtils.getUserLoginInfo().getUserName())
                .set(Suggest::getRevocationTime, new Date())
                .set(StrUtil.isNotBlank(suggestCancelDto.getRevocationReason()),Suggest::getRevocationReason, suggestCancelDto.getRevocationReason())
                .set(Suggest::getTheState, DataConstants.TheState.DELETED);
        return update(updateWrapper);
    }

    private void cancelFlowable(Suggest suggest) {
        if(DictConstant.SuggestStatusType.UNAUDITED.equals(suggest.getSuggestStatus())){
            // 构建撤回审批流参数
            ApprovalInfoDto approvalInfoDto = new ApprovalInfoDto();
            approvalInfoDto.setDataId(suggest.getSuggestId());
            //字典获取部门ID
            SysDictData sysDictData = new SysDictData();
            sysDictData.setDictType(DictConstant.SUGGEST_BUSCODE_DICT_TYPE);
            String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
            //默认为121312312
            String busCode = StringUtils.isBlank(deptCheckedData) ? "121312312" : deptCheckedData;
            approvalInfoDto.setBusCode(busCode); // 倡议业务编码
            approvalInfoDto.setApproveResults(FlowableConstants.ApprovalResults.WITHDRAW); // 撤回操作
            approvalInfoDto.setApproveMessage("一键撤回倡议");

            // 调用flowable审批流撤回接口
            JsonResult<ApprovalInfoVo> approvalResult = flowDefinitionService.approval(approvalInfoDto, SecurityConstants.INNER);
            if (approvalResult.isError()) {
                throw new ServiceException("撤回审批流失败：" + approvalResult.getMsg());
            }
        }
    }

    /**
     * 重新发起倡议
     *
     * @param suggestDto 倡议
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public SuggestRestartVo reissueSuggest(SuggestDto suggestDto) {
        SuggestRestartVo suggestRestartVo = new SuggestRestartVo();

        if (null == suggestDto.getSuggestId()) {
            return suggestRestartVo;
        }

//        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
//        Suggest tSuggest = new Suggest();
//        tSuggest.setSuggestStatus(DictConstant.SuggestStatusType.UNAUDITED);
//        queryWrapper.eq(ObjectUtil.isNotNull(suggestDto.getSuggestId()),Suggest::getSuggestId,suggestDto)
//                .setEntity(tSuggest);

        Suggest suggest = baseMapper.selectById(suggestDto.getSuggestId());
        suggestRestartVo.setSuggestId(suggestDto.getSuggestId());
        suggestRestartVo.setComplexId(suggest.getComplexId());
        suggestRestartVo.setComplexName(suggest.getComplexName());
        suggestRestartVo.setHouseId(suggest.getHouseId());
        suggestRestartVo.setFileUrl(suggest.getFileUrl());
        suggestRestartVo.setSuggestDescription(suggest.getSuggestDescription());
        //有父级id为空
        SuggestTopic suggestTopicChild = suggestTopicService.getBaseMapper().selectById(suggest.getSuggestTopicId());
        if (null == suggestTopicChild.getSuggestTopicParentId()) {
            suggestRestartVo.setSuggestTopicId(suggestTopicChild.getSuggestTopicId());
            suggestRestartVo.setSuggestTopicName(suggestTopicChild.getSuggestTopicName());
//            List<SuggestTopic> tSuggestTopicList = suggestTopicService.list(new LambdaUpdateWrapper<SuggestTopic>()
//                    .eq(SuggestTopic:: getSuggestTopicParentId ,suggestTopicChild.getSuggestTopicId())
//                    .orderByDesc(SuggestTopic:: getCreateTime));
//            if(!CollectionUtils.isEmpty(tSuggestTopicList)){
//                SuggestTopic tSuggestTopicC = tSuggestTopicList.get(0);
//                suggestRestartVo.setSuggestTopicName(tSuggestTopicC.getSuggestTopicName());
//                suggestRestartVo.setSuggestTopicId(tSuggestTopicC.getSuggestTopicId());
//            }
        } else {
            suggestRestartVo.setSuggestTopicName(suggestTopicChild.getSuggestTopicName());
            suggestRestartVo.setSuggestTopicId(suggestTopicChild.getSuggestTopicId());
            SuggestTopic suggestTopicParent = suggestTopicService.getBaseMapper().selectById(suggestTopicChild.getSuggestTopicParentId());
            suggestRestartVo.setSuggestTopicParentId(suggestTopicParent.getSuggestTopicId());
            suggestRestartVo.setSuggestTopicParentName(suggestTopicParent.getSuggestTopicName());
        }
        return suggestRestartVo;

    }

    @Override
    public void updateSuggestResult(List<Long> suggestIds) {
        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
        // 进行中的状态  3响应中 5倡议成功
        queryWrapper.in(Suggest::getSuggestStatus,
                DictConstant.SuggestStatusType.SUCCESS,
                DictConstant.SuggestStatusType.RESPONSEING);
        queryWrapper.in(!CollectionUtils.isEmpty(suggestIds), Suggest::getSuggestId, suggestIds);
        List<Suggest> list = list(queryWrapper);

        List<SuggestAppVo> tSuggestVoAppList = list.stream().map(tSuggest -> {
            SuggestAppVo tSuggestVo = new SuggestAppVo();
            BeanUtil.copyProperties(tSuggest, tSuggestVo);
            return tSuggestVo;
        }).collect(Collectors.toList());

        //异步线程处理
        List<SuggestAppVo> finalTSuggestVoAppList = tSuggestVoAppList;
//        tSuggestVoAppList.stream().forEach(suggestAppVo -> {
//            switch (suggestAppVo.getSuggestStatus()) {
//                case DictConstant.SuggestStatusType.UNAUDITED:
//                    suggestAppVo.setSuggestAuditMaxDate(auditDateConfig(suggestAppVo.getCreateTime()));
//                    break;
//                case DictConstant.SuggestStatusType.RESPONSEING:
//                    suggestAppVo.setSuggestResponseMaxDate(responseDateConfig(suggestAppVo.getSuggestStartDate()));
//                    break;
//                default:
//                    break;
//            }
//        });
        //异步执行
        CompletableFuture.runAsync(() -> {
            this.updateResult(finalTSuggestVoAppList);
        });

    }

    /**
     * 删除倡议
     *
     * @param suggestIds 主键列表
     * @return true:成功；false:失败
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public Boolean deleteByIds(List<Long> suggestIds) {
        List<Suggest> suggestList = listByIds(suggestIds);
        boolean allMatch = suggestList.stream()
                .allMatch(i -> FlowableConstants.BizState.FINISHED.equals(i.getBizState()) && !DictConstant.SuggestStatusType.CANCEL.equals(i.getSuggestStatus()));
        if (allMatch) {
            throw new ServiceException("已提交或已备案的单据不允许删除");
        }
        return removeBatchByIds(suggestIds);
    }

    /**
     * 提交备案申请
     *
     * @param dto 提交参数
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void submit(SubmitInfoDto dto) {
        Long suggestId = dto.getId();
        if (suggestId == null) {
            throw new ServiceException("单据不存在");
        }
        Suggest suggest = baseMapper.selectById(suggestId);
        // 校验单据
        checkSubmit(suggest);

        if (!FlowableConstants.BizState.PENDING_SUBMIT.equals(suggest.getBizState())) {
            throw new ServiceException("单据已提交或已备案，无法提交！");
        }

        SubmitInfoDto submitInfoDto = new SubmitInfoDto();
        BeanUtil.copyProperties(dto, submitInfoDto);
        submitInfoDto.setDeptId(dto.getDeptId());

        //submitInfoDto.setDeptId(suggest.getDeptId());
        if (null == submitInfoDto.getDeptId()) {
            Long deptId = SecurityUtils.getUserLoginInfo().getDeptId();
            submitInfoDto.setDeptId(deptId);
        }
        String submitTittle = "倡议名称：" + suggest.getSuggestTopicName();
        submitInfoDto.setSubmitTittle(submitTittle);

//        // 添加流程启动参数
//        Map<String, Object> params = new HashMap<>();
//        // 设置审批单位用户为审批人
//        JsonResult<List<SysUser>> jsonResult = remoteUserService.getByDeptId(suggest.getDeptId());
//        List<SysUser> checkedData = jsonResult.getCheckedData();
//        if (CollUtil.isEmpty(checkedData)) {
//            throw new ServiceException("未查到审批单位用户信息");
//        }
//        List<Long> userList = checkedData.stream().map(SysUser::getUserId).collect(Collectors.toList());
//        params.put("approval", userList);
//        submitInfoDto.setVariables(params);

        // 启动审批流
        JsonResult<SubmitInfoVo> submitResult = flowDefinitionService
                .startProcessInstance(submitInfoDto, SecurityConstants.FROM_SOURCE);
        SubmitInfoVo submitInfoVo = submitResult.getCheckedData();

        if (submitInfoVo.getEndTime() != null) {
            // 终审通过业务处理(提交即备案)
            finish(suggest);
        } else {
            // 中间节点审批通过，只做状态修改
            LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Suggest::getSuggestId, suggest.getSuggestId())
                    .set(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.UNAUDITED)
                    .set(BaseApprovalDO::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                    .set(BaseApprovalDO::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
            update(updateWrapper);
        }
    }

    /**
     * 审批备案申请
     *
     * @param dto 审批参数
     */
    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void approval(ApprovalInfoDto dto) {
        Long suggestId = dto.getDataId();
        if (ObjectUtils.isEmpty(suggestId)) {
            throw new ServiceException("业务数据ID为空，请选择！");
        }
        Suggest suggest = baseMapper.selectById(suggestId);
        if (ObjectUtils.isEmpty(suggest)) {
            throw new ServiceException("单据不存在！");
        }
        if (FlowableConstants.BizState.FINISHED.equals(suggest.getBizState())) {
            throw new ServiceException("单据已审批！");
        }
        // 调用flowable审批流
        JsonResult<ApprovalInfoVo> approvalResult = flowDefinitionService.approval(dto, SecurityConstants.FROM_SOURCE);
        if (HttpStatus.SUCCESS != approvalResult.getCode()) {
            throw new ServiceException(approvalResult.getMsg());
        }
        ApprovalInfoVo approvalInfoVo = approvalResult.getCheckedData();

        if (FlowableConstants.ApprovalResults.NORMAL.equals(dto.getApproveResults())) {
            // 通过
            if (approvalInfoVo.getEndTime() != null) {
                // 终审
                finish(suggest);
            } else {
                // 中间节点审批通过，只做状态修改
                LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(Suggest::getSuggestId, suggest.getSuggestId())
                        .set(BaseApprovalDO::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                        .set(BaseApprovalDO::getApproveState, FlowableConstants.ApproveState.IN_APPROVAL);
                update(updateWrapper);
            }
        } else {
            // 中间节点审批，只做状态修改
            LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Suggest::getSuggestId, suggest.getSuggestId());
            //驳回至起点,状态改为审核不通过
            if((approvalInfoVo.getApproveState().equals(FlowableConstants.ApproveState.REJECT) ||
                    approvalInfoVo.getApproveState().equals(FlowableConstants.ApproveState.REJECT_TO_INITIATOR))
                    && approvalInfoVo.getBizState().equals(FlowableConstants.BizState.PENDING_SUBMIT)){
                updateWrapper.set(BaseApprovalDO::getBizState, FlowableConstants.BizState.TERMINATION)
                        .set(BaseApprovalDO::getApproveState, approvalInfoVo.getApproveState())
                        .set(Suggest::getSuggestStatus,DictConstant.SuggestStatusType.AUDIT_FAILED);
            }else {
                updateWrapper.set(BaseApprovalDO::getBizState, approvalInfoVo.getBizState())
                        .set(BaseApprovalDO::getApproveState, approvalInfoVo.getApproveState());
            }
            update(updateWrapper);
        }
    }

    /**
     * 完成审批后，业务逻辑
     *
     * @param suggest
     */
    @Override
    public void finish(Suggest suggest) {
        // 生成倡议权数范围
        //weightRangeService.initSuggestWeightRanges(suggest);

        UserLoginInfo userWithNoCheck = SecurityUtils.getUserLoginInfoWithNoCheck();
        String userName = "system";
        if (userWithNoCheck != null) {
            userName = userWithNoCheck.getUserName();
        }

        SuggestStatisticsService.TotalWeightResult totalWeightResult = suggestStatisticsService.calculateTotalWeight(suggest.getComplexId());
        Long totalWeight = totalWeightResult != null && totalWeightResult.getTotalWeight() != null ? totalWeightResult.getTotalWeight() : 0L;
        BigDecimal totalArea = totalWeightResult != null && totalWeightResult.getTotalArea() != null ? totalWeightResult.getTotalArea() : BigDecimal.ZERO;
        Long totalHouse = totalWeightResult != null && totalWeightResult.getTotalHouse() != null ? totalWeightResult.getTotalHouse() : 0L;

        Long suggestId = suggest.getSuggestId();
        LambdaUpdateWrapper<Suggest> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Suggest::getSuggestId, suggestId)
                .set(BaseApprovalDO::getBizState, FlowableConstants.BizState.FINISHED)
                .set(BaseApprovalDO::getApproveState, FlowableConstants.ApproveState.FINISHED)
                .set(BaseApprovalDO::getRecordTime, DateUtils.getNowDate())
                .set(BaseApprovalDO::getRecordUser, userName)
//                .set(Suggest::getSuggestStartDate, DateUtils.getNowDate())//传入倡议开始时间时间
//                .set(Suggest::getSuggestEndDate, dateConfig(DateUtils.getNowDate()))//传入倡议结束时间
                .set(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.RESPONSEING)
                .set(Suggest::getSuggestCode, genApprovalNumber(suggest.getComplexCode()))//生成倡议编号
                .set(Suggest::getSuggestWeight,totalWeight)
                .set(Suggest::getSuggestArea,totalArea);
        update(updateWrapper);

        //自动生成默认响应
        SuggestResponse suggestResponse = new SuggestResponse(suggest);
        suggestResponse.setSuggestResponseStatus(DictConstant.SuggestResponseStatusType.RESPONSE);
        suggestResponse.setReponseTime(DateUtils.getNowDate());
        suggestResponseService.save(suggestResponse);

        //自动生成响应记录
        suggestResponseRecordService.save(new SuggestResponseRecord(suggest,suggestResponse));

        // 更新响应权数
        updateSuggestResult(Collections.singletonList(suggest.getSuggestId()));
    }

    /**
     * 倡议成功，权数占比必须大于20%
     *
     * @return
     */
    @Override
    public BigDecimal suggestSuccessConfig() {
        // 将第一个时间对象转换为毫秒数
        //字典获取
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_SUCCESS_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为20
        BigDecimal prop = StringUtils.isBlank(deptCheckedData) ? new BigDecimal("20") : new BigDecimal(deptCheckedData);
        return prop;
    }

    private SuggestVo suggest2Vo(Suggest suggest) {
        SuggestVo suggestVo = new SuggestVo();
        BeanUtil.copyProperties(suggest, suggestVo);
        Long suggestWeight = Optional.ofNullable(suggest.getSuggestWeight()).orElse(0L);
        if (suggestWeight > 0) {
            Long responseWeight = Optional.ofNullable(suggest.getResponseWeight()).orElse(0L) * 100;
            BigDecimal div = NumberUtil.div(responseWeight.toString(), suggestWeight.toString(), 2, RoundingMode.HALF_UP);
            suggestVo.setResponseWeightProportion(div);
        }
        suggestVo.setProportionThreshold(suggestSuccessConfig());
        if (StrUtil.isNotBlank(suggestVo.getInitiatorHouse())) {
            String[] split = suggestVo.getInitiatorHouse().split(" ");
            if (split.length > 2) {
                split[1] = "***";
                suggestVo.setInitiatorHouse(StrUtil.join(" ", split));
            }
        }
        return suggestVo;
    }

    private SuggestAppVo suggestAppVo(Suggest suggest) {
        SuggestAppVo tSuggestVo = new SuggestAppVo();
        BeanUtil.copyProperties(suggest, tSuggestVo);
        SuggestTopic suggestTopic = suggestTopicService.getBaseMapper().selectById(suggest.getSuggestTopicId());
        if (suggestTopic != null) {
            LambdaQueryWrapper<SuggestTopic> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(ObjectUtil.isNotNull(suggestTopic.getSuggestTopicId()), SuggestTopic::getSuggestTopicParentId, suggestTopic.getSuggestTopicId())
                    .orderByDesc(SuggestTopic::getCreateTime);
            List<SuggestTopic> suggestTopicList = suggestTopicService.list(queryWrapper);
            if (CollectionUtils.isEmpty(suggestTopicList)) {
                tSuggestVo.setSuggestTopicName(suggestTopic.getSuggestTopicName());
            } else {
                tSuggestVo.setSuggestTopicName(suggestTopicList.get(0).getSuggestTopicName());
            }
        }
        List<SuggestResponse> suggestReponses = suggestResponseService.list(
                new LambdaQueryWrapper<SuggestResponse>().eq(SuggestResponse::getSuggestId, suggest.getSuggestId())
                        .eq(SuggestResponse::getSuggestResponseStatus, DictConstant.SuggestResponseStatusType.RESPONSE));
        long responseHouse = CollectionUtils.isEmpty(suggestReponses) ? 0L : suggestReponses.size();
        tSuggestVo.setResponseHouse(responseHouse);
        return tSuggestVo;
    }

    private List<SuggestAppVo> suggestAppIsIssueByMeVo(List<SuggestAppVo> tSuggestVoAppList, String certNumber) {

        List<Long> suggestIdList = tSuggestVoAppList.stream().map(SuggestAppVo::getSuggestId).collect(Collectors.toList());
        List<SuggestResponseRecord> suggestResponseRecordList = suggestResponseRecordService.list(new LambdaQueryWrapper<SuggestResponseRecord>()
                .eq(SuggestResponseRecord::getResponserIdNumber, certNumber)
                .in(SuggestResponseRecord::getSuggestId, suggestIdList)
                .orderByDesc(SuggestResponseRecord::getCreateTime));
        //转Map
        Map<Long, List<SuggestResponseRecord>> suggestResponseRecordMap = suggestResponseRecordList.stream().collect(Collectors.groupingBy(SuggestResponseRecord::getSuggestId));
        tSuggestVoAppList.stream().forEach(item -> {
            if (certNumber.equals(item.getInitiatorIdNumber())) {

                /**
                 * 自己发起的倡议自己可以撤回
                 * 只有两种状态可以撤回 1.在审核状态为 0 1
                 * 2.审核通过，响应人数为0，可撤回
                 */
                item.setIsIssueByMe(DictConstant.SysYesNo.YES);
            } else {
                // 别人发起的倡议只能做响应，可以撤回响应，重新响应
                item.setIsIssueByMe(DictConstant.SysYesNo.NO);
            }

            List<SuggestResponseRecord> suggestResponseRecords = suggestResponseRecordMap.get(item.getSuggestId());
            if (!CollectionUtils.isEmpty(suggestResponseRecords)) {
                //排序
                suggestResponseRecords.sort(Comparator.comparing(SuggestResponseRecord::getCreateTime).reversed());
                item.setSuggestResponseId(suggestResponseRecords.get(0).getSuggestResponseId());
                item.setSuggestResponseStatus(suggestResponseRecords.get(0).getSuggestResponseStatus());
            }
        });
        return tSuggestVoAppList;
    }

    private SuggestAppVo suggestTopicApp2Vo(SuggestTopic suggestTopic) {
        SuggestAppVo suggestAppVo = new SuggestAppVo();
        BeanUtil.copyProperties(suggestTopic, suggestAppVo);
        //判断是否有子级
        LambdaQueryWrapper<SuggestTopic> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(ObjectUtil.isNotNull(suggestTopic.getSuggestTopicId()), SuggestTopic::getSuggestTopicParentId, suggestTopic.getSuggestTopicId());
        List<SuggestTopic> suggestTopicList = suggestTopicService.list(queryWrapper);
        if (CollectionUtils.isEmpty(suggestTopicList)) {
            suggestAppVo.setIsChild("1");
        } else {
            suggestAppVo.setIsChild("0");
        }

        return suggestAppVo;
    }

    /**
     * 查询当前用户所有认证小区的倡议
     *
     * @param certNumber
     * @return
     */
    public List<String> filterSuggest(String certNumber) {
        List<CtUserIdentityByConfirmUserIdNumberListVo> ownerHouseAuthenticationResponseDtoList = getOwnerHouse(certNumber);
        if (CollectionUtils.isEmpty(ownerHouseAuthenticationResponseDtoList)) {
            return new ArrayList<>();
        }
        List<String> projectIds = ownerHouseAuthenticationResponseDtoList.stream().map(CtUserIdentityByConfirmUserIdNumberListVo::getComplexId).distinct().collect(Collectors.toList());
        return projectIds;
    }

    private static LambdaQueryWrapper<Suggest> createWrapper(SuggestQueryDto queryDto) {
        LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ObjectUtil.isNotNull(queryDto.getSuggestTopicId()), Suggest::getSuggestTopicId, queryDto.getSuggestTopicId())
                .eq(ObjectUtil.isNotNull(queryDto.getComplexId()), Suggest::getComplexId, queryDto.getComplexId())
                .eq(StrUtil.isNotBlank(queryDto.getComplexCode()), Suggest::getComplexCode, queryDto.getComplexCode())
                .like(StrUtil.isNotBlank(queryDto.getComplexName()), Suggest::getComplexName, queryDto.getComplexName())
                .eq(StrUtil.isNotBlank(queryDto.getInitiatorName()), Suggest::getInitiatorName, queryDto.getInitiatorName())
                .eq(StrUtil.isNotBlank(queryDto.getInitiatorIdType()), Suggest::getInitiatorIdType, queryDto.getInitiatorIdType())
                .eq(StrUtil.isNotBlank(queryDto.getInitiatorIdNumber()), Suggest::getInitiatorIdNumber, queryDto.getInitiatorIdNumber())
                .eq(StrUtil.isNotBlank(queryDto.getInitiatorPhone()), Suggest::getInitiatorPhone, queryDto.getInitiatorPhone())
                .eq(StrUtil.isNotBlank(queryDto.getInitiatorHouse()), Suggest::getInitiatorHouse, queryDto.getInitiatorHouse())
                .eq(ObjectUtil.isNotNull(queryDto.getSuggestTopicInitTime()), Suggest::getSuggestTopicInitTime, queryDto.getSuggestTopicInitTime())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestStatus()), Suggest::getSuggestStatus, queryDto.getSuggestStatus())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestSourceType()), Suggest::getSuggestSourceType, queryDto.getSuggestSourceType())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestTopicTitle()), Suggest::getSuggestTopicTitle, queryDto.getSuggestTopicTitle())
                .like(StrUtil.isNotBlank(queryDto.getSuggestTopicName()), Suggest::getSuggestTopicName, queryDto.getSuggestTopicName())
                .eq(StrUtil.isNotBlank(queryDto.getSuggestDescription()), Suggest::getSuggestDescription, queryDto.getSuggestDescription())
                .eq(StrUtil.isNotBlank(queryDto.getRevocationUser()), Suggest::getRevocationUser, queryDto.getRevocationUser())
                .eq(StrUtil.isNotBlank(queryDto.getRevocationReason()), Suggest::getRevocationReason, queryDto.getRevocationReason())
                .eq(ObjectUtil.isNotNull(queryDto.getRevocationTime()), Suggest::getRevocationTime, queryDto.getRevocationTime())
                .eq(StrUtil.isNotBlank(queryDto.getBizState()), Suggest::getBizState, queryDto.getBizState())
                .eq(StrUtil.isNotBlank(queryDto.getApproveState()), Suggest::getApproveState, queryDto.getApproveState())
                .eq(ObjectUtil.isNotNull(queryDto.getRecordTime()), Suggest::getRecordTime, queryDto.getRecordTime())
                .eq(StrUtil.isNotBlank(queryDto.getRecordUser()), Suggest::getRecordUser, queryDto.getRecordUser())
                .eq(ObjectUtil.isNotNull(queryDto.getDeptId()), Suggest::getDeptId, queryDto.getDeptId())
                .eq(StrUtil.isNotBlank(queryDto.getTheState()), Suggest::getTheState, queryDto.getTheState());
        return queryWrapper;
    }

    /**
     * 获得孩子节点
     *
     * @param suggestTopic
     * @param suggestTopicList
     * @return
     */
    private static List<SuggestTopicVo> getChildren(SuggestTopicVo suggestTopic, List<SuggestTopicVo> suggestTopicList) {
        List<SuggestTopicVo> collect = suggestTopicList.stream()
                .filter(item -> suggestTopic.getSuggestTopicId().equals(item.getSuggestTopicParentId()))//判断当前节点的父id是不是要设置节点的id
                .map(item -> {
                    item.setChildrenList(getChildren(item, suggestTopicList));//如果是 为其设置孩子节点 通过递归 为每个除了最外层节点的节点设置孩子节点
                    return item;
                })
                .collect(Collectors.toList());
        return collect;
    }

    /**
     * 提交时，校验单据
     *
     * @param suggest 业主倡议
     */
    private void checkSubmit(Suggest suggest) {
        // 必填项校验（因页面可分步、多次保存，这里做一次统一校验）
        ValidatorFactory validatorFactory = Validation.byProvider(HibernateValidator.class)
                .configure()
                .failFast(true)
                .buildValidatorFactory();
        Validator validator = validatorFactory.getValidator();
        Set<ConstraintViolation<Suggest>> violationSet = validator.validate(suggest, Insert.class);
        if (!violationSet.isEmpty()) {
            String message = violationSet.stream().findFirst().get().getMessage();
            throw new ServiceException(message);
        }

        // 议题
        LambdaQueryWrapper<SuggestTopic> suggestTopicQueryWrapper = new LambdaQueryWrapper<>();
        suggestTopicQueryWrapper.eq(SuggestTopic::getSuggestTopicId, suggest.getSuggestTopicId());
        long suggestTopicCount = suggestTopicService.count(suggestTopicQueryWrapper);
        if (suggestTopicCount == 0) {
            throw new ServiceException("请至少选择一个议题");
        }
    }

    /**
     * 生成备案审批编号
     * <p>
     * 机构类型前CR首字母+申请时间年月日+4位数字拼接
     *
     * @param complexCode 项目名称
     * @return
     */
    private synchronized String genApprovalNumber(String complexCode) {
        String prefix = "YZCY";
        //return CodeUtil.generate(prefix, complexCode, CodeUtil.DATE_FORMAT_PATTERN_DAY, 4, null,
        return CodeUtil.generate(prefix, "", "yyyyMMdd", 6, null,
                redisTemplate,
                key -> {
                    QueryWrapper<Suggest> queryWrapper = new QueryWrapper<>();
                    queryWrapper.like("suggest_code", key + "%")
                            .select("max(suggest_code) as suggest_code");
                    Map<String, Object> map = getMap(queryWrapper);
                    if (map != null && map.get("suggest_code") != null) {
                        return String.valueOf(map.get("suggest_code"));
                    }
                    return null;
                });
    }

    /**
     * 配置倡议结束日期计算时间  默认为14天，可以按照配置来
     *
     * @return
     */
    private Date dateConfig(Date recordTime) {

        // 将第一个时间对象转换为毫秒数
        long startTime = recordTime.getTime();
        long day = getSuggestApprvalNum();

        long dayMillion = day * 24 * 60 * 60 * 1000;

        long endTime = startTime + dayMillion;
        // 将总毫秒数转换为日期对象
        Date resultDate = new Date(endTime);
        return resultDate;
    }

    //获取配置倡议结束日期间隔天数
    private long getSuggestApprvalNum() {
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_APPRVAL_NUM_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为14天
        long day = StringUtils.isBlank(deptCheckedData) ? 14 : Long.parseLong(deptCheckedData);
        return day;
    }


    /**
     * 更新倡议统计结果
     *
     * @param suggestAppVos
     */

    @GlobalTransactional(rollbackFor = Exception.class)
    public void updateResult(List<SuggestAppVo> suggestAppVos) {
        //设置审核的最大时间和响应的最大时间
        suggestAppVos.stream().forEach(suggestAppVo -> {
            long projectId = suggestAppVo.getComplexId();

            LambdaQueryWrapper<Suggest> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(ObjectUtil.isNotNull(suggestAppVo.getSuggestId()), Suggest::getSuggestId, suggestAppVo.getSuggestId());
            queryWrapper.eq(Suggest::getSuggestStatus, DictConstant.SuggestStatusType.RESPONSEING);
            List<Suggest> suggestList = CollectionUtils.isEmpty(list(queryWrapper)) ? new ArrayList<>() : list(queryWrapper);
            suggestList.stream()
                    .forEach(item -> {

                        SuggestStatisticsService.SuggestStatisticsResult calculate = suggestStatisticsService.calculate(item);

                        //小区总户数
                        Long totalHouse = calculate.getTotalHouse();
                        //已响应总户数
                        Long respondedHouse = calculate.getRespondedHouse() ;
                        //小区总权数
                        Long totalWeight = calculate.getTotalWeight();
                        //已响应总权数
                        Long respondedWeight = calculate.getRespondedWeight();
                        //已响应业主权数占比(%)
                        BigDecimal respondedWeightProportion = calculate.getRespondedWeightProportion();
                        //小区总建筑面积（㎡）
                        BigDecimal totalArea = calculate.getTotalArea();
                        //已响应业主建筑面积（㎡）
                        BigDecimal respondedArea = calculate.getRespondedArea();
                        //已响应业主面积占比(%)
                        BigDecimal respondedAreaProportion = calculate.getRespondedAreaProportion();

                        item.setResponseHouse(respondedHouse);
                        item.setResponseWeight(respondedWeight);
                        item.setResponseArea(respondedArea);
                        item.setWeightProportion(respondedWeightProportion);
                        item.setAreaProportion(respondedAreaProportion);
                        Suggest suggest = BeanUtil.copyProperties(item, Suggest.class);

                        //信息更新到倡议列表
                        this.updateById(suggest);
                    });
        });
    }

    /**
     * 配置倡议审核截止时间，可以按照配置来
     *
     * @return
     */
    private Date auditDateConfig(Date createTime) {

        // 将第一个时间对象转换为毫秒数
        long startTime = createTime.getTime();
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_APPRVAL_FINISH_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为7天
        long day = StringUtils.isBlank(deptCheckedData) ? 7 : Long.parseLong(deptCheckedData);

        long dayMillion = day * 24 * 60 * 60 * 1000;

        long endTime = startTime + dayMillion;
        // 将总毫秒数转换为日期对象
        Date resultDate = new Date(endTime);
        return resultDate;
    }

    /**
     * 配置倡议审核截止时间，可以按照配置来
     *
     * @return
     */
    private Date responseDateConfig(Date createTime) {

        // 将第一个时间对象转换为毫秒数
        long startTime = createTime.getTime();
        //字典获取部门ID
        SysDictData sysDictData = new SysDictData();
        sysDictData.setDictType(DictConstant.SUGGEST_RESPONSE_FINISH_DICT_TYPE);
        String deptCheckedData = remoteDictService.getDictValue(sysDictData).getCheckedData();
        //默认为14天
        long day = StringUtils.isBlank(deptCheckedData) ? 14 : Long.parseLong(deptCheckedData);

        long dayMillion = day * 24 * 60 * 60 * 1000;

        long endTime = startTime + dayMillion;
        // 将总毫秒数转换为日期对象
        Date resultDate = new Date(endTime);
        return resultDate;
    }

    /**
     * 获取倡议状态排序优先级
     * 排序规则：待提交(6) > 审核中(0) > 响应中(3) > 已撤回(1) > 审核不通过(2) > 倡议成功(5) > 倡议失败(4)
     *
     * @param suggestStatus 倡议状态
     * @return 排序优先级，数值越小越靠前
     */
    private int getStatusOrder(String suggestStatus) {
        if (suggestStatus == null) {
            return Integer.MAX_VALUE;
        }
        switch (suggestStatus) {
            case DictConstant.SuggestStatusType.UNSUBMIT:      // 待提交
                return 0;
            case DictConstant.SuggestStatusType.UNAUDITED:     // 审核中
                return 1;
            case DictConstant.SuggestStatusType.RESPONSEING:   // 响应中
                return 2;
            case DictConstant.SuggestStatusType.CANCEL:        // 已撤回
                return 3;
            case DictConstant.SuggestStatusType.AUDIT_FAILED:  // 审核不通过
                return 4;
            case DictConstant.SuggestStatusType.SUCCESS:       // 倡议成功
                return 5;
            case DictConstant.SuggestStatusType.FAILED:        // 倡议失败
                return 6;
            default:
                return Integer.MAX_VALUE;
        }
    }


}
