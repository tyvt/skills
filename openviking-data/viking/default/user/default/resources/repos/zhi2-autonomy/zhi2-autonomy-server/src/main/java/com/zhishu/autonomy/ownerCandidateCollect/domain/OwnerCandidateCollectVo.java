package com.zhishu.autonomy.ownerCandidateCollect.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业主候选人征集VO对象 t_owner_candidate_collect
 *
 * @author zhishu
 * @date 2023-11-21
 */

@Data
@ApiModel(value = "业主候选人征集Vo对象" , description = "")
public class OwnerCandidateCollectVo {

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
    * 主键
    */
    @ApiModelProperty(value = "主键")
    @Excel(name = "主键")
    private Long candidateCollectId;

    /**
     * 征集单号
     */
    @ApiModelProperty(value = "征集单号")
    @Excel(name = "征集单号")
    private String candidateCollectCode;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @Excel(name = "业务类型")
    private String businessType;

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
    * 小区Id
    */
    @ApiModelProperty(value = "小区Id")
    @Excel(name = "小区Id")
    private Long complexId;

    /**
    * 小区名称
    */
    @ApiModelProperty(value = "小区名称")
    @Excel(name = "小区名称")
    private String complexName;

    /**
    * 标题
    */
    @ApiModelProperty(value = "标题")
    @Excel(name = "标题")
    private String title;

    /**
    * 内容
    */
    @ApiModelProperty(value = "内容")
    @Excel(name = "内容")
    private String content;

    /**
     * 公告Id
     */
    @ApiModelProperty(value = "公告Id")
    @Excel(name = "公告Id")
    private Long msgId;

    /**
     * 开始日期
     */
    @ApiModelProperty(value = "开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /**
     * 结束日期
     */
    @ApiModelProperty(value = "结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期")
    private Date endDate;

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
    * 备案时间
    */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "备案时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
    * 备案人
    */
    @ApiModelProperty(value = "备案人")
    @Excel(name = "备案人")
    private String recordUser;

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
    * 版本号
    */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long reversion;

    /**
    * 外部主键-数据迁移使用
    */
    @ApiModelProperty(value = "外部主键-数据迁移使用")
    @Excel(name = "外部主键-数据迁移使用")
    private String externalId;

}
