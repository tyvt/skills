package com.zhishu.autonomy.decisionResult.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 决策结果对象
 *
 * @author zhishu
 * @date 2022-07-04
 */
@Data
public class DecisionManageResultVo {
    /**
     * 决策管理ID 多议题使用
     */
    @ApiModelProperty(value = "决策管理ID")
    private Long decisionManageId;

    @ApiModelProperty(value = "子议题决策结果 多议题使用")
    private List<DecisionResult> decisionResults;
}
