package com.zhishu.autonomy.suggestTopic.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议议题VO对象 t_suggest_topic
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题Vo对象" , description = "")
public class SuggestTopicAppVo {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;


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
     * 是否存在已经发起的响应
     *
     * 0 不存在已发起的倡议
     * 1 同小区有此分项的倡议正在响应中，提示“已经有业主发起了该倡议项，您可以响应该议题”，且可直接去响应，点击后进入此该倡议详情；
     * 2 半年内已有人倡议成功，提示”此项半年内已通过倡议，请选择其他项“，半年是从居委会审批通过后开始计算；
     * 3 当此时有人已发起倡议，但倡议未有审核结果，提示“当前有人正常申请该倡议，待产出倡议审核结果后再试”；
     * 4 若本人的进行中列表存在该分项审核失败或已撤回的倡议，提示“您进行中的列表中已存在该倡议，你可返回列表重新发起“
     */
    @ApiModelProperty(value = "是否存在已经发起的响应 0 否  1  2  3  4")
    @Excel(name = "是否存在已经发起的响应 ")
    private String isStart;

    @ApiModelProperty("是否由我发起倡议  1 我的倡议  0他人倡议 ")
    private String isIssueByMe;



}
