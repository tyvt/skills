package com.zhishu.autonomy.suggest.contant;

/**
 * 字典定义常量
 */
public interface DictConstant {

    public static final String SUGGEST_APPRVAL_NUM_DICT_TYPE = "suggest_apprval_num";//配置倡议结束日期间隔

    public static final String SUGGEST_APPRVAL_FINISH_DICT_TYPE = "suggest_apprval_finish";//配置倡议审核的最大时间

    public static final String SUGGEST_RESPONSE_FINISH_DICT_TYPE = "suggest_response_finish";//配置倡议响应的最大时间


    public static final String SUGGEST_BUSCODE_DICT_TYPE = "suggest_busCode";//业务编码

    public static final String SUGGEST_PATH_DICT_TYPE = "suggest_path";//路劲

    public static final String SUGGEST_SUCCESS_DICT_TYPE = "suggest_success";//路劲



    class SysYesNo {
        private SysYesNo() {
        }

        /**
         * 0-否 1-是
         */
        public static final String YES = "1";
        public static final String NO = "0";
    }
    /**
     * 倡议状态
     */
    class SuggestStatusType {
        private SuggestStatusType() {
        }

        /**
         *  0-待审核 1-已撤回 2-审核不通过 3-响应中 4-倡议失败  5-倡议成功 6-待提交
         */
        public static final String UNAUDITED = "0";
        public static final String CANCEL = "1";

        public static final String AUDIT_FAILED = "2";
        public static final String RESPONSEING = "3";

        public static final String FAILED = "4";
        public static final String SUCCESS = "5";

        public static final String UNSUBMIT = "6";
    }

    /**
     * 倡议响应状态
     */
    class SuggestResponseStatusType {
        private SuggestResponseStatusType() {
        }

        /**
         *  0-未响应 1-已响应 2 已撤回
         */
        public static final String UNRESPONSE = "0";
        public static final String RESPONSE = "1";

        public static final String CANCEL = "2";
    }
    class SuggestSourceType {
        private SuggestSourceType() {
        }

        /**
         *  0-线上 1-线下
         */
        public static final String ONLINE = "0";
        public static final String OFFLINE = "1";

    }

    class SuggestTopicType {
        private SuggestTopicType() {
        }


        /**
         * 是否存在已经发起的响应
         *
         * 0 不存在已发起的倡议
         * 1 同小区有此分项的倡议正在响应中，提示“已经有业主发起了该倡议项，您可以响应该议题”，且可直接去响应，点击后进入此该倡议详情；
         * 2 半年内已有人倡议成功，提示”此项半年内已通过倡议，请选择其他项“，半年是从居委会审批通过后开始计算；
         * 3 当此时有人已发起倡议，但倡议未有审核结果，提示“当前有人正常申请该倡议，待产出倡议审核结果后再试”；
         * 4 若本人的进行中列表存在该分项审核失败或已撤回的倡议，提示“您进行中的列表中已存在该倡议，你可返回列表重新发起“
         */
        public static final String NO = "0";
        public static final String REPONSE = "1";

        public static final String HALF_YEAR = "2";
        public static final String NOAUDIT = "3";

        public static final String RESTART = "4";

    }


    /**
     * 倡议状态
     */
    class VerifyTypeType {
        private VerifyTypeType() {
        }

        /**
         *  0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验
         */
        public static final String AUTO_VERIFY_ID_NUM = "0";
        public static final String AUTO_VERIFY_PROPERTY = "1";
        public static final String MANUAL_VERIFY = "2";
    }

}
