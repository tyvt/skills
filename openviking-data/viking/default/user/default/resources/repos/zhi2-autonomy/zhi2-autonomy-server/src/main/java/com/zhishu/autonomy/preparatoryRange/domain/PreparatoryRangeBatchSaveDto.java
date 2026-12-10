package com.zhishu.autonomy.preparatoryRange.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;


/**
 * 筹建范围;
 * @author : zhishu
 * @date : 2025-1-15
 */
@Data
@ApiModel(value = "筹建范围批量新增",description = "")
public class PreparatoryRangeBatchSaveDto {

    /** 主键id */
    @ApiModelProperty(name = "主键id",notes = "")
    @NotNull(message = "筹建申请id不能为空")
    private Long preparatoryApplyId;

    /** 户室ids */
    @ApiModelProperty(name = "户室ids",notes = "")
    private List<Long> houseIds;

}