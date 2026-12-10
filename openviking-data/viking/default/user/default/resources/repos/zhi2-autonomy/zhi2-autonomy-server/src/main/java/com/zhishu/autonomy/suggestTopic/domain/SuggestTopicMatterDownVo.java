package com.zhishu.autonomy.suggestTopic.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(value = "倡议议题事项列表对象" , description = "")
public class SuggestTopicMatterDownVo {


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
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    @Excel(name = "启用状态0：禁用,1：启用")
    private String isEnable;


}
