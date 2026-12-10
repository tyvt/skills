package com.zhishu.autonomy.decisionOptionResponse.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 决项决策对象
 *
 * @author zhishu
 * @date 2022-06-27
 */
@Data
@TableName("t_decision_option_response")
public class DecisionOptionResponse extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 表决项打分ID
     */
    @ApiModelProperty(value = "表决项打分ID")
    @TableId(value = "decision_option_response_id", type = IdType.ASSIGN_ID)
    private Long decisionOptionResponseId;

    /**
     * 决策记录ID
     */
    @ApiModelProperty(value = "决策记录ID")
    @Excel(name = "决策记录ID")
    private Long decisionResponseId;

    /**
     * 表决项ID
     */
    @ApiModelProperty(value = "表决项ID")
    @Excel(name = "表决项ID")
    private Long decisionOptionId;

    /**
     * 表决项名称
     */
    @ApiModelProperty(value = "表决项名称")
    @Excel(name = "表决项名称")
    private String decisionOptionName;

    /**
     * 表决项总分
     */
    @ApiModelProperty(value = "表决项总分")
    @Excel(name = "表决项总分")
    private String score;

    /**
     * 打分分数
     */
    @ApiModelProperty(value = "打分分数")
    @Excel(name = "打分分数")
    private String goal;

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
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private String sort;

    /**
     * 签名
     */
    @TableField(exist = false)
    private String signature;

    @TableField(exist = false)
    private List<Long> decisionResponseIds;

    /**
     * 权利人名称
     */
    @TableField(exist = false)
    private String decisionPlayerName;
}
