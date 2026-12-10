package com.zhishu.autonomy.suggest.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议VO对象 t_suggest
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议Vo对象" , description = "")
public class SuggestRestartVo {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;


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
     * 父级议题名称
     */
    @ApiModelProperty(value = "父级议题名称")
    @Excel(name = "父级议题名称")
    private String suggestTopicParentName;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;


    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    @Excel(name = "附件地址" , readConverterExp = "多=个")
    private String fileUrl;

    /**
     * 倡议说明
     */
    @ApiModelProperty(value = "倡议说明")
    @Excel(name = "倡议说明")
    private String suggestDescription;

    /**
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    @Excel(name = "房屋ID")
    private Long houseId;
}
