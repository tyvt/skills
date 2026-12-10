package com.zhishu.autonomy.suggest.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class HasRespondInfo {

    /**
     * 倡议响应状态 (0.未响应 1.已响应 2.已撤销)
     */
    @ApiModelProperty(value = "倡议响应状态")
    private String suggestResponseStatus;

    /**
     * 响应时间
     */
    @ApiModelProperty(value = "响应时间")
    private Date responseTime;

}
