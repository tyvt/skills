package com.zhishu.autonomy.suggestTopicMatter.domain;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.zhishu.mybatis.domain.BaseApprovalDO;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;

import lombok.Data;

/**
 * 倡议议题事项对象 t_suggest_topic_matter
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Data
@TableName("t_suggest_topic_matter")
@ApiModel(value = "倡议议题事项对象" , description = "")
public class SuggestTopicMatter extends BaseApprovalDO {

    private static final long serialVersionUID=1L;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    @TableId(value = "id" , type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 议题ID
     */
    @ApiModelProperty(value = "议题ID")
    @TableField("suggest_topic_id")
    private Long suggestTopicId;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @TableField("suggest_topic_name")
    private String suggestTopicName;

    /**
     * 议题事项名称
     */
    @ApiModelProperty(value = "议题事项名称")
    @TableField("suggest_topic_matter_name")
    private String suggestTopicMatterName;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    @TableField("serial")
    private String serial;

}
