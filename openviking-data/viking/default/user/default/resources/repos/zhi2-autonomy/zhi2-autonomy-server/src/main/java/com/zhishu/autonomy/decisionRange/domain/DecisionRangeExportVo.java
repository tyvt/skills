package com.zhishu.autonomy.decisionRange.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 决策户室范围导出对象（表决未结束时使用，不含表决结果列）
 *
 * @author zhishu
 */
@Data
public class DecisionRangeExportVo {

    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    @Excel(name = "决策范围ID", disable = true)
    private Long decisionRangeId;

    /**
     * 物业管理区域名称
     */
    @ApiModelProperty(value = "物业管理区域名称")
    @Excel(name = "物业管理区域名称")
    private String complexName;

    /**
     * 幢号（施工）
     */
    @ApiModelProperty(value = "幢号（施工）")
    @Excel(name = "楼幢号")
    private String constructionNo;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    @Excel(name = "单元名称")
    private String unitName;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "户室号")
    private String houseNo;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @Excel(name = "房屋用途", dictType = "purpose_type")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @Excel(name = "建筑面积（㎡）")
    private BigDecimal actualarea;

    /**
     * 投票状态
     */
    @ApiModelProperty(value = "投票状态")
    @Excel(name = "表决状态", dictType = "t_mf_voteState")
    private String voteState;

    /**
     * 投票方式
     */
    @ApiModelProperty(value = "投票方式")
    @Excel(name = "表决方式", dictType = "t_mf_voteSource")
    private String voteWay;
}