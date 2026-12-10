package com.zhishu.autonomy.app.utils;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.api.decision.constant.DecisionType;
import com.zhishu.autonomy.decision.constant.DecisionConstant;
import com.zhishu.autonomy.decision.domain.DecisionChartVo;
import com.zhishu.autonomy.decision.domain.DecisionEntity;
import com.zhishu.autonomy.decisionResult.domain.DecisionResult;
import com.zhishu.common.security.context.SecurityContextHolder;
import com.zhishu.system.api.model.LoginUser;
import com.zhishu.utils.idcard.IdCardUtil;
import org.apache.commons.lang3.time.DateUtils;

import java.math.BigDecimal;
import java.util.*;

public class AppUtils {
    /**
     * 判断是否维修资金表决
     *
     * @param appDecision 决策对象
     * @return 是否维修资金表决
     */
    public static boolean isMaintenanceDecision(DecisionEntity appDecision) {
        return DecisionType.NORMAL.equals(appDecision.getDecisionType()) &&
                !DecisionConstant.BussinessType.JUST.equals(appDecision.getRelBusinessType());
    }

    public static boolean isNotMaintenanceDecision(DecisionEntity appDecision) {
        return !isMaintenanceDecision(appDecision);
    }

    /**
     * 判断决策是否在投票中
     *
     * @param appDecision 决策对象
     * @return 是否在投票中
     */
    public static boolean isInTheElection(DecisionEntity appDecision) {
        return DecisionConstant.DecisionState.IN_THE_ELECTION.equals(appDecision.getDecisionState()) ||
                DecisionConstant.DecisionState.POSTPONE.equals(appDecision.getDecisionState());
    }

    public static List<String> getIdNumberList(String idNumber) {
        idNumber = idNumber.toUpperCase();
        String idNumber15 = idCar18To15(idNumber);
        return StrUtil.equals(idNumber, idNumber15)
                ? Collections.singletonList(idNumber)
                : Arrays.asList(idNumber, idNumber15);
    }

    public static String getDecisionStateFilterType(String decisionState, Long decisionRecordId) {
        if (Arrays.asList(DecisionConstant.DecisionState.ELECTION_END, DecisionConstant.DecisionState.REPEAL).contains(decisionState)) {
            return DecisionConstant.DecisionStateFilterType.FINISHED;
        }
        if (ObjectUtil.isNotNull(decisionRecordId) && !decisionRecordId.equals(0L)) {
            return DecisionConstant.DecisionStateFilterType.JOINED;
        }
        return DecisionConstant.DecisionStateFilterType.NOT_JOIN;
    }

    /**
     * 决策饼图数据2决策结果
     *
     * @param appDecisionChartVo 饼图数据
     * @return 决策结果
     */
    public static DecisionResult decisionChart2Result(DecisionChartVo appDecisionChartVo) {
        DecisionResult appDecisionResult = new DecisionResult();
        appDecisionResult.setDecisionEndTime(appDecisionChartVo.getVoteEndDate());
        appDecisionResult.setDeliveredNotvoteNum(appDecisionChartVo.getDeliveredNotvoteNum());
        appDecisionResult.setDeliveredNotvoteHouseNum(appDecisionChartVo.getDeliveredNotvoteHouseNum());
        appDecisionResult.setDeliveredNotvoteArea(appDecisionChartVo.getDeliveredNotvoteArea());

        // 户数
        appDecisionResult.setTotalHouse(Long.valueOf(appDecisionChartVo.getTotalHouseNum()));
        appDecisionResult.setOnlineNum(appDecisionChartVo.getOnlineHouseNum().longValue());
        appDecisionResult.setOfflineNum(appDecisionChartVo.getOfflineHouseNum().longValue());
        appDecisionResult.setNotVoteHouseNum(appDecisionChartVo.getNotVoteHouseNum());
        appDecisionResult.setVoteHouseNum(appDecisionChartVo.getVoteHouseNum());
        appDecisionResult.setDeliveredNotvoteHouseNum(appDecisionChartVo.getHaveSentHouseNum());

        // 面积
        appDecisionResult.setTotalAreaAll(appDecisionChartVo.getTotalArea());
        appDecisionResult.setTotalArea(appDecisionChartVo.getTotalArea());
        appDecisionResult.setAgreeArea(appDecisionChartVo.getAgreeArea());
        appDecisionResult.setDisagreeArea(appDecisionChartVo.getDisagreeArea());
        appDecisionResult.setWaiverArea(appDecisionChartVo.getWaiverArea());
        appDecisionResult.setNotvoteArea(appDecisionChartVo.getNotVoteArea());

        // 权重
        appDecisionResult.setActualTotalVote(appDecisionChartVo.getTotalWeight());
        appDecisionResult.setAgreeNum(appDecisionChartVo.getAgreeWeight());
        appDecisionResult.setDisagreeNum(appDecisionChartVo.getDisagreeWeight());
        appDecisionResult.setWaiverNum(appDecisionChartVo.getWaiverWeight());
        appDecisionResult.setNotvoteNum(appDecisionChartVo.getNotVoteWeight());

        // 权重V2
        appDecisionResult.setTotalWeightV2(appDecisionChartVo.getTotalWeightV2());
        appDecisionResult.setAgreeWeightV2(appDecisionChartVo.getAgreeWeightV2());
        appDecisionResult.setDisagreeWeightV2(appDecisionChartVo.getDisagreeWeightV2());
        appDecisionResult.setWaiverWeightV2(appDecisionChartVo.getWaiverWeightV2());
        appDecisionResult.setNotvoteWeightV2(appDecisionChartVo.getNotVoteWeightV2());
        appDecisionResult.setVoteWeightV2(appDecisionChartVo.getVoteWeightV2());
        return appDecisionResult;
    }

    public static String convert(Integer totalOptionNum, Integer minOptionNum, Integer mixOptionNum) {
        // 几选几
        String arr[] = new String[]{"零", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十"};
        String opsum = arr[Optional.ofNullable(totalOptionNum).orElse(0)];
        Integer beginint = Optional.ofNullable(minOptionNum).orElse(0);
        Integer endint = Optional.ofNullable(mixOptionNum).orElse(0);
        String beginintstr = arr[beginint];
        String endintstr = arr[endint];

        String dxstr = StringUtils.EMPTY;
        if (endint.intValue() > beginint.intValue()) {
            dxstr = "，最多可选" + endintstr + "项";
        }

        return "（" + opsum + "选" + beginintstr + dxstr + "）";
    }

    public static BigDecimal addNullable(BigDecimal a, BigDecimal b) {
        return Optional.ofNullable(a).orElse(BigDecimal.ZERO).add(Optional.ofNullable(b).orElse(BigDecimal.ZERO));
    }

    public static Date parseDate(String value) {
        try {
            return DateUtils.parseDate("yyyyMMdd", value);
        } catch (Exception ex) {
            return new Date();
        }
    }

    public static String getUserName() {
        LoginUser loginUser = SecurityContextHolder.get("login_user", LoginUser.class);
        if (ObjectUtil.isNotNull(loginUser)) {
            return loginUser.getUsername();
        }
        return "admin";
    }


    /**
     * 18转15转换
     */
    public static String idCar18To15(String idNumber) {
        if (idNumber == null || idNumber.length() != 18) {
            return idNumber;
        }
        return StringUtils.nvl(IdCardUtil.convert18To15(idNumber), idNumber);
    }
}
