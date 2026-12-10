package com.zhishu.autonomy.decisionResponse.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 决策记录对象
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Data
@TableName("t_decision_response")
public class DecisionResponse extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 决策记录ID
     */
    @ApiModelProperty(value = "决策记录ID")
    @TableId(value = "decision_response_id", type = IdType.ASSIGN_ID)
    private Long decisionResponseId;

    /**
     * 权利人ID
     */
    @ApiModelProperty(value = "权利人ID")
    @Excel(name = "权利人ID")
    private Long decisionPlayerId;
    /**
     * 权利人IDList
     */
    @ApiModelProperty(value = "权利人IDList")
    @Excel(name = "权利人IDList")
    @TableField(exist = false)
    private List<Long> decisionPlayerIdList;

    /**
     * 决策人
     */
    @ApiModelProperty(value = "决策人")
    @Excel(name = "决策人")
    private String decisionPlayerName;

    /**
     * 决策人证件号
     */
    @ApiModelProperty(value = "决策人证件号")
    @Excel(name = "决策人证件号")
    private String decisionPlayerIdNumber;

    /**
     * 决策人手机号
     */
    @ApiModelProperty(value = "决策人手机号")
    @Excel(name = "决策人手机号")
    private String decisionPlayerPhone;

    /**
     * 决策结果(决策选项拼接)
     */
    @ApiModelProperty(value = "决策结果(决策选项拼接)")
    @Excel(name = "决策结果(决策选项拼接)")
    private String decisionResult;

    /**
     * 决策时间
     */
    @ApiModelProperty(value = "决策时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionTime;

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
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    private Long decisionRangeId;

    /**
     * 选择的选项List
     */
    @TableField(exist = false)
    private List<DecisionOption> optionList;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 签名
     */
    private String signature;

    @TableField(exist = false)
    private String voteMethod;

    /**
     * 身份证集合的List
     */
    @TableField(exist = false)
    private List<String> idNumberList;


    /**
     * 证件类型
     */
    private String decisionPlayerIdType;

    /**
     * 人脸识别标识（0-失败 1-成功）
     */
    private String faceRecognition;

    /**
     * 决策范围ID 数组
     */
    @TableField(exist = false)
    private List<Long> decisionRangeIds;

    /**
     * 决策记录ID 数组
     */
    @TableField(exist = false)
    private List<Long> decisionResponseIds;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    @TableField(exist = false)
    private Long identityMethod;

    @ApiModelProperty(value = "认证使用的合同/产证等证书编号，identityMethod为1和2时必传")
    @TableField(exist = false)
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份，identityWay为3时必传")
    @TableField(exist = false)
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号，identityWay为3时必传")
    @TableField(exist = false)
    private String paperNumber;
}
