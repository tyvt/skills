package com.zhishu.autonomy.ownerCandidateApply.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 业代报名查询对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "业代报名查询对象" , description = "")
public class OwnerCandidateApplyQueryDto {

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
     * 征集ID
     */
    @ApiModelProperty(value = "征集ID")
    @Excel(name = "征集ID")
    private Long candidateCollectId;

    /**
     * 征集ID
     */
    @ApiModelProperty(value = "征集ID")
    @Excel(name = "征集ID")
    private Long candidateConfirmId;

    /**
    * 申请用户ID
    */
    @ApiModelProperty(value = "申请用户ID")
    private Long applyUserId;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    private String applyUserName;

    /**
    * 楼幢ID
    */
    @ApiModelProperty(value = "楼幢ID")
    private Long buildingId;

    /**
    * 幢号（施工）
    */
    @ApiModelProperty(value = "幢号（施工）")
    private String constructionNo;

    /**
    * 单元ID
    */
    @ApiModelProperty(value = "单元ID")
    private Long unitId;

    /**
    * 单元名称
    */
    @ApiModelProperty(value = "单元名称")
    private String unitName;

    /**
    * 房产ID
    */
    @ApiModelProperty(value = "房产ID")
    private Long houseId;

    /**
    * 房产号
    */
    @ApiModelProperty(value = "房产号")
    private String houseNo;

    /**
    * 房屋用途
    */
    @ApiModelProperty(value = "房屋用途")
    private String purpose;

    /**
    * 房屋坐落
    */
    @ApiModelProperty(value = "房屋坐落")
    private String position;

    /**
    * 建筑面积（㎡）
    */
    @ApiModelProperty(value = "建筑面积（㎡）")
    private BigDecimal actualArea;

    /**
    * 证件类型
    */
    @ApiModelProperty(value = "证件类型")
    private String idType;

    /**
    * 证件号码
    */
    @ApiModelProperty(value = "证件号码")
    private String idNumber;

    /**
    * 国籍
    */
    @ApiModelProperty(value = "国籍")
    private String nationality;

    /**
    * 政治面貌
    */
    @ApiModelProperty(value = "政治面貌")
    private String politicsStatus;

    /**
     * 学历
     */
    @ApiModelProperty(value = "学历")
    private String education;

    /**
    * 所属党组织
    */
    @ApiModelProperty(value = "所属党组织")
    private String partyOrganization;

    /**
    * 工作单位
    */
    @ApiModelProperty(value = "工作单位")
    private String workCompany;

    /**
    * 职务
    */
    @ApiModelProperty(value = "职务")
    private String job;

    /**
    * 候选人出生年份
    */
    @ApiModelProperty(value = "候选人出生年份")
    @JsonFormat(pattern = "yyyy-MM")
    private Date yearOfBirth;

    /**
    * 性别
    */
    @ApiModelProperty(value = "性别")
    private String sex;

    /**
    * 联系电话
    */
    @ApiModelProperty(value = "联系电话")
    private String phone;

    /**
    * 自我介绍
    */
    @ApiModelProperty(value = "自我介绍")
    private String introduce;

    /**
    * 人员类型
    */
    @ApiModelProperty(value = "人员类型")
    private String personnelType;

    /**
    * 头像
    */
    @ApiModelProperty(value = "头像")
    private String photo;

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

    /**
    * 乐观锁
    */
    @ApiModelProperty(value = "乐观锁")
    private Long revision;

    /**
    * 外部主键
    */
    @ApiModelProperty(value = "外部主键")
    private String externalId;
}
