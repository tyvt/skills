package com.zhishu.autonomy.decisionResult.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 决策结果对象
 *
 * @author zhishu
 * @date 2022-07-04
 */
@Data
public class DecisionResult extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 结果主键
     */
    @ApiModelProperty(value = "结果主键")
    private Long decisionResultId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 表决截止日期
     */
    @ApiModelProperty(value = "表决截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "表决截止日期", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    @Excel(name = "楼幢ID")
    private Long buildingId;

    /**
     * 已送达未表决数
     */
    @ApiModelProperty(value = "已送达未表决数")
    @Excel(name = "已送达未表决数")
    private Long deliveredNotvoteNum;

    /**
     * 已送达未表决面积
     */
    @ApiModelProperty(value = "已送达未表决面积")
    @Excel(name = "已送达未表决面积")
    private BigDecimal deliveredNotvoteArea;

    /**
     * 线上投票数
     */
    @ApiModelProperty(value = "线上投票数")
    @Excel(name = "线上投票数")
    private Long onlineNum;

    /**
     * 线下投票数
     */
    @ApiModelProperty(value = "线下投票数")
    @Excel(name = "线下投票数")
    private Long offlineNum;

    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    @Excel(name = "总面积")
    private BigDecimal totalAreaAll;

    /**
     * 涉及总户数
     */
    @ApiModelProperty(value = "涉及总户数")
    @Excel(name = "涉及总户数")
    private Long totalHouse;

    /**
     * 涉及总面积
     */
    @ApiModelProperty(value = "涉及总面积")
    @Excel(name = "涉及总面积")
    private BigDecimal totalArea;

    /**
     * 实际总票数
     */
    @ApiModelProperty(value = "实际总票数")
    @Excel(name = "实际总票数")
    private Long actualTotalVote;

    /**
     * 同意票数
     */
    @ApiModelProperty(value = "同意票数")
    @Excel(name = "同意票数")
    private Long agreeNum;

    /**
     * 同意面积
     */
    @ApiModelProperty(value = "同意面积")
    @Excel(name = "同意面积")
    private BigDecimal agreeArea;

    /**
     * 不同意票数
     */
    @ApiModelProperty(value = "不同意票数")
    @Excel(name = "不同意票数")
    private Long disagreeNum;

    /**
     * 不同意面积
     */
    @ApiModelProperty(value = "不同意面积")
    @Excel(name = "不同意面积")
    private BigDecimal disagreeArea;

    /**
     * 弃权票数
     */
    @ApiModelProperty(value = "弃权票数")
    @Excel(name = "弃权票数")
    private Long waiverNum;

    /**
     * 弃权面积
     */
    @ApiModelProperty(value = "弃权面积")
    @Excel(name = "弃权面积")
    private BigDecimal waiverArea;

    /**
     * 未投票票数
     */
    @ApiModelProperty(value = "未投票票数")
    @Excel(name = "未投票票数")
    private Long notvoteNum;

    /**
     * 未投票面积
     */
    @ApiModelProperty(value = "未投票面积")
    @Excel(name = "未投票面积")
    private BigDecimal notvoteArea;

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
     * 未投票户数
     */
    @ApiModelProperty(value = "未投票户数")
    private Integer notVoteHouseNum;

    /**
     * 已投票户数
     */
    @ApiModelProperty(value = "已投票户数")
    private Integer voteHouseNum;

    /**
     * 已送达未投票户数
     */
    @ApiModelProperty(value = "已送达未投票户数")
    private Integer deliveredNotvoteHouseNum;

    /**
     * 权数：实际总权数V2
     */
    @ApiModelProperty(value = "实际总权数V2")
    private Long totalWeightV2;

    /**
     * 权数：投票权数V2
     */
    @ApiModelProperty(value = "投票权数V2")
    @TableField(exist = false)
    private Long voteWeightV2;

    /**
     * 权数：未投票权数V2
     */
    @ApiModelProperty(value = "未投票权数V2")
    private Long notvoteWeightV2;

    /**
     * 权数：同意票数V2
     */
    @ApiModelProperty(value = "同意权数V2")
    private Long agreeWeightV2;

    /**
     * 权数：不同意权数
     */
    @ApiModelProperty(value = "不同意权数V2")
    private Long disagreeWeightV2;

    /**
     * 权数：弃权权数
     */
    @ApiModelProperty(value = "弃权权数V2")
    private Long waiverWeightV2;
}
