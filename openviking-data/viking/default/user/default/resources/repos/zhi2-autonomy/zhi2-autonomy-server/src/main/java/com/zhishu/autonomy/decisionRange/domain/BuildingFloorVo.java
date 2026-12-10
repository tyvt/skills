package com.zhishu.autonomy.decisionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 楼幢楼层
 */
@Data
public class BuildingFloorVo {

    /**
     * 楼幢版本ID
     */
    @ApiModelProperty(value = "楼幢版本ID")
    private Long buildingVId;

    /**
     * 楼幢号
     */
    @ApiModelProperty(value = "楼幢号")
    private String buildingNo;

    /**
     * 楼幢号
     */
    @ApiModelProperty(value = "楼幢类型")
    private String buildingType;

    /**
     * 单元房屋
     */
    @ApiModelProperty(value = "单元房屋")
    private List<FloorHouseVo> floorHouses;
}
