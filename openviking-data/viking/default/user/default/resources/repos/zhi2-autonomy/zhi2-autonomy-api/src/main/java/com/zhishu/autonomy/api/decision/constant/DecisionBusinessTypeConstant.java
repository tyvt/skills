package com.zhishu.autonomy.api.decision.constant;

/**
 * 表决业务类型
 * @author zs
 */
public class DecisionBusinessTypeConstant {

    private DecisionBusinessTypeConstant() {
    }


    /**
     * 维修资金使用表决
     */
    public static final String MAINTENANCE = "0";

    /**
     * 物业选聘表决
     */
    public static final String PROPERTY_ESTATE = "1";

    /**
     * 业委会选举表决
     */
    public static final String OWNER_COMMITTEE_ELECTION = "2";

    /**
     * 业主自治相关
     */
    public static final String OWNER_AUTONOMY = "3";

    /**
     * 其他
     */
    public static final String OTHER = "4";

    /**
     * 公共收益 - 用款申请表决
     */
    public static final String BENEFIT_USE_MONEY_APPLY = "20";

    /**
     * 公共收益 - 租赁申请表决
     */
    public static final String BENEFIT_LEASE_APPLY = "21";

    /**
     * 维修资金-概算
     */
    public static final String MAINTENANCE_LIKE = "10";

    /**
     * 维修资金-预算
     */
    public static final String MAINTENANCE_BUDGET = "11";

    /**
     * 维修资金-决算
     */
    public static final String MAINTENANCE_FIANL = "12";
}