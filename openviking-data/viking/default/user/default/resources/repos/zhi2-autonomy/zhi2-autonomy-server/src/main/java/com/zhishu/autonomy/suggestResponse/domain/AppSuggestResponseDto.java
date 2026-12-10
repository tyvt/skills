package com.zhishu.autonomy.suggestResponse.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 倡议响应对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议响应对象" , description = "")
public class AppSuggestResponseDto {


    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @NotNull(message = "倡议id不能为空" )
    private Long suggestId;

    /**
     * 倡议响应状态 1.响应  2.撤销
     */
    @ApiModelProperty(value = "倡议响应状态 1.响应  2.撤销")
    @NotNull(message = "倡议响应状态不能为空")
    private String suggestResponseStatus;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空" )
    private Long complexId;


    /**
     * 响应撤销原因
     */
    @ApiModelProperty(value = "响应撤销原因")
    private String revocationReason;

}
