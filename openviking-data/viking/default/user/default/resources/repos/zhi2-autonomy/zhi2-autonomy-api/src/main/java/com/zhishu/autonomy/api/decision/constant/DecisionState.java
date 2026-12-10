package com.zhishu.autonomy.api.decision.constant;

/**
 * 决策状态
 */
public class DecisionState {
    private DecisionState() {
    }

    /**
     * 未开始
     */
    public static final String NOT_START = "1";

    /**
     * 选举中
     */
    public static final String IN_THE_ELECTION = "2";

    /**
     * 选举完成
     */
    public static final String ELECTION_END = "3";

    /**
     * 撤销
     */
    public static final String REPEAL = "4";

    /**
     * 延期
     */
    public static final String POSTPONE = "5";
}