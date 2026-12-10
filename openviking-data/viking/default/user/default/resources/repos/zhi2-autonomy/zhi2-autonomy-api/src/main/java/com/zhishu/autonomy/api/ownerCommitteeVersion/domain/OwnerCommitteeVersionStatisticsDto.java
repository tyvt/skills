package com.zhishu.autonomy.api.ownerCommitteeVersion.domain;

import lombok.Data;

@Data
public class OwnerCommitteeVersionStatisticsDto {
    private String regionName; //区域名称

    private int ownerCommitteeNum; //业委会数量

    private int propertyCommitteeNum; //物管会数量

    private int ownerCommitteeMemberNum; //业委会成员数量

    private int propertyCommitteeMemberNum; //物管会成员数量

    private int decideNum; //决定数量

    private int ownerCommitteeDecideNum; //业委会表决数量

    private int otherDecideNum; //其他表决数量
}
