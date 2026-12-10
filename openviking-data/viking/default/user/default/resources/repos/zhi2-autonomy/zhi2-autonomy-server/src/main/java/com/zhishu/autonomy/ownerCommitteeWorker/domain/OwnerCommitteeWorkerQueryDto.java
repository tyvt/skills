package com.zhishu.autonomy.ownerCommitteeWorker.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.Set;

/**
 * 业委会工作人员查询对象
 *
 * @author zhishu
 * @date 2023-08-07
 */

@Data
@ApiModel(value = "业委会工作人员查询对象", description = "")
public class OwnerCommitteeWorkerQueryDto {

    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    private Long ownersCommitteeId;
    /**
     * 业主委员会名称
     */
    @ApiModelProperty(value = "业主委员会名称")
    private String ownersCommitteeName;
    /**
     * 业主委员会id
     */
    @ApiModelProperty(value = "业主委员会id")
    private Set<Long> ownersCommitteeIdList;

    /**
     * 业主委员会版本id
     */
    @ApiModelProperty(value = "业主委员会版本id")
    private Long CommitteeVersionId;
    /**
     * 项目小区
     */
    @ApiModelProperty(value = "项目小区")
    private Long complexId;
    /**
     * 项目小区名称
     */
    @ApiModelProperty(value = "项目小区名称")
    private String complexName;
    /**
     * 项目小区idList
     */
    @ApiModelProperty(value = "项目小区idList")
    private Set<Long> complexIdList;
    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    private String status;
    /**
     * 工作类型
     */
    @ApiModelProperty(value = "工作类型")
    private String jobType;
    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    private String job;
    /**
     * 任职日期
     */
    @ApiModelProperty(value = "任职日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date employmentDate;
    /**
     * 任职日期开始
     */
    @ApiModelProperty(value = "任职日期开始")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date beginTime;
    /**
     * 任职日期结束
     */
    @ApiModelProperty(value = "任职日期结束")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;
    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    private String name;
    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    private String sex;
    /**
     * 照片
     */
    @ApiModelProperty(value = "照片")
    private String photo;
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
     * 证件图
     */
    @ApiModelProperty(value = "证件图")
    private String idPhoto;
    /**
     * 手机号
     */
    @ApiModelProperty(value = "手机号")
    private String phone;
    /**
     * 住址
     */
    @ApiModelProperty(value = "住址")
    private String address;
    /**
     * 说明
     */
    @ApiModelProperty(value = "说明")
    private String description;
    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    private String politicalStatus;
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
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    private String bizState;
    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    private String approveState;
    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;
    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    private String recordUser;
    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    private Long deptId;
    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;
    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    private Long platformTenantId;

    /**
     * 行政编码
     */
    @ApiModelProperty(value = "行政编码")
    private String regionCode;

}
