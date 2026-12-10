package com.zhishu.autonomy.api.decision.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 业主决策主表对象
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Data
public class DecisionVo {

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 上版决策ID
     */
    @ApiModelProperty(value = "上版决策ID")
    @Excel(name = "上版决策ID")
    private Long beforeDecisionId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    @Excel(name = "决策编号")
    private String decisionCode;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 关联业务类型
     */
    @ApiModelProperty(value = "关联业务类型")
    @Excel(name = "关联业务类型")
    private String relBusinessType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    private Long relBusiness;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @Excel(name = "关联业务名称")
    private String relBusinessName;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    @Excel(name = "决策主题")
    private String decisionTitle;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    @Excel(name = "决策事项")
    private String decisionMatter;

    /**
     * 决策类型
     */
    @ApiModelProperty(value = "决策类型")
    @Excel(name = "决策类型")
    private String decisionType;

    /**
     * 总选项数
     */
    @ApiModelProperty(value = "总选项数")
    @Excel(name = "总选项数")
    private Integer optionNum;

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
     * 决策状态
     */
    @ApiModelProperty(value = "决策状态")
    @Excel(name = "决策状态")
    private String decisionState;

    /**
     * 决策开始时间（日期）
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间（日期）
     */
    @ApiModelProperty(value = "决策结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;

    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    @Excel(name = "总面积")
    private BigDecimal totalArea;

    /**
     * 总户数
     */
    @ApiModelProperty(value = "总户数")
    @Excel(name = "总户数")
    private Long totalHouse;

    /**
     * 总权数
     */
    @ApiModelProperty(value = "总权数")
    @Excel(name = "总权数")
    private Long totalWeight;

    /**
     * 参与权数
     */
    @ApiModelProperty(value = "参与权数")
    @Excel(name = "参与权数")
    private Long participateWeight;

    /**
     * 参与面积
     */
    @ApiModelProperty(value = "参与面积")
    @Excel(name = "参与面积")
    private BigDecimal participateArea;

    /**
     * 参数权数占比
     */
    @ApiModelProperty(value = "参数权数占比")
    @Excel(name = "参数权数占比")
    private BigDecimal participateWeightRatio;

    /**
     * 参与面积占比
     */
    @ApiModelProperty(value = "参与面积占比")
    @Excel(name = "参与面积占比")
    private BigDecimal participateAreaRatio;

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
     * 撤销人
     */
    @ApiModelProperty(value = "撤销人")
    @Excel(name = "撤销人")
    private String repealUser;


    /**
     * 撤销时间
     */
    @ApiModelProperty(value = "撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "撤销时间")
    private Date repealDate;

    /**
     * 撤销说明
     */
    @ApiModelProperty(value = "撤销说明")
    @Excel(name = "撤销说明")
    private String repealReason;

    /**
     * 延期人
     */
    @ApiModelProperty(value = "延期人")
    @Excel(name = "延期人")
    private String postponeUser;

    /**
     * 延期时间
     */
    @ApiModelProperty(value = "延期时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "延期时间")
    private Date postponeDate;

    /**
     * 延期说明
     */
    @ApiModelProperty(value = "延期说明")
    @Excel(name = "延期说明")
    private String postponeReason;

    /**
     * 提前结束说明
     */
    @ApiModelProperty(value = "提前结束说明")
    @Excel(name = "提前结束说明")
    private String endReason;

    /**
     * 提前结束人
     */
    @ApiModelProperty(value = "提前结束人")
    @Excel(name = "提前结束人")
    private String endUser;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @Excel(name = "表决结果")
    private String result;

    /**
     * 表决结果维护人
     */
    @ApiModelProperty(value = "表决结果维护人")
    @Excel(name = "表决结果维护人")
    private String resultUserName;

    /**
     * 表决结果维护时间
     */
    @ApiModelProperty(value = "表决结果维护时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "表决结果维护时间")
    private Date resultTime;

    /**
     * 表决结果维护说明
     */
    @ApiModelProperty(value = "表决结果维护说明")
    @Excel(name = "表决结果维护说明")
    private String resultExplain;

    /**
     * 涉及总金额
     */
    private BigDecimal totalAmount;

    /**
     * 选举方式(0-分组 1-非分组)
     */
    @ApiModelProperty(value = "选举方式")
    @Excel(name = "选举方式")
    private String decisionWay;

    /**
     * 选举须知
     */
    private String voteMsg;

    /**
     * 按钮显示（0-不显示 1-显示）
     */
    private String buttonShow;

    private String filtrWord;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    private Long publicityId;

    /**
     * 维修资金首页表决过滤标识 0-预算  1-决算
     */
    private String filterBS;
    private String bizState;
    private String approveState;

    @ApiModelProperty(value = "决策范围ID")
    private Long decisionRangeId;

    /**
     * 筛选已完成未完成列表（0-未参与 1-已参与 2-已完成）
     */
    private String filterChar;

    @ApiModelProperty(value = "关联业务编号")
    @Excel(name = "关联业务编号")
    private String relBusinessCode;


    /**
     * 维修项目ID
     */
    private Long maintenanceProjectId;

    /**
     * 表决类型
     */
    private List<String> businessTypeList;

    /**
     * 表决状态
     */
    private List<String> decisionStateList;

    /**
     * 表决结果
     */
    private List<String> decisionResultList;
}
