package com.zhishu.autonomy.suggestTopicMatter.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(value = "倡议议题事项Vo对象" , description = "")
public class SuggestTopicMatterAppVo {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    private Long id;

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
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

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;



}
