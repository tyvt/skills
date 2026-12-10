package com.zhishu.autonomy.api.decision.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.api.decisionRange.domain.DecisionRangeDto;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 业主决策对象
 */
@Data
public class DecisionSaveDto {

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    private String complexName;

    /**
     * 上版决策ID
     */
    @ApiModelProperty(value = "上版决策ID")
    private Long beforeDecisionId;

    /**
     * 关联业务类型
     * {@link com.zhishu.autonomy.api.decision.constant.RelBusinessTypeConstant}
     */
    @ApiModelProperty(value = "关联业务类型")
    private String relBusinessType;

    /**
     * 表决业务类型
     */
    @ApiModelProperty(value = "表决业务类型")
    @Excel(name = "表决业务类型")
    private String decisionBusinessType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    private Long relBusiness;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessName;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    @Excel(name = "关联业务编号")
    private String relBusinessCode;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    private String decisionTitle;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    private String decisionMatter;

    /**
     * 决策类型
     */
    @ApiModelProperty(value = "决策类型")
    private String decisionType;

    /**
     * 最少选择项数
     */
    @ApiModelProperty(value = "最少选择项数")
    @Excel(name = "最少选择项数")
    private Integer minOptionNum;

    /**
     * 最多选择项数
     */
    @ApiModelProperty(value = "最多选择项数")
    @Excel(name = "最多选择项数")
    private Integer mixOptionNum;

    /**
     * 计算规则
     */
    @ApiModelProperty(value = "计算规则")
    @Excel(name = "计算规则")
    private String computationRule;

    /**
     * 决策开始时间（日期）
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间（日期）
     */
    @ApiModelProperty(value = "决策结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;

    private String remark;
    private Long deptId;

    /**
     * 选举方式(0-分组 1-非分组)
     */
    @ApiModelProperty(value = "选举方式")
    private String decisionWay;

    @ApiModelProperty(value = "预算/决算需要传入")
    private List<Long> applyIds;

    @ApiModelProperty(value = "表决选项列表")
    private List<DecisionOptionDto> optionList;

    @ApiModelProperty(value = "选项分组列表")
    private List<DecisionGroupDto> groupList;

    @ApiModelProperty(value = "表决范围列表")
    private List<DecisionRangeDto> rangeList;
}
