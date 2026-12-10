package com.zhishu.autonomy.decisionResponse.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhishu.autonomy.api.decision.constant.DecisionConstant;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.app.utils.AppUtils;
import com.zhishu.autonomy.decision.domain.Decision;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.mapper.DecisionMapper;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionManage.domain.DecisionManage;
import com.zhishu.autonomy.decisionManage.mapper.DecisionManageMapper;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.mapper.DecisionOptionResponseMapper;
import com.zhishu.autonomy.decisionOptionResponse.service.DecisionOptionResponseService;
import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionPlayer.service.DecisionPlayerService;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionRange.service.DecisionRangeService;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponse;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseImportVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseManageVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseVo;
import com.zhishu.autonomy.decisionResponse.mapper.DecisionResponseMapper;
import com.zhishu.autonomy.decisionResponse.service.DecisionResponseService;
import com.zhishu.autonomy.decisionWeightRange.domain.DecisionWeightRange;
import com.zhishu.autonomy.decisionWeightRange.mapper.DecisionWeightRangeMapper;
import com.zhishu.autonomy.lock.DistributedLockService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.loginInfo.CtUserLoginInfo;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.common.security.utils.SecurityUtils;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.mybatis.annotation.EncryptionAlgorithm;
import com.zhishu.mybatis.service.EncryptionService;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeCheckVo;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeServiceDto;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static com.zhishu.autonomy.api.decision.constant.DecisionConstant.HAVE_TO_VOTE;
import static com.zhishu.autonomy.api.decision.constant.DecisionConstant.OFF_LINE;

/**
 * 决策记录Service业务层处理
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class DecisionResponseServiceImpl extends ServiceImpl<DecisionResponseMapper, DecisionResponse> implements DecisionResponseService {

    @Resource
    private DecisionResponseMapper decisionResponseMapper;

    @Resource
    private DecisionPlayerMapper decisionPlayerMapper;

    @Resource
    private DecisionRangeMapper decisionRangeMapper;

    @Resource
    private DecisionOptionResponseMapper decisionOptionResponseMapper;

    @Resource
    private DecisionWeightRangeMapper decisionWeightRangeMapper;

    @Resource
    private DecisionMapper decisionMapper;

    @Resource
    private DecisionManageMapper decisionManageMapper;

    @Autowired
    private DecisionOptionMapper decisionOptionMapper;
    @Autowired
    private DecisionPlayerService decisionPlayerService;

    @Autowired
    private DecisionService decisionService;

    @Autowired
    private DecisionRangeService decisionRangeService;

    @Autowired
    private RemoteHouseObligeeService remoteHouseObligeeService;

    @Autowired
    private DistributedLockService distributedLockService;
    @Resource
    private EncryptionService encryptionService;

    /**
     * 导入线下票锁过期时间, 默认为5分钟
     */
    public static final String OFFLINE_RECORD_LOCK = "OFFLINE_RECORD_LOCK:";

    /**
     * 导入线下票锁过期时间, 默认为5分钟
     */
    public static final int DECISION_OFFLINE_IMPORT_LOCK_EXPIRE = 1000 * 300;

    @Value("${decision.weight-calculate.version:v1}")
    private String decisionWeightCalculateVersion;
    @Autowired
    private DecisionOptionResponseService decisionOptionResponseService;

    /**
     * 查询决策记录
     *
     * @param decisionResponseId 决策记录主键
     * @return 决策记录
     */
    @Override
    public DecisionResponse getByDecisionResponseId(Long decisionResponseId) {
        DecisionResponse decisionResponse = decisionResponseMapper.selectTMfDecisionRecordByDecisionRecordId(decisionResponseId);
        DecisionOptionResponse req = new DecisionOptionResponse();
        req.setDecisionResponseId(decisionResponseId);
        List<DecisionOptionResponse> decisionOptionResponses = decisionOptionResponseMapper.selectOptionDecisionByRecordIdList(req);
        //查询此次选择的选项id
        Set<Long> optionIds = decisionOptionResponses.stream().map(DecisionOptionResponse::getDecisionOptionId).collect(Collectors.toSet());
        //根据id查询选项
        DecisionOption req2 = new DecisionOption();
        req2.setOptionIds(new ArrayList<>(optionIds));
        List<DecisionOption> list = decisionOptionMapper.selectAppTMfOptionList(req2);
        decisionResponse.setOptionList(list);

//        if (ObjectUtil.isNotEmpty(decisionResponse.getDecisionResult())) {
//            List<DecisionOptionDto> list = new LinkedList<>();
//            String[] split = decisionResponse.getDecisionResult().split(",");
//            for (String s : split) {
//                DecisionOptionDto tMfOption = decisionOptionMapper.getByDecisionOptionId(Long.valueOf(s));
//                list.add(tMfOption);
//            }
//            //根据decision_result查询历史结果
//            decisionResponse.setOptionList(list);
//        }
        return decisionResponse;
    }

    @Override
    public DecisionResponseVo getInfoForApp(Long decisionResponseId) {
        DecisionResponse decisionResponse = getByDecisionResponseId(decisionResponseId);
        if (decisionResponse == null) {
            return null;
        }
        DecisionResponseVo vo = BeanUtil.copyProperties(decisionResponse, DecisionResponseVo.class);

        if (!SecurityUtils.isLogin()) {
            vo.setSignature(null);
            return vo;
        }
        CtUserLoginInfo ctLoginUser = SecurityUtils.getCtUserLoginInfo();
        String idNumber = ctLoginUser.getIdNumber();
        if (StrUtil.isBlank(idNumber)) {
            vo.setSignature(null);
            return vo;
        }

        if (decisionWeightCalculateVersion.equals("v1")) {
            List<DecisionPlayer> players = decisionPlayerService.listByIdNumberAndDecisionId(idNumber, decisionResponse.getDecisionId());
            // 不是本人的响应，不展示签名
            boolean match = Optional.ofNullable(players).map(i -> i.stream().anyMatch(j -> j.getDecisionPlayerId().compareTo(vo.getDecisionPlayerId()) == 0))
                    .orElse(false);
            if (!match) {
                vo.setSignature(null);
            }
        } else {
            //先加密
            boolean encryptionEnabled = encryptionService.isEncryptionEnabled();
            if(encryptionEnabled){
                if(StrUtil.isNotBlank(idNumber)){
                    idNumber = encryptionService.encrypt(idNumber, EncryptionAlgorithm.SM4).toUpperCase();
                }
            }
            if (!idNumber.equals(vo.getDecisionPlayerIdNumber())) {
                vo.setSignature(null);
            }
        }
        return vo;
    }

    @Override
    public void addManage(DecisionResponseManageVo decisionResponseManageVo) {
        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionResponseManageVo.getDecisionManageId());

        if (ObjectUtil.isNull(decisionManage)) {
            throw new ServiceException("决策不存在");
        }
        List<DecisionResponse> decisionResponses = decisionResponseManageVo.getDecisionResponses();
        if (CollUtil.isEmpty(decisionResponses)) {
            throw new ServiceException("议题记录信息为空！");
        }
        for (DecisionResponse decisionRespons : decisionResponses) {
            if (decisionWeightCalculateVersion.equals("v1")) {
                addDecisionResponseV1(decisionRespons);
            } else {
                addDecisionResponseV2(decisionRespons);
            }
        }
    }

    @Override
    public void updateManage(DecisionResponseManageVo decisionResponseManageVo) {

        DecisionManage decisionManage = decisionManageMapper.selectTMfOwnerDecisionManageByDecisionManageId(decisionResponseManageVo.getDecisionManageId());

        if (ObjectUtil.isNull(decisionManage)) {
            throw new ServiceException("决策不存在");
        }
        List<DecisionResponse> decisionResponses = decisionResponseManageVo.getDecisionResponses();
        if (CollUtil.isEmpty(decisionResponses)) {
            throw new ServiceException("议题记录信息为空！");
        }
        for (DecisionResponse decisionRespons : decisionResponses) {
            decisionRespons.setUpdateUser(SecurityUtils.getUsername());
            decisionRespons.setUpdateTime(DateUtils.getNowDate());
            decisionResponseMapper.updateTMfDecisionRecord(decisionRespons);
        }
    }

    /**
     * 查询决策记录列表
     *
     * @param decisionResponse 决策记录
     * @return 决策记录
     */
    @Override
    public List<DecisionResponse> list(DecisionResponse decisionResponse) {
        decisionResponse.setTheState(DataConstants.TheState.VALID);
        return decisionResponseMapper.selectTMfDecisionRecordList(decisionResponse);
    }

    /**
     * 新增决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    @Override
    public int add(DecisionResponse decisionResponse) {
        if (decisionWeightCalculateVersion.equals("v1")) {
            return addDecisionResponseV1(decisionResponse);
        } else {
            return addDecisionResponseV2(decisionResponse);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public int addDecisionResponseV1(DecisionResponse decisionResponse) {
        Long decisionRangeId = decisionResponse.getDecisionRangeId();
        String decisionPlayerIdNumber = decisionResponse.getDecisionPlayerIdNumber();//证件号
        Long decisionId = decisionResponse.getDecisionId();//决策ID
        String faceRecognition = decisionResponse.getFaceRecognition();//人脸识别标识
        String decisionPlayerIdType = decisionResponse.getDecisionPlayerIdType();
        if (decisionRangeId == null) {
            throw new ServiceException("请选择一条决策范围");
        }
        if (decisionResponse.getVoteMethod() != null) {
            if (faceRecognition == null || faceRecognition.trim().isEmpty() || faceRecognition.equals("0")) {
                throw new ServiceException("人脸识别未通过！");
            }
        }

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);
        String decisionType = decision.getDecisionType();
        String decisionResult = null;
        //拼接选项的结果id
        List<DecisionOption> optionList1 = decisionResponse.getOptionList();
        decisionResult = optionList1.stream().map(item -> item.getDecisionOptionId().toString()).collect(Collectors.joining(","));
        if (DecisionType.NORMAL.equals(decisionType)) {
            List<DecisionOption> optionList = decisionResponse.getOptionList();
            if (optionList.isEmpty()) {
                throw new ServiceException("请选择表决结果！");
            }
            if (optionList.size() != 1) {
                throw new ServiceException("此类表决只能选择一个结果！");
            }
        }

        //查询参与人相同证件号的List
        DecisionPlayer decisionPlayer = new DecisionPlayer();
        decisionPlayer.setIdNumber(decisionPlayerIdNumber);
        decisionPlayer.setTheState(DataConstants.TheState.VALID);
        decisionPlayer.setDecisionId(decisionId);
        decisionPlayer.setDecisionRangeId(decisionRangeId);
        Integer integer = decisionPlayerMapper.selectCountTMfDecisionPlayerList(decisionPlayer);
        if (integer == null || integer == 0) {
            throw new ServiceException("该决策人与房屋产权信息不匹配！");
        }
        // 根据证件查询所有参与人
        decisionPlayer.setDecisionRangeId(null);
        List<DecisionPlayer> mfDecisionPlayers = decisionPlayerMapper.selectTMfDecisionPlayerList(decisionPlayer);

        for (DecisionPlayer mfDecisionPlayer : mfDecisionPlayers) {
            decisionResponseMapper.updateTMfDecisionRecordByDecisionRangeId(mfDecisionPlayer.getDecisionRangeId());
            decisionResponse.setDecisionPlayerId(mfDecisionPlayer.getDecisionPlayerId());
            decisionResponse.setDecisionId(decisionId);
            decisionResponse.setDecisionRangeId(mfDecisionPlayer.getDecisionRangeId());
            decisionResponse.setTheState(DataConstants.TheState.VALID);
            try {
                decisionResponse.setCreateUser(SecurityUtils.getUsername());
            } catch (Exception e) {
                decisionResponse.setCreateUser("admin");
            }
            decisionResponse.setCreateTime(DateUtils.getNowDate());
            if (decisionResponse == null) {
                decisionResponse.setDecisionTime(DateUtils.getNowDate());
            }

            decisionResponse.setBizState(FlowableConstants.BizState.FINISHED);

            //将每次新增的记录存入decision_result字段
            decisionResponse.setDecisionResult(decisionResult);
            decisionResponse.setDecisionResponseId(null);
            decisionResponseMapper.insertTMfDecisionRecord(decisionResponse);
            updateRange(decisionResponse);
        }

        return 1;
    }

    @Transactional(rollbackFor = Exception.class)
    public int addDecisionResponseV2(DecisionResponse requestVo) {
        if (ObjectUtil.isNull(requestVo.getDecisionId())) {
            throw new ServiceException("决策ID不能为空！");
        }

        // 导入线下票会导致在线投票阻塞, 不如直接提示用户
        if (distributedLockService.hasKey(getOfflineRecordLockKey(requestVo.getDecisionId()))) {
            throw new ServiceException("正在导入线下投票记录, 请稍后再试！");
        }
        if (null == requestVo.getDecisionRangeId() && CollectionUtils.isEmpty(requestVo.getDecisionRangeIds())) {
            throw new ServiceException("请提供决策范围！");
        }
        List<Long> rangeIds = new ArrayList<>();
        if (!CollectionUtils.isEmpty(requestVo.getDecisionRangeIds())) {
            rangeIds.addAll(requestVo.getDecisionRangeIds());
        } else {
            rangeIds.add(requestVo.getDecisionRangeId());
        }
        // 查询决策对象
        DecisionEntity appDecision =
                decisionService.getById(requestVo.getDecisionId());
        List<DecisionRange> appDecisionRangeList =
                decisionRangeService.list(new LambdaQueryWrapper<DecisionRange>()
                        .in(DecisionRange::getDecisionRangeId, rangeIds)
                        .eq(DecisionRange::getTheState, DataConstants.TheState.VALID));
        if (null != requestVo.getIdentityMethod()) {
            if (CollectionUtils.isEmpty(appDecisionRangeList)) {
                throw new ServiceException("请提供决策范围！");
            }
            //根据传入的产权信息验证权利人
            HouseObligeeCheckVo houseObligeeCheckVo = new HouseObligeeCheckVo();
            houseObligeeCheckVo.setHouseId(appDecisionRangeList.get(0).getHouseId());
            houseObligeeCheckVo.setIdNumber(requestVo.getDecisionPlayerIdNumber());
            houseObligeeCheckVo.setRealName(requestVo.getDecisionPlayerName());
            houseObligeeCheckVo.setIdentityMethod(requestVo.getIdentityMethod());
            houseObligeeCheckVo.setPaperCode(requestVo.getPaperCode());
            houseObligeeCheckVo.setPaperYear(requestVo.getPaperYear());
            houseObligeeCheckVo.setPaperNumber(requestVo.getPaperNumber());
            remoteHouseObligeeService.checkObligee(houseObligeeCheckVo);
        }
        // 添加投票记录
        return this.addDecisionRecord(
                appDecision,
                appDecisionRangeList,
                requestVo.getDecisionPlayerIdNumber(),
                null,
                requestVo.getDecisionPlayerPhone(),
                requestVo.getDecisionPlayerId(),
                requestVo.getDecisionPlayerName(),
                requestVo.getVoteMethod(),
                requestVo.getFaceRecognition(),
                requestVo.getDecisionResult(),
                requestVo.getDecisionTime(),
                requestVo.getSignature(),
                requestVo.getOptionList()
        );

    }

    public int addDecisionRecord(DecisionEntity appDecision,
                                 List<DecisionRange> appDecisionRangeList,
                                 String idNumber,
                                 String idNumType,
                                 String phone,
                                 Long playerId,
                                 String policymaker,
                                 String voteWay,
                                 String faceRecognition,
                                 String decisionResult,
                                 Date decisionTime,
                                 String signature,
                                 List<DecisionOption> appOptionList) {
        if (ObjectUtil.isNull(appDecision)) {
            throw new ServiceException("决策不存在！");
        }

        if (!AppUtils.isInTheElection(appDecision)) {
            throw new ServiceException("表决未开始或已结束！");
        }

        // 所见即所投，用户发起投票前，用户决策范围可能已经发生变化
        if (CollUtil.isEmpty(appDecisionRangeList)) {
            throw new ServiceException("投票范围不能为空！");
        }

        // 人脸识别检查
        if (StrUtil.equals(voteWay, DecisionConstant.ON_LINE) && !StrUtil.equals(faceRecognition, "1")) {
            throw new ServiceException("人脸识别未通过！");
        }

        // 维修资金类表决必须且只能选择一个结果
        String decisionType = appDecision.getDecisionType();
        if (DecisionType.NORMAL.equals(decisionType)) {
            if (CollUtil.isEmpty(appOptionList)) {
                throw new ServiceException("请选择表决结果！");
            }
            if (appOptionList.size() != 1) {
                throw new ServiceException("此类表决只能选择一个结果！");
            }
        } else if (DecisionType.OPTION.equals(decisionType) || DecisionType.MULTIPLE_ISSUES.equals(decisionType)) {
            if (null != appDecision.getMixOptionNum() && appOptionList.size() > appDecision.getMixOptionNum()) {
                throw new ServiceException("最多选择" + appDecision.getMixOptionNum() + "个选项！");
            }
        }

        // 获取房屋ID
        List<Long> obligeeHouseIds = appDecisionRangeList.stream()
                .map(DecisionRange::getHouseId)
                .filter(ObjectUtil::isNotNull).distinct().collect(Collectors.toList());

        // 查询参与人相同证件号，按户投票情况下身份证号为空
        HouseObligeeServiceDto houseObligeeServiceDto = new HouseObligeeServiceDto();
        houseObligeeServiceDto.setCertNumber(idNumber);
        houseObligeeServiceDto.setRealName(policymaker);
        houseObligeeServiceDto.setCertNumberList(AppUtils.getIdNumberList(idNumber));
        houseObligeeServiceDto.setHouseIdList(obligeeHouseIds);
        List<HouseObligeeVo> appHouseObligeeList = CollUtil.isNotEmpty(obligeeHouseIds)
                ? remoteHouseObligeeService.listByIdNumbersAndHouseIds(houseObligeeServiceDto).getCheckedData()
                : Collections.emptyList();
        if (CollUtil.isEmpty(appHouseObligeeList)) {
            throw new ServiceException("未查到有效的权利人（证件号）：" + DesensitizedUtil.idCardNum(idNumber, 1, 2));
        }
        Map<Long, List<HouseObligeeVo>> houseId2AppHouseObligees =
                appHouseObligeeList.stream().collect(Collectors.groupingBy(HouseObligeeVo::getHouseId));

        // TODO: houseIds和决策范围对应的权利人房屋一致
        List<Long> appDecisionRangeIdList = appDecisionRangeList.stream()
                .filter(i -> houseId2AppHouseObligees.containsKey(i.getHouseId()))
                .map(DecisionRange::getDecisionRangeId)
                .distinct().collect(Collectors.toList());
        if (appDecisionRangeIdList.size() != appDecisionRangeList.size()) {
            throw new ServiceException("请确认提供的决策范围都存在有效权利人");
        }

        // 更新已有记录备案状态
        this.update(new LambdaUpdateWrapper<DecisionResponse>()
                .set(DecisionResponse::getBizState, FlowableConstants.BizState.READ_COMMITTED)
                .eq(DecisionResponse::getDecisionId, appDecision.getDecisionId())
                .in(DecisionResponse::getDecisionRangeId, appDecisionRangeIdList)
                .eq(DecisionResponse::getTheState, DataConstants.TheState.VALID));

        String userName = AppUtils.getUserName();
        List<DecisionResponse> appDecisionRecordList = appDecisionRangeList.stream()
                .map(i -> {
                    List<HouseObligeeVo> appHouseObligees =
                            houseId2AppHouseObligees.get(i.getHouseId());
                    if (CollUtil.isEmpty(appHouseObligees)) {
                        return null;
                    }
                    HouseObligeeVo appHouseObligee = appHouseObligees.get(0);
                    DecisionResponse appDecisionRecord = new DecisionResponse();
                    appDecisionRecord.setDecisionId(appDecision.getDecisionId());
                    appDecisionRecord.setDecisionRangeId(i.getDecisionRangeId());
                    appDecisionRecord.setDecisionPlayerIdNumber(Optional.ofNullable(appHouseObligee.getObligeeIdNumber()).orElse(StrUtil.EMPTY).toUpperCase());
                    appDecisionRecord.setDecisionPlayerIdType(StrUtil.isNotBlank(idNumType) ? idNumType : "001");
                    appDecisionRecord.setDecisionPlayerPhone(phone);
                    appDecisionRecord.setFaceRecognition(faceRecognition);
                    appDecisionRecord.setDecisionPlayerId(playerId);
                    appDecisionRecord.setDecisionPlayerName(policymaker);
                    appDecisionRecord.setVoteMethod(voteWay);
                    appDecisionRecord.setDecisionResult(decisionResult);
                    appDecisionRecord.setDecisionTime(Optional.ofNullable(decisionTime).orElse(DateUtils.getNowDate()));
                    appDecisionRecord.setSignature(signature);
                    appDecisionRecord.setBizState(FlowableConstants.BizState.FINISHED);
                    appDecisionRecord.setTheState(DataConstants.TheState.VALID);
                    appDecisionRecord.setCreateUser(userName);
                    appDecisionRecord.setCreateTime(DateUtils.getNowDate());
                    return appDecisionRecord;
                })
                .filter(ObjectUtil::isNotNull).collect(Collectors.toList());

        this.saveBatch(appDecisionRecordList);
        this.updateRangeV2(appDecision, appDecisionRecordList, appOptionList, userName);
        return appDecisionRecordList.size();
    }


    /**
     * 每新增一个决策记录反写到决策范围里
     */
    public void updateRange(DecisionResponse decisionResponse) {
        Long decisionResponseId = decisionResponse.getDecisionResponseId();
        Long decisionId = decisionResponse.getDecisionId();//决策Id
        Long decisionRangeId = decisionResponse.getDecisionRangeId();//决策范围ID

        Decision decision = decisionMapper.selectTMfOwnerDecisionByDecisionId(decisionId);

        //修改决策范围决策记录Id为最新的
        DecisionRange decisionRange = decisionRangeMapper
                .selectTMfDecisionRangeByDecisionRangeId(decisionRangeId);
        decisionRange.setDecisionResponseId(decisionResponseId);
        try {
            decisionRange.setUpdateUser(SecurityUtils.getUsername());
        } catch (Exception e) {
            decisionRange.setUpdateUser("admin");
        }
        decisionRange.setUpdateTime(DateUtils.getNowDate());
        decisionRange.setVoteState(HAVE_TO_VOTE);
        decisionRange.setVoteSource(OFF_LINE);
        decisionRange.setVoteWay(OFF_LINE);
        if (decisionResponse.getVoteMethod() != null) {
            decisionRange.setVoteWay(decisionResponse.getVoteMethod());
        }
        List<DecisionOption> optionDecisionList = decisionResponse.getOptionList();//此次决策所选择的选项

        for (DecisionOption decisionOption : optionDecisionList) {
            DecisionOptionResponse decisionOptionResponse = new DecisionOptionResponse();
            decisionOptionResponse.setDecisionOptionId(decisionOption.getDecisionOptionId());
            decisionOptionResponse.setDecisionOptionName(decisionOption.getDecisionOptionName());
            decisionOptionResponse.setScore(decisionOption.getScore());
            decisionOptionResponse.setGoal(decisionOption.getScore());
            decisionOptionResponse.setDecisionResponseId(decisionResponseId);
            decisionOptionResponse.setTheState(DataConstants.TheState.VALID);
            try {
                decisionOptionResponse.setCreateUser(SecurityUtils.getUsername());
            } catch (Exception e) {
                decisionOptionResponse.setCreateUser("admin");
            }
            decisionOptionResponse.setCreateTime(DateUtils.getNowDate());
            decisionOptionResponseMapper.insertTMfOptionDecision(decisionOptionResponse);
        }
        String voteResult = optionDecisionList.stream().map(DecisionOption::getDecisionOptionName).collect(Collectors.joining(","));
        if (decision.getDecisionType().equals(DecisionType.OPTION)) {
            voteResult = optionDecisionList.stream().map(x -> x.getDecisionOptionId().toString())
                    .collect(Collectors.joining(","));
        }
        //修改决策范围表决策结果
        decisionRange.setVoteResult(voteResult);
        decisionRangeMapper.updateTMfDecisionRange(decisionRange);
        Long decisionWeightId = decisionRange.getDecisionWeightId();//决策权数Id
        //修改权数决策变表决结果
        DecisionWeightRange decisionWeightRange = new DecisionWeightRange();
        decisionWeightRange.setDecisionWeightId(decisionWeightId);
        decisionWeightRange.setVoteResult(voteResult);
        try {
            decisionWeightRange.setUpdateUser(SecurityUtils.getUsername());
        } catch (Exception e) {
            decisionWeightRange.setUpdateUser("admin");
        }
        decisionWeightRange.setUpdateTime(DateUtils.getNowDate());
        decisionWeightRange.setVoteSource(OFF_LINE);
        decisionWeightRange.setVoteMethod(OFF_LINE);
        if (decisionResponse.getVoteMethod() != null) {
            decisionWeightRange.setVoteMethod(decisionResponse.getVoteMethod());
        }
        decisionWeightRange.setDecisionResponseId(decisionResponse.getDecisionResponseId());
        decisionWeightRangeMapper.updateTMfDecisionWeightRange(decisionWeightRange);
    }


    /**
     * 每新增一个决策记录反写到决策范围里
     */
    private void updateRangeV2(DecisionEntity appDecision, List<DecisionResponse> appDecisionRecordList, List<DecisionOption> appOptionList, String userName) {
        log.info("投票记录：{}", JSONUtil.toJsonStr(appDecisionRecordList));

        // 投票结果
        String voteResult = DecisionType.OPTION.equals(appDecision.getDecisionType()) || DecisionType.MULTIPLE_ISSUES.equals(appDecision.getDecisionType())
                ? appOptionList.stream().map(x -> x.getDecisionOptionId().toString()).collect(Collectors.joining(","))
                : appOptionList.stream().map(DecisionOption::getDecisionOptionName).collect(Collectors.joining(","));

        //修改决策范围决策记录Id为最新的
        List<DecisionOptionResponse> appOptionDecisionList = appDecisionRecordList.stream()
                .map(i -> appOptionList.stream()
                        .map(appOption -> {
                            DecisionOptionResponse appOptionDecision = new DecisionOptionResponse();
                            appOptionDecision.setDecisionOptionId(appOption.getDecisionOptionId());
                            appOptionDecision.setDecisionOptionName(appOption.getDecisionOptionName());
                            appOptionDecision.setScore(appOption.getScore());
                            appOptionDecision.setGoal(appOption.getScore());
                            appOptionDecision.setDecisionResponseId(i.getDecisionResponseId());
                            appOptionDecision.setTheState(DataConstants.TheState.VALID);
                            appOptionDecision.setCreateUser(userName);
                            appOptionDecision.setCreateTime(DateUtils.getNowDate());
                            appOptionDecision.setSort(Optional.ofNullable(appOption.getOptionSort()).map(Object::toString).orElse(""));
                            return appOptionDecision;
                        })
                        .collect(Collectors.toList()))
                .flatMap(Collection::stream)
                .collect(Collectors.toList());

        // 修改决策范围表决策结果
        // 注意：投票行为和决策人更新暂时并无冲突，但是会影响到图表的实时统计
        List<DecisionRange> appDecisionRangeList =
                appDecisionRecordList.stream()
                        .map(i -> {
                            DecisionRange appDecisionRange = new DecisionRange();
                            appDecisionRange.setDecisionRangeId(i.getDecisionRangeId());
                            appDecisionRange.setDecisionResponseId(i.getDecisionResponseId());
                            appDecisionRange.setVoteState(HAVE_TO_VOTE);
                            appDecisionRange.setVoteSource(OFF_LINE);
                            appDecisionRange.setVoteWay(Optional.ofNullable(i.getVoteMethod()).orElse(OFF_LINE));
                            appDecisionRange.setVoteResult(voteResult);
                            appDecisionRange.setUpdateUser(userName);
                            appDecisionRange.setUpdateTime(DateUtils.getNowDate());
                            appDecisionRange.setTheState(DataConstants.TheState.VALID);
                            return appDecisionRange;
                        })
                        .collect(Collectors.toList());

        decisionOptionResponseService.saveBatch(appOptionDecisionList);
        decisionRangeMapper.batchUpdateObject(appDecisionRangeList);
    }

    /**
     * 修改决策记录
     *
     * @param decisionResponse 决策记录
     * @return 结果
     */
    @Override
    public int update(DecisionResponse decisionResponse) {
        decisionResponse.setUpdateUser(SecurityUtils.getUsername());
        decisionResponse.setUpdateTime(DateUtils.getNowDate());
        return decisionResponseMapper.updateTMfDecisionRecord(decisionResponse);
    }

    /**
     * 批量删除决策记录
     *
     * @param decisionResponseIds 需要删除的决策记录主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionResponseIds(Long[] decisionResponseIds) {
        return decisionResponseMapper.deleteTMfDecisionRecordByDecisionRecordIds(decisionResponseIds);
    }

    /**
     * 删除决策记录信息
     *
     * @param decisionResponseId 决策记录主键
     * @return 结果
     */
    @Override
    public int deleteByDecisionResponseIdId(Long decisionResponseId) {
        return decisionResponseMapper.deleteTMfDecisionRecordByDecisionRecordId(decisionResponseId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void importDecisionResponse(List<DecisionResponseImportVo> importVos, String decisionCode) {
        if (importVos == null || importVos.size() == 0) {
            throw new ServiceException("导入数据为空");
        }

        Iterator<DecisionResponseImportVo> iterator1 = importVos.iterator();
        while (iterator1.hasNext()) {
            DecisionResponseImportVo next = iterator1.next();
            if (next == null || StringUtils.isEmpty(next.getDecisionPlayerIdNumber())) {
                iterator1.remove();
            }

            next.setPosition(Optional.ofNullable(next.getPosition()).orElse("").trim());
            next.setDecisionPlayerIdNumber(Optional.ofNullable(next.getDecisionPlayerIdNumber()).orElse("").trim());
            next.setDecisionPlayerName(Optional.ofNullable(next.getDecisionPlayerName()).orElse("").trim());
        }

        // 查询表决信息
        Decision decisionCr = new Decision();
        decisionCr.setTheState(DataConstants.TheState.VALID);
        decisionCr.setDecisionCode(decisionCode);
        List<Decision> decisions = decisionMapper
                .selectTMfOwnerDecisionList(decisionCr);
        if (decisions == null || decisions.size() == 0) {
            return;
        }

        Decision decision = decisions.get(0);
        Long decisionId = decision.getDecisionId();

        if (decisionId == null) {
            return;
        }

        // 获取表决下选项
        DecisionOption decisionOptionCr = new DecisionOption();
        decisionOptionCr.setDecisionId(decisionId);
        List<DecisionOption> decisionOptions = decisionOptionMapper.selectTMfOptionList(decisionOptionCr);
        if (decisionOptions == null || decisionOptions.size() == 0) {
            throw new ServiceException("选项数据为空");
        }

        Map<String, DecisionOption> tMfOptionNameMap = decisionOptions.parallelStream().filter(e -> e.getDecisionOptionName() != null)
                .collect(Collectors.toMap(e -> e.getDecisionOptionName(), e -> e, (e1, e2) -> e1));

//        log.info("导入读取的数据：" + decisionResponseImportVoImpsses == null ? "" : JSON.toJSONString(decisionResponseImportVoImpsses));

        // 查询对应的表决范围数据
        List<String> positionList = importVos.parallelStream().filter(e -> e.getPosition() != null)
                .map(e -> e.getPosition().trim()).distinct().collect(Collectors.toList());
        if (positionList == null || positionList.size() == 0) {
            throw new ServiceException("房屋坐落数据为空");
        }

        DecisionRange decisionRangeCr = new DecisionRange();
        decisionRangeCr.setTheState(DataConstants.TheState.VALID);
        decisionRangeCr.setDecisionId(decisionId);
        decisionRangeCr.setPositionList(positionList);
        List<DecisionRange> decisionRanges = decisionRangeMapper
                .selectTMfDecisionRangeList(decisionRangeCr);
        if (decisionRanges == null || decisionRanges.size() == 0) {
            throw new ServiceException("表决范围数据为空");
        }
        Map<String, Long> decisionRangeMap = decisionRanges.stream().filter(e -> e.getPosition() != null)
                .collect(Collectors.toMap(e -> e.getPosition(), e -> e.getDecisionRangeId(), (e1, e2) -> e1));

        StringBuffer buffer = new StringBuffer();
        for (DecisionResponseImportVo mfDecisionRecordVoImpss : importVos) {
            String idNumber = mfDecisionRecordVoImpss.getDecisionPlayerIdNumber();
            if (StringUtils.isEmpty(idNumber)) {
                continue;
            }

            // 房屋坐落
            String position = Optional.ofNullable(mfDecisionRecordVoImpss.getPosition()).orElse("").trim();

            // 获取范围id
            Long decisionRangeId = null;
            if (decisionRangeMap != null && decisionRangeMap.get(position) != null) {
                decisionRangeId = decisionRangeMap.get(position);
            }

            DecisionPlayer decisionPlayer = new DecisionPlayer();
            decisionPlayer.setIdNumber(idNumber);
            decisionPlayer.setTheState(DataConstants.TheState.VALID);
            decisionPlayer.setDecisionId(decisionId);
            decisionPlayer.setDecisionRangeId(decisionRangeId);
            Integer integer = decisionPlayerMapper.selectCountTMfDecisionPlayerList(decisionPlayer);
            if (integer == 0) {
                buffer.append(",");
                buffer.append(decisionRangeId + "_" + idNumber);
//                throw new ServiceException("未查到有效的权利人（证件号）：" + idNumber);
            }
        }

        // 错误信息
        String errorStr = buffer.toString();
        if (StringUtils.isNotEmpty(errorStr)) {
            errorStr = errorStr.substring(1);
            throw new ServiceException("未查到有效的权利人（户室范围id_证件号）：" + errorStr);
        }

        // 按照投票时间排序；升序
        importVos.sort(new Comparator<DecisionResponseImportVo>() {
            @Override
            public int compare(DecisionResponseImportVo o1, DecisionResponseImportVo o2) {
                return o1.getDecisionTime().compareTo(o2.getDecisionTime());
            }
        });

        List<DecisionOption> optionList = new ArrayList<>();

        Iterator<DecisionResponseImportVo> iterator = importVos.iterator();
        while (iterator.hasNext()) {
            optionList.clear();

            DecisionResponseImportVo next = iterator.next();
            // 序号
            String xh = next.getXh();

            if (StringUtils.isEmpty(xh)) {
                iterator.remove();
                continue;
            }
            // 房屋坐落
            String position = Optional.ofNullable(next.getPosition()).orElse("").trim();
            // 同意；不同意；弃权
            String decisionResult = Optional.ofNullable(next.getDecisionResult()).orElse("").trim();
            // 证件号
            String idNumber = Optional.ofNullable(next.getDecisionPlayerIdNumber()).orElse("").trim();

            if (StringUtils.isEmpty(decisionResult)) {
                throw new ServiceException("决策结果为空");
            }

            // 获取决策结果
            DecisionOption decisionOption = null;
            if (tMfOptionNameMap != null && tMfOptionNameMap.get(decisionResult) != null) {
                decisionOption = tMfOptionNameMap.get(decisionResult);
            }
            if (decisionOption == null && decisionOption.getDecisionOptionId() == null) {
                throw new ServiceException("决策结果对应选项为空：" + decisionResult);
            }
            optionList.add(decisionOption);

            // 获取范围id
            Long decisionRangeId = null;
            if (decisionRangeMap != null && decisionRangeMap.get(position) != null) {
                decisionRangeId = decisionRangeMap.get(position);
            }

            DecisionResponse decisionResponse = new DecisionResponse();
            decisionResponse.setDecisionId(decisionId);
            decisionResponse.setDecisionPlayerIdType("999");
            decisionResponse.setDecisionPlayerIdNumber(idNumber);
            decisionResponse.setFaceRecognition("1");
            decisionResponse.setVoteMethod(DecisionConstant.ON_LINE);
            decisionResponse.setDecisionRangeId(decisionRangeId);
            decisionResponse.setDecisionTime(next.getDecisionTime());
            decisionResponse.setOptionList(optionList);

            add(decisionResponse);

            iterator.remove();
        }

    }

    public boolean lockByDecisionId(Long decisionId) {
        return distributedLockService.lock(getOfflineRecordLockKey(decisionId), DECISION_OFFLINE_IMPORT_LOCK_EXPIRE);
    }

    public void unlockByDecisionId(Long decisionId) {
        distributedLockService.unlock(getOfflineRecordLockKey(decisionId));
    }

    private String getOfflineRecordLockKey(Long decisionId) {
        return OFFLINE_RECORD_LOCK + String.valueOf(decisionId);
    }
}
