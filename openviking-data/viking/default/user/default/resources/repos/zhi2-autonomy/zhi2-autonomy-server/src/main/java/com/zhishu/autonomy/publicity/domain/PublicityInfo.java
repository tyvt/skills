package com.zhishu.autonomy.publicity.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 公示对象
 */
@Data
public class PublicityInfo {
    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    private Long publicityId;

    /**
     * 公示编号
     */
    @ApiModelProperty(value = "公示编号")
    private String publicityCode;

    @ApiModelProperty(value = "申报类型")
    @Excel(name = "申报类型")
    private String declareType;

    /**
     * 公示类型
     */
    @ApiModelProperty(value = "公示类型")
    @Excel(name = "公示类型")
    private String publicityType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务 编号")
    @Excel(name = "关联业务编号")
    private String relBusinessCode;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @Excel(name = "关联业务名称")
    private String relBusinessName;

    /**
     * 公示主题
     */
    @ApiModelProperty(value = "公示主题")
    @Excel(name = "公示主题")
    private String publicityTopic;

    /**
     * 公示结论
     */
    @ApiModelProperty(value = "公示结论")
    @Excel(name = "公示结论")
    private String publicityConclusion;

    /**
     * 公示状态
     */
    @ApiModelProperty(value = "公示状态")
    @Excel(name = "公示状态")
    private String publicityState;

    /**
     * 公示起始日期
     */
    @ApiModelProperty(value = "公示起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示起始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityBeginDate;

    /**
     * 公示截止日期
     */
    @ApiModelProperty(value = "公示截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityEndDate;
}
