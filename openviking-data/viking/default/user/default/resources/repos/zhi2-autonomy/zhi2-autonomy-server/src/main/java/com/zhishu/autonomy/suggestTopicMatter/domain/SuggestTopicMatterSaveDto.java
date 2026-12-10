package com.zhishu.autonomy.suggestTopicMatter.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import lombok.Data;

/**
 * 倡议议题事项对象
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Data
@ApiModel(value = "倡议议题事项对象" , description = "")
public class SuggestTopicMatterSaveDto {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    private Long id;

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

}
