package com.zhishu.autonomy.ownerCommitteeElection.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 维修资金决策申请对象
 *
 * @author zhishu
 * @date 2023-08-03
 */

@Data
@ApiModel(value = "维修资金决策申请对象", description = "")
public class OwnerCommitteeElectionDecision {

    /**
     * 决策申请ID
     */
    @ApiModelProperty(value = "决策申请ID")
    @NotNull(message = "选举申请id不能为空")
    private Long committeeElectionId;

    /**
     * 征集确认ID
     */
    @ApiModelProperty(value = "征集确认ID")
    private Long candidateConfirmId;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空")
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
     * 决策开始时间（日期）
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "决策开始时间不能为空")
    private Date decisionStartTime;

    /**
     * 决策结束时间（日期）
     */
    @ApiModelProperty(value = "决策结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "决策结束时间不能为空")
    private Date decisionEndTime;

    private String remark;
}
