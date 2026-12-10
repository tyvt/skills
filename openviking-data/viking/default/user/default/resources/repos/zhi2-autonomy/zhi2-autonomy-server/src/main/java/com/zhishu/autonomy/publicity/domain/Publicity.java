package com.zhishu.autonomy.publicity.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 公示管理对象
 *
 * @author zhishu
 * @date 2022-11-01
 */
@TableName("t_publicity")
@Data
public class Publicity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @TableId(value = "publicity_id", type = IdType.ASSIGN_ID)
    private Long publicityId;

    /**
     * 公示编号
     */
    @ApiModelProperty(value = "公示编号")
    @TableField(value = "publicity_code")
    private String publicityCode;

    @ApiModelProperty(value = "申报类型")
    @TableField(value = "declare_type")
    @Excel(name = "申报类型")
    private String declareType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField(value = "complex_id")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @Excel(name = "物业小区编号")
    @TableField(value = "complex_code")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    @TableField(value = "complex_name")
    private String complexName;

    /**
     * 公示类型
     */
    @ApiModelProperty(value = "公示类型")
    @Excel(name = "公示类型")
    @TableField(value = "publicity_type")
    private String publicityType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    @TableField(value = "rel_business_id")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    @Excel(name = "关联业务编号")
    @TableField(value = "rel_business_code")
    private String relBusinessCode;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @Excel(name = "关联业务名称")
    @TableField(value = "rel_business_name")
    private String relBusinessName;

    /**
     * 公示主题
     */
    @ApiModelProperty(value = "公示主题")
    @Excel(name = "公示主题")
    @TableField(value = "publicity_topic")
    private String publicityTopic;

    /**
     * 公示方式
     */
    @ApiModelProperty(value = "公示方式")
    @Excel(name = "公示方式")
    @TableField(value = "publicity_way")
    private String publicityWay;

    /**
     * 公示起始日期
     */
    @ApiModelProperty(value = "公示起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "publicity_begin_date")
    @Excel(name = "公示起始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityBeginDate;

    /**
     * 公示天数
     */
    @ApiModelProperty(value = "公示天数")
    @Excel(name = "公示天数")
    @TableField(value = "publicity_days")
    private Long publicityDays;

    /**
     * 公示截止日期
     */
    @ApiModelProperty(value = "公示截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "publicity_end_date")
    @Excel(name = "公示截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityEndDate;

    /**
     * 公示证明日期
     */
    @ApiModelProperty(value = "公示证明日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "publicity_prove_date")
    @Excel(name = "公示证明日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityProveDate;

    /**
     * 公示结论
     */
    @ApiModelProperty(value = "公示结论")
    @Excel(name = "公示结论")
    @TableField(value = "publicity_conclusion")
    private String publicityConclusion;

    /**
     * 公示咨询人
     */
    @ApiModelProperty(value = "公示咨询人")
    @Excel(name = "公示咨询人")
    @TableField(value = "publicity_consultant")
    private String publicityConsultant;

    /**
     * 公示资讯联系人
     */
    @ApiModelProperty(value = "公示资讯联系人")
    @Excel(name = "公示资讯联系人")
    @TableField(value = "publicity_contact_name")
    private String publicityContactName;

    /**
     * 公示资讯联系电话
     */
    @ApiModelProperty(value = "公示资讯联系电话")
    @Excel(name = "公示资讯联系电话")
    @TableField(value = "publicity_contact_phone")
    private String publicityContactPhone;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    @TableField(value = "platform_tenant_id")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    @TableField(value = "revision")
    private Long revision;

    /**
     * 维修项目名称
     */
    @ApiModelProperty(value = "维修项目名称")
    @Excel(name = "维修项目名称")
    @TableField(value = "maintenance_project_name")
    private String maintenanceProjectName;

    /**
     * 公示状态
     */
    @ApiModelProperty(value = "公示状态")
    @Excel(name = "公示状态")
    @TableField(value = "publicity_state")
    private String publicityState;

    /**
     * 维修资金首页公示过滤标识 0-预算  1-决算
     */
    @TableField(exist = false)
    private String filterBS;

    /**
     * 维修项目Id
     */
    @TableField(exist = false)
    private Long maintenanceProjectId;

    @TableField(exist = false)
    private List<String> bizStateList;

}
