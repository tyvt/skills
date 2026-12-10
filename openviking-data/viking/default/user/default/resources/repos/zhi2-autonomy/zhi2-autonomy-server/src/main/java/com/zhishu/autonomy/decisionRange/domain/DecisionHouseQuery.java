package com.zhishu.autonomy.decisionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 决策范围房屋选择查询
 */
@Data
public class DecisionHouseQuery {
    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
//    @NotNull(message = "决策id不能为空")
    private Long decisionId;
    /**
     * 决策ID(多议题)
     */
    @ApiModelProperty(value = "决策ID(多议题)")
//    @NotNull(message = "决策id不能为空")
    private Long decisionManageId;

}
