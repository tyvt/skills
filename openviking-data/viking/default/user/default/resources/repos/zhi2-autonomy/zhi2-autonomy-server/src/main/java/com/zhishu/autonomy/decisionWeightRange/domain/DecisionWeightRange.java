package com.zhishu.autonomy.decisionWeightRange.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 决策权数范围对象
 *
 * @author zhishu
 * @date 2022-06-28
 */
@Data
public class DecisionWeightRange extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 决策权数ID
     */
    @ApiModelProperty(value = "决策权数ID")
    private Long decisionWeightId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 关联决策记录ID
     */
    @ApiModelProperty(value = "关联决策记录ID")
    @Excel(name = "关联决策记录ID")
    private Long decisionResponseId;

    /**
     * 关联决策范围ID拼接
     */
    @ApiModelProperty(value = "关联决策范围ID拼接")
    @Excel(name = "关联决策范围ID拼接")
    private String decisionRangeIds;

    /**
     * 权利人拼接
     */
    @ApiModelProperty(value = "权利人拼接")
    @Excel(name = "权利人拼接")
    private String decisionPlayerNames;

    /**
     * 投票状态
     */
    @ApiModelProperty(value = "投票状态")
    @Excel(name = "投票状态")
    private String voteState;

    /**
     * 投票方式
     */
    @ApiModelProperty(value = "投票方式")
    @Excel(name = "投票方式")
    private String voteMethod;

    /**
     * 投票结果
     */
    @ApiModelProperty(value = "投票结果")
    @Excel(name = "投票结果")
    private String voteResult;

    /**
     * 投票来源
     */
    @ApiModelProperty(value = "投票来源")
    @Excel(name = "投票来源")
    private String voteSource;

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
    private Long revision;

    /**
     * 决策权数ID 数组
     */
    private List<Long> decisionWeightList;
}
