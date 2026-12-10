package com.zhishu.autonomy.ownerCommitteeCandidate.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 更新业委会选举委员信息
 */
@Data
public class OwnerCommitteeCandidateSetAsMemberDto {
    @ApiModelProperty(value = "选举申请id")
    private Long committeeElectionId;

    @ApiModelProperty(value = "委员证件号")
    private List<String> idNumberList;
}
