package com.zhishu.autonomy.ownerCommittee.constant;

/**
 * 业主委员会常量
 */
public interface OwnerCommitteeConstants {


    /**
     * 业委会注册编号前缀
     */
    String HOMEOWNERSASSOCIA_PREFIX = "ZCBH";

    String HOMEOWNERSASSOCIA_REDIS_KEY = "HOMEOWNERSASSOCIA_REDIS_KEY_";

    /**
     * 业务类型
     */
    class business_type {
        /**
         * 监委会
         */
        public static final String SUPERVISORY = "1";
        /**
         * 业委会
         */
        public static final String OWNER = "2";
        /**
         * 物管会
         */
        public static final String MANAGEMENT = "3";
    }
}
