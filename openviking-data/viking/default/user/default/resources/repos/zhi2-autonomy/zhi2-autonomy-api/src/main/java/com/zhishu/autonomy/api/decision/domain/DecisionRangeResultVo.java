package com.zhishu.autonomy.api.decision.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 表决范围--结果
 */
@Data
public class DecisionRangeResultVo {
    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    private Long decisionRangeId;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    private Long houseId;

    /**
     * 投票结果
     */
    @ApiModelProperty(value = "投票结果")
    private String voteResult;

    /**
     * 表决时间
     */
    @ApiModelProperty(value = "表决时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date voteTime;

    /**
     * 权利人拼接
     */
    @ApiModelProperty(value = "权利人拼接")
    private String obligee;
}
