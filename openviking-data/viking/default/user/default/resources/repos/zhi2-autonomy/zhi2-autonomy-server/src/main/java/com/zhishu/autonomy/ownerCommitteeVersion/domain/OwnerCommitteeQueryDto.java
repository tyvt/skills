package com.zhishu.autonomy.ownerCommitteeVersion.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 业委/物管会信息查询对象
 *
 * @author zhishu
 * @date 2023-08-31
 */
@Data
@ApiModel(value = "业委/物管会信息查询对象", description = "")
public class OwnerCommitteeQueryDto {

    /**
     * 物业管理区域ID
     */
    @ApiModelProperty(value = "物业管理区域ID", required = true)
    @NotNull(message = "物业管理区域ID不能为空")
    private Long complexId;
}
