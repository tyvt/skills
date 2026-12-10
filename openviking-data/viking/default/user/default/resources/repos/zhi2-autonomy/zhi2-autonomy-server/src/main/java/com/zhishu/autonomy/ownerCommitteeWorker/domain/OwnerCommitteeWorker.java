package com.zhishu.autonomy.ownerCommitteeWorker.domain;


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

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 业委会工作人员对象
 *
 * @author zhishu
 * @date 2023-08-07
 */

@TableName("t_owner_committee_worker")
@Data
@ApiModel(value = "业委会工作人员对象", description = "")
public class OwnerCommitteeWorker extends BaseApprovalDO {

    private static final long serialVersionUID = 1L;

    /**
     * 业委会工作人员ID
     */
    @ApiModelProperty(value = "业委会工作人员ID")
    @TableId(value = "committee_worker_id", type = IdType.ASSIGN_ID)
    private Long committeeWorkerId;

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    @TableField("committee_id")
    @Excel(name = "业主委员会id")
    @NotNull(message = "业主委员会id不能为空")
    private Long committeeId;

    /**
     * 项目小区
     */
    @ApiModelProperty(value = "项目小区")
    @TableField("complex_id")
    @Excel(name = "项目小区")
    private Long complexId;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    @TableField("status")
    @Excel(name = "状态")
    private String status;

    /**
     * 工作类型
     */
    @ApiModelProperty(value = "工作类型")
    @TableField("job_type")
    @Excel(name = "工作类型")
    private String jobType;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    @TableField("job")
    @Excel(name = "职务")
    private String job;

    /**
     * 任职日期
     */
    @ApiModelProperty(value = "任职日期")
    @TableField("employment_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "任职日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date employmentDate;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    @TableField("name")
    @Excel(name = "姓名")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @TableField("sex")
    @Excel(name = "性别")
    private String sex;

    /**
     * 照片
     */
    @ApiModelProperty(value = "照片")
    @TableField("photo")
    @Excel(name = "照片")
    private String photo;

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
     * 证件图
     */
    @ApiModelProperty(value = "证件图")
    @TableField("id_photo")
    @Excel(name = "证件图")
    private String idPhoto;

    /**
     * 手机号
     */
    @ApiModelProperty(value = "手机号")
    @TableField("phone")
    @Excel(name = "手机号")
    private String phone;

    /**
     * 住址
     */
    @ApiModelProperty(value = "住址")
    @TableField("address")
    @Excel(name = "住址")
    private String address;

    /**
     * 说明
     */
    @ApiModelProperty(value = "说明")
    @TableField("description")
    @Excel(name = "说明")
    private String description;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @TableField("political_status")
    @Excel(name = "政治面貌")
    private String politicalStatus;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @TableField("platform_tenant_id")
    @Excel(name = "租户号")
    private Long platformTenantId;


}
