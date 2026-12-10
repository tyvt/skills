package com.zhishu.autonomy.ownerCommittee.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 搜索展示VO
 */
@Data
public class OwnerCommitteeVo {

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    private Long committeeId;

    /**
     * 注册编号
     */
    @ApiModelProperty(value = "注册编号")
    private String registrationCode;

    /**
     * 物业项目名称
     */
    @ApiModelProperty(value = "物业小区名称")
    private String complexName;


    /**
     * 业委会名称
     */
    @ApiModelProperty(value = "业委会名称")
    private String committeeName;

    /**
     * 业委会简称
     */
    @ApiModelProperty(value = "业委会简称")
    private String committeeShortName;

    /**
     * 成立日期
     */
    @ApiModelProperty(value = "成立日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dateOfEstablishment;

    /**
     * 任期开始
     */
    @ApiModelProperty(value = "任期开始")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date termStartDate;

    /**
     * 任期结束
     */
    @ApiModelProperty(value = "任期结束")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date termEndDate;


    /**
     * 单据状态(表单状态)
     */
    @ApiModelProperty(value = "单据状态(表单状态)")
    private String bizState;

    /**
     * 流程状态(审批状态)
     */
    @ApiModelProperty(value = "流程状态(审批状态)")
    private String approveState;


    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;


    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 业委会状态
     */
    @ApiModelProperty(value = "业委会状态")
    private String committeeState;

    /**
     * 业委会类型
     */
    @ApiModelProperty(value = "业委会类型")
    private String committeeType;

    @ApiModelProperty(value = "业务类型（区分监委会和业委会）")
    private String  businessType;


    /**
     * 联系人姓名
     */
    @ApiModelProperty(value = "联系人姓名")
    @Excel(name = "联系人姓名")
    private String contactName;

    /**
     * 联系人电话
     */
    @ApiModelProperty(value = "联系人电话")
    @Excel(name = "联系人电话")
    private String contactPhone;

}


