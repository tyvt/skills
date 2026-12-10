package com.zhishu.autonomy.decisionResponse.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 决策记录导入对象
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Data
public class DecisionResponseImportVo {

    /**
     * 序号
     */
    @Excel(name = "序号")
    private String xh;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
     * 投票结果
     */
    @Excel(name = "投票结果")
    private String decisionResult;

    /**
     * 投票人
     */
    @Excel(name = "投票人")
    private String decisionPlayerName;

    /**
     * 证件号
     */
    @Excel(name = "证件号")
    private String decisionPlayerIdNumber;

    /**
     * 投票时间
     */
    @Excel(name = "投票时间")
    private Date decisionTime;
}
