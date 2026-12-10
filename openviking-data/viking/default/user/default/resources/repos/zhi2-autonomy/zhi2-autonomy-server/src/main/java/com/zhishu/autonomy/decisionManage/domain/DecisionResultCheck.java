package com.zhishu.autonomy.decisionManage.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import lombok.Data;

@Data
public class DecisionResultCheck extends BaseEntity {

    /**
     * 表决结果  0 通过   1 未通过   2 未形成有效决定
     */
    private String result;

    /**
     * 决策ID
     */
    private Long decisionId;

    /**
     * 决策类型
     */
    private String decisionType;

}