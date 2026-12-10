package com.zhishu.autonomy.ownerCommitteeElectionRange.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.building.api.house.domain.ExternalHouseVO;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 业委会决策户室范围对象
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Data
public class OwnerCommitteeElectionRange extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    private Long committeeElectionRangeId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long committeeElectionId;

    /**
     * 决策权数ID
     */
    @ApiModelProperty(value = "决策权数ID")
    @Excel(name = "决策权数ID")
    private Long decisionWeightId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @Excel(name = "物业小区编号")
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
    @Excel(name = "楼幢ID")
    private Long buildingId;

    /**
     * 楼幢编号
     */
    @ApiModelProperty(value = "楼幢编号")
    @Excel(name = "楼幢编号")
    private String buildingCode;

    /**
     * 幢号（施工）
     */
    @ApiModelProperty(value = "幢号（施工）")
    @Excel(name = "幢号", readConverterExp = "施=工")
    private String constructionNo;

    /**
     * 幢号（公安）
     */
    @ApiModelProperty(value = "幢号（公安）")
    @Excel(name = "幢号", readConverterExp = "公=安")
    private String policeNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    @Excel(name = "单元ID")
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
    @Excel(name = "单元编号")
    private String unitCode;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    @Excel(name = "户室ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "房产号")
    private String houseNo;

    /**
     * 户室编号
     */
    @ApiModelProperty(value = "户室编号")
    @Excel(name = "户室编号")
    private String houseCode;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @Excel(name = "房屋用途")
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
    @Excel(name = "建筑面积", readConverterExp = "㎡=")
    private BigDecimal actualarea;

    /**
     * 权利人拼接
     */
    @ApiModelProperty(value = "权利人拼接")
    @Excel(name = "权利人拼接")
    private String obligee;

    /**
     * 投票状态
     */
    @ApiModelProperty(value = "投票状态")
    @Excel(name = "投票状态")
    private String voteState;

    /**
     * 投票方式
     */
    @ApiModelProperty(value = "投票方式")
    @Excel(name = "投票方式")
    private String voteMethod;

    /**
     * 投票结果
     */
    @ApiModelProperty(value = "投票结果")
    @Excel(name = "投票结果")
    private String voteResult;

    /**
     * 关联决策记录ID
     */
    @ApiModelProperty(value = "关联决策记录ID")
    @Excel(name = "关联决策记录ID")
    private Long decisionResponseId;

    /**
     * 投票来源
     */
    @ApiModelProperty(value = "投票来源")
    @Excel(name = "投票来源")
    private String voteSource;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long revision;

    private List<ExternalHouseVO> rangeApplyList;

}
