package com.zhishu.autonomy.suggestWeightRange.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议权数范围VO对象 t_suggest_weight_range
 *
 * @author zhishu
 * @date 2023-09-08
 */

@Data
@ApiModel(value = "倡议权数范围Vo对象", description = "")
public class SuggestWeightRangeVo {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * 倡议权数范围id
     */
    @ApiModelProperty(value = "倡议权数范围id")
    @Excel(name = "倡议权数范围id")
    private Long suggestWeightRangeId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @Excel(name = "倡议id")
    private Long suggestId;

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    @Excel(name = "倡议响应id")
    private Long suggestResponseId;

    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @Excel(name = "倡议响应状态")
    private String suggestResponseStatus;

    /**
     * 权利人证件号码(拼接)
     */
    @ApiModelProperty(value = "权利人证件号码(拼接)")
    @Excel(name = "权利人证件号码(拼接)")
    private String obligeeIds;

    /**
     * 乐观锁
     */
    @ApiModelProperty(value = "乐观锁")
    private Long revision;

}
