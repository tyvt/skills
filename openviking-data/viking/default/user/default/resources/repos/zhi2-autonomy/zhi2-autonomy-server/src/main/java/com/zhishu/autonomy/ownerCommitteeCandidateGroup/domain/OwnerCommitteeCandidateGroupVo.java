package com.zhishu.autonomy.ownerCommitteeCandidateGroup.domain;

import com.zhishu.autonomy.ownerCommitteeCandidate.domain.OwnerCommitteeCandidateVo;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 候选业主分组对象
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Data
public class OwnerCommitteeCandidateGroupVo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 选线分组ID
     */
    @ApiModelProperty(value = "选线分组ID")
    private Long committeeCandidateGroupId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long committeeElectionId;

    /**
     * 选择项数
     */
    @ApiModelProperty(value = "选择项数")
    @Excel(name = "选择项数")
    private Long committeeCandidateNum;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long version;

    /**
     * 选项List
     */
    private List<OwnerCommitteeCandidateVo> ownerCommitteeCandidateList;

    /**
     * 总选项数
     */
    private Long totalCommitteeCandidateNum;

    /**
     * 选线分组名称
     */
    @ApiModelProperty(value = "选线分组名称")
    private String committeeCandidateGroupName;

}
