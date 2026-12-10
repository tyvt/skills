package com.zhishu.autonomy.ownerCommitteeElectionRange.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class OwnerCommitteeElectionRangeDeleteDto {
    @ApiModelProperty("选举范围id")
    @NotEmpty(message = "要删除的范围不能为空")
    private List<Long> committeeElectionRangeIds;
}
