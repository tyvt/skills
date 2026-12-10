package com.zhishu.autonomy.preparatoryMember.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 筹备组成员对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "筹备组成员对象" , description = "")
public class PreparatoryMemberDto {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
    * 筹备组ID
    */
    @ApiModelProperty(value = "筹备组ID")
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
    private Long preparatoryMemberId;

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
}
