package com.zhishu.autonomy.api.publicity.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PublicityDto {


    /**
     * 申报类型
     * {@link com.zhishu.autonomy.api.publicity.constant.PublicityCallBackBeanType}
     */
    @ApiModelProperty(value = "申报类型")
    private String declareType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    private String complexName;

    /**
     * 公示类型
     */
    @ApiModelProperty(value = "公示类型")
    private String publicityType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    private String relBusinessCode;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessName;

    /**
     * 公示主题
     */
    @ApiModelProperty(value = "公示主题")
    private String publicityTopic;

    /**
     * 公示方式
     */
    @ApiModelProperty(value = "公示方式")
    private String publicityWay;

    /**
     * 公示起始日期
     */
    @ApiModelProperty(value = "公示起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date publicityBeginDate;

    /**
     * 公示天数
     */
    @ApiModelProperty(value = "公示天数")
    private Long publicityDays;

    /**
     * 公示截止日期
     */
    @ApiModelProperty(value = "公示截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date publicityEndDate;

    /**
     * 公示咨询人
     */
    @ApiModelProperty(value = "公示咨询人")
    private String publicityConsultant;

    /**
     * 公示资讯联系人
     */
    @ApiModelProperty(value = "公示资讯联系人")
    private String publicityContactName;

    /**
     * 公示资讯联系电话
     */
    @ApiModelProperty(value = "公示资讯联系电话")
    private String publicityContactPhone;

}
