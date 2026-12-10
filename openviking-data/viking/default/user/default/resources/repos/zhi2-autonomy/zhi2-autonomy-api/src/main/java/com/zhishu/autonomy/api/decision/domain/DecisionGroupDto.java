package com.zhishu.autonomy.api.decision.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 表决--选项组
 */
@Data
public class DecisionGroupDto {

    /**
     * 选择项数
     */
    @ApiModelProperty(value = "选择项数")
    private Long optionNum;

    /**
     * 选项分组名称
     */
    @ApiModelProperty(value = "选项分组名称")
    private String decisionOptionGroupName;

    @ApiModelProperty(value = "选项列表")
    private List<OwnerDecisionOptionDto> optionList;

}
