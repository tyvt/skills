package com.zhishu.autonomy.ownerCommitteeVersion.domain;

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
* 业主委员会版本对象 t_owner_committee_version
*
* @author zhishu
* @date 2023-11-09
*/

@TableName("t_owner_committee_version")
@Data
@ApiModel(value = "业主委员会版本对象" , description = "")
public class OwnerCommitteeVersion extends BaseApprovalDO {

    private static final long serialVersionUID=1L;


    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 业主委员会版本ID
    */
    @ApiModelProperty(value = "业主委员会版本ID")
    @TableId(value = "committee_version_id", type = IdType.ASSIGN_ID)
    @Excel(name = "业主委员会版本ID")
    private Long committeeVersionId;

    /**
     * 业主委员会编号
     */
    @ApiModelProperty(value = "业主委员会编号")
    @TableField(value = "committee_version_code")
    @Excel(name = "业主委员会编号")
    private String committeeVersionCode;

    /**
     * 业主委员会变更编号
     */
    @ApiModelProperty(value = "业主委员会变更编号")
    @TableField(value = "committee_version_change_code")
    @Excel(name = "业主委员会变更编号")
    private String committeeVersionChangeCode;

    /**
    * 变更前ID
    */
    @ApiModelProperty(value = "变更前ID")
    @TableField(value = "original_id")
    @Excel(name = "变更前ID")
    private Long originalId;

    /**
    * 业主委员会ID
    */
    @ApiModelProperty(value = "业主委员会ID")
    @TableField(value = "committee_id")
    @Excel(name = "业主委员会ID")
    private Long committeeId;

    /**
    * 选举申请ID
    */
    @ApiModelProperty(value = "选举申请ID")
    @TableField("committee_election_id")
    @Excel(name = "选举申请ID")
    private Long committeeElectionId;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @TableField("preparatory_apply_id")
    @Excel(name = "筹建申请Id")
    private Long preparatoryApplyId;

    /**
     * 筹建申请code
     */
    @ApiModelProperty(value = "筹建申请code")
    @TableField("preparatory_apply_code")
    @Excel(name = "筹建申请code")
    private String preparatoryApplyCode;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @TableField("publicity_id")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
    * 业委会类型
    */
    @ApiModelProperty(value = "业委会类型")
    @TableField("committee_type")
    @Excel(name = "业委会类型")
    private String committeeType;

    /**
    * 业委会名称
    */
    @ApiModelProperty(value = "业委会名称")
    @TableField("committee_name")
    @Excel(name = "业委会名称")
    private String committeeName;

    /**
    * 业委会简称
    */
    @ApiModelProperty(value = "业委会简称")
    @TableField("committee_short_name")
    @Excel(name = "业委会简称")
    private String committeeShortName;

    /**
    * 业委会状态
    */
    @ApiModelProperty(value = "业委会状态")
    @TableField("committee_state")
    @Excel(name = "业委会状态")
    private String committeeState;

    /**
    * 注册编号
    */
    @ApiModelProperty(value = "注册编号")
    @TableField("registration_code")
    @Excel(name = "注册编号")
    private String registrationCode;

    /**
    * 物业小区ID
    */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
    * 物业小区编号
    */
    @ApiModelProperty(value = "物业小区编号")
    @TableField("complex_code")
    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
    * 物业小区名称
    */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
    * 成立日期
    */
    @ApiModelProperty(value = "成立日期")
    @TableField("date_of_establishment")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "成立日期" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfEstablishment;

    /**
    * 任期开始
    */
    @ApiModelProperty(value = "任期开始")
    @TableField("term_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任期开始" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date termStartDate;

    /**
    * 任期结束
    */
    @ApiModelProperty(value = "任期结束")
    @TableField("term_end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任期结束" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date termEndDate;

    /**
    * 办公地址
    */
    @ApiModelProperty(value = "办公地址")
    @TableField("office_address")
    @Excel(name = "办公地址")
    private String officeAddress;

    /**
    * 办公电话
    */
    @ApiModelProperty(value = "办公电话")
    @TableField("office_phone")
    @Excel(name = "办公电话")
    private String officePhone;

    /**
    * 联系人-姓名
    */
    @ApiModelProperty(value = "联系人-姓名")
    @TableField("contact_name")
    @Excel(name = "联系人-姓名")
    private String contactName;

    /**
    * 联系人-电话
    */
    @ApiModelProperty(value = "联系人-电话")
    @TableField("contact_phone")
    @Excel(name = "联系人-电话")
    private String contactPhone;

    /**
    * 秘书姓名
    */
    @ApiModelProperty(value = "秘书姓名")
    @TableField("secretary_name")
    @Excel(name = "秘书姓名")
    private String secretaryName;

    /**
    * 秘书联系电话
    */
    @ApiModelProperty(value = "秘书联系电话")
    @TableField("secretary_phone")
    @Excel(name = "秘书联系电话")
    private String secretaryPhone;

    /**
    * 停用人
    */
    @ApiModelProperty(value = "停用人")
    @TableField("cancellation_user")
    @Excel(name = "停用人")
    private String cancellationUser;

    /**
    * 停用原因
    */
    @ApiModelProperty(value = "停用原因")
    @TableField("cancellation_reason")
    @Excel(name = "停用原因")
    private String cancellationReason;

    /**
    * 停用时间
    */
    @ApiModelProperty(value = "停用时间")
    @TableField("cancellation_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "停用时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancellationDate;

    /**
    * 业务类型,1监委会2业委会3物管会
    */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    @TableField("business_type")
    @Excel(name = "业务类型,1监委会2业委会3物管会")
    private String businessType;

    /**
    * 当前版本标识
    */
    @ApiModelProperty(value = "当前版本标识")
    @TableField("current_flag")
    @Excel(name = "当前版本标识")
    private Long currentFlag;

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
     * 来源
     */
    @ApiModelProperty(value = "来源")
    @TableField("source_type")
    @Excel(name = "来源")
    private String sourceType;

}
