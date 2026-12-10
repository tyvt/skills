package com.zhishu.autonomy.decisionInquiry.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class DecisionInquiryListDto {

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    private String decisionCode;
    /**
     * 所属区域
     */
    @ApiModelProperty(value = "所属区域")
    private String regionCode;

    /**
     * 所属区域名称
     */
    @ApiModelProperty(value = "所属区域名称")
    private String regionName;

    /**
     * 所属街道
     */
    @ApiModelProperty(value = "所属街道")
    private String subdistrictCode;

    /**
     * 所属街道名称
     */
    @ApiModelProperty(value = "所属街道名称")
    private String subdistrictName;

    /**
     * 小区
     */
    @ApiModelProperty(value = "小区")
    private Long complexId;

    /**
     * 小区名称
     */
    @ApiModelProperty(value = "小区名称")
    private String complexName;


    @ApiModelProperty(value = "小区编号")
    private String complexCode;

    /**
     * 楼幢号
     */
    @ApiModelProperty(value = "楼幢号")
    private String buildingNo;

    /**
     * 单元号
     */
    @ApiModelProperty(value = "单元号")
    private String unitNo;

    /**
     * 关联业务类型
     */
    @ApiModelProperty(value = "关联业务类型")
    private String relBusinessType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    private Long relBusiness;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessName;

    @ApiModelProperty(value = "决策状态")
    private String decisionState;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    private String result;

    @ApiModelProperty("表单状态（0 待提交，1 审核中， 2 已备案）")
    private String bizState;


    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}
