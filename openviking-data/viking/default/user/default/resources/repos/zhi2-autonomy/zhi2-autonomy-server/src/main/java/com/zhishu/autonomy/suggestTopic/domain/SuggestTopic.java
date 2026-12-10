package com.zhishu.autonomy.suggestTopic.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
/**
 * 倡议议题对象 t_suggest_topic
 *
 * @author zhishu
 * @date 2023-08-11
 */

@TableName("t_suggest_topic")
@Data
@ApiModel(value = "倡议议题对象" , description = "")
public class SuggestTopic extends BaseApprovalDO {

private static final long serialVersionUID=1L;

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    @TableId(value = "suggest_topic_id" , type = IdType.ASSIGN_ID)
    private Long suggestTopicId;

    /**
     * 倡议议题
     */
    @ApiModelProperty(value = "倡议议题")
    @TableField("suggest_topic_title")
    @Excel(name = "倡议议题")
    private String suggestTopicTitle;

    /**
     * 倡议议题编号
     */
    @ApiModelProperty(value = "倡议议题编号")
    @TableField("suggest_topic_no")
    @Excel(name = "倡议议题编号")
    private String suggestTopicNo;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @TableField("suggest_topic_name")
    @Excel(name = "议题名称")
    private String suggestTopicName;

    /**
     * 议题父级id
     */
    @ApiModelProperty(value = "议题父级id")
    @TableField("suggest_topic_parent_id")
    @Excel(name = "议题父级id")
    private Long suggestTopicParentId;

    /**
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    @TableField("is_enable")
    @Excel(name = "启用状态0：禁用,1：启用")
    private String isEnable;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @TableField("platform_tenant_id")
    @Excel(name = "租户号")
    private Long platformTenantId;

}
