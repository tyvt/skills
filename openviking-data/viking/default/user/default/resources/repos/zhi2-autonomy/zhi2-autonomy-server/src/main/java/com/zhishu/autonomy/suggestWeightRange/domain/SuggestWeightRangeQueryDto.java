package com.zhishu.autonomy.suggestWeightRange.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议权数范围查询对象
 *
 * @author zhishu
 * @date 2023-09-08
 */

@Data
@ApiModel(value = "倡议权数范围查询对象" , description = "")
public class SuggestWeightRangeQueryDto {

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;
    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    private String suggestResponseStatus;
    /**
     * 权利人证件号码(拼接)
     */
    @ApiModelProperty(value = "权利人证件号码(拼接)")
    private String obligeeIds;

}
