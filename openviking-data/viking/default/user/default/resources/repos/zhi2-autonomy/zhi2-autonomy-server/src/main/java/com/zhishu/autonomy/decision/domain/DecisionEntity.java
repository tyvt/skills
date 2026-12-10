package com.zhishu.autonomy.decision.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 业主决策主对象 t_decision
 * 用于执行mybatis
 *
 * @author zhishu
 * @date 2024-07-22
 */

@TableName("t_decision")
@Data
@ApiModel(value = "业主决策主对象", description = "")
public class DecisionEntity extends BaseApprovalDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @TableId(value = "decision_id", type = IdType.ASSIGN_ID)
    private Long decisionId;

    /**
     * 上版决策ID
     */
    @ApiModelProperty(value = "上版决策ID")
    @TableField("before_decision_id")
    @Excel(name = "上版决策ID")
    private Long beforeDecisionId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    @TableField("decision_code")
    @Excel(name = "决策编号")
    private String decisionCode;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    @TableField("decision_title")
    @Excel(name = "决策主题")
    private String decisionTitle;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    @TableField("decision_matter")
    @Excel(name = "决策事项")
    private String decisionMatter;

    /**
     * 决策类型
     */
    @ApiModelProperty(value = "决策类型")
    @TableField("decision_type")
    @Excel(name = "决策类型")
    private String decisionType;

    /**
     * 决策类型
     */
    @ApiModelProperty(value = "决策类型")
    @TableField("decision_business_type")
    @Excel(name = "决策类型")
    private String decisionBusinessType;

    /**
     * 决策状态
     */
    @ApiModelProperty(value = "决策状态")
    @TableField("decision_state")
    @Excel(name = "决策状态")
    private String decisionState;

    /**
     * 决策开始时间
     */
    @ApiModelProperty(value = "决策开始时间")
    @TableField("decision_start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间
     */
    @ApiModelProperty(value = "决策结束时间")
    @TableField("decision_end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;

    /**
     * 表決方式
     */
    @ApiModelProperty(value = "表決方式")
    @TableField("decision_way")
    @Excel(name = "表決方式")
    private String decisionWay;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @TableField("complex_code")
    @Excel(name = "物业小区编号")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @TableField("rel_business_type")
    @Excel(name = "业务类型")
    private String relBusinessType;

    @TableField("rel_business_code")
    private String relBusinessCode;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @TableField("rel_business")
    @Excel(name = "关联业务ID")
    private Long relBusiness;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @TableField("rel_business_name")
    @Excel(name = "关联业务名称")
    private String relBusinessName;

    /**
     * 总选项数
     */
    @ApiModelProperty(value = "总选项数")
    @TableField("option_num")
    @Excel(name = "总选项数")
    private Long optionNum;

    /**
     * 最少选择项数
     */
    @ApiModelProperty(value = "最少选择项数")
    @TableField("min_option_num")
    @Excel(name = "最少选择项数")
    private Long minOptionNum;

    /**
     * 最多选择项数
     */
    @ApiModelProperty(value = "最多选择项数")
    @TableField("mix_option_num")
    @Excel(name = "最多选择项数")
    private Long mixOptionNum;

    /**
     * 计算规则
     */
    @ApiModelProperty(value = "计算规则")
    @TableField("computation_rule")
    @Excel(name = "计算规则")
    private String computationRule;

    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    @TableField("total_area")
    @Excel(name = "总面积")
    private BigDecimal totalArea;

    /**
     * 总户数
     */
    @ApiModelProperty(value = "总户数")
    @TableField("total_house")
    @Excel(name = "总户数")
    private Long totalHouse;

    /**
     * 总权数
     */
    @ApiModelProperty(value = "总权数")
    @TableField("total_weight")
    @Excel(name = "总权数")
    private Long totalWeight;

    /**
     * 参与权数
     */
    @ApiModelProperty(value = "参与权数")
    @TableField("participate_weight")
    @Excel(name = "参与权数")
    private Long participateWeight;

    /**
     * 参与面积
     */
    @ApiModelProperty(value = "参与面积")
    @TableField("participate_area")
    @Excel(name = "参与面积")
    private BigDecimal participateArea;

    /**
     * 参数权数占比
     */
    @ApiModelProperty(value = "参数权数占比")
    @TableField("participate_weight_ratio")
    @Excel(name = "参数权数占比")
    private BigDecimal participateWeightRatio;

    /**
     * 参与面积占比
     */
    @ApiModelProperty(value = "参与面积占比")
    @TableField("participate_area_ratio")
    @Excel(name = "参与面积占比")
    private BigDecimal participateAreaRatio;

    /**
     * 撤销人
     */
    @ApiModelProperty(value = "撤销人")
    @TableField("repeal_user")
    @Excel(name = "撤销人")
    private String repealUser;

    /**
     * 撤销说明
     */
    @ApiModelProperty(value = "撤销说明")
    @TableField("repeal_reason")
    @Excel(name = "撤销说明")
    private String repealReason;

    /**
     * 撤销时间
     */
    @ApiModelProperty(value = "撤销时间")
    @TableField("repeal_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "撤销时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date repealDate;

    /**
     * 延期人
     */
    @ApiModelProperty(value = "延期人")
    @TableField("postpone_user")
    @Excel(name = "延期人")
    private String postponeUser;

    /**
     * 延期说明
     */
    @ApiModelProperty(value = "延期说明")
    @TableField("postpone_reason")
    @Excel(name = "延期说明")
    private String postponeReason;

    /**
     * 延期时间
     */
    @ApiModelProperty(value = "延期时间")
    @TableField("postpone_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "延期时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date postponeDate;

    /**
     * 提前结束说明
     */
    @ApiModelProperty(value = "提前结束说明")
    @TableField("end_reason")
    @Excel(name = "提前结束说明")
    private String endReason;

    /**
     * 提前结束人
     */
    @ApiModelProperty(value = "提前结束人")
    @TableField("end_user")
    @Excel(name = "提前结束人")
    private String endUser;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @TableField("result")
    @Excel(name = "表决结果")
    private String result;

    /**
     * 表决结果维护人
     */
    @ApiModelProperty(value = "表决结果维护人")
    @TableField("result_user_name")
    @Excel(name = "表决结果维护人")
    private String resultUserName;

    /**
     * 表决结果维护时间
     */
    @ApiModelProperty(value = "表决结果维护时间")
    @TableField("result_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "表决结果维护时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date resultTime;

    /**
     * 表决结果维护说明
     */
    @ApiModelProperty(value = "表决结果维护说明")
    @TableField("result_explain")
    @Excel(name = "表决结果维护说明")
    private String resultExplain;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @TableField("publicity_id")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
     * 乐观锁
     */
    @ApiModelProperty(value = "乐观锁")
    @TableField("revision")
    @Excel(name = "乐观锁")
    private Long revision;

    /**
     * 外部主键
     */
    @ApiModelProperty(value = "外部主键")
    @TableField("external_id")
    @Excel(name = "外部主键")
    private String externalId;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    @TableField("remark")
    @Excel(name = "备注")
    private String remark;

    /**
     * 区域
     */
    @ApiModelProperty(value = "区域")
    @TableField("region")
    @Excel(name = "区域")
    private String region;


    //----------多议题表决扩展---------------、
    /**
     * 决策管理ID
     */
    @ApiModelProperty(value = "决策管理ID")
    @TableField("decision_manage_id")
    @Excel(name = "决策管理ID")
    private Long decisionManageId;

    @ApiModelProperty(value = "选项类型(0:单项选择 1:多项选择)")
    @TableField("option_type")
    private String optionType;

    @ApiModelProperty(value = "排序")
    @TableField("decision_sort")
    private Integer decisionSort;
}