package com.zhishu.autonomy.suggestTopic.domain;

import com.zhishu.autonomy.suggestTopicMatter.domain.SuggestTopicMatter;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 倡议议题对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题对象" , description = "")
public class SuggestTopicDto {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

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
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    private String isEnable;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    private Long platformTenantId;


    /**
     * 倡议议题列表
     */
    @ApiModelProperty(value = "倡议议题列表")
    private List<SuggestTopicMatter> matterList;


}
