package com.zhishu.autonomy.common.constant;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 公共常量
 */
public interface CommonConstants {

    /**
     * 拷贝忽略
     */
    String[] IGNORE_PROPERTIES = {"externalId", "bizState", "approveState", "theState", "deptId", "platformTenantId",
            "createUser", "updateUser", "revision","revision", "createTime", "updateTime", "remark"};

    SimpleDateFormat dateFormatyyyymm = new SimpleDateFormat("yyyyMM");
    SimpleDateFormat dateFormatyyyymmdd = new SimpleDateFormat("yyyyMMdd");
    SimpleDateFormat dateFormatyymmdd = new SimpleDateFormat("yyMMdd");
    SimpleDateFormat dateFormatyyyymmddg = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat dateFormatyyyymmddhhmmss = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 默认code补位长度 2
     */
    int DEFAULT_CODE_PAD_TWO_SIZE = 2;
    /**
     * 默认code补位长度 3
     */
    int DEFAULT_CODE_PAD_THREE_SIZE = 3;
    /**
     * 默认code补位长度 4
     */
    int DEFAULT_CODE_PAD_FOUR_SIZE = 4;
    /**
     * 默认code补位长度 6
     */
    int DEFAULT_CODE_PAD_SIZE = 6;
    /**
     * 默认code补位长度 9
     */
    int DEFAULT_CODE_PAD_NINE_SIZE = 9;
    /**
     * 默认补位字符 0
     */
    String DEFAULT_PAD_STR = "0";

    String GRADE = "grade";
    String CHILDS = "childs";
    String ID = "id";
    String PARENTID = "parentId";
    String NAME = "name";
    String NO = "no";
    String COMMA = ",";
    String USERASS = "user";
    String USERIDNAME = "userId";
    String USERIDNAMEASS = "userName";

    /**
     * 系统是否 0-否
     */
    String ZERO = "0";
    /**
     * 系统是否 1-是
     */
    String ONE = "1";

    String TWO = "2";
    String THREE = "3";
    String FOUR = "4";

    String FIVE = "5";

    String SIX = "6";

    String NINE = "9";

    int ONEINT = 1;
    int TWOINT = 2;

    /**
     * 建行返回成功标识（Y 成功，N 失败）
     */
    String YES = "Y";
    String NOT = "N";

    /**
     * 文件层级间隔符
     */
    String fileSeparator = "/";
    final String hen = "-";
    final String xhen = "_";

    /**
     * 房屋用途
     */
    class PurposeState {

        private PurposeState() {
        }

        /**
         * 住宅
         */
//        public static final String PURPOSE0 = "001,002,003,004,005,002";
        public static final String PURPOSE0 = "01";

        /**
         * 商业
         */
//        public static final String PURPOSE1 = "015,016,017,016,016,016";
        public static final String PURPOSE1 = "02";

        /**
         * 办公
         */
//        public static final String PURPOSE2 = "019,031";
        public static final String PURPOSE2 = "03";
    }

    /**
     * 定时任务同步交易明细 redisKey
     */
    String redisKeysyncDealDetails = "syncDealDetails230130";
    /**
     * 定时任务同步交易明细条数 redisKey
     */
    String redisKeysyncDealDetailsCount = "syncDealDetailsCount230130";
    /**
     * 定时任务迁移数据不动产单元号初始化 redisKey
     */
    String redisKeyinitBdcUnitNoComOneC = "initBdcUnitNoComOneC230130";
    /**
     * 定时任务初始化不动产单元号后，同步权利人数据 redisKey
     */
    String redisKeyinitHouseObligee = "initHouseObligee230130";

    /**
     * 定时任务已同步交易明细的开发项目ID list redisKey
     */
    String redisKeysyncProjectIdList = "redisKeysyncProjectIdList";

    String redisKeyAllList = "REDISKEY_ALL_QUERY" + dateFormatyyyymmdd.format(new Date());



    /**
     * 楼盘挂靠
     */
    String BUILD_ATTACH_NAME= "楼盘挂靠";
    /**
     * 楼盘挂靠 前缀
     */
    String BUILD_ATTACH_PREFIX = "HB";
    /**
     * 楼盘挂靠 redis key
     */
    String BUILD_ATTACH_REDIS_KEY = "BUILD_ATTACH_REDIS_KEY_";

    /**
     * 楼盘挂靠状态
     */
    class BuildAttachStatus{
        private BuildAttachStatus(){}

        /**
         * 待确认
         */
        public static final String FAIL="0";
        /**
         * 已挂靠
         */
        public static final String SUCCESS="1";


    }

    //行政区划代码（淮安市）
    String REGION_CODE = "320800";

}
