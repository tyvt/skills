package com.zhishu.autonomy.suggest.domain;

import com.zhishu.common.core.validate.group.Edit;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议对象" , description = "")
public class SuggestCloseDto {

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @NotNull(message = "倡议id不能为空" , groups = {Edit.class})
    private Long suggestId;


    /**
     * 倡议状态
     */
    @ApiModelProperty(value = "倡议状态")
    private String suggestStatus;



}
