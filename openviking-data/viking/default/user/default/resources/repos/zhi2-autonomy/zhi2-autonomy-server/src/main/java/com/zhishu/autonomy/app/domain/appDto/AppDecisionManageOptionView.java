package com.zhishu.autonomy.app.domain.appDto;

import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class AppDecisionManageOptionView {

    /**
     * 决策ID 其他表决使用
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    private String decisionTitle;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    private String decisionMatter;

    /**
     * 我的选项(分组)
     */
    private List<DecisionOptionGroup> myOptionGroupList;

    /**
     * 我的选项
     */
    private List<DecisionOption> myOptionList;
}
