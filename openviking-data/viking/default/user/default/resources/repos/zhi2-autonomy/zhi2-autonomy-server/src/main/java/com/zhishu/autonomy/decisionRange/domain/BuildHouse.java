package com.zhishu.autonomy.decisionRange.domain;


import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 楼盘表房屋信息对象
 *
 * @author zhishu
 * @date 2023-06-21
 */

@Data
@ApiModel(value = "楼盘表房屋信息对象", description = "")
public class BuildHouse {

    /**
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    private Long houseId;

    /**
     * 房屋版本号ID
     */
    @ApiModelProperty(value = "房屋版本号ID")
    private Long houseVId;

    /**
     * 房号
     */
    @ApiModelProperty(value = "房号")
    @Excel(name = "房号")
    private String houseNo;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @Excel(name = "房屋用途")
    private String purpose;

    /**
     * 业务账户ID  业务账户ID为0时，表示未开户不可勾选
     */
    @ApiModelProperty(value = "开户Id")
    private Long accountId;

    /**
     * 开户状态
     */
    @ApiModelProperty(value = "开户状态")
    private String accountState;

    /**
     * 缴存状态
     */
    @ApiModelProperty(value = "缴存状态")
    private String decorationState;

    /**
     * 是否已选
     */
    @ApiModelProperty(value = "是否已选")
    private String checked = "0";

    /**
     * 是否已存在
     */
    @ApiModelProperty(value = "是否已存在")
    private String exist;

    /**
     * 建筑面积
     */
    private BigDecimal buildArea;

    /**
     * 房屋坐落
     */
    private String position;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    private Long buildingId;

    /**
     * 楼幢编号
     */
    @ApiModelProperty(value = "楼幢编号")
    private String buildingCode;

    /**
     * 幢号（公安）
     */
    @ApiModelProperty(value = "幢号（公安）")
    private String policeNo;

    /**
     * 幢号（施工）
     */
    @ApiModelProperty(value = "幢号（施工）")
    private String constructionNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    private Long unitId;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    @Excel(name = "单元名称")
    private String unitName;

    /**
     * 单元编号
     */
    @ApiModelProperty(value = "单元编号")
    private String unitCode;

}
