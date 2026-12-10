package com.zhishu.autonomy.ownerCommitteeElection.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 业委会选举申请对象
 *
 * @author zhishu
 * @date 2022-07-21
 */
@Data
@TableName("T_OWNER_COMMITTEE_ELECTION")
public class OwnerCommitteeElection extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long committeeElectionId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    @Excel(name = "决策编号")
    private String committeeElectionCode;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @Excel(name = "筹建申请Id")
    private Long preparatoryApplyId;

    /**
     * 筹建申请code
     */
    @ApiModelProperty(value = "筹建申请code")
    @Excel(name = "筹建申请code")
    private String preparatoryApplyCode;

    /**
     * 征集确认ID
     */
    @ApiModelProperty(value = "征集确认ID")
    private Long candidateConfirmId;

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
     * 行政区域
     */
    @ApiModelProperty(value = "行政区域")
    @Excel(name = "行政区域")
    private String region;


    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @Excel(name = "业务类型")
    private String businessType;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    private Long relBusinessId;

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
    private Long optionNum;

    /**
     * 最少选举委员数
     */
    @ApiModelProperty(value = "最少选举委员数")
    @Excel(name = "最少选举委员数")
    private Long minOptionNum;

    /**
     * 最多选举委员数
     */
    @ApiModelProperty(value = "最多选举委员数")
    @Excel(name = "最多选举委员数")
    private Long mixOptionNum;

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
     * 决策开始时间
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间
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
    private Long participateArea;

    /**
     * 参数权数占比
     */
    @ApiModelProperty(value = "参数权数占比")
    @Excel(name = "参数权数占比")
    private Long participateWeightRatio;

    /**
     * 参与面积占比
     */
    @ApiModelProperty(value = "参与面积占比")
    @Excel(name = "参与面积占比")
    private Long participateAreaRatio;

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
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @Excel(name = "表决结果")
    private String decisionResult;

    /**
     * 选举方式(0-分组 1-非分组)
     */
    @ApiModelProperty(value = "选举方式")
    @Excel(name = "选举方式")
    private String decisionWay;

    private String houseNo;

    private List<Long> buildingIds;

    private List<Long> houseIds;

    private Long decisionId;

    private String filterTime;
    private String keyWord;

}
