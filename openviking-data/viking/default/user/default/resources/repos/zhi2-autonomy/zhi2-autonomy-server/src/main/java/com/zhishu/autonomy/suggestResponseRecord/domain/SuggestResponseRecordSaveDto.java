package com.zhishu.autonomy.suggestResponseRecord.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import lombok.Data;

/**
 * 倡议响应记录对象
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Data
@ApiModel(value = "倡议响应记录对象" , description = "")
public class SuggestResponseRecordSaveDto {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    private Long id;

    /**
     * 倡议响应ID
     */
    @ApiModelProperty(value = "倡议响应ID")
    private Long suggestResponseId;

    /**
     * 倡议ID
     */
    @ApiModelProperty(value = "倡议ID")
    private Long suggestId;

    /**
     * 权利人ID
     */
    @ApiModelProperty(value = "权利人ID")
    private Long playerId;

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
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    private String signatureUrl;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

}
