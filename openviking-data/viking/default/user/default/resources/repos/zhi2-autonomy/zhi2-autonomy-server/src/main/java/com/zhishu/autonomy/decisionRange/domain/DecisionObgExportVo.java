package com.zhishu.autonomy.decisionRange.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class DecisionObgExportVo extends BaseEntity {

    private static final long serialVersionUID = -7749055464673882426L;

    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    @Excel(name = "决策范围ID", disable = true)
    private Long decisionRangeId;

    /**
     * 幢号
     */
    @ApiModelProperty(value = "幢号")
    @Excel(name = "楼幢号")
    private String constructionNo;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    @Excel(name = "单元名称")
    private String unitName;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "户室号")
    private String houseNo;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @Excel(name = "建筑面积")
    private BigDecimal actualarea;

    /**
     * 权利人名称
     */
    @ApiModelProperty(value = "权利人名称")
    @Excel(name = "权利人姓名")
    private String obligeeName;


    /**
     * 权利人证件号码
     */
    @ApiModelProperty(value = "权利人证件号码")
    @Excel(name = "权利人证件号")
    private String cardNo;

    /**
     * 权证号
     */
    @ApiModelProperty(value = "权证号")
    //@Excel(name = "权证号")
    private String obligeeCardNo;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 决策管理ID
     */
    @ApiModelProperty(value = "决策管理ID")
    private Long decisionManageId;


    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;


    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    //@Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    private Long buildingId;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    private Long unitId;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    private Long houseId;

}
