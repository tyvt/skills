package com.zhishu.autonomy.suggest.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议对象" , description = "")
public class SuggestCancelDto {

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


    /**
     * 倡议撤销人
     */
    @ApiModelProperty(value = "倡议撤销人")
    private String revocationUser;

    /**
     * 倡议撤销原因
     */
    @ApiModelProperty(value = "倡议撤销原因")
    private String revocationReason;

    /**
     * 倡议撤销原因描述
     */
    @ApiModelProperty(value = "倡议撤销原因描述")
    private String revocationReasonDesc;

    /**
     * 倡议撤销时间
     */
    @ApiModelProperty(value = "倡议撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

}
