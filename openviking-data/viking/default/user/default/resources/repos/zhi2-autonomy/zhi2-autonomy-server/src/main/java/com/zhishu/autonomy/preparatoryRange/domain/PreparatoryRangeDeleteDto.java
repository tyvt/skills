package com.zhishu.autonomy.preparatoryRange.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;


/**
 * 筹建范围;
 * @author : zhishu
 * @date : 2025-1-15
 */
@Data
@ApiModel(value = "筹建范围",description = "")
public class PreparatoryRangeDeleteDto {

    /** 主键ids */
    @ApiModelProperty(name = "主键ids",notes = "")
    private List<Long> preparatoryRangeIds;

}