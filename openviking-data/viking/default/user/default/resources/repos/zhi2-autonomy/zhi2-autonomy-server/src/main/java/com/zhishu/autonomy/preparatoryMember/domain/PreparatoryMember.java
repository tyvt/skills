package com.zhishu.autonomy.preparatoryMember.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
* 筹备组成员对象 t_preparatory_member
*
* @author zhishu
* @date 2023-11-09
*/

@TableName("t_preparatory_member")
@Data
@ApiModel(value = "筹备组成员对象" , description = "")
public class PreparatoryMember extends BaseApprovalDO {

    private static final long serialVersionUID=1L;


    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 筹备组ID
    */
    @ApiModelProperty(value = "筹备组ID")
    @TableField("preparatory_group_id")
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 候选人确认ID
     */
    @ApiModelProperty(value = "候选人确认ID")
    @TableField("candidate_confirm_id")
    @Excel(name = "候选人确认ID")
    private Long candidateConfirmId;

    /**
     * 候选人报名ID
     */
    @ApiModelProperty(value = "候选人报名ID")
    @TableField("candidate_apply_id")
    @Excel(name = "候选人报名ID")
    private Long candidateApplyId;

    /**
    * 筹备组成员ID
    */
    @ApiModelProperty(value = "筹备组成员ID")
    @TableId(value = "preparatory_member_id" , type = IdType.ASSIGN_ID)
    @Excel(name = "筹备组成员ID")
    private Long preparatoryMemberId;

    /**
    * 成员姓名
    */
    @ApiModelProperty(value = "成员姓名")
    @TableField("name")
    @Excel(name = "成员姓名")
    private String name;

    /**
    * 性别
    */
    @ApiModelProperty(value = "性别")
    @TableField("sex")
    @Excel(name = "性别")
    private String sex;

    /**
    * 年龄
    */
    @ApiModelProperty(value = "年龄")
    @TableField("age")
    @Excel(name = "年龄")
    private Integer age;

    /**
    * 房屋坐落
    */
    @ApiModelProperty(value = "房屋坐落")
    @TableField("position")
    @Excel(name = "房屋坐落")
    private String position;

    /**
    * 手机号
    */
    @ApiModelProperty(value = "手机号")
    @TableField("mobile")
    @Excel(name = "手机号")
    private String mobile;

    /**
    * 工作单位
    */
    @ApiModelProperty(value = "工作单位")
    @TableField("work_company")
    @Excel(name = "工作单位")
    private String workCompany;

    /**
     * 候选人出生年份
     */
    @ApiModelProperty(value = "候选人出生年份")
    @TableField("year_of_birth")
    @JsonFormat(pattern = "yyyy-MM")
    @Excel(name = "候选人出生年份" , width = 30, dateFormat = "yyyy-MM")
    private Date yearOfBirth;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @TableField("politics_status")
    @Excel(name = "政治面貌")
    private String politicsStatus;

    /**
     * 学历
     */
    @ApiModelProperty(value = "学历")
    @TableField("education")
    @Excel(name = "学历")
    private String education;

    /**
     * 报名类型
     */
    @ApiModelProperty(value = "报名类型")
    @TableField("apply_type")
    @Excel(name = "报名类型")
    private String applyType;

    /**
     * 身份标识
     */
    @ApiModelProperty(value = "身份标识")
    @TableField("identity_flag")
    @Excel(name = "身份标识")
    private String identityFlag;
}
