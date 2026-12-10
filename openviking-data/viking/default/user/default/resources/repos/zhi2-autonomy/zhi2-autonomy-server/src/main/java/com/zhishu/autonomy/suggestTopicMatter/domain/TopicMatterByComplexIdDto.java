package com.zhishu.autonomy.suggestTopicMatter.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 倡议议题查询对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议议题查询对象" , description = "")
public class TopicMatterByComplexIdDto {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    @NotNull(message = "议题id不能为空")
    private Long suggestTopicId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空")
    private Long complexId;

}
