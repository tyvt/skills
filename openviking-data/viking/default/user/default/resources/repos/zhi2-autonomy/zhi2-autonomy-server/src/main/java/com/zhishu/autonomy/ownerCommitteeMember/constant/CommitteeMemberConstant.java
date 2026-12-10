package com.zhishu.autonomy.ownerCommitteeMember.constant;

public interface CommitteeMemberConstant {

    /**
     * 公用字段
     * 字典：COMMITTEE_MEMBER_IDENTIFY_LABEL （物管会用）
     *
     * 字典: COMMITTEE_MEMBER_OWNERS_TYPE 页面上是 委员类型加一个共有人类型(业委会用)
     */
    public class IdentifyLabel{

        /**
         * 业主
         */
        public final static String OWNER = "0";

        /**
         * 城市管理部门
         */
        public final static String URBAN_MANAGEMENT_DEPT = "1";

        /**
         * 社区党组织
         */
        public final static String COMMUNITY_PARTY_ORG = "2";

        /**
         * 居民委员会
         */
        public final static String NBHD_COMMITTEE = "3";

        /**
         * 建设单位
         */
        public final static String DEVELOPMENT_ORG = "4";

        /**
         * 共有人
         */
        public final static String OWNED_BY_ALL = "5";

    }
}
