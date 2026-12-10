package com.zhishu.autonomy.suggestResponseRecord.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import lombok.Data;

/**
 * 倡议响应记录列表对象 t_suggest_reponse_record
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Data
@ApiModel(value = "倡议响应记录列表对象" , description = "")
public class SuggestResponseRecordListDto {

    /**
     * 权限ID
     */
    @ApiModelProperty(value = "权限ID")
    @Excel(name = "权限ID")
    private Long deptId;

    /**
     * 倡议响应ID
     */
    @ApiModelProperty(value = "倡议响应ID")
    @Excel(name = "倡议响应ID")
    private Long suggestResponseId;

    /**
     * 倡议ID
     */
    @ApiModelProperty(value = "倡议ID")
    @Excel(name = "倡议ID")
    private Long suggestId;

    /**
     * 权利人ID
     */
    @ApiModelProperty(value = "权利人ID")
    @Excel(name = "权利人ID")
    private Long playerId;

    /**
     * 响应人
     */
    @ApiModelProperty(value = "响应人")
    @Excel(name = "响应人")
    private String responserName;

    /**
     * 响应人证件类型
     */
    @ApiModelProperty(value = "响应人证件类型")
    @Excel(name = "响应人证件类型")
    private String responserIdType;

    /**
     * 响应人证件号码
     */
    @ApiModelProperty(value = "响应人证件号码")
    @Excel(name = "响应人证件号码")
    private String responserIdNumber;

    /**
     * 响应人手机号
     */
    @ApiModelProperty(value = "响应人手机号")
    @Excel(name = "响应人手机号")
    private String responserPhone;

    /**
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    @Excel(name = "响应签名地址")
    private String signatureUrl;

    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    @Excel(name = "审批状态")
    private String approveState;

    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    @Excel(name = "单据状态")
    private String bizState;

    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    @Excel(name = "逻辑状态")
    private String theState;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    @Excel(name = "创建人")
    private String createUser;

    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    @Excel(name = "更新人")
    private String updateUser;

    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    @Excel(name = "备案人")
    private String recordUser;

    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "备案时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

}
