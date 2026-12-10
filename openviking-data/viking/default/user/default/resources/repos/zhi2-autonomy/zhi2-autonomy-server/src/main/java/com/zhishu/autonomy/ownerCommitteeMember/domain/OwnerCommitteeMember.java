package com.zhishu.autonomy.ownerCommitteeMember.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 委员信息对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
@TableName("t_owner_committee_member")
public class OwnerCommitteeMember extends BaseApprovalDO {

    private static final long serialVersionUID = 1L;

    /**
     * 委员id
     */
    @ApiModelProperty(value = "委员id")
    private Long committeeMemberId;

    /**
     * 变更前ID
     */
    @ApiModelProperty(value = "变更前ID")
    @TableField(value = "original_id")
    @Excel(name = "变更前ID")
    private Long originalId;

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    @Excel(name = "业主委员会id")
    private Long committeeId;

    /**
     * 业主委员会日志id
     */
    @ApiModelProperty(value = "业主委员会日志id")
    @Excel(name = "业主委员会日志id")
    private Long committeeVersionId;

    /**
     * 委员名称
     */
    @ApiModelProperty(value = "委员名称")
    @Excel(name = "委员名称")
    private String committeeMemberName;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    @Excel(name = "职务")
    private String job;

    /**
     * 任职开始日期
     */
    @ApiModelProperty(value = "任职开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任职开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date appointmentStartDate;

    /**
     * 任职结束日期
     */
    @ApiModelProperty(value = "任职结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任职结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date appointmentEndDate;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型")
    @Excel(name = "证件类型")
    private String idType;

    /**
     * 证件号
     */
    @ApiModelProperty(value = "证件号")
    @Excel(name = "证件号")
    private String idNumber;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    @Excel(name = "联系电话")
    private String phone;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @Excel(name = "性别")
    private String gender;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicalStatus;

    /**
     * 头像
     */
    @ApiModelProperty(value = "头像")
    @Excel(name = "头像")
    private String photo;

    /**
     * 工作单位
     */
    @ApiModelProperty(value = "工作单位")
    @Excel(name = "工作单位")
    private String company;

    /**
     * 住址
     */
    @ApiModelProperty(value = "住址")
    @Excel(name = "住址")
    private String address;

    /**
     * 邮件
     */
    @ApiModelProperty(value = "邮件")
    @Excel(name = "邮件")
    private String email;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述")
    @Excel(name = "描述")
    private String remark;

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
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    private String houseNo;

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
     * 身份标识
     * 物管会对不同委员信息进行不同处理
     * 如是业主需要进行权利人核验
     */
    @ApiModelProperty(value = "身份标识")
    private String identifyLabel;

    /**
     * 所属党组织
     */
    @ApiModelProperty(value = "所属党组织")
    private String partyOrganization;

    /**
     * 证明材料
     */
    private String cert;

}
