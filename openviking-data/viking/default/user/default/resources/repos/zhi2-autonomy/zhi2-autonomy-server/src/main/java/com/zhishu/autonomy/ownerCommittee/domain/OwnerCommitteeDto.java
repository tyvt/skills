package com.zhishu.autonomy.ownerCommittee.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业主委员会备案对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
public class OwnerCommitteeDto {

    private static final long serialVersionUID = 1L;

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    private Long committeeId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 注册编号
     */
    @ApiModelProperty(value = "注册编号")
    @Excel(name = "注册编号")
    private String registrationCode;

    /**
     * 业委会编号
     */
    @ApiModelProperty(value = "业委会编号")
    @Excel(name = "业委会编号")
    private String committeeCode;

    /**
     * 物业项目编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
     * 物业项目名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 业委会类型
     */
    @ApiModelProperty(value = "业委会类型")
    @Excel(name = "业委会类型")
    private String committeeType;

    @ApiModelProperty(value = "业务类型(业委会、监委会)")
    @Excel(name = "业务类型")
    private String businessType;
    /**
     * 业委会名称
     */
    @ApiModelProperty(value = "业委会名称")
    @Excel(name = "业委会名称")
    private String committeeName;

    /**
     * 业委会简称
     */
    @ApiModelProperty(value = "业委会简称")
    @Excel(name = "业委会简称")
    private String committeeShortName;

    /**
     * 成立日期
     */
    @ApiModelProperty(value = "成立日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "成立日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfEstablishment;

    /**
     * 任期开始
     */
    @ApiModelProperty(value = "任期开始")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任期开始", width = 30, dateFormat = "yyyy-MM-dd")
    private Date termStartDate;

    /**
     * 任期结束
     */
    @ApiModelProperty(value = "任期结束")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任期结束", width = 30, dateFormat = "yyyy-MM-dd")
    private Date termEndDate;

    /**
     * 办公地址
     */
    @ApiModelProperty(value = "办公地址")
    @Excel(name = "办公地址")
    private String officeAddress;

    /**
     * 办公电话
     */
    @ApiModelProperty(value = "办公电话")
    @Excel(name = "办公电话")
    private String officePhone;

    /**
     * 秘书姓名
     */
    @ApiModelProperty(value = "秘书姓名")
    @Excel(name = "秘书姓名")
    private String secretaryName;

    /**
     * 秘书联系电话
     */
    @ApiModelProperty(value = "秘书联系电话")
    @Excel(name = "秘书联系电话")
    private String secretaryPhone;

    /**
     * 业委会状态
     */
    @ApiModelProperty(value = "业委会状态")
    @Excel(name = "业委会状态")
    private String committeeState;

    /**
     * 停用人
     */
    @ApiModelProperty(value = "停用人")
    @Excel(name = "停用人")
    private String cancellationUser;

    /**
     * 停用时间
     */
    @ApiModelProperty(value = "停用时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "停用时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancellationDate;

    /**
     * 停用原因
     */
    @ApiModelProperty(value = "停用原因")
    @Excel(name = "停用原因")
    private String cancellationReason;

    /**
     * 外部主键
     */
    @ApiModelProperty(value = "外部主键")
    @Excel(name = "外部主键")
    private String externalId;

    /**
     * 单据状态(表单状态)
     */
    @ApiModelProperty(value = "单据状态(表单状态)")
    @Excel(name = "单据状态(表单状态)")
    private String bizState;

    /**
     * 流程状态(审批状态)
     */
    @ApiModelProperty(value = "流程状态(审批状态)")
    @Excel(name = "流程状态(审批状态)")
    private String approveState;

    /**
     * 逻辑删除(逻辑状态)
     */
    @ApiModelProperty(value = "逻辑删除(逻辑状态)")
    @Excel(name = "逻辑删除(逻辑状态)")
    private String theState;

    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    @Excel(name = "权限id")
    private Long deptId;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    @Excel(name = "创建人")
    private String createUser;

    /**
     * 最后更新人
     */
    @ApiModelProperty(value = "最后更新人")
    @Excel(name = "最后更新人")
    private String updateUser;

    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    @Excel(name = "备案人")
    private String recordUser;

    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "备案时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long revision;

    /**
     * 主任姓名
     */
    private String directorName;

    /**
     * 副主任姓名
     */
    private String deputyDirectorName;

    /**
     * 委员人数
     */
    private Long memberCount = 0L;

    /**
     * 候补委员人数
     */
    private Long alternateMemberCount = 0L;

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
