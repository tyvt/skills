package com.zhishu.autonomy.api.decisionRange.domain;


import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class DecisionRangeVo {
    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    @Excel(name = "决策范围ID", disable = true)
    private Long decisionRangeId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
//    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 决策权数ID
     */
    @ApiModelProperty(value = "决策权数ID")
    //    @Excel(name = "决策权数ID")
    private Long decisionWeightId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    //    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    //    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    //    @Excel(name = "楼幢ID")
    private Long buildingId;

    /**
     * 楼幢编号
     */
    @ApiModelProperty(value = "楼幢编号")
    //    @Excel(name = "楼幢编号")
    private String buildingCode;

    /**
     * 幢号（公安）
     */
    @ApiModelProperty(value = "幢号（公安）")
    @Excel(name = "楼幢号（公安）")
    private String policeNo;

    /**
     * 幢号（施工）
     */
    @ApiModelProperty(value = "幢号（施工）")
    @Excel(name = "楼幢号（施工）")
    private String constructionNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    //    @Excel(name = "单元ID")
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
    //    @Excel(name = "单元编号")
    private String unitCode;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    //    @Excel(name = "户室ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "户室号")
    private String houseNo;

    /**
     * 户室编号
     */
    @ApiModelProperty(value = "户室编号")
    //    @Excel(name = "户室编号")
    private String houseCode;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @Excel(name = "房屋用途", dictType = "purpose_type")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @Excel(name = "建筑面积")
    private BigDecimal actualarea;

    /**
     * 权利人拼接
     */
    @ApiModelProperty(value = "权利人拼接")
    //    @Excel(name = "权利人拼接")
    private String obligee;

    /**
     * 投票状态
     */
    @ApiModelProperty(value = "投票状态")
    @Excel(name = "表决状态", dictType = "t_mf_voteState")
    private String voteState;

    /**
     * 投票方式
     */
    @ApiModelProperty(value = "投票方式")
    @Excel(name = "表决方式", dictType = "t_mf_voteSource")
    private String voteWay;

    /**
     * 投票结果
     */
    @ApiModelProperty(value = "投票结果")
    //    @Excel(name = "投票结果")
    private String voteResult;
}
