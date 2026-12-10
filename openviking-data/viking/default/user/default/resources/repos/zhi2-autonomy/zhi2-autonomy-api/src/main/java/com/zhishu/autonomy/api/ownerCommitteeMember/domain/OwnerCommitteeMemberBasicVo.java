package com.zhishu.autonomy.api.ownerCommitteeMember.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 委员信息对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
public class OwnerCommitteeMemberBasicVo {

    private static final long serialVersionUID = 1L;

    /**
     * 委员id
     */
    @ApiModelProperty(value = "委员id")
    private Long committeeMemberId;

    /**
     * 变更前ID
     */
    @ApiModelProperty(value = "变更前ID")
    @Excel(name = "变更前ID")
    private Long originalId;

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    @Excel(name = "业主委员会id")
    private Long committeeId;

    /**
     * 业主委员会日志id
     */
    @ApiModelProperty(value = "业主委员会日志id")
    @Excel(name = "业主委员会日志id")
    private Long committeeVersionId;

    /**
     * 委员名称
     */
    @ApiModelProperty(value = "委员名称")
    @Excel(name = "委员名称")
    private String committeeMemberName;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    @Excel(name = "职务")
    private String job;

    /**
     * 任职开始日期
     */
    @ApiModelProperty(value = "任职开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任职开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date appointmentStartDate;

    /**
     * 任职结束日期
     */
    @ApiModelProperty(value = "任职结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任职结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date appointmentEndDate;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型")
    @Excel(name = "证件类型")
    private String idType;

    /**
     * 证件号
     */
    @ApiModelProperty(value = "证件号")
    @Excel(name = "证件号")
    private String idNumber;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    @Excel(name = "联系电话")
    private String phone;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @Excel(name = "性别")
    private String gender;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicalStatus;

    /**
     * 工作单位
     */
    @ApiModelProperty(value = "工作单位")
    @Excel(name = "工作单位")
    private String company;

    /**
     * 住址
     */
    @ApiModelProperty(value = "住址")
    @Excel(name = "住址")
    private String address;

    /**
     * 邮件
     */
    @ApiModelProperty(value = "邮件")
    @Excel(name = "邮件")
    private String email;

    /**
     * 头像
     */
    @ApiModelProperty(value = "头像")
    @Excel(name = "头像")
    private String photo;

    /**
     * 头像
     */
    @ApiModelProperty(value = "头像")
    @Excel(name = "头像")
    private String complexName;


}
