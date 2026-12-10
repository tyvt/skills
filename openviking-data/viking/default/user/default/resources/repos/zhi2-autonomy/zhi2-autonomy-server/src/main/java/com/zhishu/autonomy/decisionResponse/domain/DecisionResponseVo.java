package com.zhishu.autonomy.decisionResponse.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.common.desensitize.annotation.IDCardDesensitize;
import com.zhishu.common.desensitize.annotation.PhoneDesensitize;
import com.zhishu.common.desensitize.annotation.RealNameDesensitize;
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
public class DecisionResponseVo {
    private static final long serialVersionUID = 1L;

    /**
     * 决策记录ID
     */
    @ApiModelProperty(value = "决策记录ID")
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
    private List<Long> decisionPlayerIdList;

    /**
     * 决策人
     */
    @ApiModelProperty(value = "决策人")
    @Excel(name = "决策人")
    @RealNameDesensitize
    private String decisionPlayerName;

    /**
     * 决策人证件号
     */
    @ApiModelProperty(value = "决策人证件号")
    @Excel(name = "决策人证件号")
    @IDCardDesensitize
    private String decisionPlayerIdNumber;

    /**
     * 决策人手机号
     */
    @ApiModelProperty(value = "决策人手机号")
    @Excel(name = "决策人手机号")
    @PhoneDesensitize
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
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    private Long decisionRangeId;

    /**
     * 选择的选项List
     */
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

    private String voteMethod;

    /**
     * 身份证集合的List
     */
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
    private List<Long> decisionRangeIds;

    /**
     * 决策记录ID 数组
     */
    private List<Long> decisionResponseIds;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
