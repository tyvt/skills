package com.zhishu.autonomy.preparatoryMember.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 筹备组成员查询对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "筹备组成员查询对象" , description = "")
public class PreparatoryMemberQueryDto{

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
    * 权限ID
    */
    @ApiModelProperty(value = "权限ID")
    private Long deptId;

    /**
    * 筹备组ID
    */
    @ApiModelProperty(value = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 候选人确认ID
     */
    @ApiModelProperty(value = "候选人确认ID")
    private Long candidateConfirmId;

    /**
     * 候选人报名ID
     */
    @ApiModelProperty(value = "候选人报名ID")
    private Long candidateApplyId;

    /**
    * 成员姓名
    */
    @ApiModelProperty(value = "成员姓名")
    private String name;

    /**
    * 性别
    */
    @ApiModelProperty(value = "性别")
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
    private String position;

    /**
    * 手机号
    */
    @ApiModelProperty(value = "手机号")
    private String mobile;

    /**
    * 工作单位
    */
    @ApiModelProperty(value = "工作单位")
    private String workCompany;

    /**
    * 审批状态
    */
    @ApiModelProperty(value = "审批状态")
    private String approveState;

    /**
    * 单据状态
    */
    @ApiModelProperty(value = "单据状态")
    private String bizState;

    /**
    * 逻辑状态
    */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;

    /**
    * 创建人
    */
    @ApiModelProperty(value = "创建人")
    private String createUser;

    /**
    * 更新人
    */
    @ApiModelProperty(value = "更新人")
    private String updateUser;

    /**
    * 备案人
    */
    @ApiModelProperty(value = "备案人")
    private String recordUser;

    /**
    * 备案时间
    */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;


}
