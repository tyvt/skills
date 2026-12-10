package com.zhishu.autonomy.regulationChange.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 规则/规约查询对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "规则/规约查询对象" , description = "")
public class FinishedRegulationQueryDto {

    /**
     * 规约类型（1:管理规约,2:议事规则,3:工作规则)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 关键字
     */
    @ApiModelProperty(value = "关键字")
    private String keyWord;

}
