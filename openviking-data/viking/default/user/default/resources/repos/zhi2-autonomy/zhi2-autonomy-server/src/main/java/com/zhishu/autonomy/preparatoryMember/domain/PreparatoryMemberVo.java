package com.zhishu.autonomy.preparatoryMember.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 筹备组成员VO对象 t_preparatory_member
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "筹备组成员Vo对象" , description = "")
public class PreparatoryMemberVo {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 权限ID
    */
    @ApiModelProperty(value = "权限ID")
    @Excel(name = "权限ID")
    private Long deptId;

    /**
    * 筹备组ID
    */
    @ApiModelProperty(value = "筹备组ID")
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 候选人确认ID
     */
    @ApiModelProperty(value = "候选人确认ID")
    @Excel(name = "候选人确认ID")
    private Long candidateConfirmId;

    /**
     * 候选人报名ID
     */
    @ApiModelProperty(value = "候选人报名ID")
    @Excel(name = "候选人报名ID")
    private Long candidateApplyId;

    /**
    * 筹备组成员ID
    */
    @ApiModelProperty(value = "筹备组成员ID")
    @Excel(name = "筹备组成员ID")
    private Long preparatoryMemberId;

    /**
    * 成员姓名
    */
    @ApiModelProperty(value = "成员姓名")
    @Excel(name = "成员姓名")
    private String name;

    /**
    * 性别
    */
    @ApiModelProperty(value = "性别")
    @Excel(name = "性别")
    private String sex;

    /**
     * 年龄
     */
    @ApiModelProperty(value = "年龄")
    @Excel(name = "年龄")
    private Integer age;

    /**
    * 房屋坐落
    */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
    * 手机号
    */
    @ApiModelProperty(value = "手机号")
    @Excel(name = "手机号")
    private String mobile;

    /**
    * 工作单位
    */
    @ApiModelProperty(value = "工作单位")
    @Excel(name = "工作单位")
    private String workCompany;

    /**
     * 候选人出生年份
     */
    @ApiModelProperty(value = "候选人出生年份")
    @JsonFormat(pattern = "yyyy-MM")
    @Excel(name = "候选人出生年份" , width = 30, dateFormat = "yyyy-MM")
    private Date yearOfBirth;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicsStatus;

    /**
     * 学历
     */
    @ApiModelProperty(value = "学历")
    @Excel(name = "学历")
    private String education;

    /**
     * 报名类型
     */
    @ApiModelProperty(value = "报名类型")
    @Excel(name = "报名类型")
    private String applyType;

    /**
     * 身份标识
     */
    @ApiModelProperty(value = "身份标识")
    @Excel(name = "身份标识")
    private String identityFlag;

    /**
    * 审批状态
    */
    @ApiModelProperty(value = "审批状态")
    @Excel(name = "审批状态")
    private String approveState;

    /**
    * 单据状态
    */
    @ApiModelProperty(value = "单据状态")
    @Excel(name = "单据状态")
    private String bizState;

    /**
    * 逻辑状态
    */
    @ApiModelProperty(value = "逻辑状态")
    @Excel(name = "逻辑状态")
    private String theState;

    /**
    * 创建人
    */
    @ApiModelProperty(value = "创建人")
    @Excel(name = "创建人")
    private String createUser;

    /**
    * 创建时间
    */
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
    * 更新人
    */
    @ApiModelProperty(value = "更新人")
    @Excel(name = "更新人")
    private String updateUser;

    /**
    * 更新时间
    */
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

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
    @Excel(name = "备案时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

}
