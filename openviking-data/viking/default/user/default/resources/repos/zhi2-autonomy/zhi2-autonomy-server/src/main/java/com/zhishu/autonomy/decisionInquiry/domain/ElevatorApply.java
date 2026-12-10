package com.zhishu.autonomy.decisionInquiry.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 加装电梯申请记录对象 t_elevator_retrofit_apply
 *
 * @author zhishu
 * @date 2024-02-02
 */
@TableName("zhishu_property.t_elevator_apply")
@Data
@ApiModel(value = "加装电梯申请记录对象", description = "")
public class ElevatorApply extends BaseApprovalDO implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 加装电梯申请记录id
     */
    @ApiModelProperty(value = "加装电梯申请记录id")
    @TableId(value = "elevator_apply_id", type = IdType.ASSIGN_ID)
    private Long elevatorApplyId;

    /**
     * 加装电梯申请编号
     */
    @ApiModelProperty(value = "加装电梯申请编号")
    @TableField(value = "elevator_apply_no")
    private String elevatorApplyNo;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @TableField("decision_id")
    private Long decisionId;

    /**
     * 电梯普查主键id
     */
    @ApiModelProperty(value = "电梯普查主键id")
    @TableField("elevator_census_id")
    private Long elevatorCensusId;

    /**
     * 户数
     */
    @ApiModelProperty(value = "门牌号")
    @TableField("house_no")
    private String houseNo;


    /**
     * 房屋信息
     */
    @ApiModelProperty(value = "房屋信息")
    @TableField("house_information")
    private String houseInformation;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    @TableField("user_id")
    private Long userId;

    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名")
    @TableField("name")
    private String name;

    /**
     * 手机号
     */
    @ApiModelProperty(value = "手机号")
    @TableField("phone")
    private String phone;

    /**
     *  请求说明
     */
    @ApiModelProperty(value = "请求说明")
    @TableField("apply_description")
    private String applyDescription;

    /**
     *  申请进度情况 0-未申请 1-提出需求 2-受理未通过 3-受理通过 4- 意愿征询 5-未达成有效决议，6-项目报建 7-完成安装
     */
    @ApiModelProperty(value = "申请进度情况 0-未申请 1-提出需求 2-受理未通过 3-受理通过 4- 意愿征询 5-未达成有效决议，6-项目报建 7-完成安装")
    @TableField("apply_state")
    private String applyState;

    /**
     * 审批意见
     */
    @ApiModelProperty(value = "审批意见")
    @TableField("approve_message")
    private String approveMessage;

}
