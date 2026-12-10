package com.zhishu.autonomy.decisionInquiry.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@ApiModel(value = "意愿征询发起表决对象", description = "")
public class DecisionInquiryDto {

    /**
     * 决策申请ID
     */
    @ApiModelProperty(value = "加梯申请ID")
    @NotNull(message = "加梯申请id不能为空")
    private Long businessId;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    private String decisionTitle;


    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    private String decisionType;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    private String decisionMatter;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessName;

    /**
     * 决策开始时间（日期）
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间（日期）
     */
    @ApiModelProperty(value = "决策结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;
}
