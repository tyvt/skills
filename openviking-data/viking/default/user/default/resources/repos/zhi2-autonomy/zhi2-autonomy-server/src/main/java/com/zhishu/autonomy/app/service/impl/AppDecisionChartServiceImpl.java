package com.zhishu.autonomy.app.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.zhishu.autonomy.api.decision.constant.DecisionState;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.app.service.AppDecisionChartService;
import com.zhishu.autonomy.app.utils.AppUtils;
import com.zhishu.autonomy.decision.constant.DecisionConstant;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decision.service.DecisionService;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOption.mapper.DecisionOptionMapper;
import com.zhishu.autonomy.decisionOption.service.DecisionOptionService;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionGroup.service.DecisionOptionGroupService;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.service.DecisionOptionResponseService;
import com.zhishu.autonomy.decisionPlayer.domain.DecisionPlayer;
import com.zhishu.autonomy.decisionPlayer.mapper.DecisionPlayerMapper;
import com.zhishu.autonomy.decisionRange.domain.DecisionRange;
import com.zhishu.autonomy.decisionRange.mapper.DecisionRangeMapper;
import com.zhishu.autonomy.decisionResponse.service.DecisionResponseService;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import com.zhishu.autonomy.decisionResult.mapper.DecisionResultMapper;
import com.zhishu.autonomy.decisionResult.service.DecisionResultService;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.autonomy.decisionSortWeight.service.DecisionSortWeightService;
import com.zhishu.common.core.constant.DataConstants;
import com.zhishu.common.core.exception.ServiceException;
import com.zhishu.common.core.utils.DateUtils;
import com.zhishu.flowable.api.constant.FlowableConstants;
import com.zhishu.property.api.houseObligee.RemoteHouseObligeeService;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeQuery;
import com.zhishu.property.api.houseObligee.domain.HouseObligeeVo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.zhishu.autonomy.api.decision.constant.DecisionConstant.*;
import static com.zhishu.autonomy.app.utils.AppUtils.idCar18To15;

@Service
@Slf4j
public class AppDecisionChartServiceImpl implements AppDecisionChartService {

    @Autowired
    DecisionService appDecisionService;

    @Autowired
    DecisionOptionGroupService appOptionGroupService;

    @Autowired
    DecisionOptionService appOptionService;

    @Autowired
    DecisionOptionResponseService appOptionDecisionService;

    @Autowired
    DecisionResultService appDecisionResultService;

    @Autowired
    DecisionSortWeightService decisionSortWeightService;

    @Autowired
    private DecisionRangeMapper decisionRangeMapper;

    @Autowired
    DecisionPlayerMapper decisionPlayerMapper;

    @Autowired
    DecisionResultMapper decisionResultMapper;

    @Autowired
    DecisionOptionMapper decisionOptionMapper;

    @Autowired
    RemoteHouseObligeeService remoteHouseObligeeService;
    @Autowired
    private DecisionResponseService decisionResponseService;

    // 决策统计5分钟刷新一次
    private final LoadingCache<Long, Optional<DecisionChartVo>> cache = CacheBuilder.newBuilder()
            .maximumSize(100000L)
            .expireAfterWrite(20, TimeUnit.SECONDS)
            .build(new CacheLoader<Long, Optional<DecisionChartVo>>() {
                @Override
                public Optional<DecisionChartVo> load(@NonNull Long decisionId) throws Exception {
                    try {
                        DecisionChartVo vo = AppDecisionChartServiceImpl.this.cacheDecisionChart(decisionId);
                        return Optional.ofNullable(vo);
                    } catch (Exception e) {
                        log.error("加载表决决策图失败: {}", decisionId, e);
                        return Optional.empty();
                    }
                }
            });

    /**
     * 获取决策图
     */
    @Override
    public DecisionChartVo getCachedDecisionChart(Long decisionId) {
        return cache.getUnchecked(decisionId).orElse(null);
    }

    /**
     * 缓存决策图
     */
    private DecisionChartVo cacheDecisionChart(Long decisionId) {
        DecisionEntity decisionEntity = appDecisionService.getById(decisionId);
        return this.getDecisionChart(decisionEntity, false);
    }

    private DecisionChartVo getDecisionChart(DecisionEntity decisionEntity, boolean saveDecisionPlayer) {
        if (ObjectUtil.isNotNull(decisionEntity) && DataConstants.TheState.VALID.equals(decisionEntity.getTheState())) {
            if (DecisionType.NORMAL.equals(decisionEntity.getDecisionType())) {
                return this.getMaintenanceDecisionChart(decisionEntity, saveDecisionPlayer);
            }
            if (DecisionType.OPTION.equals(decisionEntity.getDecisionType()) || DecisionType.MULTIPLE_ISSUES.equals(decisionEntity.getDecisionType())) {
                return this.getOptionDecisionChart(decisionEntity, saveDecisionPlayer);
            }
            if (DecisionType.SORT.equals(decisionEntity.getDecisionType())) {
                return this.getSortDecisionChart(decisionEntity, saveDecisionPlayer);
            }
        }
        return new DecisionChartVo();
    }

    @Override
    public DecisionChartVo getMaintenanceDecisionChart(Long decisionId) {
        DecisionEntity decisionEntity = appDecisionService.getById(decisionId);
        if (ObjectUtil.isNotNull(decisionEntity) && DataConstants.TheState.VALID.equals(decisionEntity.getTheState())) {
            if (DecisionType.NORMAL.equals(decisionEntity.getDecisionType())) {
                return this.getMaintenanceDecisionChart(decisionEntity, false);
            }
        }
        return new DecisionChartVo();
    }

    /**
     * 获取维修决策饼图包括一般决策
     */
    private DecisionChartVo getMaintenanceDecisionChart(DecisionEntity decisionEntity, boolean saveDecisionPlayer) {
        // 业主决策已经结束
        if (DecisionConstant.DecisionState.ELECTION_END.equals(decisionEntity.getDecisionState())) {
            DecisionResult result = new DecisionResult();
            result.setDecisionId(decisionEntity.getDecisionId());
            List<DecisionResult> appDecisionResultList =
                    appDecisionResultService.list(result);
            if (CollUtil.isEmpty(appDecisionResultList)) {
                return new DecisionChartVo();
            }
            return this.getByDecisionResult(decisionEntity, appDecisionResultList.get(0));
        }
        DecisionRange range = new DecisionRange();
        range.setDecisionId(decisionEntity.getDecisionId());
        List<DecisionRange> appDecisionRangeList =
                decisionRangeMapper.selectTMfDecisionRangeList(range);
        if (CollUtil.isEmpty(appDecisionRangeList)) {
            return new DecisionChartVo();
        }

        // 实时统计决策结果
        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setVoteEndDate(decisionEntity.getDecisionEndTime());
        // decisionChartVo.setDeliveredWithoutVote(0);
        // decisionChartVo.setDeliveredWithoutVoteArea(0);

        // 户室
        decisionChartVo.setTotal(Long.valueOf(appDecisionRangeList.size()));
        decisionChartVo.setTotalHouseNum(appDecisionRangeList.size());
        decisionChartVo.setOnlineHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> ON_LINE.equals(i.getVoteWay()))
                .count());
        decisionChartVo.setOfflineHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> OFF_LINE.equals(i.getVoteWay()))
                .count());
        decisionChartVo.setAgreeNum(appDecisionRangeList.stream()
                .filter(i -> AGREE.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setDisagreeNum(appDecisionRangeList.stream()
                .filter(i -> DISAGREE.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setWaiverNum(appDecisionRangeList.stream()
                .filter(i -> WAIVER.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setAgreeHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> AGREE.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setDisagreeHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> DISAGREE.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setWaiverHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> WAIVER.equals(i.getVoteResult()))
                .count());
        decisionChartVo.setDeliveredNotvoteHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                .count());
        decisionChartVo.setHaveSentHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                .count());
        decisionChartVo.setVoteHouseNum((int) (
                decisionChartVo.getAgreeNum() +
                        decisionChartVo.getDisagreeNum() +
                        decisionChartVo.getWaiverHouseNum()));
        decisionChartVo.setNotVoteHouseNum(
                decisionChartVo.getTotalHouseNum() -
                        decisionChartVo.getVoteHouseNum());
        if (decisionChartVo.getVoteHouseNum() != decisionChartVo.getOnlineHouseNum() + decisionChartVo.getOfflineHouseNum()) {
            throw new ServiceException("在线+离线投票数!=总投票数");
        }

        // 面积
        decisionChartVo.setTotalArea(appDecisionRangeList.stream()
                .map(DecisionRange::getActualarea)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setTotalAreaAll(decisionChartVo.getTotalArea());
        decisionChartVo.setAgreeArea(appDecisionRangeList.stream()
                .filter(i -> AGREE.equals(i.getVoteResult()))
                .map(DecisionRange::getActualarea)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setDisagreeArea(appDecisionRangeList.stream()
                .filter(i -> DISAGREE.equals(i.getVoteResult()))
                .map(DecisionRange::getActualarea)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setWaiverArea(appDecisionRangeList.stream()
                .filter(i -> WAIVER.equals(i.getVoteResult()))
                .map(DecisionRange::getActualarea)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setVoteArea(BigDecimal.ZERO
                .add(decisionChartVo.getAgreeArea())
                .add(decisionChartVo.getDisagreeArea())
                .add(decisionChartVo.getWaiverArea()));
        decisionChartVo.setNotVoteArea(decisionChartVo.getTotalArea()
                .subtract(decisionChartVo.getVoteArea()));

        // 权重，无决策人的决策范围合并为一个权重
        Collection<AppDecisionWeight> appDecisionWeights =
                this.getAppDecisionWeight(decisionEntity, appDecisionRangeList, saveDecisionPlayer);

        int totalWeight = appDecisionWeights.size();
        int agreeWeight = 0;
        int disagreeWeight = 0;
        int waiverWeight = 0;
        int totalWeightV2 = 0;
        int agreeWeightV2 = 0;
        int disagreeWeightV2 = 0;
        int waiverWeightV2 = 0;

        for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
            if (ObjectUtil.isNull(appDecisionWeight.getWeightId()) || appDecisionWeight.getWeightId().equals(0L)) {
                if (ObjectUtil.isNotNull(appDecisionWeight.getActive())) {
                    if (AGREE.equals(appDecisionWeight.getActive().getVoteResult())) {
                        agreeWeight++;
                    } else if (DISAGREE.equals(appDecisionWeight.getActive().getVoteResult())) {
                        disagreeWeight++;
                    } else if (WAIVER.equals(appDecisionWeight.getActive().getVoteResult())) {
                        waiverWeight++;
                    }
                }
                for (DecisionRange DecisionRange : appDecisionWeight.getDecisionRanges()) {
                    totalWeightV2++;
                    if (AGREE.equals(DecisionRange.getVoteResult())) {
                        agreeWeightV2++;
                    } else if (DISAGREE.equals(DecisionRange.getVoteResult())) {
                        disagreeWeightV2++;
                    } else if (WAIVER.equals(DecisionRange.getVoteResult())) {
                        waiverWeightV2++;
                    }
                }
            } else {
                totalWeightV2++;
                if (ObjectUtil.isNotNull(appDecisionWeight.getActive())) {
                    if (AGREE.equals(appDecisionWeight.getActive().getVoteResult())) {
                        agreeWeight++;
                        agreeWeightV2++;
                    } else if (DISAGREE.equals(appDecisionWeight.getActive().getVoteResult())) {
                        disagreeWeight++;
                        disagreeWeightV2++;
                    } else if (WAIVER.equals(appDecisionWeight.getActive().getVoteResult())) {
                        waiverWeight++;
                        waiverWeightV2++;
                    }
                }
            }
        }
        decisionChartVo.setTotalWeight((long) totalWeight);
        decisionChartVo.setAgreeWeight((long) agreeWeight);
        decisionChartVo.setDisagreeWeight((long) disagreeWeight);
        decisionChartVo.setWaiverWeight((long) waiverWeight);
        decisionChartVo.setVoteWeight((long) agreeWeight + disagreeWeight + waiverWeight);
        decisionChartVo.setNotVoteWeight(totalWeight - decisionChartVo.getVoteWeight());
        decisionChartVo.setActualTotalVote(Long.valueOf(totalWeight));
        decisionChartVo.setNotvoteNum(Long.valueOf(decisionChartVo.getNotVoteWeight()));

        decisionChartVo.setTotalWeightV2((long) totalWeightV2);
        decisionChartVo.setAgreeWeightV2((long) agreeWeightV2);
        decisionChartVo.setDisagreeWeightV2((long) disagreeWeightV2);
        decisionChartVo.setWaiverWeightV2((long) waiverWeightV2);
        decisionChartVo.setVoteWeightV2((long) agreeWeightV2 + disagreeWeightV2 + waiverWeightV2);
        decisionChartVo.setNotVoteWeightV2(totalWeightV2 - decisionChartVo.getVoteWeightV2());

        this.computeDecisionRates(decisionChartVo);
        return decisionChartVo;
    }

    /**
     * 获取选项、业委会选举决策饼图
     */
    private DecisionChartVo getOptionDecisionChart(DecisionEntity decisionEntity, boolean saveDecisionPlayer) {
        // 业主决策已经结束
        if (DecisionState.ELECTION_END.equals(decisionEntity.getDecisionState())) {
            DecisionResult result = new DecisionResult();
            result.setDecisionId(decisionEntity.getDecisionId());
            List<DecisionResult> appDecisionResultList =
                    appDecisionResultService.list(result);
            if (CollUtil.isEmpty(appDecisionResultList)) {
                return new DecisionChartVo();
            }
            DecisionChartVo decisionChartVo = this.getByDecisionResult(decisionEntity, appDecisionResultList.get(0));

            List<DecisionOption> appOptionList = this.selectOptionList(decisionEntity);
            DecisionOptionGroup group = new DecisionOptionGroup();
            group.setDecisionId(decisionEntity.getDecisionId());
            List<DecisionOptionGroup> appOptionGroupList =
                    appOptionGroupService.list(group);
            this.computeOptionRatios(decisionChartVo, appOptionList);
            this.computeOptionGroups(decisionEntity, appOptionList, appOptionGroupList);
            decisionChartVo.setDecisionOptionList(appOptionList);
            decisionChartVo.setDecisionOptionGroupList(appOptionGroupList);
            return decisionChartVo;
        }

        DecisionRange range = new DecisionRange();
        range.setDecisionId(decisionEntity.getDecisionId());
        List<DecisionRange> appDecisionRangeList =
                decisionRangeMapper.selectTMfDecisionRangeList(range);
        if (CollUtil.isEmpty(appDecisionRangeList)) {
            return new DecisionChartVo();
        }

        // 实时统计决策结果
        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setVoteEndDate(decisionEntity.getDecisionEndTime());
        // decisionChartVo.setDeliveredWithoutVote(0);
        // decisionChartVo.setDeliveredWithoutVoteArea(0);

        // 户室
        decisionChartVo.setTotal(Long.valueOf(appDecisionRangeList.size()));
        decisionChartVo.setTotalHouseNum(appDecisionRangeList.size());
        decisionChartVo.setOnlineHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> ON_LINE.equals(i.getVoteWay()))
                .count());
        decisionChartVo.setOfflineHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> OFF_LINE.equals(i.getVoteWay()))
                .count());
        // 差异：decisionChartVo.setAgreeHouseNum();
        // 差异：decisionChartVo.setDisagreeHouseNum();
        // 差异：decisionChartVo.setDisagreeHouseNum();
        decisionChartVo.setDeliveredNotvoteHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                .count());
        decisionChartVo.setHaveSentHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                .count());
        decisionChartVo.setVoteHouseNum((int) appDecisionRangeList.stream()
                .filter(i -> StrUtil.isNotBlank(i.getVoteResult()))
                .count());
        decisionChartVo.setNotVoteHouseNum(
                decisionChartVo.getTotalHouseNum() -
                        decisionChartVo.getVoteHouseNum());

        // 面积
        decisionChartVo.setTotalArea(appDecisionRangeList.stream()
                .map(DecisionRange::getActualarea)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setTotalAreaAll(decisionChartVo.getTotalArea());
        // 差异：decisionChartVo.setAgreeArea();
        // 差异：decisionChartVo.setDisagreeArea();
        // 差异：decisionChartVo.setWaiverArea();
        decisionChartVo.setVoteArea(appDecisionRangeList.stream()
                .filter(i -> ObjectUtil.isNotNull(i.getVoteResult()))
                .map(DecisionRange::getActualarea)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        decisionChartVo.setNotVoteArea(decisionChartVo.getTotalArea()
                .subtract(decisionChartVo.getVoteArea()));

        // 权重，无决策人的决策范围合并为一个权重
        Collection<AppDecisionWeight> appDecisionWeights =
                this.getAppDecisionWeight(decisionEntity, appDecisionRangeList, saveDecisionPlayer);

        int totalWeight = appDecisionWeights.size();
        int voteWeight = 0;
        for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
            if (ObjectUtil.isNotNull(appDecisionWeight.getActive())) {
                if (StrUtil.isNotBlank(appDecisionWeight.getActive().getVoteResult())) {
                    voteWeight++;
                }
            }
        }

        decisionChartVo.setTotalWeight((long) totalWeight);
        // 差异：decisionChartVo.setAgreeWeight(agreeWeight);
        // 差异：decisionChartVo.setDisagreeWeight(disagreeWeight);
        // 差异：decisionChartVo.setWaiverWeight(waiverWeight);

        decisionChartVo.setVoteWeight((long) voteWeight);
        decisionChartVo.setNotVoteWeight(decisionChartVo.getTotalWeight() - decisionChartVo.getVoteWeight());
        decisionChartVo.setActualTotalVote(decisionChartVo.getTotalWeight());

        // V2权重计算
        int totalWeightV2 = 0;
        int voteWeightV2 = 0;
        for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
            if (appDecisionWeight.getWeightId().equals(0L)) {
                for (DecisionRange DecisionRange : appDecisionWeight.getDecisionRanges()) {
                    totalWeightV2++;
                    if (StrUtil.isNotBlank(DecisionRange.getVoteResult())) {
                        voteWeightV2++;
                    }
                }
            } else {
                totalWeightV2++;
                if (ObjectUtil.isNotNull(appDecisionWeight.getActive()) &&
                        StrUtil.isNotBlank(appDecisionWeight.getActive().getVoteResult())) {
                    voteWeightV2++;
                }
            }
        }
        decisionChartVo.setAgreeWeight(0L);
        decisionChartVo.setAgreeWeightV2(0L);
        decisionChartVo.setTotalWeightV2((long) totalWeightV2);
        // 差异：decisionChartVo.setAgreeWeightV2(agreeWeightV2);
        // 差异：decisionChartVo.setDisagreeWeightV2(disagreeWeightV2);
        // 差异：decisionChartVo.setWaiverWeightV2(waiverWeightV2);
        decisionChartVo.setVoteWeightV2((long) voteWeightV2);
        decisionChartVo.setNotVoteWeightV2((long) totalWeightV2 - voteWeightV2);
        this.computeDecisionRates(decisionChartVo);

        // 决策选项
        List<DecisionOption> appOptionList = this.selectOptionList(decisionEntity);
        DecisionOptionGroup group = new DecisionOptionGroup();
        group.setDecisionId(decisionEntity.getDecisionId());
        List<DecisionOptionGroup> appOptionGroupList = appOptionGroupService.list(group);
        this.computeOptionScores(appOptionList, appDecisionRangeList, appDecisionWeights);
        this.computeOptionRatios(decisionChartVo, appOptionList);
        this.computeOptionGroups(decisionEntity, appOptionList, appOptionGroupList);
        decisionChartVo.setDecisionOptionList(appOptionList);
        decisionChartVo.setDecisionOptionGroupList(appOptionGroupList);
        return decisionChartVo;
    }

    /**
     * 获取排序决策饼图
     */
    private DecisionChartVo getSortDecisionChart(DecisionEntity decisionEntity, boolean saveDecisionPlayer) {
        // 决策选项
        List<DecisionOption> tMfOptions = this.selectOptionList(decisionEntity);

        DecisionChartVo decisionChartVo = new DecisionChartVo();
        // 表决结束直接获取结果
        if (DecisionState.ELECTION_END.equals(decisionEntity.getDecisionState())) {
            DecisionResult result = new DecisionResult();
            result.setDecisionId(decisionEntity.getDecisionId());
            List<DecisionResult> appDecisionResultList = appDecisionResultService.list(result);
            if (CollUtil.isEmpty(appDecisionResultList)) {
                return decisionChartVo;
            }
            decisionChartVo = this.getByDecisionResult(decisionEntity, appDecisionResultList.get(0));
            DecisionSortWeight decisionSortWeight = new DecisionSortWeight();
            decisionSortWeight.setDecisionOptionId(decisionEntity.getDecisionId());
            List<DecisionSortWeight> appSortWeightList = decisionSortWeightService.list(decisionSortWeight);
            decisionChartVo.setDecisionSortWeightList(appSortWeightList);
        } else {
            DecisionRange range = new DecisionRange();
            range.setDecisionId(decisionEntity.getDecisionId());
            List<DecisionRange> appDecisionRangeList =
                    decisionRangeMapper.selectTMfDecisionRangeList(range);
            if (CollUtil.isEmpty(appDecisionRangeList)) {
                return new DecisionChartVo();
            }

            // 实时统计决策结果
            decisionChartVo.setVoteEndDate(decisionEntity.getDecisionEndTime());
            // decisionChartVo.setDeliveredWithoutVote(0);
            // decisionChartVo.setDeliveredWithoutVoteArea(0);

            // 户室
            decisionChartVo.setTotal(Long.valueOf(appDecisionRangeList.size()));
            decisionChartVo.setTotalHouseNum(appDecisionRangeList.size());
            decisionChartVo.setOnlineHouseNum((int) appDecisionRangeList.stream()
                    .filter(i -> ON_LINE.equals(i.getVoteWay()))
                    .count());
            decisionChartVo.setOfflineHouseNum((int) appDecisionRangeList.stream()
                    .filter(i -> OFF_LINE.equals(i.getVoteWay()))
                    .count());
            // 差异：decisionChartVo.setAgreeHouseNum();
            // 差异：decisionChartVo.setDisagreeHouseNum();
            // 差异：decisionChartVo.setDisagreeHouseNum();
            decisionChartVo.setDeliveredNotvoteHouseNum((int) appDecisionRangeList.stream()
                    .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                    .count());
            decisionChartVo.setHaveSentHouseNum((int) appDecisionRangeList.stream()
                    .filter(i -> DID_NOT_VOTE.equals(i.getVoteState()) || HAVE_BEEN_SENT.equals(i.getVoteState()))
                    .count());
            decisionChartVo.setVoteHouseNum((int) appDecisionRangeList.stream()
                    .filter(i -> StrUtil.isNotBlank(i.getVoteResult()))
                    .count());
            decisionChartVo.setNotvoteNum(
                    decisionChartVo.getTotal() -
                            decisionChartVo.getVoteHouseNum());
            decisionChartVo.setNotVoteHouseNum(
                    decisionChartVo.getTotalHouseNum() -
                            decisionChartVo.getVoteHouseNum());

            // 面积
            decisionChartVo.setTotalArea(appDecisionRangeList.stream()
                    .map(DecisionRange::getActualarea)
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            decisionChartVo.setTotalAreaAll(decisionChartVo.getTotalArea());
            // 差异：decisionChartVo.setAgreeArea();
            // 差异：decisionChartVo.setDisagreeArea();
            // 差异：decisionChartVo.setWaiverArea();
            decisionChartVo.setVoteArea(appDecisionRangeList.stream()
                    .filter(i -> ObjectUtil.isNotNull(i.getVoteResult()))
                    .map(DecisionRange::getActualarea)
                    .reduce(BigDecimal.ZERO, BigDecimal::add));
            decisionChartVo.setNotVoteArea(decisionChartVo.getTotalArea()
                    .subtract(decisionChartVo.getVoteArea()));

            // 权重，无决策人的决策范围合并为一个权重
            Collection<AppDecisionWeight> appDecisionWeights =
                    this.getAppDecisionWeight(decisionEntity, appDecisionRangeList, saveDecisionPlayer);

            decisionChartVo.setTotalWeight((long) appDecisionWeights.size());
            // 差异：decisionChartVo.setAgreeWeight(agreeWeight);
            // 差异：decisionChartVo.setDisagreeWeight(disagreeWeight);
            // 差异：decisionChartVo.setWaiverWeight(waiverWeight);
            decisionChartVo.setVoteWeight(appDecisionWeights.stream()
                    .map(AppDecisionWeight::getActive)
                    .filter(ObjectUtil::isNotNull)
                    .filter(i -> ObjectUtil.isNotNull(i.getVoteResult()))
                    .count());
            decisionChartVo.setNotVoteWeight(decisionChartVo.getTotalWeight() - decisionChartVo.getVoteWeight());

            // V2权重计算
            int totalWeightV2 = 0;
            int voteWeightV2 = 0;
            for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
                if (appDecisionWeight.getWeightId().equals(0L)) {
                    for (DecisionRange DecisionRange : appDecisionWeight.getDecisionRanges()) {
                        totalWeightV2++;
                        if (StrUtil.isNotBlank(DecisionRange.getVoteResult())) {
                            voteWeightV2++;
                        }
                    }
                } else {
                    totalWeightV2++;
                    if (ObjectUtil.isNotNull(appDecisionWeight.getActive()) &&
                            StrUtil.isNotBlank(appDecisionWeight.getActive().getVoteResult())) {
                        voteWeightV2++;
                    }
                }
            }
            decisionChartVo.setAgreeWeight(0L);
            decisionChartVo.setAgreeWeightV2(0L);
            decisionChartVo.setTotalWeightV2((long) totalWeightV2);
            // 差异：decisionChartVo.setAgreeWeightV2(agreeWeightV2);
            // 差异：decisionChartVo.setDisagreeWeightV2(disagreeWeightV2);
            // 差异：decisionChartVo.setWaiverWeightV2(waiverWeightV2);
            decisionChartVo.setVoteWeightV2((long) voteWeightV2);
            decisionChartVo.setNotVoteWeightV2((long) totalWeightV2 - voteWeightV2);
            this.computeDecisionRates(decisionChartVo);


            // 差异：this.computeOptionScores(tMfOptions, tMfDecisionRangeList, decisionWeightId2Range);
            // 差异：this.computeOptionRatios(decisionChartVo, tMfOptions);
            List<DecisionSortWeight> appSortWeightList =
                    this.computeOptionScoreBySortWeights(tMfOptions, appDecisionRangeList, appDecisionWeights);
            decisionChartVo.setDecisionSortWeightList(appSortWeightList);
        }
        decisionChartVo.setDecisionOptionList(tMfOptions);
        return decisionChartVo;
    }

    /**
     * 查询决策选项
     */
    private List<DecisionOption> selectOptionList(DecisionEntity decisionEntity) {
        DecisionOption option = new DecisionOption();
        option.setDecisionId(decisionEntity.getDecisionId());
        option.setTheState(DataConstants.TheState.VALID);
        LambdaQueryWrapper<DecisionOption> queryWrapper = new LambdaQueryWrapper<DecisionOption>()
                .eq(DecisionOption::getDecisionId, decisionEntity.getDecisionId())
                .eq(DecisionOption::getTheState, DataConstants.TheState.VALID);
        if (!DecisionType.OPTION.equals(decisionEntity.getDecisionType()) &&
                !DecisionType.SORT.equals(decisionEntity.getDecisionType()) &&
                !DecisionType.MULTIPLE_ISSUES.equals(decisionEntity.getDecisionType())) {
            option.setBizState(FlowableConstants.BizState.READ_COMMITTED);
        }
        return appOptionService.list(option);
    }

    /**
     * 通过决策记录获取选项决策
     */
    private List<DecisionOptionResponse> selectOptionDecisionList(List<Long> decisionRecordIds) {
        final int BATCH_SIZE = 1000;
        List<DecisionOptionResponse> appOptionDecisionList = new ArrayList<>();
        int size = decisionRecordIds.size();
        for (int i = 0; i < size; i = i + BATCH_SIZE) {
            int toIndex = Math.min(i + BATCH_SIZE, size);
            appOptionDecisionList.addAll(
                    appOptionDecisionService.list(new LambdaQueryWrapper<DecisionOptionResponse>()
                            .in(DecisionOptionResponse::getDecisionResponseId, decisionRecordIds.subList(i, toIndex))
                            .eq(DecisionOptionResponse::getTheState, DataConstants.TheState.VALID)));
        }
        return appOptionDecisionList;
    }

    /**
     * 通过决策范围返回权重ID2决策范围映射
     */
    private Collection<AppDecisionWeight> getAppDecisionWeight(
            DecisionEntity decisionEntity, List<DecisionRange> appDecisionRangeList, boolean saveDecisionPlayer) {
        Map<Long, DecisionRange> houseId2AppDecisionRange =
                appDecisionRangeList.stream().filter(i -> ObjectUtil.isNotNull(i.getHouseId()))
                        .collect(Collectors.toMap(DecisionRange::getHouseId, Function.identity()));

        List<Long> houseIds = new ArrayList<>(houseId2AppDecisionRange.keySet());
        HouseObligeeQuery query = new HouseObligeeQuery();
        query.setHouseIds(houseIds);
        List<HouseObligeeVo> appHouseObligeeList = remoteHouseObligeeService.queryByHouseIds(query).getCheckedData();

        // 房屋ID2身份证号集合映射
        Map<Long, Set<String>> houseId2IdCard15s = new HashMap<>();
        for (HouseObligeeVo appHouseObligee : appHouseObligeeList) {
            Set<String> idCard15s = houseId2IdCard15s.computeIfAbsent(appHouseObligee.getHouseId(), i -> new TreeSet<>());
            if (StrUtil.isNotBlank(appHouseObligee.getObligeeIdNumber())) {
                idCard15s.add(idCar18To15(appHouseObligee.getObligeeIdNumber()));
            }
        }

        long weightId = 0L;
        // 身份证号集合2决策权重映射
        Map<Set<String>, AppDecisionWeight> idCard15s2AppDecisionWeight = new HashMap<>(8192);

        for (DecisionRange decisionRange : appDecisionRangeList) {
            Long houseId = decisionRange.getHouseId();
            Set<String> idCard15s = houseId2IdCard15s.get(houseId);
            if (CollUtil.isEmpty(idCard15s)) {
               //无权利人的,一户算一个权数
                AppDecisionWeight appDecisionWeight = AppDecisionWeight.builder()
                        .weightId(weightId)
                        .idCard15s(new TreeSet<>())
                        .decisionRanges(new ArrayList<>())
                        .build();
                appDecisionWeight.addDecisionRange(decisionRange);
                idCard15s2AppDecisionWeight.put(Collections.singleton(UUID.randomUUID().toString()), appDecisionWeight);
            } else {
                AppDecisionWeight appDecisionWeight = idCard15s2AppDecisionWeight.get(idCard15s);
                if (appDecisionWeight == null) {
                    appDecisionWeight = AppDecisionWeight.builder()
                            .weightId(weightId)
                            .idCard15s(idCard15s)
                            .decisionRanges(new ArrayList<>())
                            .build();
                    idCard15s2AppDecisionWeight.put(idCard15s, appDecisionWeight);
                }
                appDecisionWeight.addDecisionRange(decisionRange);
            }
            weightId++;
        }

        if (saveDecisionPlayer) {
            this.saveDecisionPlayer(decisionEntity.getDecisionId(), houseId2AppDecisionRange, appHouseObligeeList);
        }

        return idCard15s2AppDecisionWeight.values();
    }

    /**
     * 删除并重新保存决策人
     */
    public void saveDecisionPlayer(Long decisionId, Map<Long, DecisionRange> houseId2AppDecisionRange, List<HouseObligeeVo> appHouseObligeeList) {
        List<DecisionPlayer> appDecisionPlayerList =
                appHouseObligeeList.stream()
                        .map(i -> {
                            DecisionRange DecisionRange = houseId2AppDecisionRange.get(i.getHouseId());
                            DecisionPlayer DecisionPlayer = new DecisionPlayer();
                            DecisionPlayer.setDecisionId(decisionId);
                            DecisionPlayer.setDecisionRangeId(DecisionRange.getDecisionRangeId());
                            DecisionPlayer.setIdNumber(Optional.ofNullable(i.getObligeeIdNumber()).orElse(StrUtil.EMPTY).toUpperCase());
                            DecisionPlayer.setDecisionPlayerName(i.getObligeeName());
                            DecisionPlayer.setBizState(FlowableConstants.BizState.FINISHED);
                            DecisionPlayer.setTheState(DataConstants.TheState.VALID);
                            return DecisionPlayer;
                        })
                        .collect(Collectors.toList());
        decisionPlayerMapper.deleteByDecisionId(decisionId);
        if (CollectionUtils.isNotEmpty(appDecisionPlayerList)) {
            decisionPlayerMapper.batchInsertObject(appDecisionPlayerList);
        }
    }

    /**
     * 决策结果转决策饼图
     */
    @Override
    public DecisionChartVo getByDecisionResult(DecisionEntity decisionEntity, DecisionResult decisionResult) {
        DecisionChartVo decisionChartVo = new DecisionChartVo();
        decisionChartVo.setVoteEndDate(decisionResult.getDecisionEndTime());
        decisionChartVo.setDecisionEndTime(decisionResult.getDecisionEndTime());
        decisionChartVo.setDeliveredNotvoteNum(decisionResult.getDeliveredNotvoteNum());
        decisionChartVo.setDeliveredNotvoteArea(decisionResult.getDeliveredNotvoteArea());

        // 户数
        decisionChartVo.setTotal(Optional.ofNullable(decisionResult.getTotalHouse()).orElse(0L));
        decisionChartVo.setTotalHouseNum(Math.toIntExact(Optional.ofNullable(decisionResult.getTotalHouse()).orElse(0L)));
        decisionChartVo.setOnlineHouseNum(decisionResult.getOnlineNum() == null ? 0 : decisionResult.getOnlineNum().intValue());
        decisionChartVo.setOfflineHouseNum(decisionResult.getOfflineNum() == null ? 0 : decisionResult.getOfflineNum().intValue());
        decisionChartVo.setNotVoteHouseNum(Optional.ofNullable(decisionResult.getNotVoteHouseNum()).orElse(0));
        decisionChartVo.setVoteHouseNum(Optional.ofNullable(decisionResult.getVoteHouseNum()).orElse(0));
        decisionChartVo.setDeliveredNotvoteHouseNum(Optional.ofNullable(decisionResult.getDeliveredNotvoteHouseNum()).orElse(0));
        decisionChartVo.setHaveSentHouseNum(Optional.ofNullable(decisionResult.getDeliveredNotvoteHouseNum()).orElse(0));

        // 面积
        decisionChartVo.setTotalAreaAll(decisionResult.getTotalAreaAll());
        decisionChartVo.setTotalArea(Optional.ofNullable(decisionResult.getTotalAreaAll()).orElse(BigDecimal.ZERO));
        decisionChartVo.setAgreeArea(Optional.ofNullable(decisionResult.getAgreeArea()).orElse(BigDecimal.ZERO));
        decisionChartVo.setDisagreeArea(Optional.ofNullable(decisionResult.getDisagreeArea()).orElse(BigDecimal.ZERO));
        decisionChartVo.setWaiverArea(Optional.ofNullable(decisionResult.getWaiverArea()).orElse(BigDecimal.ZERO));
        decisionChartVo.setNotVoteArea(Optional.ofNullable(decisionResult.getNotvoteArea()).orElse(BigDecimal.ZERO));
        decisionChartVo.setVoteArea(decisionChartVo.getTotalArea().subtract(decisionChartVo.getNotVoteArea()));
        // 权重
        decisionChartVo.setActualTotalVote(Optional.ofNullable(decisionResult.getActualTotalVote()).orElse(0L));
        decisionChartVo.setWaiverNum(Optional.ofNullable(decisionResult.getWaiverNum()).orElse(0L));
        decisionChartVo.setDisagreeNum(Optional.ofNullable(decisionResult.getDisagreeNum()).orElse(0L));
        decisionChartVo.setAgreeNum(Optional.ofNullable(decisionResult.getAgreeNum()).orElse(0L));
        decisionChartVo.setNotvoteNum(Optional.ofNullable(decisionResult.getNotvoteNum()).orElse(0L));
        decisionChartVo.setTotalWeight(Optional.ofNullable(decisionResult.getActualTotalVote()).orElse(0L));
        decisionChartVo.setAgreeWeight(Optional.ofNullable(decisionResult.getAgreeNum()).orElse(0L));
        decisionChartVo.setDisagreeWeight(Optional.ofNullable(decisionResult.getDisagreeNum()).orElse(0L));
        decisionChartVo.setWaiverWeight(Optional.ofNullable(decisionResult.getWaiverNum()).orElse(0L));
        decisionChartVo.setNotVoteWeight(Optional.ofNullable(decisionResult.getNotvoteNum()).orElse(0L));
        decisionChartVo.setVoteWeight(
                Optional.ofNullable(decisionResult.getActualTotalVote()).orElse(0L) - Optional.ofNullable(decisionResult.getNotvoteNum()).orElse(0L));


        // 权重V2
        decisionChartVo.setTotalWeightV2(Optional.ofNullable(decisionResult.getTotalWeightV2()).orElse(0L));
        decisionChartVo.setAgreeWeightV2(Optional.ofNullable(decisionResult.getAgreeWeightV2()).orElse(0L));
        decisionChartVo.setDisagreeWeightV2(Optional.ofNullable(decisionResult.getDisagreeWeightV2()).orElse(0L));
        decisionChartVo.setWaiverWeightV2(Optional.ofNullable(decisionResult.getWaiverWeightV2()).orElse(0L));
        decisionChartVo.setNotVoteWeightV2(Optional.ofNullable(decisionResult.getNotvoteWeightV2()).orElse(0L));
        decisionChartVo.setVoteWeightV2(Optional.ofNullable(decisionResult.getVoteWeightV2()).orElse(0L));

        decisionChartVo.setAgreeWeightRateV2(BigDecimal.ZERO);
        decisionChartVo.setVoteWeightRateV2(BigDecimal.ZERO);

        decisionChartVo.setAgreeWeightRateV2(BigDecimal.ZERO);
        decisionChartVo.setVoteWeightRateV2(BigDecimal.ZERO);

        if (DecisionType.NORMAL.equals(decisionEntity.getDecisionType())) {
            decisionChartVo.setTotal(Optional.ofNullable(decisionEntity.getTotalHouse()).orElse(0L));
//            decisionChartVo.setTotalArea(Optional.ofNullable(decisionEntity.getTotalArea()).orElse(BigDecimal.ZERO));
            decisionChartVo.setVoteArea(BigDecimal.ZERO
                    .add(decisionChartVo.getAgreeArea())
                    .add(decisionChartVo.getDisagreeArea())
                    .add(decisionChartVo.getWaiverArea()));
            decisionChartVo.setNotVoteArea(decisionChartVo.getTotalAreaAll().subtract(decisionChartVo.getVoteArea()));

            // 总权重以决策结果表为准
            // decisionChartVo.setTotalWeight(Optional.ofNullable(tMfOwnerDecision.getTotalWeight()).orElse(0));
            decisionChartVo.setVoteWeight(decisionChartVo.getAgreeWeight() + decisionChartVo.getDisagreeWeight() + decisionChartVo.getWaiverWeight());
            decisionChartVo.setNotVoteWeight(decisionChartVo.getTotalWeight() - decisionChartVo.getVoteWeight());

            // 总权重以决策结果表为准
            // decisionChartVo.setTotalWeightV2(Optional.ofNullable(tMfOwnerDecision.getTotalWeightV2()).orElse(0));
            decisionChartVo.setVoteWeightV2(decisionChartVo.getAgreeWeightV2() + decisionChartVo.getDisagreeWeightV2() + decisionChartVo.getWaiverWeightV2());
            decisionChartVo.setNotVoteWeightV2(decisionChartVo.getTotalWeightV2() - decisionChartVo.getVoteWeightV2());

            this.computeDecisionRates(decisionChartVo);
        } else {
            decisionChartVo.setVoteArea(decisionChartVo.getTotalArea().subtract(decisionChartVo.getNotVoteArea()));
            decisionChartVo.setVoteWeight(decisionChartVo.getTotalWeight() - decisionChartVo.getNotVoteWeight());
            decisionChartVo.setVoteWeightV2(decisionChartVo.getTotalWeightV2() - decisionChartVo.getNotVoteWeightV2());
            this.computeDecisionRates(decisionChartVo);
        }
        return decisionChartVo;
    }

    /**
     * 计算决策投票占比
     */
    private void computeDecisionRates(DecisionChartVo decisionChartVo) {
        if (decisionChartVo.getVoteWeight() > 0) {
            decisionChartVo.setAgreeWeightRate(BigDecimal.valueOf(decisionChartVo.getAgreeWeight())
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(BigDecimal.valueOf(decisionChartVo.getVoteWeight()), 2, RoundingMode.HALF_UP));
        }
        if (decisionChartVo.getTotalWeight() > 0) {
            decisionChartVo.setVoteWeightRate(BigDecimal.valueOf(decisionChartVo.getVoteWeight())
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(BigDecimal.valueOf(decisionChartVo.getTotalWeight()), 2, RoundingMode.HALF_UP));
        }
        if (decisionChartVo.getVoteArea().compareTo(BigDecimal.ZERO) > 0) {
            decisionChartVo.setAgreeAreaRate(decisionChartVo.getAgreeArea()
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(decisionChartVo.getVoteArea(), 2, RoundingMode.HALF_UP));
        }
        if (decisionChartVo.getTotalArea().compareTo(BigDecimal.ZERO) > 0) {
            decisionChartVo.setVoteAreaRate(decisionChartVo.getVoteArea()
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(decisionChartVo.getTotalArea(), 2, RoundingMode.HALF_UP));
        }

        // V2权重
        if (null != decisionChartVo.getVoteWeightV2() && decisionChartVo.getVoteWeightV2() > 0) {
            decisionChartVo.setAgreeWeightRateV2(BigDecimal.valueOf(decisionChartVo.getAgreeWeightV2())
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(BigDecimal.valueOf(decisionChartVo.getVoteWeightV2()), 2, RoundingMode.HALF_UP));
        }
        if (null != decisionChartVo.getVoteWeightV2() && decisionChartVo.getTotalWeightV2() > 0) {
            decisionChartVo.setVoteWeightRateV2(BigDecimal.valueOf(decisionChartVo.getVoteWeightV2())
                    .multiply(BigDecimal.valueOf(100.00))
                    .divide(BigDecimal.valueOf(decisionChartVo.getTotalWeightV2()), 2, RoundingMode.HALF_UP));
        }
    }

    /**
     * 计算选项得分
     */
    private void computeOptionScores(List<DecisionOption> appOptionList, List<DecisionRange> appDecisionRangeList, Collection<AppDecisionWeight> appDecisionWeights) {
        // 计算面积得分
        Map<String, BigDecimal> optionId2AreaScore = new HashMap<>();
        if (CollUtil.isNotEmpty(appDecisionRangeList)) {
            for (DecisionRange tMfDecisionRange : appDecisionRangeList) {
                if (StrUtil.isNotBlank(tMfDecisionRange.getVoteResult())) {
                    String[] optionIds = tMfDecisionRange.getVoteResult().split(",");
                    for (String optionId : optionIds) {
                        if (StrUtil.isNotBlank(optionId)) {
                            BigDecimal areaScore = optionId2AreaScore.getOrDefault(optionId, BigDecimal.ZERO);
                            optionId2AreaScore.put(optionId, areaScore.add(tMfDecisionRange.getActualarea()));
                        }
                    }
                }
            }
        }

        // 计算权重得分
        Map<String, Integer> optionId2WeightScore = new HashMap<>();
        if (CollUtil.isNotEmpty(appDecisionWeights)) {
            for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
                this.computeOptionWeightScore(optionId2WeightScore, appDecisionWeight.getActive());
            }
        }

        // 计算权重得分V2
        Map<String, Integer> optionId2WeightScoreV2 = new HashMap<>();
        if (CollUtil.isNotEmpty(appDecisionWeights)) {
            for (AppDecisionWeight appDecisionWeight : appDecisionWeights) {
                if (appDecisionWeight.getWeightId().equals(0L)) {
                    for (DecisionRange DecisionRange : appDecisionWeight.getDecisionRanges()) {
                        // 只计算权重为空的记录
                        this.computeOptionWeightScore(optionId2WeightScoreV2, DecisionRange);
                    }
                } else {
                    // 只计算权重不为空的记录
                    this.computeOptionWeightScore(optionId2WeightScoreV2, appDecisionWeight.getActive());
                }
            }
        }

        for (DecisionOption decisionOption : appOptionList) {
            String optionId = String.valueOf(decisionOption.getDecisionOptionId());
            BigDecimal areaScore = optionId2AreaScore.getOrDefault(optionId, BigDecimal.ZERO);
            Integer weightScore = optionId2WeightScore.getOrDefault(optionId, 0);
            Integer weightScoreV2 = optionId2WeightScoreV2.getOrDefault(optionId, 0);
            decisionOption.setAreaSocre(String.valueOf(areaScore));
            decisionOption.setWeightSocre(String.valueOf(weightScore));
            decisionOption.setWeightSocreV2(String.valueOf(weightScoreV2));
        }
    }

    private void computeOptionWeightScore(Map<String, Integer> optionId2WeightScore, DecisionRange DecisionRange) {
        if (ObjectUtil.isNotNull(DecisionRange) && StrUtil.isNotBlank(DecisionRange.getVoteResult())) {
            String[] optionIds = DecisionRange.getVoteResult().split(",");
            for (String optionId : optionIds) {
                if (StrUtil.isNotBlank(optionId)) {
                    Integer weightScore = optionId2WeightScore.getOrDefault(optionId, 0);
                    optionId2WeightScore.put(optionId, weightScore + 1);
                }
            }
        }
    }

    /**
     * 通过排序权重计算选项得分
     */
    private List<DecisionSortWeight> computeOptionScoreBySortWeights(List<DecisionOption> appOptionList,
                                                                     List<DecisionRange> appDecisionRangeList,
                                                                     Collection<AppDecisionWeight> appDecisionWeights) {
        // 选项ID2排序权重映射
        Map<Long, Map<Integer, DecisionSortWeight>> optionId2Score2TMfSortWeight = new HashMap<>();

        // 按照决策范围表获取决策记录
        List<Long> decisionRecordIds = appDecisionRangeList.stream()
                .map(DecisionRange::getDecisionResponseId)
                .filter(ObjectUtil::isNotNull)
                .distinct()
                .collect(Collectors.toList());

        // 通过决策记录ID清单获取决策选项清单
        List<DecisionOptionResponse> tMfOptionDecisions = this.selectOptionDecisionList(decisionRecordIds);
        Map<Long, List<DecisionOptionResponse>> decisionRecordId2TMfOptionDecisions =
                tMfOptionDecisions.stream().collect(Collectors.groupingBy(DecisionOptionResponse::getDecisionResponseId));

        // 通过决策范围计算决策选项不同分值面积
        // 老代码的算法是先获取权重再获取权重对应的决策范围面积，11月15日中午已和耿总确认绕过权重直接获取决策范围面积
        this.computeSortWeight(appDecisionRangeList,
                decisionRecordId2TMfOptionDecisions,
                optionId2Score2TMfSortWeight,
                (tMfSortWeight, tMfDecisionRange) -> {
                    tMfSortWeight.setScoreArea(tMfSortWeight.getScoreArea().add(tMfDecisionRange.getActualarea()));
                    return 0;
                });

        // 通过权重范围计算决策选项不同分值权重
        this.computeSortWeight(
                appDecisionWeights.stream()
                        .map(AppDecisionWeight::getActive)
                        .filter(ObjectUtil::isNotNull)
                        .collect(Collectors.toList()),
                decisionRecordId2TMfOptionDecisions,
                optionId2Score2TMfSortWeight,
                (tMfSortWeight, tMfDecisionRange) -> {
                    tMfSortWeight.setScoreNum(tMfSortWeight.getScoreNum() + 1);
                    // 排除权重ID为空或0的决策范围
                    return 0;
                });
        // 权重ID为空或0的决策范围单独计算
        this.computeSortWeight(
                appDecisionRangeList.stream()
                        .filter(i -> ObjectUtil.isNull(i.getDecisionWeightId()) || i.getDecisionWeightId().equals(0L))
                        .collect(Collectors.toList()),
                decisionRecordId2TMfOptionDecisions,
                optionId2Score2TMfSortWeight,
                (tMfSortWeight, tMfDecisionRange) -> {
                    tMfSortWeight.setScoreNumV2(tMfSortWeight.getScoreNumV2() + 1);
                    return 0;
                });

        // 计算选项面积、权重得分
        for (DecisionOption decisionOption : appOptionList) {
            Map<Integer, DecisionSortWeight> score2TMfSortWeight =
                    optionId2Score2TMfSortWeight.get(decisionOption.getDecisionOptionId());
            if (CollUtil.isEmpty(score2TMfSortWeight)) {
//                decisionOption.setAreaSocre(null);
//                decisionOption.setWeightSocre(null);
                decisionOption.setWeightSocreV2(null);
                continue;
            }
            BigDecimal areaScore = BigDecimal.ZERO;
            long weightScore = 0;
            long weightScoreV2 = 0;
            for (DecisionSortWeight appSortWeight : score2TMfSortWeight.values()) {
                areaScore = areaScore.add(appSortWeight.getScoreArea()
                        .multiply(BigDecimal.valueOf(appSortWeight.getScore())));
                weightScore = weightScore +
                        appSortWeight.getScore() * appSortWeight.getScoreNum();
                weightScoreV2 = weightScoreV2 +
                        appSortWeight.getScore() * appSortWeight.getScoreNumV2();
            }
            decisionOption.setAreaSocre(String.valueOf(areaScore));
            decisionOption.setWeightSocre(String.valueOf(weightScore));
            decisionOption.setWeightSocreV2(String.valueOf(weightScoreV2));
        }
        return optionId2Score2TMfSortWeight.values().stream()
                .map(Map::values)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
    }

    /**
     * 计算决策选项在每个分值下的面积或权重
     */
    private void computeSortWeight(Collection<DecisionRange> appDecisionRanges,
                                   Map<Long, List<DecisionOptionResponse>> decisionRecordId2TMfOptionDecisions,
                                   Map<Long, Map<Integer, DecisionSortWeight>> optionId2Score2TMfSortWeight,
                                   BiFunction<DecisionSortWeight, DecisionRange, Integer> function) {
        for (DecisionRange DecisionRange : appDecisionRanges) {
            if (ObjectUtil.isNull(DecisionRange.getDecisionResponseId())) {
                continue;
            }
            List<DecisionOptionResponse> optionDecisionListByDecisionRecordId =
                    decisionRecordId2TMfOptionDecisions.get(DecisionRange.getDecisionResponseId());
            if (ObjectUtil.isNull(optionDecisionListByDecisionRecordId)) {
                continue;
            }
            for (DecisionOptionResponse optionDecision : optionDecisionListByDecisionRecordId) {
                Long optionId = optionDecision.getDecisionOptionId();
                Integer score = Objects.isNull(optionDecision.getScore()) ? null : Integer.valueOf(optionDecision.getScore());
                if (ObjectUtil.isNull(optionId) || ObjectUtil.isNull(score)) {
                    continue;
                }
                Map<Integer, DecisionSortWeight> score2SortWeight =
                        optionId2Score2TMfSortWeight.computeIfAbsent(optionId, k -> new HashMap<>());
                DecisionSortWeight appSortWeight =
                        score2SortWeight.computeIfAbsent(score, k -> {
                            DecisionSortWeight sw = new DecisionSortWeight();
                            sw.setDecisionOptionId(optionId);
                            sw.setScore(score);
                            sw.setScoreArea(BigDecimal.ZERO);
                            sw.setScoreNum(0L);
                            sw.setScoreNumV2(0L);
                            return sw;
                        });
                function.apply(appSortWeight, DecisionRange);
            }
        }
    }

    /**
     * 计算选项占比
     */
    private void computeOptionRatios(DecisionChartVo decisionChartVo, List<DecisionOption> appOptionList) {
        for (DecisionOption decisionOption : appOptionList) {
            // 面积
            BigDecimal areaSocreRatio = BigDecimal.ZERO;
            BigDecimal areaActorRatio = BigDecimal.ZERO;
            BigDecimal areaScore = BigDecimal.valueOf(Double.parseDouble(Optional.ofNullable(decisionOption.getAreaSocre()).orElse("0")));
            BigDecimal totalArea = Optional.ofNullable(decisionChartVo.getTotalArea()).orElse(BigDecimal.ZERO);
            if (totalArea.compareTo(BigDecimal.ZERO) > 0) {
                areaSocreRatio = areaScore.multiply(BigDecimal.valueOf(100))
                        .divide(totalArea, 4, RoundingMode.HALF_UP);
            }
            decisionOption.setAreaSocreRatio(String.valueOf(areaSocreRatio));
            if (decisionChartVo.getVoteArea() != null && decisionChartVo.getVoteArea().compareTo(BigDecimal.ZERO) > 0) {
                areaActorRatio = areaScore.multiply(BigDecimal.valueOf(100))
                        .divide(decisionChartVo.getVoteArea(), 4, RoundingMode.HALF_UP);
            }
            decisionOption.setAreaActorRatio(String.valueOf(areaActorRatio));

            // 权重
            BigDecimal weightSocreRatio = BigDecimal.ZERO;
            BigDecimal weightActorRatio = BigDecimal.ZERO;
            int weightScore = Integer.parseInt(Optional.ofNullable(decisionOption.getWeightSocre()).orElse("0"));
            long totalWeight = Optional.ofNullable(decisionChartVo.getTotalWeight()).orElse(0L);
            if (totalWeight != 0) {
                weightSocreRatio = BigDecimal.valueOf(weightScore * 100L)
                        .divide(BigDecimal.valueOf(totalWeight), 2, RoundingMode.HALF_UP);
            }
            decisionOption.setWeightSocreRatio(String.valueOf(weightSocreRatio));
            if (decisionChartVo.getVoteWeight() != null && decisionChartVo.getVoteWeight() > 0) {
                weightActorRatio = BigDecimal.valueOf(weightScore * 100L)
                        .divide(BigDecimal.valueOf(decisionChartVo.getVoteWeight()), 2, RoundingMode.HALF_UP);
            }
            decisionOption.setWeightActorRatio(String.valueOf(weightActorRatio));

            // 权重V2
            BigDecimal weightSocreRatioV2 = BigDecimal.ZERO;
            BigDecimal weightActorRatioV2 = BigDecimal.ZERO;
            int weightScoreV2 = Integer.parseInt(Optional.ofNullable(decisionOption.getWeightSocreV2()).orElse("0"));
            long totalWeightV2 = Optional.ofNullable(decisionChartVo.getTotalWeightV2()).orElse(0L);
            if (totalWeightV2 != 0) {
                weightSocreRatioV2 = BigDecimal.valueOf(weightScoreV2 * 100L)
                        .divide(BigDecimal.valueOf(totalWeightV2), 2, RoundingMode.HALF_UP);
            }
            decisionOption.setWeightSocreRatioV2(String.valueOf(weightSocreRatioV2));
            if (decisionChartVo.getVoteWeightV2() != null && decisionChartVo.getVoteWeightV2() > 0) {
                weightActorRatioV2 = BigDecimal.valueOf(weightScoreV2 * 100L)
                        .divide(BigDecimal.valueOf(decisionChartVo.getVoteWeightV2()), 2, RoundingMode.HALF_UP);
            }
            decisionOption.setWeightActorRatioV2(String.valueOf(weightActorRatioV2));
        }
    }

    /**
     * 选项组计算
     */
    private void computeOptionGroups(DecisionEntity decisionEntity, List<DecisionOption> options, List<DecisionOptionGroup> optionGroups) {
        for (DecisionOptionGroup optionGroup : optionGroups) {
            List<DecisionOption> list = new ArrayList<>();
            for (DecisionOption option : options) {
                if (optionGroup.getDecisionOptionGroupId().equals(option.getDecisionOptionGroupId())) {
                    list.add(option);
                }
                if (DecisionType.OPTION.equals(decisionEntity.getDecisionType()) && WAIVER.equals(option.getDecisionOptionName())) {
                    list.add(option);
                }
            }
            optionGroup.setTotalOptionNum(list.size());
            optionGroup.setDecisionOptionApplyList(list);
        }
    }

    @Override
    public void computeTheResult(Long decisionId, String createUser) {
        if (decisionId == null) {
            throw new ServiceException("决策id不能为空");
        }

        // 获取决策
        DecisionEntity decisionEntity = appDecisionService.getById(decisionId);
        if (ObjectUtil.isNull(decisionEntity) || !DataConstants.TheState.VALID.equals(decisionEntity.getTheState())) {
            throw new ServiceException("决策单据不存在");
        }

        // this.assertAllTaskEnded(decisionId);
        DecisionChartVo decisionChartVo = this.getDecisionChart(decisionEntity, true);
        DecisionResult decisionResult = AppUtils.decisionChart2Result(decisionChartVo);
        decisionResult.setDecisionId(decisionId);
        decisionResult.setTheState(DataConstants.TheState.VALID);
        decisionResult.setCreateUser(createUser);
        decisionResult.setCreateTime(DateUtils.getNowDate());

        // 删除原结果数据，生成新结果数据
        decisionResultMapper.deleteTMfDecisionResultByDecisionId(decisionId);
        // 保存决策结果
        appDecisionResultService.add(decisionResult);

        // 批量更新选项
        if (DecisionType.OPTION.equals(decisionEntity.getDecisionType()) ||
                DecisionType.SORT.equals(decisionEntity.getDecisionType()) ||
                DecisionType.MULTIPLE_ISSUES.equals(decisionEntity.getDecisionType())) {
            List<DecisionOption> optionList = decisionChartVo.getDecisionOptionList();
            if (CollUtil.isNotEmpty(optionList)) {
                try {
                    decisionOptionMapper.batchUpdateObject(optionList);
                } catch (Exception ex) {
                    log.error("表决结束更新选项数据异常：", ex);
                    throw new ServiceException("表决结束定时任务更新选项数据异常");
                }
            }
        }

        // 更新主表总权数
        // 设置ONE_NULL_PLAYER_RANGE_ONE_WEIGHT标识该决策支持V2版本权重
        appDecisionService.update(new LambdaUpdateWrapper<DecisionEntity>()
                .set(DecisionEntity::getTotalArea, decisionChartVo.getTotalArea())
                .set(DecisionEntity::getTotalHouse, decisionChartVo.getTotal())
                .set(DecisionEntity::getTotalWeight, decisionChartVo.getTotalWeight())
                .eq(DecisionEntity::getDecisionId, decisionId)
                .eq(DecisionEntity::getTheState, DataConstants.TheState.VALID));
    }

    @AllArgsConstructor
    @Builder
    @Data
    static class AppDecisionWeight {
        private Long weightId;

        private Set<String> idCard15s;

        private List<DecisionRange> decisionRanges;

        private DecisionRange active;

        void addDecisionRange(DecisionRange DecisionRange) {
            if (DecisionRange == null) {
                return;
            }
            if (active == null || DecisionRange.compareTo(active) >= 0) {
                active = DecisionRange;
            }
            // 重新设置临时权重
            DecisionRange.setDecisionWeightId(weightId);
            decisionRanges.add(DecisionRange);
        }
    }
}
