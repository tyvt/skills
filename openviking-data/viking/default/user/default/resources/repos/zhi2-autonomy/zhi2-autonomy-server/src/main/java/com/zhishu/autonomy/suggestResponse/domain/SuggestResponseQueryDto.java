package com.zhishu.autonomy.suggestResponse.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 倡议响应查询对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议响应查询对象" , description = "")
public class SuggestResponseQueryDto {
    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    private Long suggestResponseId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;
    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    private String suggestResponseStatus;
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
     * 响应人
     */
    @ApiModelProperty(value = "响应人")
    private String responserName;
    /**
     * 响应人证件类型
     */
    @ApiModelProperty(value = "响应人证件类型")
    private String responserIdType;
    /**
     * 响应人证件号码
     */
    @ApiModelProperty(value = "响应人证件号码")
    private String responserIdNumber;
    /**
     * 响应人手机号
     */
    @ApiModelProperty(value = "响应人手机号")
    private String responserPhone;
    /**
     * 响应人所在房屋
     */
    @ApiModelProperty(value = "响应人所在房屋")
    private String responserHouse;
    /**
     * 响应时间
     */
    @ApiModelProperty(value = "响应时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reponseTime;
    /**
     * 响应撤销人
     */
    @ApiModelProperty(value = "响应撤销人")
    private String revocationUser;
    /**
     * 响应撤销原因
     */
    @ApiModelProperty(value = "响应撤销原因")
    private String revocationReason;
    /**
     * 响应撤销时间
     */
    @ApiModelProperty(value = "响应撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;
    /**
     * 响应来源
     */
    @ApiModelProperty(value = "响应来源")
    private String reponseSource;
    /**
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    private String signatureUrl;
    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;
    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    private String updateUser;
    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    private String bizState;
    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    private String approveState;
    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;
    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    private String recordUser;
    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    private Long deptId;
    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;
    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    private Long platformTenantId;

}
