package com.zhishu.autonomy.app.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionBusinessTypeConstant;
import com.zhishu.autonomy.api.decision.constant.DecisionState;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.app.domain.RangeIdNumVo;
import com.zhishu.autonomy.app.domain.appDto.APPOptionResult;
import com.zhishu.autonomy.app.domain.appDto.DecisionView;
import com.zhishu.autonomy.app.domain.appDto.SortOption;
import com.zhishu.autonomy.app.mapper.APPDecisionMapper;
import com.zhishu.autonomy.app.service.APPDecisionService;
import com.zhishu.autonomy.decision.constant.DecisionConstant;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decisionManage.domain.DecisionManageEntity;
import com.zhishu.autonomy.decisionManage.service.DecisionManageService;
import com.zhishu.autonomy.decisionOption.constant.PersonalTypeConstant;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionGroup.mapper.DecisionOptionGroupMapper;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponseVo;
import com.zhishu.autonomy.decisionOptionResponse.mapper.DecisionOptionResponseMapper;
import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionPlayer.service.DecisionPlayerService;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseVo;
import com.zhishu.autonomy.decisionResponse.mapper.DecisionResponseMapper;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.mapper.DecisionSortWeightMapper;
import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidate;
import com.zhishu.autonomy.ownerCommitteeCandidate.service.OwnerCommitteeCandidateService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.CtUserLoginInfo;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.common.web.domain.JsonResult;
import com.zhishu.file.api.attachment.RemoteAttachmentService;
import com.zhishu.file.api.attachment.constant.AttachmentBusCode;
import com.zhishu.file.api.attachment.domain.AttachmentRequestVo;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeServiceDto;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import com.zhishu.security.api.ctUserRealName.constant.UserRealNameStatus;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Transactional(rollbackFor = Exception.class)
@Service
public class APPDecisionServiceImpl extends ServiceImpl<APPDecisionMapper, DecisionEntity> implements APPDecisionService {

    @Resource
    private APPDecisionMapper appDecisionMapper;

    @Resource
    private DecisionPlayerMapper decisionPlayerMapper;

    @Resource
    private DecisionMapper decisionMapper;

    @Resource
    private DecisionRangeMapper decisionRangeMapper;

    @Resource
    private DecisionRangeService decisionRangeService;

    @Resource
    private DecisionResponseMapper decisionResponseMapper;

    @Resource
    private DecisionOptionResponseMapper decisionOptionResponseMapper;

    @Resource
    private DecisionOptionGroupMapper decisionOptionGroupMapper;

    @Resource
    private DecisionOptionMapper decisionOptionMapper;

    @Autowired
    private DecisionSortWeightMapper decisionSortWeightMapper;

    @Autowired
    private RemoteAttachmentService remoteAttachmentService;
    @Autowired
    private DecisionPlayerService decisionPlayerService;
    @Autowired
    private DecisionManageService decisionManageService;

    @Resource
    private RemoteHouseObligeeService remoteHouseObligeeService;

    @Resource
    private OwnerCommitteeCandidateService ownerCommitteeCandidateService;
    @Resource
    private EncryptionService encryptionService;

    @Value("${decision.weight-calculate.version:v1}")
    private String decisionWeightCalculateVersion;

    private final Logger logger = LoggerFactory.getLogger(this.getClass());


    /**
     * 查询业主决策主表列表
     *
     * @param decisionView 业主决策主表
     * @return 业主决策主表集合
     */
    @Override
    public List<DecisionView> listDecisionView(DecisionView decisionView) {
        if (decisionWeightCalculateVersion.equals("v2")) {
            return listDecisionViewV2(decisionView);
        } else {
            return listDecisionViewV1(decisionView);
        }
    }

    /**
     * 查询业主决策主表列表
     *
     * @param decisionView 业主决策主表
     * @return 业主决策主表集合
     */
    public List<DecisionView> listDecisionViewV1(DecisionView decisionView) {
        //如果不是查询业委会选举
        if (!(decisionView.getDecisionTypeList().contains(DecisionType.OPTION) && decisionView.getBusinessTypeList().contains(DecisionBusinessTypeConstant.OWNER_COMMITTEE_ELECTION))) {
            List<String> businessTypeList = decisionView.getBusinessTypeList();
            //budiness_type可能为空，加入查询条件
            businessTypeList.add("");
            decisionView.setBusinessTypeList(businessTypeList);
        }

        String idNumber = decisionView.getIdNumber();

        String filterChar = decisionView.getFilterChar();
        if (idNumber == null || "".equals(idNumber)) {
            throw new ServiceException("身份信息不能为空");
        }

        List<DecisionView> decisionViews = appDecisionMapper.selectAppDecisionList(decisionView);
        if (decisionViews.size() > 0) {
            List<Long> decisionRangeIds = decisionViews.stream().map(DecisionView::getDecisionRangeId)
                    .collect(Collectors.toList());
            List<RangeIdNumVo> rangeIdNumVos = appDecisionMapper.selectDecisionPlayer(decisionRangeIds);
            if (rangeIdNumVos != null && rangeIdNumVos.size() > 0) {
                Map<Long, RangeIdNumVo> collect = rangeIdNumVos.parallelStream()
                        .collect(Collectors.toMap(e -> e.getDecisionRangeId(), e -> e, (e1, e2) -> e1));
                for (DecisionView view : decisionViews) {
                    RangeIdNumVo rangeIdNumVo = collect.get(view.getDecisionRangeId());
                    view.setPjIdNumber(rangeIdNumVo.getPjIdNumber());
                }
            }
        }

        return decisionViews;
    }

    public List<DecisionView> listDecisionViewV2(DecisionView requestVo) {
        // 身份证号码不能为空
        if (StrUtil.isEmpty(requestVo.getIdNumber())) {
            return Collections.emptyList();
        }

        // 通过身份证号码获取决策ID清单
        List<DecisionRange> appDecisionRangeList = decisionRangeService.listDecisionRangeByIdNumberAndHouseId(
                requestVo.getIdNumber(), requestVo.getFilterChar(), requestVo.getHouseId());

        if (CollUtil.isEmpty(appDecisionRangeList)) {
            return Collections.emptyList();
        }

//        Map<Long, List<DecisionRange>> decisionRangeMap = appDecisionRangeList.stream().filter(decisionRange -> decisionRange.getDecisionId() != null).collect(Collectors.groupingBy(DecisionRange::getDecisionId));
        // 决策查询条件解析

        LambdaQueryWrapper<DecisionEntity> appDecisionQueryWrapper = new LambdaQueryWrapper<DecisionEntity>()
                .in(CollUtil.isNotEmpty(requestVo.getDecisionTypeList()), DecisionEntity::getDecisionType, requestVo.getDecisionTypeList())
                .in(CollUtil.isNotEmpty(requestVo.getBusinessTypeList()), DecisionEntity::getDecisionBusinessType, requestVo.getBusinessTypeList())
                .in(DecisionEntity::getDecisionState, !requestVo.getIsDoing()
                        ? Arrays.asList(DecisionConstant.DecisionState.ELECTION_END, DecisionConstant.DecisionState.REPEAL)
                        : Arrays.asList(DecisionConstant.DecisionState.IN_THE_ELECTION, DecisionConstant.DecisionState.POSTPONE))
                .in(DecisionEntity::getDecisionId, appDecisionRangeList.stream()
                        .map(DecisionRange::getDecisionId)
                        .filter(Objects::nonNull)
                        .distinct().collect(Collectors.toList()))
                .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
                .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
                .eq(requestVo.getComplexId() != null, DecisionEntity::getComplexId, requestVo.getComplexId());//按照小区id展示

        if (requestVo.getIsDoing()) {
            appDecisionQueryWrapper.and(r -> r.ne(DecisionEntity::getDecisionState, DecisionState.REPEAL)
                    .ge(DecisionEntity::getDecisionEndTime, new Date())
                    .le(DecisionEntity::getDecisionStartTime, new Date()));
        } else {
            appDecisionQueryWrapper.and(r -> r.ne(DecisionEntity::getDecisionState, DecisionState.REPEAL)
                    .le(DecisionEntity::getDecisionEndTime, new Date()));
        }

        // 决策对象清单
        List<DecisionEntity> appDecisionList = this.list(appDecisionQueryWrapper);
        if (CollUtil.isEmpty(appDecisionList)) {
            return Collections.emptyList();
        }
        //多议题改造，提升一级。前端需根据decisionType区分控制，当decisionType为MULTIPLE_ISSUES时，DecisionRangeId需在详情处理
        //此处逻辑与V1差异较大 key为decisionId 或  decisionManageId 多议题时decisionRange每个子议题单独一份，所以返回中多议题的数据decisionRangeId不可用
        Map<Long, String> processed = new HashMap<>();

        // bug 35314 表决范围内业主有三套房屋，展示对应房屋数的表决数
        List<DecisionView> decisionViews = new ArrayList<>();
        for (DecisionEntity appDecision : appDecisionList) {
            boolean isMultipleIssues = ObjectUtil.isNotNull(appDecision.getDecisionManageId()) && appDecision.getDecisionType().equals(DecisionType.MULTIPLE_ISSUES);
            Long mapKey = isMultipleIssues ? appDecision.getDecisionManageId() : appDecision.getDecisionId();
            String decisionType = processed.get(mapKey);
            if (StrUtil.isNotBlank(decisionType)) {
                logger.info("议题信息已处理，类型：{}", decisionType);
                continue;
            }
            //无论是多议题或其他议题都只处理一次，多议题权利人多房屋也会出现多次，前端根据decisionType控制获取详情逻辑
            processed.put(mapKey, appDecision.getDecisionType());
            List<DecisionRange> decisionRanges = isMultipleIssues ?
                    appDecisionRangeList.stream().filter(x -> mapKey.equals(x.getDecisionManageId())).collect(Collectors.toList()) :
                    appDecisionRangeList.stream().filter(x -> mapKey.equals(x.getDecisionId())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(decisionRanges)) {
                //依据decisionId和decisionRangeId进行分组
                Map<String,String> filterCharMap = decisionRanges.stream().collect(Collectors.toMap(x -> x.getDecisionId() + "@" + x.getDecisionRangeId(), x -> "1".equals(x.getVoteState()) ? "1" : "0" ));

                List<DecisionView> decisionViewList = new ArrayList<>();
                if(isMultipleIssues){
                    //如果是多议题的，需要在子议题中找到相同的房屋取投票状态
                    String filterChar = appDecisionRangeList.stream()
                            .filter(x -> appDecision.getDecisionId().equals(x.getDecisionId()))
                            .anyMatch(dr -> "1".equals(dr.getVoteState())) ? "1" : "0";

                    //处理多议题信息
                    DecisionManageEntity decisionManage = decisionManageService.getById(mapKey);
                    decisionViewList = decisionRanges.stream().map(x -> {
                        DecisionView decisionView = BeanUtil.copyProperties(decisionManage, DecisionView.class);
                        decisionView.setDecisionRangeId(x.getDecisionRangeId());
                        decisionView.setFilterChar(filterChar);
                        return decisionView;
                    }).collect(Collectors.toList());

                }else{
                    decisionViewList = decisionRanges.stream().map(x -> {
                        DecisionView decisionView = BeanUtil.copyProperties(appDecision, DecisionView.class);
                        decisionView.setDecisionRangeId(x.getDecisionRangeId());
                        String filterChar = filterCharMap.get(x.getDecisionId() + "@" + x.getDecisionRangeId());
                        decisionView.setFilterChar(filterChar);
                        return decisionView;
                    }).collect(Collectors.toList());
                }
                decisionViews.addAll(decisionViewList);
            }
        }
//        // bug 35314 表决范围内业主有三套房屋，展示对应房屋数的表决数
//        List<DecisionView> decisionViews = new ArrayList<>();
//        appDecisionList.forEach(d -> {
//            List<DecisionRange> decisionRanges = decisionRangeMap.get(d.getDecisionId());
//            if (!CollectionUtils.isEmpty(decisionRanges)) {
//                String filterChar = "0";
//                if (decisionRanges.stream().anyMatch(dr -> "1".equals(dr.getVoteState()))) {
//                    filterChar = "1";
//                }
//                for (DecisionRange decisionRange : decisionRanges) {
//                    DecisionView decisionView = new DecisionView();
//                    BeanUtils.copyProperties(d, decisionView);
//                    decisionView.setDecisionRangeId(decisionRange.getDecisionRangeId());
//                    decisionView.setFilterChar(filterChar);
//                    decisionViews.add(decisionView);
//                }
//            }
//        });
        return decisionViews.stream()
                .sorted(Comparator.comparing(DecisionView::getCreateTime).reversed())
                .collect(Collectors.toList());
    }


    public static Function<DecisionView, String> distIdNumber() {

        return (DecisionView decisionView) -> decisionView.getPjIdNumber() + decisionView.getDecisionId();
    }


    /**
     * 查询改用户当前决策的上一次投票选项
     *
     * @param decisionView
     * @return
     */
    @Override
    public List<Long> listLastDecisionOptionId(DecisionView decisionView) {

        List<Long> optionIdList = new ArrayList<>();
        List<DecisionOptionResponse> decisionOptionResponses = listLastDecisionOptionResponse(decisionView, null);
        if (decisionOptionResponses != null && decisionOptionResponses.size() > 0) {
            optionIdList = decisionOptionResponses.stream().map(DecisionOptionResponse::getDecisionOptionId)
                    .collect(Collectors.toList());
        }
        return optionIdList;
    }

    /**
     * 查询改用户当前决策的上一次投票选项的排序（排序表决）
     *
     * @param decisionView
     * @return
     */
    @Override
    public List<SortOption> listLastSortOption(DecisionView decisionView) {

        List<SortOption> optionIdList = new ArrayList<>();

        List<DecisionOptionResponse> decisionOptionResponses = listLastDecisionOptionResponse(decisionView, null);
        if (decisionOptionResponses != null && decisionOptionResponses.size() > 0) {
            for (DecisionOptionResponse decisionOptionResponse : decisionOptionResponses) {
                SortOption sortOption = new SortOption();

                sortOption.setOptionId(decisionOptionResponse.getDecisionOptionId());
                sortOption.setSort(decisionOptionResponse.getSort());
                sortOption.setScore(decisionOptionResponse.getScore());
                optionIdList.add(sortOption);
            }
        }

        return optionIdList;
    }


    private List<DecisionOptionResponse> listLastDecisionOptionResponse(DecisionView decisionView, List<Long> currentPlayerIds) {
        List<DecisionOptionResponse> decisionOptionResponses = new ArrayList<>();
        String idNumber = decisionView.getIdNumber();
        Long decisionId = decisionView.getDecisionId();
        Long decisionRangeId = decisionView.getDecisionRangeId();
        List<Long> rangeIds = null;
        DecisionRange decisionRange = decisionRangeMapper.selectTMfDecisionRangeByDecisionRangeId(decisionRangeId);
        if (decisionRange != null) {
            Long houseId = decisionRange.getHouseId();
            DecisionRange range = new DecisionRange();
            range.setDecisionId(decisionId);
            range.setHouseId(houseId);
            range.setTheState(DataConstants.TheState.VALID);
            List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(range);
            if (CollUtil.isNotEmpty(decisionRanges)) {
                rangeIds = decisionRanges.stream().map(DecisionRange::getDecisionRangeId).collect(Collectors.toList());
            }
        }

        DecisionPlayer decisionPlayer = new DecisionPlayer();
        decisionPlayer.setDecisionId(decisionId);
        if (CollUtil.isNotEmpty(rangeIds)) {
            decisionPlayer.setDecisionRangeIdList(rangeIds);
        } else {
            decisionPlayer.setIdNumber(idNumber);
        }
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        List<DecisionPlayer> decisionPlayers = decisionPlayerMapper.selectTMfDecisionPlayerList(
                decisionPlayer);
        if (decisionPlayers != null && decisionPlayers.size() > 0) {
            List<Long> playerIds = decisionPlayers.stream().map(DecisionPlayer::getDecisionPlayerId).collect(Collectors.toList());
            DecisionResponse decisionResponse = new DecisionResponse();
            decisionResponse.setDecisionId(decisionId);
            decisionResponse.setDecisionPlayerIdList(playerIds);
            decisionResponse.setTheState(DataConstants.TheState.VALID);
            //            decisionResponse.setBizState(DataConstants.BizState.FINISHED);
            List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
                    decisionResponse);
            boolean isMe = true;
            if (decisionResponses != null && decisionResponses.size() > 0) {
                DecisionResponse mfDecisionRecord = decisionResponses.get(0);
                if (CollUtil.isNotEmpty(currentPlayerIds)) {
                    isMe = currentPlayerIds.contains(mfDecisionRecord.getDecisionPlayerId());
                }

                DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                decisionOptionResponse.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());
                decisionOptionResponses = decisionOptionResponseMapper.selectTMfOptionDecisionList(
                        decisionOptionResponse);
                if (CollUtil.isNotEmpty(decisionOptionResponses) && isMe) {
                    decisionOptionResponses.get(0).setSignature(mfDecisionRecord.getSignature());
                }
            }
        }
        return decisionOptionResponses;
    }

    public List<DecisionOptionResponse> selectOptionH5(DecisionView decisionView) {
        List<DecisionOptionResponse> decisionOptionResponses = new ArrayList<>();
        List<DecisionOptionResponse> decisionOptionResponseMIES = new ArrayList<>();
        // C 端自查路径：空范围 fail-closed（管理端 decisionRangeIds 为 null，保持原逻辑）
        List<Long> myRangeIds = decisionView.getDecisionRangeIds();
        if (myRangeIds != null && myRangeIds.isEmpty()) {
            decisionView.setDecisionOptionResponseList(new ArrayList<>());
            decisionView.setDecisionOptionResponseAllList(new ArrayList<>());
            return decisionOptionResponses;
        }
        String idNumber = decisionView.getIdNumber();
        if (StrUtil.isBlank(idNumber)) {
            idNumber = SecurityUtils.getCtUserLoginInfo().getIdNumber();
        }
        Long decisionId = decisionView.getDecisionId();
        Long decisionRangeId = decisionView.getDecisionRangeId();

        DecisionPlayer decisionPlayer = new DecisionPlayer();
        decisionPlayer.setDecisionId(decisionId);
        decisionPlayer.setDecisionRangeId(decisionRangeId);
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        List<DecisionPlayer> decisionPlayers = decisionPlayerMapper.selectTMfDecisionPlayerList(
                decisionPlayer);
        List<Long> myResponse = new ArrayList<>();
        if (decisionPlayers != null && decisionPlayers.size() > 0) {

            String finalIdNumber = idNumber;
            decisionPlayers.forEach(
                    e -> {
                        boolean isMy = e.getIdNumber().equals(finalIdNumber);
                        String decisionPlayerName = e.getDecisionPlayerName();
                        DecisionResponse decisionResponse = new DecisionResponse();
                        decisionResponse.setDecisionId(decisionId);
                        decisionResponse.setDecisionPlayerId(e.getDecisionPlayerId());
                        // C 端自查范围：覆盖前端传参做 SQL 过滤（管理端 myRangeIds 为 null 时不叠加）
                        if (myRangeIds != null) {
                            decisionResponse.setDecisionRangeIds(myRangeIds);
                        }
                        //不根据参与者id查询，根据房屋查询所有的参与者，根据参与者的playerId查询此房屋下所有的参与者
                        //根据参与者id查询决策户室范围中的房屋id
                        logger.info("变更决策记录范围的查询方式，增加同一房屋其他业主的决策记录");
//                        List<Long> list = decisionRangeMapper.selectPlayersByDecisionRangeId(decisionRangeId, decisionId);
//
//                        //根据所有参与者的id查询
//                        decisionResponse.setDecisionPlayerIdList(list);

                        decisionResponse.setTheState(DataConstants.TheState.VALID);
                        //                        decisionResponse.setBizState(DataConstants.BizState.FINISHED);
                        List<DecisionResponse> decisionResponses = decisionResponseMapper
                                .selectTMfDecisionRecordList(
                                        decisionResponse);
                        if (!CollectionUtils.isEmpty(decisionResponses)) {
                            for (DecisionResponse mfDecisionRecord : decisionResponses) {
                                DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                                decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                                decisionOptionResponse.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());
                                List<DecisionOptionResponse> decisionsAllOptionResponse = decisionOptionResponseMapper
                                        .selectTMfOptionDecisionList(
                                                decisionOptionResponse);
                                if (!CollectionUtils.isEmpty(decisionsAllOptionResponse)) {

                                    for (DecisionOptionResponse mfOptionDecision : decisionsAllOptionResponse) {
                                        mfOptionDecision.setDecisionPlayerName(decisionPlayerName);
                                    }
                                    //多个选项只需保留一个选项
                                    decisionOptionResponses.add(decisionsAllOptionResponse.get(0));
                                    decisionOptionResponseMIES.addAll(decisionsAllOptionResponse);
                                    if (isMy) {
                                        myResponse.add(decisionsAllOptionResponse.get(0).getDecisionResponseId());
                                    }
                                }

                            }
                        }

                    }
            );
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponses)) {
            decisionOptionResponses.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponseMIES)) {
            decisionOptionResponseMIES.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
            List<DecisionOptionResponse> decisions1OptionResponse = decisionOptionResponseMIES.subList(0, 1);
            if (decisions1OptionResponse != null || decisions1OptionResponse.size() > 0) {
                for (DecisionOptionResponse decisionOptionResponse : decisions1OptionResponse) {
                    // 本人的，展示签名
                    if (myResponse.contains(decisionOptionResponse.getDecisionResponseId())) {
                        Long decisionResponseId = decisionOptionResponse.getDecisionResponseId();
                        DecisionResponse decisionResponse = decisionResponseMapper
                                .selectTMfDecisionRecordByDecisionRecordId(
                                        decisionResponseId);
                        decisionOptionResponse.setSignature(decisionResponse.getSignature());
                    }
                }
            }
            decisionView.setDecisionOptionResponseList(decisions1OptionResponse);
        }
        List<DecisionOptionResponseVo> responseVos = BeanUtil.copyToList(decisionOptionResponses, DecisionOptionResponseVo.class);
        responseVos.forEach(i -> {
            // 本人的，展示签名
            if (myResponse.contains(i.getDecisionResponseId())) {
                DecisionResponse decisionResponse = decisionResponseMapper
                        .selectTMfDecisionRecordByDecisionRecordId(i.getDecisionResponseId());
                i.setSignature(decisionResponse.getSignature());
            }
        });
        decisionView.setDecisionOptionResponseAllList(responseVos);
        return decisionOptionResponses;
    }

    public List<DecisionOptionResponse> selectOptionH5V2(DecisionView decisionView) {
        List<DecisionOptionResponse> decisionOptionResponses = new ArrayList<>();
        List<DecisionOptionResponse> decisionOptionResponseMIES = new ArrayList<>();
        String ctUserIdNumber = SecurityUtils.getCtUserLoginInfo().getIdNumber();
        boolean encryptionEnabled = encryptionService.isEncryptionEnabled();
        if(encryptionEnabled){
            if(StrUtil.isNotBlank(ctUserIdNumber)){
                ctUserIdNumber = encryptionService.encrypt(ctUserIdNumber, EncryptionAlgorithm.SM4).toUpperCase();
            }
        }


        Long decisionId = decisionView.getDecisionId();

        List<Long> myResponse = new ArrayList<>();

        DecisionResponse decisionResponse = new DecisionResponse();
        decisionResponse.setDecisionId(decisionId);
        // C 端自查路径：后端自查范围覆盖前端传参，彻底不信任前端 decisionRangeId；空则 fail-closed
        List<Long> myRangeIds = decisionView.getDecisionRangeIds();
        if (myRangeIds != null) {
            if (myRangeIds.isEmpty()) {
                decisionView.setDecisionOptionResponseList(new ArrayList<>());
                decisionView.setDecisionOptionResponseAllList(new ArrayList<>());
                return decisionOptionResponses;
            }
            decisionResponse.setDecisionRangeIds(myRangeIds);
        } else if (ObjectUtil.isNotEmpty(decisionView.getDecisionRangeId())) {
            // 管理端路径保持原有前端传参逻辑
            decisionResponse.setDecisionRangeId(decisionView.getDecisionRangeId());
        }
        //不根据参与者id查询，根据房屋查询所有的参与者，根据参与者的playerId查询此房屋下所有的参与者
        //根据参与者id查询决策户室范围中的房屋id
        logger.info("变更决策记录范围的查询方式，增加同一房屋其他业主的决策记录");

        decisionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionResponse> decisionResponses = decisionResponseMapper
                .selectTMfDecisionRecordList(
                        decisionResponse);
        if (!CollectionUtils.isEmpty(decisionResponses)) {
            for (DecisionResponse mfDecisionRecord : decisionResponses) {
                DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
                decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
                decisionOptionResponse.setDecisionResponseId(mfDecisionRecord.getDecisionResponseId());
                List<DecisionOptionResponse> decisionsAllOptionResponse = decisionOptionResponseMapper
                        .selectTMfOptionDecisionList(
                                decisionOptionResponse);
                if (!CollectionUtils.isEmpty(decisionsAllOptionResponse)) {

                    for (DecisionOptionResponse mfOptionDecision : decisionsAllOptionResponse) {
                        mfOptionDecision.setDecisionPlayerName(mfDecisionRecord.getDecisionPlayerName());
                    }
                    //多个选项只需保留一个选项
                    decisionOptionResponses.add(decisionsAllOptionResponse.get(0));
                    // 优化 本人的决策记录才展示签名信息
                    if (ctUserIdNumber.equals(mfDecisionRecord.getDecisionPlayerIdNumber())) {
                        decisionOptionResponseMIES.addAll(decisionsAllOptionResponse);
                        myResponse.add(decisionsAllOptionResponse.get(0).getDecisionResponseId());
                    }
                }

            }
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponses)) {
            decisionOptionResponses.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
        }
        if (!CollectionUtils.isEmpty(decisionOptionResponseMIES)) {
            decisionOptionResponseMIES.sort(Comparator.comparing(DecisionOptionResponse::getCreateTime).reversed());
            List<DecisionOptionResponse> decisions1OptionResponse = decisionOptionResponseMIES.subList(0, 1);
            if (decisions1OptionResponse != null || decisions1OptionResponse.size() > 0) {
                for (DecisionOptionResponse decisionOptionResponse : decisions1OptionResponse) {
                    // 本人的，展示签名
                    if (myResponse.contains(decisionOptionResponse.getDecisionResponseId())) {
                        Long decisionResponseId = decisionOptionResponse.getDecisionResponseId();
                        DecisionResponse dr = decisionResponseMapper
                                .selectTMfDecisionRecordByDecisionRecordId(
                                        decisionResponseId);
                        decisionOptionResponse.setSignature(dr.getSignature());
                    }
                }
            }
            decisionView.setDecisionOptionResponseList(decisions1OptionResponse);
        }
        List<DecisionOptionResponseVo> responseVos = BeanUtil.copyToList(decisionOptionResponses, DecisionOptionResponseVo.class);
        responseVos.forEach(i -> {
            // 本人的，展示签名
            if (myResponse.contains(i.getDecisionResponseId())) {
                DecisionResponse dr = decisionResponseMapper
                        .selectTMfDecisionRecordByDecisionRecordId(i.getDecisionResponseId());
                i.setSignature(dr.getSignature());
            }
        });
        decisionView.setDecisionOptionResponseAllList(responseVos);
        return decisionOptionResponses;
    }

    public void selectRecordH5(DecisionView decisionView) {
        Long decisionRangeId = decisionView.getDecisionRangeId();

        DecisionResponse decisionResponse = new DecisionResponse();
        decisionResponse.setDecisionRangeId(decisionRangeId);

        decisionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionResponse> decisionResponses = decisionResponseMapper
                .selectTMfDecisionRecordList(
                        decisionResponse);
        if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(decisionResponses)) {
            for (DecisionResponse mfDecisionRecord : decisionResponses) {
                Long decisionPlayerId = mfDecisionRecord.getDecisionPlayerId();
                DecisionPlayer decisionPlayer = decisionPlayerMapper.selectTMfDecisionPlayerByDecisionPlayerId(
                        decisionPlayerId);
                if (decisionPlayer != null) {
                    mfDecisionRecord.setDecisionPlayerName(decisionPlayer.getDecisionPlayerName());
                }
            }
        }
        List<DecisionResponseVo> vos = BeanUtil.copyToList(decisionResponses, DecisionResponseVo.class);
        decisionView.setDecisionResponseList(vos);
    }


    /**
     * 查询决策详情列表，附带分组，选项
     *
     * @param decisionId
     * @return
     */
    @Override
    public DecisionView getDecisionViewByDecisionId(Long decisionId) {
        DecisionView decisionView = new DecisionView();

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
        if (null == ctUser) {
            throw new ServiceException("请先登录！");
        }
        if (!UserRealNameStatus.AUDITED.equals(ctUser.getRealNameStatus())) {
            throw new ServiceException("请先实名认证！");
        }
        if (StringUtils.hasText(ctUser.getIdNumber())) {
            HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
            houseObligeeServiceDto.setCertNumber(ctUser.getIdNumber());
            houseObligeeServiceDto.setRealName(ctUser.getRealName());
            List<HouseObligeeVo> houseObligeeVos = remoteHouseObligeeService.queryByCertNumber(houseObligeeServiceDto).getCheckedData();
            DecisionRange decisionRange = new DecisionRange();
            decisionRange.setDecisionId(decisionId);
            List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);
            List<Long> rangeHouseIds = decisionRanges.stream().map(DecisionRange::getHouseId).collect(Collectors.toList());
            List<Long> houseIds = houseObligeeVos.stream().map(HouseObligeeVo::getHouseId).collect(Collectors.toList());
            if (houseIds.stream().noneMatch(rangeHouseIds::contains)) {
                throw new ServiceException(405, "业主您好，您的房屋不在表决范围内，请前往【我的房屋】核实房屋信息后，再参与表决。");
            }
        }
        BeanUtils.copyProperties(decision, decisionView);
        if (decision.getDecisionType().equals(DecisionType.NORMAL)) {
            List<APPOptionResult> appOptionResults = new ArrayList<>();
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setDecisionId(decision.getDecisionId());
            List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
            decisionView.setOptionNum(optionList.size());
            decisionView.setMyOptionList(optionList);
//            decisionView.setDecisionWay("1");
        }
        //业委会选举(选项表决)
        if (decision.getDecisionType().equals(DecisionType.OPTION)) {
            //查询选项分组
            DecisionOptionGroup decisionOptionGroup = new DecisionOptionGroup();
            decisionOptionGroup.setDecisionId(decisionId);
            decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
            List<DecisionOptionGroup> decisionOptionGroups = decisionOptionGroupMapper.selectTMfOptionGroupList(decisionOptionGroup);
            Integer minOptionNum = decision.getMinOptionNum();
            Integer mixOptionNum = decision.getMixOptionNum();
            Integer optionNum = 0;
            Integer mix = 0;
            if (decisionOptionGroups != null && decisionOptionGroups.size() > 0) {
                for (DecisionOptionGroup mfOptionGroup : decisionOptionGroups) {
                    DecisionOption decisionOption = new DecisionOption();
                    decisionOption.setTheState(DataConstants.TheState.VALID);
                    decisionOption.setDecisionOptionGroupId(mfOptionGroup.getDecisionOptionGroupId());
                    List<DecisionOption> optionList = decisionOptionMapper.selectAppTMfOptionList(decisionOption);
//                    List<DecisionOptionDto> optionList = decisionOptionService.list(decisionOption);
                    setHouseIfNull(optionList);
                    optionList.forEach(o -> {
                        o.setOwnerFileList(getAttachmentVoList(o.getDecisionOptionId()));
                    });
                    mfOptionGroup.setDecisionOptionApplyList(optionList);
                    mfOptionGroup.setTotalOptionNum(optionList.size());
                    String convert = convert(optionList.size(), minOptionNum, mixOptionNum);
                    mfOptionGroup.setConvert(convert);
                    mfOptionGroup.setMinOptionNum(minOptionNum);
                    mfOptionGroup.setMixOptionNum(Math.toIntExact(mfOptionGroup.getOptionNum()));
                    optionNum = optionNum + optionList.size();
                    mix = mix + Integer.valueOf(Math.toIntExact(mfOptionGroup.getOptionNum()));
                }
            }
            decisionView.setMixOptionNum(mix);
            decisionView.setOptionNum(mix);
            decisionView.setOptionGroupList(decisionOptionGroups);
        }
        if (decision.getDecisionType().equals(DecisionType.MULTIPLE_ISSUES)) {
            decisionView.setOwnerFileList(getAttachmentVoList(decisionId));

            //查询选项分组
            DecisionOptionGroup decisionOptionGroup = new DecisionOptionGroup();
            decisionOptionGroup.setDecisionId(decisionId);
            decisionOptionGroup.setTheState(DataConstants.TheState.VALID);
            List<DecisionOptionGroup> decisionOptionGroups = decisionOptionGroupMapper.selectTMfOptionGroupList(decisionOptionGroup);
            Integer minOptionNum = decision.getMinOptionNum();
            Integer mixOptionNum = decision.getMixOptionNum();
            String decisionType = decision.getDecisionType();
            Integer optionNum = 0;
            Integer mix = 0;
            if (decisionOptionGroups != null && decisionOptionGroups.size() > 0) {
                for (DecisionOptionGroup mfOptionGroup : decisionOptionGroups) {
                    DecisionOption decisionOption = new DecisionOption();
                    decisionOption.setTheState(DataConstants.TheState.VALID);
                    decisionOption.setDecisionOptionGroupId(mfOptionGroup.getDecisionOptionGroupId());
                    List<DecisionOption> optionList = decisionOptionMapper.selectAppTMfOptionList(decisionOption);
                    optionList = optionList.stream().sorted(Comparator.comparing(DecisionOption::getOptionSort)).collect(Collectors.toList());
//                    List<DecisionOptionDto> optionList = decisionOptionService.list(decisionOption);
                    setHouseIfNull(optionList);
//                    optionList.forEach(o -> {
//                        o.setOwnerFileList(getAttachmentVoList(o.getDecisionOptionId()));
//                    });
                    mfOptionGroup.setDecisionOptionApplyList(optionList);
                    mfOptionGroup.setTotalOptionNum(optionList.size());
                    if (decisionType.equals(DecisionType.OPTION)) {
                        String convert = convert(optionList.size(), minOptionNum, mixOptionNum);
                        mfOptionGroup.setConvert(convert);
                    }
                    mfOptionGroup.setMinOptionNum(minOptionNum);
                    mfOptionGroup.setMixOptionNum(Math.toIntExact(mfOptionGroup.getOptionNum()));
                    optionNum = optionNum + optionList.size();
                    mix = mix + Integer.valueOf(Math.toIntExact(mfOptionGroup.getOptionNum()));
                }
            }
            decisionView.setMixOptionNum(mix);
            decisionView.setOptionNum(mix);
            decisionView.setOptionGroupList(decisionOptionGroups);
        }
        if (decision.getDecisionType().equals(DecisionType.SORT)) {

            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setBizState(FlowableConstants.BizState.READ_COMMITTED);
            decisionOption.setDecisionId(decision.getDecisionId());
            List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);
            optionList.forEach(o -> {
                o.setOwnerFileList(getAttachmentVoList(o.getDecisionOptionId()));
            });
            decisionView.setOptionNum(optionList.size());
            decisionView.setMyOptionList(optionList);

            DecisionSortWeight decisionSortWeight = new DecisionSortWeight();
            decisionSortWeight.setDecisionId(decisionId);

            decisionSortWeight.setTheState(DataConstants.TheState.VALID);
            decisionSortWeight.setBizState("1");
            List<DecisionSortWeight> decisionSortWeights = decisionSortWeightMapper.selectTMfSortWeightList(decisionSortWeight);

            decisionView.setDecisionSortWeightList(decisionSortWeights);
        }
//
//        TMfMainprojectCof tMfMainprojectCof = tMfMainprojectCofService.queryTMfMainprojectCofEnable();
//        if (tMfMainprojectCof != null) {
//            String voteMsg = tMfMainprojectCof.getVoteMsg();
//            decisionView.setVoteMsg(voteMsg);
//        }

        return decisionView;
    }

    private void setHouseIfNull(List<DecisionOption> optionList) {
        List<DecisionOption> nullHouseList = optionList.stream()
                .filter(o -> StrUtil.isNotEmpty(o.getIdNumber()) && StrUtil.isEmpty(o.getHouseNo()))
                .collect(Collectors.toList());
        List<String> idNumberList = nullHouseList.stream()
                .map(DecisionOption::getIdNumber)
                .distinct()
                .collect(Collectors.toList());
        if (CollUtil.isNotEmpty(idNumberList)) {
            OwnerCommitteeCandidate candidate = new OwnerCommitteeCandidate();
            candidate.setIdNumberList(idNumberList);
            List<OwnerCommitteeCandidate> memberList = ownerCommitteeCandidateService.listByIdNumbers(candidate);
            if (CollUtil.isNotEmpty(memberList)) {
                Map<String, List<OwnerCommitteeCandidate>> map = memberList.stream().collect(Collectors.groupingBy(OwnerCommitteeCandidate::getIdNumber, Collectors.toList()));
                for (DecisionOption option : nullHouseList) {
                    OwnerCommitteeCandidate member = map.get(option.getIdNumber()).get(0);
                    if (member != null) {
                        option.setHouseNo(member.getHouseNo());
                        option.setHouseId(member.getHouseId());
                        option.setBuildingId(member.getBuildingId());
                        option.setConstructionNo(member.getConstructionNo());
                        option.setUnitId(member.getUnitId());
                        option.setUnitName(member.getUnitName());
                    }
                }
            }
        }
    }

    private List<AttachmentVo> getAttachmentVoList(Long decisionOptionId) {
        AttachmentRequestVo attachmentRequestVo = new AttachmentRequestVo();
        attachmentRequestVo.setBusId(String.valueOf(decisionOptionId));
        attachmentRequestVo.setBusCode(AttachmentBusCode.OPTION);
        JsonResult<List<AttachmentVo>> jsonResult = remoteAttachmentService.list(attachmentRequestVo);
        if (jsonResult.isSuccess()) {
            return jsonResult.getData();
        }
        return null;
    }

    /**
     * 查询业委会选举结果
     *
     * @param decisionView
     * @return
     */
    @Override
    public DecisionView selectOwnerResult(DecisionView decisionView) {
        List<APPOptionResult> appOptionResultList = new ArrayList<>();

        Long decisionId = decisionView.getDecisionId();
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        BeanUtils.copyProperties(decision, decisionView);
        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setDecisionId(decisionId);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        decisionOption.setBizState("1");
        List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);

        if (optionList != null && optionList.size() > 0) {
            for (DecisionOption mfOption : optionList) {
                APPOptionResult appOptionResult = new APPOptionResult();
                BeanUtils.copyProperties(mfOption, appOptionResult);
                appOptionResultList.add(appOptionResult);
            }
        }
        decisionView.setAppOptionResults(appOptionResultList);
        return decisionView;
    }


    /**
     * 查询选举接货和当选人已及我的候选人
     *
     * @param decisionView
     * @return
     */
    @Override
    public DecisionView getDecisionResult(DecisionView decisionView) {
        Long decisionId = decisionView.getDecisionId();
        String idNumber = decisionView.getIdNumber();

        String isWaiver = "1";//未弃权

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        BeanUtils.copyProperties(decision, decisionView);

        DecisionOptionGroup decisionOptionGroupFrom = new DecisionOptionGroup();
        decisionOptionGroupFrom.setDecisionId(decisionId);
        decisionOptionGroupFrom.setTheState(DataConstants.TheState.VALID);
        List<DecisionOptionGroup> decisionOptionGroups = decisionOptionGroupMapper.selectTMfOptionGroupList(decisionOptionGroupFrom);

        Iterator<DecisionOptionGroup> iterator = decisionOptionGroups.iterator();
        while (iterator.hasNext()) {
            DecisionOptionGroup mfOptionGroup = iterator.next();
            DecisionOption decisionOption = new DecisionOption();
            decisionOption.setDecisionId(decisionId);
            decisionOption.setDecisionOptionGroupId(mfOptionGroup.getDecisionOptionGroupId());
            decisionOption.setTheState(DataConstants.TheState.VALID);
            decisionOption.setPersonnelType(PersonalTypeConstant.COMMITTEE_MEMBER);//委员
            List<DecisionOption> optionListResult = decisionOptionMapper.selectTMfOptionList(decisionOption);
            if (optionListResult != null && optionListResult.size() > 0) {
                mfOptionGroup.setDecisionOptionApplyList(optionListResult);
            } else {
                iterator.remove();
            }
        }
        decisionView.setOptionGroupResultList(decisionOptionGroups);

        List<DecisionOptionGroup> myOptionGroupList = new ArrayList<>();

        List<Long> optionIds = listLastDecisionOptionId(decisionView);//上次选择的选项IdList
        if (optionIds != null && optionIds.size() > 0) {
            DecisionOption mfOption = new DecisionOption();
            mfOption.setOptionIds(optionIds);
            List<DecisionOption> myOptionList = decisionOptionMapper.selectTMfOptionList(mfOption);
            List<DecisionOption> collect1 = myOptionList.stream().filter(e -> e.getDecisionOptionGroupId() == null)
                    .collect(Collectors.toList());
            if (collect1 != null && collect1.size() > 0) {
                isWaiver = "0";
            }

            myOptionList = myOptionList.stream().filter(e -> e.getDecisionOptionGroupId() != null).collect(Collectors.toList());

            Map<Long, List<DecisionOption>> collect = myOptionList.stream()
                    .collect(Collectors.groupingBy(com.zhishu.autonomy.decisionOption.domain.DecisionOption::getDecisionOptionGroupId));
            Set<Long> groupIds = collect.keySet();
            for (Long groupId : groupIds) {
                DecisionOptionGroup decisionOptionGroup = decisionOptionGroupMapper.selectTMfOptionGroupByOptionGroupId(groupId);
                List<DecisionOption> optionList = collect.get(groupId);
                decisionOptionGroup.setDecisionOptionApplyList(optionList);
                myOptionGroupList.add(decisionOptionGroup);
            }
        }
        decisionView.setMyOptionGroupList(myOptionGroupList);

        if (decisionView.getDecisionType().equals("OPTION")) {
            List<DecisionOptionResponse> decisionOptionResponses = listLastDecisionOptionResponse(decisionView, null);
            decisionView.setDecisionOptionResponseList(decisionOptionResponses);
            //查询决策记录
            selectRecordH5(decisionView);
        }
        decisionView.setIsWaiver(isWaiver);
        return decisionView;
    }


    public String convert(Integer totalOptionNum, Integer minOptionNum, Integer mixOptionNum) {
        // 几选几
        String arr[] = new String[]{"零", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十"};
        String opsum = arr[Optional.ofNullable(totalOptionNum).orElse(0)];
        Integer beginint = Optional.ofNullable(minOptionNum).orElse(0);
        Integer endint = Optional.ofNullable(mixOptionNum).orElse(0);
        String beginintstr = arr[beginint];
        String endintstr = arr[endint];

        String dxstr = "";
//        if (endint.intValue() > beginint.intValue()) {
//            dxstr = "，最多可选" + endintstr + "项";
//        }

        return "（" + opsum + "选" + endintstr + dxstr + "）";
    }


    /**
     * 查询维修资金表决结果
     *
     * @param decisionView
     * @return
     */
    @Override
    public DecisionView getMaintainResult(DecisionView decisionView) {
        Long decisionId = decisionView.getDecisionId();
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (!ObjectUtils.isEmpty(decision)) {
            BeanUtils.copyProperties(decision, decisionView);
        }
        // 后端自查登录人决策范围，彻底不依赖前端传参；空/异常 fail-closed 返回空列表
        decisionView.setDecisionRangeIds(selfDecisionRangeIds(decisionId));
        if (decisionWeightCalculateVersion.equals("v2")) {
            selectOptionH5V2(decisionView);
        } else {
            selectOptionH5(decisionView);//上次选择的选项IdList
        }
        return decisionView;
    }

    /**
     * 后端自查登录人在指定表决下的决策范围ID列表。
     * 优先按 t_decision_player.id_number 与登录人 getIdNumber() 自查；
     * 查空时回退按 t_decision_response（theState=VALID + decisionId + decisionPlayerIdNumber=登录人证件号）
     * 反查决策范围ID，兼容 t_decision_player 无记录但已真实投票的表决。
     * 未登录/空证件号/回退仍查空/异常一律 fail-closed 返回空列表，禁止退化为按 decisionId 全量查。
     */
    private List<Long> selfDecisionRangeIds(Long decisionId) {
        try {
            CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
            if (ctUser == null || StrUtil.isBlank(ctUser.getIdNumber())) {
                return new ArrayList<>();
            }
            // 证件号在库内可能以明文或 SM4 大写密文存储（encryption.enabled 切换导致），两种口径都参与匹配
            String idNumber = ctUser.getIdNumber();
            List<String> idNumberCandidates = new ArrayList<>();
            idNumberCandidates.add(idNumber);
            String encryptedIdNumber = encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase();
            if (!idNumber.equals(encryptedIdNumber)) {
                idNumberCandidates.add(encryptedIdNumber);
            }
            List<Long> rangeIds = new ArrayList<>();
            for (String candidate : idNumberCandidates) {
                List<DecisionPlayer> players = decisionPlayerService
                        .listByIdNumberAndDecisionId(candidate, decisionId);
                if (!CollectionUtils.isEmpty(players)) {
                    rangeIds.addAll(players.stream().map(DecisionPlayer::getDecisionRangeId)
                            .filter(java.util.Objects::nonNull).collect(Collectors.toList()));
                }
            }
            if (!CollectionUtils.isEmpty(rangeIds)) {
                return rangeIds.stream().distinct().collect(Collectors.toList());
            }
            // t_decision_player 无记录时回退按投票记录反查决策范围ID，保留不信任前端 rangeId 的安全口径
            List<DecisionResponse> responses = decisionResponseMapper.selectList(
                    new LambdaQueryWrapper<DecisionResponse>()
                            .eq(DecisionResponse::getTheState, DataConstants.TheState.VALID)
                            .eq(DecisionResponse::getDecisionId, decisionId)
                            .in(DecisionResponse::getDecisionPlayerIdNumber, idNumberCandidates)
            );
            if (CollectionUtils.isEmpty(responses)) {
                return new ArrayList<>();
            }
            return responses.stream().map(DecisionResponse::getDecisionRangeId)
                    .filter(java.util.Objects::nonNull).distinct().collect(Collectors.toList());
        } catch (Exception e) {
            logger.warn("selfDecisionRangeIds 自查决策范围失败, decisionId={}", decisionId, e);
            return new ArrayList<>();
        }
    }

    /**
     * 查询排序表决结果
     *
     * @param decisionView
     * @return
     */
    @Override
    public DecisionView getSortResult(DecisionView decisionView) {
        Long decisionId = decisionView.getDecisionId();
        String idNumber = decisionView.getIdNumber();
        if (StrUtil.isBlank(idNumber) && SecurityUtils.isLogin()) {
            idNumber = SecurityUtils.getCtUserLoginInfo().getIdNumber();
        }

        Long decisionRangeId = decisionView.getDecisionRangeId();

        DecisionResponse decisionResponse = new DecisionResponse();
        decisionResponse.setDecisionId(decisionId);
        decisionResponse.setDecisionRangeId(decisionRangeId);
        decisionResponse.setTheState(DataConstants.TheState.VALID);
        //            decisionResponse.setBizState(DataConstants.BizState.FINISHED);
        List<DecisionResponse> decisionResponses = decisionResponseMapper.selectTMfDecisionRecordList(
                decisionResponse);
        List<Long> playerIds = new ArrayList<>();
        if (idNumber != null) {
            List<DecisionPlayer> players = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionResponse.getDecisionId());
            playerIds = players.stream().map(DecisionPlayer::getDecisionPlayerId).distinct().collect(Collectors.toList());
        }
        // 不是本人的响应，不展示签名
        for (DecisionResponse respons : decisionResponses) {
            if (!playerIds.contains(respons.getDecisionPlayerId())) {
                respons.setSignature(null);
            }
        }

        List<DecisionResponseVo> vos = BeanUtil.copyToList(decisionResponses, DecisionResponseVo.class);
        decisionView.setDecisionResponseList(vos);
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        BeanUtils.copyProperties(decision, decisionView);

        DecisionOption decisionOption = new DecisionOption();
        decisionOption.setDecisionId(decisionId);
        decisionOption.setTheState(DataConstants.TheState.VALID);
        List<DecisionOption> optionList = decisionOptionMapper.selectTMfOptionList(decisionOption);

        List<DecisionOptionResponse> decisionOptionResponses = listLastDecisionOptionResponse(decisionView, playerIds);//上次选择的选项IdList
        decisionView.setDecisionOptionResponseList(decisionOptionResponses);
        decisionView.setMyOptionList(optionList);

        return decisionView;
    }

//    @Override
//    public List<AppActNumVO> selectActNum(DecisionView decisionView) {
//        List<AppActNumVO> list = new ArrayList<>();
//        String idNumber = decisionView.getIdNumber();
//
//        List<String> stringList = Arrays.asList("业主表决", "业委会选举", "监委会选举");
//        if (StringUtils.isBlank(idNumber)) {
//            logger.info("权利人证件号为空");
//            for (String name : stringList) {
//                AppActNumVO appActNumVO = new AppActNumVO();
//                appActNumVO.setName(name);
//                appActNumVO.setNum(0);
//                list.add(appActNumVO);
//            }
//        } else {
//            for (String name : stringList) {
//                AppActNumVO appActNumVO = new AppActNumVO();
//                appActNumVO.setName(name);
//                switch (name) {
//                    case "业主表决": {
//                        DecisionView decision = new DecisionView();
//                        decision.setIdNumber(idNumber);
//                        decision.setFilterChar(SysConstants.SYS_NO);
//                        decision.setFilterDecisionType("OWNERS");
//
//                        //                        decision.setFilterJSCS(SysConstants.SYS_NO);
//                        int num = appDecisionMapper.selectActNum(decision);
//                        appActNumVO.setNum(num);
//                        break;
//                    }
//                    case "业委会选举": {
//                        DecisionView decision = new DecisionView();
//                        decision.setIdNumber(idNumber);
//                        decision.setFilterChar(SysConstants.SYS_NO);
//                        decision.setDecisionType("OWNERS");
//                        decision.setFilterJSCS(SysConstants.SYS_NO);
//                        int num = appDecisionMapper.selectActNum(decision);
//                        appActNumVO.setNum(num);
//                        break;
//                    }
//                    case "监委会选举": {
//                        DecisionView decision = new DecisionView();
//                        decision.setIdNumber(idNumber);
//                        decision.setFilterChar(SysConstants.SYS_NO);
//                        decision.setDecisionType("OWNERS");
//                        decision.setBusinessType("1");
//                        int num = appDecisionMapper.selectActNum(decision);
//                        appActNumVO.setNum(num);
//                        break;
//                    }
//                    default:
//                        appActNumVO.setNum(0);
//                        break;
//                }
//                list.add(appActNumVO);
//            }
//        }
//
//        return list;
//    }

    /**
     * 获取决策范围Id更改投票状态为已送达未投票
     *
     * @param decisionView
     * @return
     */
    @Override
    public int haveBeenSent(DecisionView decisionView) {
        Long decisionRangeId = decisionView.getDecisionRangeId();//投票范围Id
        if (decisionRangeId == null) {
            throw new ServiceException("决策范围不能为空！");
        }
        DecisionRange decisionRange = decisionRangeMapper.selectTMfDecisionRangeByDecisionRangeId(
                decisionRangeId);
        decisionRange.setUpdateTime(DateUtils.getNowDate());
        if (!com.zhishu.autonomy.api.decision.constant.DecisionConstant.HAVE_TO_VOTE.equals(decisionRange.getVoteState())) {
            decisionRange.setVoteState(com.zhishu.autonomy.api.decision.constant.DecisionConstant.HAVE_BEEN_SENT);//设置投票状态为已送达未投票
            decisionRangeMapper.updateTMfDecisionRange(decisionRange);
        }
        return 1;
    }


    /**
     * 查询每个记录下的选项
     */
    @Override
    public List<DecisionOptionResponse> listDecisionOptionResponseByDecisionResponseId(Long decisionResponseId) {

        DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
        decisionOptionResponse.setDecisionResponseId(decisionResponseId);
        decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
        List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper.selectTMfOptionDecisionList(
                decisionOptionResponse);
        return decisionOptionResponses;

    }


    /**
     * 查询每个选项下的其他附件
     */
    @Override
    public List<AttachmentVo> listDecisionOptionFile(AttachmentRequestVo requestVo) {
        if (ObjectUtil.isNotEmpty(requestVo.getBusId())) {
            return remoteAttachmentService.list(requestVo).getCheckedData();
        }
        return new ArrayList<>();
    }

    @Override
    public Long getDecisionRangeId(Long decisionId, String idNumber) {
        List<DecisionPlayer> decisionPlayers = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionId);
        if (!CollectionUtils.isEmpty(decisionPlayers)) {
            return decisionPlayers.get(0).getDecisionRangeId();
        }
        return null;
    }

    @Override
    public List<Long> listDecisionRangeId(Long decisionId) {
        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        if (null == decision) {
            throw new ServiceException("表决不存在！");
        }
        CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
        if (null == ctUser) {
            throw new ServiceException("请先登录！");
        }
        if (!UserRealNameStatus.AUDITED.equals(ctUser.getRealNameStatus())) {
            throw new ServiceException("请先实名认证！");
        }
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionId(decisionId);
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);
        List<Long> rangeIds = new ArrayList<>();
        if (StringUtils.hasText(ctUser.getIdNumber())) {
            HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
            houseObligeeServiceDto.setCertNumber(ctUser.getIdNumber());
            houseObligeeServiceDto.setRealName(ctUser.getRealName());
            List<HouseObligeeVo> houseObligeeVos = remoteHouseObligeeService.queryByCertNumber(houseObligeeServiceDto).getCheckedData();
            List<Long> houseIds = houseObligeeVos.stream().map(HouseObligeeVo::getHouseId).collect(Collectors.toList());
            decisionRanges.forEach(dr -> {
                if (houseIds.contains(dr.getHouseId())) {
                    rangeIds.add(dr.getDecisionRangeId());
                }
            });
        }
        return rangeIds;
    }

    @Override
    public Map<Long, List<Long>> listDecisionRangeIdByManageId(Long manageId) {
        CtUserLoginInfo ctUser = SecurityUtils.getCtUserLoginInfo();
        if (null == ctUser) {
            throw new ServiceException("请先登录！");
        }
        if (!UserRealNameStatus.AUDITED.equals(ctUser.getRealNameStatus())) {
            throw new ServiceException("请先实名认证！");
        }
        DecisionManageEntity decisionManage = decisionManageService.getById(manageId);
        if (null == decisionManage) {
            throw new ServiceException("表决不存在！");
        }
        List<Decision> decisions = decisionMapper.selectByDecisionManageId(manageId);
        if (CollUtil.isEmpty(decisions)) {
            throw new ServiceException("表决不存在！");
        }
        DecisionRange decisionRange = new DecisionRange();
        decisionRange.setDecisionIds(decisions.stream().map(Decision::getDecisionId).distinct().collect(Collectors.toList()));
        List<DecisionRange> decisionRanges = decisionRangeMapper.selectTMfDecisionRangeList(decisionRange);
        Map<Long, List<DecisionRange>> rangeMap = decisionRanges.stream().collect(Collectors.groupingBy(DecisionRange::getDecisionId));
        Map<Long, List<Long>> rangeIdMap = new HashMap<>();
        if (StringUtils.hasText(ctUser.getIdNumber())) {
            HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
            houseObligeeServiceDto.setCertNumber(ctUser.getIdNumber());
            houseObligeeServiceDto.setRealName(ctUser.getRealName());
            List<HouseObligeeVo> houseObligeeVos = remoteHouseObligeeService.queryByCertNumber(houseObligeeServiceDto).getCheckedData();
            List<Long> houseIds = houseObligeeVos.stream().map(HouseObligeeVo::getHouseId).collect(Collectors.toList());
            for (Map.Entry<Long, List<DecisionRange>> entry : rangeMap.entrySet()) {
                rangeIdMap.put(entry.getKey(), entry.getValue().stream().filter(x -> houseIds.contains(x.getHouseId())).map(DecisionRange::getDecisionRangeId).collect(Collectors.toList()));
            }
        }
        return rangeIdMap;
    }

    @Override
    public List<DecisionView> getManageMaintainResult(DecisionView decisionView) {
        List<DecisionView> result = new ArrayList<>();
        Long decisionManageId = decisionView.getDecisionManageId();
        DecisionManageEntity decisionManage = decisionManageService.getById(decisionManageId);
        if (decisionManage != null) {
            List<Decision> decisions = decisionMapper.selectByDecisionManageId(decisionManageId);
            for (Decision decision : decisions) {
                DecisionView decisionV = BeanUtil.copyProperties(decisionView, DecisionView.class);
                BeanUtil.copyProperties(decision, decisionV);
                if (decisionWeightCalculateVersion.equals("v2")) {
                    selectOptionH5V2(decisionView);
                } else {
                    selectOptionH5(decisionView);//上次选择的选项IdList
                }
                result.add(decisionV);
            }
        }
        return result;
    }

    @Override
    public Map<Long, List<Long>> manageListLastDecisionOptionId(DecisionView decisionView) {
        Map<Long, List<Long>> optionIdList = new HashMap<>();
        if(StrUtil.isNotBlank(decisionView.getIdNumber())){
            boolean encryptionEnabled = encryptionService.isEncryptionEnabled();
            if(encryptionEnabled){
                decisionView.setIdNumber(encryptionService.encrypt(decisionView.getIdNumber(), EncryptionAlgorithm.SM4).toUpperCase());
            }
        }
        Long decisionManageId = decisionView.getDecisionManageId();
        if (decisionManageId != null) {
            List<DecisionEntity> decisionEntities = decisionMapper.selectList(
                    new LambdaQueryWrapper<DecisionEntity>()
                            .eq(DecisionEntity::getDecisionManageId, decisionManageId)
                            .eq(DecisionEntity::getDecisionType, DecisionType.MULTIPLE_ISSUES)
                            .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID)
                            .eq(DecisionEntity::getBizState, FlowableConstants.BizState.FINISHED)
                            .orderByDesc(DecisionEntity::getDecisionSort)
            );
            if (CollUtil.isNotEmpty(decisionEntities)) {
                //获取子议题对应的最新的结果数据
                List<DecisionResponse> decisionResponses = decisionResponseMapper.selectList(
                        new LambdaQueryWrapper<DecisionResponse>()
                                .eq(DecisionResponse::getTheState, DataConstants.TheState.VALID)
                                .eq(DecisionResponse::getDecisionPlayerIdNumber, decisionView.getIdNumber())
                                .in(DecisionResponse::getDecisionId, decisionEntities.stream().map(DecisionEntity::getDecisionId).collect(Collectors.toList()))
                );
                if (CollUtil.isNotEmpty(decisionResponses)) {
                    Map<Long, List<DecisionResponse>> decisionResponseMap = decisionResponses.stream().collect(Collectors.groupingBy(DecisionResponse::getDecisionId));
                    for (Map.Entry<Long, List<DecisionResponse>> entry : decisionResponseMap.entrySet()) {
                        Long decisionResponseId = entry.getValue().stream().sorted(Comparator.comparing(DecisionResponse::getDecisionTime).reversed()).collect(Collectors.toList()).get(0).getDecisionResponseId();
                        List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper.selectList(
                                new LambdaQueryWrapper<DecisionOptionResponse>()
                                        .eq(DecisionOptionResponse::getDecisionResponseId, decisionResponseId)
                                        .eq(DecisionOptionResponse::getTheState, DataConstants.TheState.VALID)
                        );
                        optionIdList.put(entry.getKey(), decisionOptionResponses.stream().map(DecisionOptionResponse::getDecisionOptionId).collect(Collectors.toList()));
                    }
                }
            }
        }
        return optionIdList;
    }
}
