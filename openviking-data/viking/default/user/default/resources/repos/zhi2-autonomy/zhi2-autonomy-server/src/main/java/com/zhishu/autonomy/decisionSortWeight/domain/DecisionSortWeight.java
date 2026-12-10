package com.zhishu.autonomy.decisionSortWeight.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 排序权重对象
 *
 * @author zhishu
 * @date 2022-08-25
 */
@Data
public class DecisionSortWeight extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 排序权重ID
     */
    @ApiModelProperty(value = "排序权重ID")
    private Long decisionSortWeightId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 表决项id
     */
    @ApiModelProperty(value = "表决项id")
    @Excel(name = "表决项id")
    private Long decisionOptionId;

    /**
     * 表决项名称
     */
    @ApiModelProperty(value = "表决项名称")
    @Excel(name = "表决项名称")
    private String decisionOptionName;

    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    @Excel(name = "排序")
    private Integer sort;

    /**
     * 分值
     */
    @ApiModelProperty(value = "分值")
    @Excel(name = "分值")
    private Integer score;

    /**
     * 选择分值票数
     */
    @ApiModelProperty(value = "选择分值票数")
    @Excel(name = "选择分值票数")
    private Long scoreNum;

    /**
     * 选择分值票数
     */
    @ApiModelProperty(value = "选择分值票数")
    @Excel(name = "选择分值票数")
    private Long scoreNumV2;

    /**
     * 选择分值面积
     */
    @ApiModelProperty(value = "选择分值面积")
    @Excel(name = "选择分值面积")
    private BigDecimal scoreArea;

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

}
