package com.zhishu.autonomy.ownerCommitteeVersion.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class OwnerCommitteeRecordRegisterDto {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * 业主委员会版本ID
     */
    @ApiModelProperty(value = "业主委员会版本ID")
    private Long committeeVersionId;

    /**
     * 业主委员会编号
     */
    @ApiModelProperty(value = "业主委员会编号")
    private String committeeVersionCode;

    /**
     * 业主委员会变更编号
     */
    @ApiModelProperty(value = "业主委员会变更编号")
    private String committeeVersionChangeCode;

    /**
     * 业委会类型
     */
    @ApiModelProperty(value = "业委会类型")
    private String committeeType;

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
     * 业委会状态
     */
    @ApiModelProperty(value = "业委会状态")
    private String committeeState;

    /**
     * 注册编号
     */
    @ApiModelProperty(value = "注册编号")
    private String registrationCode;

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
     * 办公地址
     */
    @ApiModelProperty(value = "办公地址")
    private String officeAddress;

    /**
     * 办公电话
     */
    @ApiModelProperty(value = "办公电话")
    private String officePhone;

    /**
     * 联系人-姓名
     */
    @ApiModelProperty(value = "联系人-姓名")
    private String contactName;

    /**
     * 联系人-电话
     */
    @ApiModelProperty(value = "联系人-电话")
    private String contactPhone;

    /**
     * 秘书姓名
     */
    @ApiModelProperty(value = "秘书姓名")
    private String secretaryName;

    /**
     * 秘书联系电话
     */
    @ApiModelProperty(value = "秘书联系电话")
    private String secretaryPhone;


    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    private String businessType;


}
