package com.zhishu.autonomy.decisionInquiry.constant;

public class ElevatorApplyConstant {
    //申请状态
    // 0-未申请 1-提出需求 2-受理未通过 3-受理通过 4- 意愿征询 5-未达成有效决议，6-项目报建 7-完成安装.
    /**
     * 0-未申请
     */
    public final static String NO_APPLY = "0";
    /**
     * 1-提出需求
     */
    public final static String APPLY_SUBMIT = "1";
    /**
     * 2-受理未通过
     */
    public final static String ACCEPT_FAIL = "2";
    /**
     * 3-受理通过
     */
    public final static String ACCEPT_SUCCESS = "3";
    /**
     * 4- 意愿征询
     */
    public final static String DECIDING = "4";
    /**
     * 5-未达成有效决议 可以再次申请的状态
     */
    public final static String DECISION_FAIL = "5";
    /**
     * 6- 项目报建
     */
    public final static String PROJECT_CONSTRUCT = "6";
    /**
     * 7-完成安装
     */
    public final static String INSTALL_COMPLETE = "7";


}
