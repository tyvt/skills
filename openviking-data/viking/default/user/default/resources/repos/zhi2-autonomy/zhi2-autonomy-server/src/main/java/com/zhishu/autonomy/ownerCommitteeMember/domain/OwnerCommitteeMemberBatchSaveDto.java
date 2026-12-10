package com.zhishu.autonomy.ownerCommitteeMember.domain;

import lombok.Data;

import java.util.List;

/**
 * 委员信息对象
 *
 * @author zs
 */
@Data
public class OwnerCommitteeMemberBatchSaveDto {
    List<OwnerCommitteeMember> ownerCommitteeMembers;
}
