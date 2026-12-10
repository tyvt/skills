package com.zhishu.autonomy.api.publicityDecisionRel.constant;

import lombok.Getter;

/**
 * @author zhishu
* @date 2023-10-26
*/
@Getter
public enum PublicityDecisionTypeEnum {


    PUBLICITY_LIKE("公示-维修资金概算", "1"),
    PUBLICITY_BUDGET("公示-维修资金预算", "2"),
    PUBLICITY_FINAL("公示-维修资金决算", "3"),
    PUBLICITY_MAINTENANCE_PROJECT_PROGRAMME("公示-维修资金方案", "4"),
    PUBLICITY_MANAGE_REGULATION_DRAFT("公示-管理规约草拟", "5"),
    PUBLICITY_MANAGE_REGULATION_REVISE("公示-管理规约修订", "6"),
    PUBLICITY_WORK_REGULATION_DRAFT("公示-工作规则草拟", "7"),
    PUBLICITY_WORK_REGULATION_REVISE("公示-工作规则修订", "8"),
    PUBLICITY_PROCEDURE_REGULATION_DRAFT("公示-议事规则草拟", "9"),
    PUBLICITY_PROCEDURE_REGULATION_REVISE("公示-议事规则修订", "10"),
    PUBLICITY_PREPARATORY_GROUP_CANDIDATE_CONFIRM("公示-筹备组征集确认", "11"),
    PUBLICITY_COMMITTEE_CANDIDATE_CONFIRM("公示-业委会征集确认", "12"),
    PUBLICITY_COMMITTEE_VERSION("公示-业委会备案", "13"),
    PUBLICITY_COMMITTEE_ELECTION("公示-业委会选举结果", "14"),
    PUBLICITY_ELEVATOR_APPLY("公示-加梯申请", "15"),

    PUBLICITY_BENEFIT_USE_MONEY_APPLY("公示-公共收益用款申请", "30"),
    PUBLICITY_BENEFIT_LEASE_APPLY("公示-公共收益租赁申请", "31"),


    DECISION_LIKE("表决-维修资金概算", "100"),
    DECISION_BUDGET("表决-维修资金预算", "101"),
    DECISION_FINAL("表决-维修资金决算", "102"),
    DECISION_OWNERS("表决-业委会选举结果", "103"),
    DECISION_SUPERVISORY("表决-监委会管理表决", "104"),
    DECISION_ESTATE("表决-物业公司更换表决", "105"),
    DECISION_REGULATION("表决-管理规约/规则表决", "106"),
    DECISION_ELEVATOR_APPLY("表决-加梯申请", "107"),
    DECISION_BENEFIT_USE_MONEY_APPLY("表决-公共收益用款申请", "120"),
    DECISION_BENEFIT_LEASE_APPLY("表决-公共收益租赁申请", "121"),
    ;

    private final String message;

    private final String type;


    PublicityDecisionTypeEnum(String message, String type){
        this.message = message;
        this.type = type;
    }

    public static PublicityDecisionTypeEnum getByType(String type){
        for (PublicityDecisionTypeEnum publicityType : PublicityDecisionTypeEnum.values()) {
            if (publicityType.getType().equals(type)) {
                return publicityType;
            }
        }
        return null;
    }

    public static PublicityDecisionTypeEnum getByMessage(String message){
        for (PublicityDecisionTypeEnum publicityType : PublicityDecisionTypeEnum.values()) {
            if (publicityType.getMessage().equals(message)) {
                return publicityType;
            }
        }
        return null;
    }
}