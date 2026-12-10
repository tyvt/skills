package com.zhishu.autonomy.ownerCommitteeWorker.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业委会工作人员VO对象
 *
 * @author zhishu
 * @date 2023-08-07
 */

@Data
@ApiModel(value = "业委会工作人员Vo对象", description = "")
public class OwnerCommitteeWorkerVo {

    /**
     * 业委会工作人员ID
     */
    @ApiModelProperty(value = "业委会工作人员ID")
    private Long committeeWorkerId;

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    @Excel(name = "业主委员会id")
    private Long committeeId;

    /**
     * 业主委员会名称
     */
    @ApiModelProperty(value = "业主委员会名称")
    @Excel(name = "业主委员会名称")
    private String ownersCommitteeName;

    /**
     * 项目小区
     */
    @ApiModelProperty(value = "项目小区")
    @Excel(name = "项目小区")
    private Long complexId;

    /**
     * 项目小区名称
     */
    @ApiModelProperty(value = "项目小区名称")
    @Excel(name = "项目小区名称")
    private String complexName;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    @Excel(name = "状态")
    private String status;

    /**
     * 工作类型
     */
    @ApiModelProperty(value = "工作类型")
    @Excel(name = "工作类型")
    private String jobType;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    @Excel(name = "职务")
    private String job;

    /**
     * 任职日期
     */
    @ApiModelProperty(value = "任职日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任职日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date employmentDate;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    @Excel(name = "姓名")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @Excel(name = "性别")
    private String sex;

    /**
     * 照片
     */
    @ApiModelProperty(value = "照片")
    @Excel(name = "照片")
    private String photo;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型")
    @Excel(name = "证件类型")
    private String idType;

    /**
     * 证件号码
     */
    @ApiModelProperty(value = "证件号码")
    @Excel(name = "证件号码")
    private String idNumber;

    /**
     * 证件图
     */
    @ApiModelProperty(value = "证件图")
    @Excel(name = "证件图")
    private String idPhoto;

    /**
     * 手机号
     */
    @ApiModelProperty(value = "手机号")
    @Excel(name = "手机号")
    private String phone;

    /**
     * 住址
     */
    @ApiModelProperty(value = "住址")
    @Excel(name = "住址")
    private String address;

    /**
     * 说明
     */
    @ApiModelProperty(value = "说明")
    @Excel(name = "说明")
    private String description;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicalStatus;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @Excel(name = "租户号")
    private Long platformTenantId;

    /**
     * 业主委员会版本ID
     */
    @ApiModelProperty(value = "业主委员会版本ID")
    private Long committeeVersionId;

}
