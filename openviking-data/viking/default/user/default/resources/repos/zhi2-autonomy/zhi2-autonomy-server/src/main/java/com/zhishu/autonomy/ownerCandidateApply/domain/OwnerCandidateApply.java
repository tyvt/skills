package com.zhishu.autonomy.ownerCandidateApply.domain;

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

import java.math.BigDecimal;
import java.util.Date;
/**
* 业代报名对象 t_owner_candidate_apply
*
* @author zhishu
* @date 2023-11-09
*/

@TableName("t_owner_candidate_apply")
@Data
@ApiModel(value = "业代报名对象" , description = "")
public class OwnerCandidateApply extends BaseApprovalDO {

    private static final long serialVersionUID=1L;


    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 征集ID
    */
    @ApiModelProperty(value = "征集ID")
    @TableField("candidate_collect_id")
    @Excel(name = "征集ID")
    private Long candidateCollectId;

    /**
    * 业代报名ID
    */
    @ApiModelProperty(value = "业代报名ID")
    @TableId(value = "candidate_apply_id" , type = IdType.ASSIGN_ID)
    @Excel(name = "业代报名ID")
    private Long candidateApplyId;

    /**
    * 申请用户ID
    */
    @ApiModelProperty(value = "申请用户ID")
    @TableField("apply_user_id")
    @Excel(name = "申请用户ID")
    private Long applyUserId;

    /**
    * 楼幢ID
    */
    @ApiModelProperty(value = "楼幢ID")
    @TableField("building_id")
    @Excel(name = "楼幢ID")
    private Long buildingId;

    /**
    * 幢号（施工）
    */
    @ApiModelProperty(value = "幢号（施工）")
    @TableField("construction_no")
    @Excel(name = "幢号" , readConverterExp = "施=工")
    private String constructionNo;

    /**
    * 单元ID
    */
    @ApiModelProperty(value = "单元ID")
    @TableField("unit_id")
    @Excel(name = "单元ID")
    private Long unitId;

    /**
    * 单元名称
    */
    @ApiModelProperty(value = "单元名称")
    @TableField("unit_name")
    @Excel(name = "单元名称")
    private String unitName;

    /**
    * 房产ID
    */
    @ApiModelProperty(value = "房产ID")
    @TableField("house_id")
    @Excel(name = "房产ID")
    private Long houseId;

    /**
    * 房产号
    */
    @ApiModelProperty(value = "房产号")
    @TableField("house_no")
    @Excel(name = "房产号")
    private String houseNo;

    /**
    * 房屋用途
    */
    @ApiModelProperty(value = "房屋用途")
    @TableField("purpose")
    @Excel(name = "房屋用途")
    private String purpose;

    /**
    * 房屋坐落
    */
    @ApiModelProperty(value = "房屋坐落")
    @TableField("position")
    @Excel(name = "房屋坐落")
    private String position;

    /**
    * 建筑面积（㎡）
    */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @TableField("actual_area")
    @Excel(name = "建筑面积" , readConverterExp = "㎡=")
    private BigDecimal actualArea;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    @TableField("apply_user_name")
    @Excel(name = "姓名")
    private String applyUserName;

    /**
    * 证件类型
    */
    @ApiModelProperty(value = "证件类型")
    @TableField("id_type")
    @Excel(name = "证件类型")
    private String idType;

    /**
    * 证件号码
    */
    @ApiModelProperty(value = "证件号码")
    @TableField("id_number")
    @Excel(name = "证件号码")
    private String idNumber;

    /**
    * 国籍
    */
    @ApiModelProperty(value = "国籍")
    @TableField("nationality")
    @Excel(name = "国籍")
    private String nationality;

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
    * 所属党组织
    */
    @ApiModelProperty(value = "所属党组织")
    @TableField("party_organization")
    @Excel(name = "所属党组织")
    private String partyOrganization;

    /**
    * 工作单位
    */
    @ApiModelProperty(value = "工作单位")
    @TableField("work_company")
    @Excel(name = "工作单位")
    private String workCompany;

    /**
     * 工作单位性质
     */
    @ApiModelProperty(value = "工作单位性质")
    @TableField("company_type")
    @Excel(name = "工作单位性质")
    private String companyType;

    /**
    * 职务
    */
    @ApiModelProperty(value = "职务")
    @TableField("job")
    @Excel(name = "职务")
    private String job;

    /**
    * 候选人出生年份
    */
    @ApiModelProperty(value = "候选人出生年份")
    @TableField("year_of_birth")
    @JsonFormat(pattern = "yyyy-MM")
    @Excel(name = "候选人出生年份" , width = 30, dateFormat = "yyyy-MM")
    private Date yearOfBirth;

    /**
    * 性别
    */
    @ApiModelProperty(value = "性别")
    @TableField("sex")
    @Excel(name = "性别")
    private String sex;

    /**
    * 联系电话
    */
    @ApiModelProperty(value = "联系电话")
    @TableField("phone")
    @Excel(name = "联系电话")
    private String phone;

    /**
    * 自我介绍
    */
    @ApiModelProperty(value = "自我介绍")
    @TableField("introduce")
    @Excel(name = "自我介绍")
    private String introduce;

    /**
    * 人员类型
    */
    @ApiModelProperty(value = "人员类型")
    @TableField("personnel_type")
    @Excel(name = "人员类型")
    private String personnelType;

    /**
    * 头像
    */
    @ApiModelProperty(value = "头像")
    @TableField("photo")
    @Excel(name = "头像")
    private String photo;

    /**
    * 乐观锁
    */
    @ApiModelProperty(value = "乐观锁")
    @TableField("revision")
    @Excel(name = "乐观锁")
    private Long revision;

    /**
    * 外部主键
    */
    @ApiModelProperty(value = "外部主键")
    @TableField("external_id")
    @Excel(name = "外部主键")
    private String externalId;

    /**
    * 备注
    */
    @ApiModelProperty(value = "备注")
    @TableField("remark")
    @Excel(name = "备注")
    private String remark;

    /**
     * 是否有充足的工作时间
     */
    @ApiModelProperty(value = "是否有充足的工作时间")
    @TableField("has_work_time")
    @Excel(name = "是否有充足的工作时间")
    private String hasWorkTime;

    /**
     * 业主申明
     */
    @ApiModelProperty(value = "业主申明")
    @TableField("owner_sign")
    @Excel(name = "业主申明")
    private String ownerSign;

    /**
     * 报名状态
     */
    @ApiModelProperty(value = "报名状态")
    @TableField("apply_state")
    @Excel(name = "报名状态")
    private String applyState;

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
