package com.zhishu.autonomy.suggestTopic.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.suggestTopicMatter.domain.SuggestTopicMatter;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 倡议议题VO对象 t_suggest_topic
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题Vo对象" , description = "")
public class SuggestTopicVo {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

    /**
     * 倡议议题编号
     */
    @ApiModelProperty(value = "倡议议题编号")
    @TableField("suggest_topic_no")
    @Excel(name = "倡议议题编号")
    private String suggestTopicNo;

    /**
     * 倡议议题
     */
    @ApiModelProperty(value = "倡议议题")
    @Excel(name = "倡议议题")
    private String suggestTopicTitle;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @Excel(name = "议题名称")
    private String suggestTopicName;

    /**
     * 议题父级id
     */
    @ApiModelProperty(value = "议题父级id")
    @Excel(name = "议题父级id")
    private Long suggestTopicParentId;

    /**
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    @Excel(name = "启用状态0：禁用,1：启用")
    private String isEnable;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @Excel(name = "租户号")
    private Long platformTenantId;

    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    @Excel(name = "单据状态")
    private String bizState;

    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    @Excel(name = "审批状态")
    private String approveState;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;

    /**
     * 创建人姓名
     */
    @ApiModelProperty(value = "创建人姓名")
    private String createUserName;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private List<SuggestTopicVo> childrenList;

    /**
     * 议题事项集合
     */
    @ApiModelProperty(value = "议题事项集合")
    private List<SuggestTopicMatter> matterList;

}
