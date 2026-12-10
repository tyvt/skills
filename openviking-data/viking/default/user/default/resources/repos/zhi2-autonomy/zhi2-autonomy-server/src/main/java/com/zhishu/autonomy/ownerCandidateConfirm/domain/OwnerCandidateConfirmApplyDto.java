package com.zhishu.autonomy.ownerCandidateConfirm.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 业主候选人征集确认对象
 *
 * @author zhishu
 * @date 2023-11-21
 */

@Data
@ApiModel(value = "业主候选人征集确认对象" , description = "")
public class OwnerCandidateConfirmApplyDto {
    /**
    * 主键
    */
    @ApiModelProperty(value = "确认单Id")
    private Long candidateConfirmId;

    /**
    * 征集候选人Id列表
    */
    @ApiModelProperty(value = "征集候选人Id列表")
    private List<Long> candidateApplyIds;

}
