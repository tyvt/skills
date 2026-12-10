package com.zhishu.autonomy.decisionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 楼层单元房屋
 */
@Data
public class FloorHouseVo {

    /**
     * 楼层
     */
    @ApiModelProperty(value = "楼层")
    private String floorName;

    /**
     * 单元房屋
     */
    @ApiModelProperty(value = "单元房屋")
    private List<UnitHouse> unitHouses;
}
