package com.zhishu.autonomy.suggest.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 倡议议题查询对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题查询对象" , description = "")
public class AppSuggestQueryDto {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
     * 倡议议题
     */
    @ApiModelProperty(value = "倡议议题")
    private String suggestTopicTitle;
    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    private String suggestTopicName;
    /**
     * 议题父级id
     */
    @ApiModelProperty(value = "议题父级id")
    private Long suggestTopicParentId;

    /**
     * 倡议发起人证件号码
     */
    @ApiModelProperty(value = "倡议发起人证件号码")
    @Excel(name = "倡议发起人证件号码")
    private String initiatorIdNumber;
    /**
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    private String isEnable;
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
     * 倡议状态标识 传 progressing 代表进行中 ，不传代表已结束
     */
    @ApiModelProperty(value = "倡议状态标识  传 progressing 代表进行中 ，不传代表已结束")
    @Excel(name = "倡议状态标识")
    private String suggestStatusFlag;

    /**
     * 倡议标识 (0.我的倡议 1.我的响应)
     */
    @ApiModelProperty(value = "倡议标识")
    @Excel(name = "倡议标识")
    private String suggestFlag;


}
