package com.zhishu.autonomy.ownerCommitteeMember.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

/**
 * @author zhishu
 * @date 2023-12-04 18:19
 */
@Builder
@Data
public class OwnerCommitteeMemberListResponseDto {
    @ApiModelProperty("小区名称")
    private String complexName;

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("证件类型")
    private String idType;

    @ApiModelProperty("证件号")
    private String idNumber;

    @ApiModelProperty("住址")
    private String address;

    @ApiModelProperty("联系电话")
    private String phone;
}
