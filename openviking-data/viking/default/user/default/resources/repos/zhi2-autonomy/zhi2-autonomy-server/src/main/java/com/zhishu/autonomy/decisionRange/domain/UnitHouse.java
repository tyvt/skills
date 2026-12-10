package com.zhishu.autonomy.decisionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 单元房屋
 */
@Data
public class UnitHouse {

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    private Long unitId;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    private String unitName;

    /**
     * 房屋集合
     */
    @ApiModelProperty(value = "房屋集合")
    private List<BuildHouse> tLpHouses;
}
