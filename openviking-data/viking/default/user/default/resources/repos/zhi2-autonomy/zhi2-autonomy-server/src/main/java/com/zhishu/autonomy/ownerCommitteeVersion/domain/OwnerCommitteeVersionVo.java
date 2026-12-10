package com.zhishu.autonomy.ownerCommitteeVersion.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业主委员会版本VO对象 t_owner_committee_version
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "业主委员会版本Vo对象", description = "")
public class OwnerCommitteeVersionVo {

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
     * 业主委员会版本ID
     */
    @ApiModelProperty(value = "业主委员会版本ID")
    @Excel(name = "业主委员会版本ID")
    private Long committeeVersionId;

    /**
     * 业主委员会编号
     */
    @ApiModelProperty(value = "业主委员会编号")
    @Excel(name = "业主委员会编号")
    private String committeeVersionCode;

    /**
     * 业主委员会变更编号
     */
    @ApiModelProperty(value = "业主委员会变更编号")
    @Excel(name = "业主委员会变更编号")
    private String committeeVersionChangeCode;

    /**
     * 变更前ID
     */
    @ApiModelProperty(value = "变更前ID")
    @Excel(name = "变更前ID")
    private Long originalId;

    /**
     * 业主委员会ID
     */
    @ApiModelProperty(value = "业主委员会ID")
    @Excel(name = "业主委员会ID")
    private Long committeeId;

    /**
     * 选举申请ID
     */
    @ApiModelProperty(value = "选举申请ID")
    @Excel(name = "选举申请ID")
    private Long committeeElectionId;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @Excel(name = "筹建申请Id")
    private Long preparatoryApplyId;

    /**
     * 筹建申请code
     */
    @ApiModelProperty(value = "筹建申请code")
    @Excel(name = "筹建申请code")
    private String preparatoryApplyCode;

    /**
     * 业委会类型
     */
    @ApiModelProperty(value = "业委会类型")
    @Excel(name = "业委会类型")
    private String committeeType;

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
     * 业委会状态
     */
    @ApiModelProperty(value = "业委会状态")
    @Excel(name = "业委会状态")
    private String committeeState;

    /**
     * 注册编号
     */
    @ApiModelProperty(value = "注册编号")
    @Excel(name = "注册编号")
    private String registrationCode;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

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
     * 联系人-姓名
     */
    @ApiModelProperty(value = "联系人-姓名")
    @Excel(name = "联系人-姓名")
    private String contactName;

    /**
     * 联系人-电话
     */
    @ApiModelProperty(value = "联系人-电话")
    @Excel(name = "联系人-电话")
    private String contactPhone;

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
     * 停用人
     */
    @ApiModelProperty(value = "停用人")
    @Excel(name = "停用人")
    private String cancellationUser;

    /**
     * 停用原因
     */
    @ApiModelProperty(value = "停用原因")
    @Excel(name = "停用原因")
    private String cancellationReason;

    /**
     * 停用时间
     */
    @ApiModelProperty(value = "停用时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "停用时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date cancellationDate;

    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    @Excel(name = "业务类型,1监委会2业委会3物管会")
    private String businessType;

    /**
     * 当前版本标识
     */
    @ApiModelProperty(value = "当前版本标识")
    @Excel(name = "当前版本标识")
    private Long currentFlag;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
     * 公示编号
     */
    @ApiModelProperty(value = "公示编号")
    private String publicityCode;

    /**
     * 公示结论
     */
    @ApiModelProperty(value = "公示结论")
    @Excel(name = "公示结论")
    private String publicityConclusion;

    /**
     * 公示起始日期
     */
    @ApiModelProperty(value = "公示起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示起始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityBeginDate;

    /**
     * 公示截止日期
     */
    @ApiModelProperty(value = "公示截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityEndDate;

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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
    @Excel(name = "备案时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
     * 乐观锁
     */
    @ApiModelProperty(value = "乐观锁")
    @Excel(name = "乐观锁")
    private Long revision;

    /**
     * 外部主键
     */
    @ApiModelProperty(value = "外部主键")
    @Excel(name = "外部主键")
    private String externalId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    @Excel(name = "备注")
    private String remark;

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
     * 来源
     */
    @ApiModelProperty(value = "来源")
    private String sourceType;
}
