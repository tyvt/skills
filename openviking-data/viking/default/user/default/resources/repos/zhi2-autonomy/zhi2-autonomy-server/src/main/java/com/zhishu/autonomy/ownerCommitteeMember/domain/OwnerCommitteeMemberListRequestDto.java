package com.zhishu.autonomy.ownerCommitteeMember.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zhishu
 * @date 2023-12-04 11:18
 */
@Data
public class OwnerCommitteeMemberListRequestDto {
    @ApiModelProperty("小区名称")
    private String complexName="";
}
