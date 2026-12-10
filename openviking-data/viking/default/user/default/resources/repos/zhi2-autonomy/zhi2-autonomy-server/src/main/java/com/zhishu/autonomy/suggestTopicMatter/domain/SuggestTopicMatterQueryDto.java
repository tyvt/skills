package com.zhishu.autonomy.suggestTopicMatter.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.common.core.validate.group.Insert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 倡议议题事项查询对象
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Data
@ApiModel(value = "倡议议题事项查询对象" , description = "")
public class SuggestTopicMatterQueryDto{

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * 权限ID
     */
    @ApiModelProperty(value = "权限ID")
    private Long deptId;

    /**
     * 议题ID
     */
    @ApiModelProperty(value = "议题ID")
    private Long suggestTopicId;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    private String suggestTopicName;

    /**
     * 议题事项名称
     */
    @ApiModelProperty(value = "议题事项名称")
    private String suggestTopicMatterName;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private String serial;

    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    private String approveState;

    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    private String bizState;

    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;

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
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    private String recordUser;

    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    private Date recordTime;


    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

}
