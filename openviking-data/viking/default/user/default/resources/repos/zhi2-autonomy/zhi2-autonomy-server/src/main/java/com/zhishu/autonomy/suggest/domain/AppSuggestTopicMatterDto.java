package com.zhishu.autonomy.suggest.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议对象" , description = "")
public class AppSuggestTopicMatterDto {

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
     * 倡议议题事项ID
     */
    @ApiModelProperty(value = "倡议议题事项ID")
    private Long suggestTopicMatterId;

    /**
     * 倡议议题事项名称
     */
    @ApiModelProperty(value = "倡议议题事项名称")
    private String suggestTopicMatterName;

    /**
     * 倡议说明
     */
    @ApiModelProperty(value = "倡议说明")
    private String suggestDescription;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    private String fileUrl;

}
