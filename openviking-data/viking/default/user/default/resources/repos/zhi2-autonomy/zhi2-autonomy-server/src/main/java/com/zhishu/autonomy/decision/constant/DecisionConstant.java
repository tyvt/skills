package com.zhishu.autonomy.decision.constant;

public interface DecisionConstant {

    /**
     * 决策类型
     */
    public static class DecisionType1 {

        /**
         * 维修资金
         */
        public static final String MAINTAIN = "MAINTAIN";

        /**
         * 业委会选举
         */
        public static final String OWNERS = "OWNERS";

        /**
         * 物业公司更换
         */
        public static final String ESTATE = "ESTATE";

        /**
         * 选项表决
         */
        public static final String OPTION = "OPTION";

        /**
         * 排序表决
         */
        public static final String SORT = "SORT";

    }

    public  class DecisionStateFilterType {
        /**
         * 未参与
         */
        public static final String NOT_JOIN = "0";
        /**
         * 已参与
         */
        public static final String JOINED = "1";
        /**
         * 已完成
         */
        public static final String FINISHED = "2";
    }

    /**
     * 业务类型
     */
    class BussinessType {

        private BussinessType() {
        }

        /**
         * 预算
         */
        public static final String BUDGET = "0";

        /**
         * 决算
         */
        public static final String FIANL = "1";

        /**
         * 一般表决
         */
        public static final String JUST = "2";

        /**
         * 概算
         */
        public static final String LIKE = "3";
    }

    /**
     * 决策状态
     */
    public static class DecisionState {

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

}
