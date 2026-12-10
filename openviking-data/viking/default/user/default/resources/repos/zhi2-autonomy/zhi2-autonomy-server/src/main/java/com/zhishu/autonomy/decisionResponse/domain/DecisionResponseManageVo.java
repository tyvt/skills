package com.zhishu.autonomy.decisionResponse.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 决策记录对象
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Data
public class DecisionResponseManageVo {
    /**
     * 决策管理ID 多议题使用
     */
    @ApiModelProperty(value = "决策管理ID")
    private Long decisionManageId;

    @ApiModelProperty(value = "子议题决策记录 多议题使用")
    private List<DecisionResponse> decisionResponses;
}
