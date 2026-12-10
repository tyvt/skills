package com.zhishu.autonomy.decisionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class DecisionRangeDeleteDto {
    @ApiModelProperty("表决范围Id")
    private List<Long> decisionRangeIds;
}
