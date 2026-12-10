package com.zhishu.autonomy.api.decision.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 业委会表决项
 */
@Data
public class OwnerDecisionOptionDto extends DecisionOptionDto {
    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    private Long buildingId;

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
    private String unitName;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    private String houseNo;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    private BigDecimal actualarea;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型")
    private String idType;

    /**
     * 证件号码
     */
    @ApiModelProperty(value = "证件号码")
    private String idNumber;

    /**
     * 国籍
     */
    @ApiModelProperty(value = "国籍")
    private String nationality;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    private String politicsStatus;

    /**
     * 所属党组织
     */
    @ApiModelProperty(value = "所属党组织")
    private String partyOrganization;

    /**
     * 工作单位
     */
    @ApiModelProperty(value = "工作单位")
    private String workCompany;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    private String job;

    /**
     * 候选人出生年份
     */
    @ApiModelProperty(value = "候选人出生年份")
    @JsonFormat(pattern = "yyyy-MM")
    private Date yearOfBirth;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    private String sex;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    private String phone;

    /**
     * 自我介绍
     */
    @ApiModelProperty(value = "自我介绍")
    private String introduction;

    /**
     * 人员类型
     */
    @ApiModelProperty(value = "人员类型")
    private String personnelType;

    /**
     * 头像
     */
    @ApiModelProperty(value = "头像")
    private String photo;

    /**
     * 参选方式
     */
    @ApiModelProperty(value = "参选方式")
    private String electionMethod;

    /**
     * 申请选项Id
     */
    @ApiModelProperty(value = "申请选项Id")
    @Excel(name = "申请选项Id")
    private Long decisionOptionApplyId;

}
