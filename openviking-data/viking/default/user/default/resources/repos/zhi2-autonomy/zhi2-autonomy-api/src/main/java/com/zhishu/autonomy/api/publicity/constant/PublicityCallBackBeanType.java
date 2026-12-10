package com.zhishu.autonomy.api.publicity.constant;

import com.zhishu.autonomy.api.publicityDecisionRel.constant.PublicityDecisionTypeEnum;
import lombok.Getter;

/**
 * @author zhishu
* @date 2023-10-26
*/
@Getter
public enum PublicityCallBackBeanType {

    /**
     * 公示业务Bean类型
     */
    DEFAULT("默认", "0", "publicityCallbackService",null),
    MAINTENANCE_PROJECT_BUDGET("维修资金预算", "1", "publicityMaintenanceCallbackService", PublicityDecisionTypeEnum.PUBLICITY_BUDGET),
    MAINTENANCE_PROJECT_PROGRAMME("维修资金方案", "2", "publicityMaintenanceCallbackService",PublicityDecisionTypeEnum.PUBLICITY_MAINTENANCE_PROJECT_PROGRAMME),
    MAINTENANCE_PROJECT_FINAL_ACCOUNT("维修资金决算", "3", "publicityMaintenanceCallbackService",PublicityDecisionTypeEnum.PUBLICITY_FINAL),
    MANAGE_REGULATION_DRAFT("管理规约草拟", "4", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_MANAGE_REGULATION_DRAFT),
    MANAGE_REGULATION_REVISE("管理规约修订", "5", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_MANAGE_REGULATION_REVISE),
    WORK_REGULATION_DRAFT("工作规则草拟", "6", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_WORK_REGULATION_DRAFT),
    WORK_REGULATION_REVISE("工作规则修订", "7", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_WORK_REGULATION_REVISE),
    PROCEDURE_REGULATION_DRAFT("议事规则草拟", "8", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_PROCEDURE_REGULATION_DRAFT),
    PROCEDURE_REGULATION_REVISE("议事规则修订", "9", "publicityRegulationCallbackService",PublicityDecisionTypeEnum.PUBLICITY_PROCEDURE_REGULATION_REVISE),
    PREPARATORY_GROUP_CANDIDATE_CONFIRM("筹备组征集确认", "10", "publicityCandidateConfirmCallbackService",PublicityDecisionTypeEnum.PUBLICITY_PREPARATORY_GROUP_CANDIDATE_CONFIRM),
    COMMITTEE_CANDIDATE_CONFIRM("业委会征集确认", "11", "publicityCandidateConfirmCallbackService",PublicityDecisionTypeEnum.PUBLICITY_COMMITTEE_CANDIDATE_CONFIRM),
    COMMITTEE_VERSION("业委会备案", "12", "publicityCommitteeVersionCallbackService",PublicityDecisionTypeEnum.PUBLICITY_COMMITTEE_VERSION),
    COMMITTEE_ELECTION("业委会选举结果", "13", "publicityCallbackService",PublicityDecisionTypeEnum.PUBLICITY_COMMITTEE_ELECTION),
    ELEVATOR_APPLY("加梯申请", "14", "publicityCallbackService",PublicityDecisionTypeEnum.DECISION_ELEVATOR_APPLY),
    MAINTENANCE_PROJECT_LIKE("维修资金概算", "15", "publicityMaintenanceCallbackService",PublicityDecisionTypeEnum.PUBLICITY_LIKE),


    BENEFIT_USE_MONEY_APPLY("公共收益用款申请", "30", "publicityBenefitCallbackService",PublicityDecisionTypeEnum.PUBLICITY_BENEFIT_USE_MONEY_APPLY),
    BENEFIT_LEASE_APPLY("公共收益租赁申请", "31", "publicityBenefitCallbackService",PublicityDecisionTypeEnum.PUBLICITY_BENEFIT_LEASE_APPLY),
    ;

    private final String message;

    private final String type;

    /**
     * 公示关联业务类型bean
     */
    private final String beanName;

    private final PublicityDecisionTypeEnum publicityDecisionTypeEnum;

    PublicityCallBackBeanType(String message, String type, String beanName,PublicityDecisionTypeEnum publicityDecisionTypeEnum){
        this.message = message;
        this.type = type;
        this.beanName = beanName;
        this.publicityDecisionTypeEnum = publicityDecisionTypeEnum;
    }

    public static PublicityCallBackBeanType getByType(String type){
        for (PublicityCallBackBeanType publicityType : PublicityCallBackBeanType.values()) {
            if (publicityType.getType().equals(type)) {
                return publicityType;
            }
        }
        return DEFAULT;
    }

    public static PublicityCallBackBeanType getByMessage(String message){
        for (PublicityCallBackBeanType publicityType : PublicityCallBackBeanType.values()) {
            if (publicityType.getMessage().equals(message)) {
                return publicityType;
            }
        }
        return DEFAULT;
    }
}