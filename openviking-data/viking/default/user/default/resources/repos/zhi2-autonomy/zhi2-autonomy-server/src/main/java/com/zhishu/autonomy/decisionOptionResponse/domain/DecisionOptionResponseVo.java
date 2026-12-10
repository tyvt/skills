package com.zhishu.autonomy.decisionOptionResponse.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.common.desensitize.annotation.RealNameDesensitize;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 决项决策对象
 *
 * @author zhishu
 * @date 2022-06-27
 */
@Data
public class DecisionOptionResponseVo {

    private static final long serialVersionUID = 1L;

    /**
     * 表决项打分ID
     */
    @ApiModelProperty(value = "表决项打分ID")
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
     * 排序
     */
    private String sort;

    /**
     * 签名
     */
    private String signature;

    /**
     * 权利人名称
     */
    @ApiModelProperty(value = "权利人名称")
    @RealNameDesensitize
    private String decisionPlayerName;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

}
