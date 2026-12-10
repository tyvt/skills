package com.zhishu.autonomy.api.decision.constant;

import cn.hutool.core.util.StrUtil;
import com.zhishu.autonomy.api.publicityDecisionRel.constant.PublicityDecisionTypeEnum;
import com.zhishu.common.core.exception.ServiceException;
import lombok.Getter;

/**
 * 关联业务类型
 */
@Getter
public enum RelBusinessTypeConstant {

    /**
     * 关联业务类型
     */
    BUDGET("预算表决", "0", DecisionBusinessTypeConstant.MAINTENANCE_BUDGET, PublicityDecisionTypeEnum.DECISION_BUDGET),
    FIANL("决算表决", "1", DecisionBusinessTypeConstant.MAINTENANCE_FIANL, PublicityDecisionTypeEnum.DECISION_FINAL),
    OWNERS("业委会选举结果", "2", DecisionBusinessTypeConstant.OWNER_COMMITTEE_ELECTION,PublicityDecisionTypeEnum.PUBLICITY_COMMITTEE_ELECTION),
    SUPERVISORY("监委会管理表决", "3", DecisionBusinessTypeConstant.OWNER_AUTONOMY,PublicityDecisionTypeEnum.DECISION_SUPERVISORY),
    ESTATE("物业公司更换表决", "4", DecisionBusinessTypeConstant.PROPERTY_ESTATE,PublicityDecisionTypeEnum.DECISION_ESTATE),
    REGULATION("管理规约/规则表决", "5", DecisionBusinessTypeConstant.OTHER,PublicityDecisionTypeEnum.DECISION_REGULATION),
    ELEVATOR_APPLY("加梯申请", "6", DecisionBusinessTypeConstant.OTHER,PublicityDecisionTypeEnum.DECISION_ELEVATOR_APPLY),
    LIKE("概算表决", "7", DecisionBusinessTypeConstant.MAINTENANCE_LIKE, PublicityDecisionTypeEnum.DECISION_LIKE),

    BENEFIT_USE_MONEY_APPLY("公共收益-用款申请表决", "20", DecisionBusinessTypeConstant.BENEFIT_USE_MONEY_APPLY, PublicityDecisionTypeEnum.DECISION_BENEFIT_USE_MONEY_APPLY),
    BENEFIT_LEASE_APPLY("公共收益-租赁申请表决", "21", DecisionBusinessTypeConstant.BENEFIT_LEASE_APPLY, PublicityDecisionTypeEnum.DECISION_BENEFIT_LEASE_APPLY);

    private final String message;

    private final String relBusinessType;

    /**
     * 表决业务类型
     */
    private final String decisionBusinessType;

    private final PublicityDecisionTypeEnum publicityDecisionTypeEnum;

    RelBusinessTypeConstant(String message, String relBusinessType, String decisionBusinessType,PublicityDecisionTypeEnum publicityDecisionTypeEnum){
        this.message = message;
        this.relBusinessType = relBusinessType;
        this.decisionBusinessType = decisionBusinessType;
        this.publicityDecisionTypeEnum = publicityDecisionTypeEnum;
    }

    /**
     * 是否维修资金表决
     * @param businessType
     * @return
     */
    public static boolean isMaintenanceDecision(String businessType) {
        if (StrUtil.isEmpty(businessType)) {
            return false;
        }
        if (businessType.equals(RelBusinessTypeConstant.BUDGET.getRelBusinessType()) ||
                businessType.equals(RelBusinessTypeConstant.FIANL.getRelBusinessType()) ||
                businessType.equals(RelBusinessTypeConstant.LIKE.getRelBusinessType())
        ) {
            return true;
        }
        return false;

    }


    public static RelBusinessTypeConstant getByRelBusinessType(String relBusinessType){
        for (RelBusinessTypeConstant t : RelBusinessTypeConstant.values()) {
            if (t.getRelBusinessType().equals(relBusinessType)) {
                return t;
            }
        }
        throw new ServiceException("表决关联业务类型");
    }
}