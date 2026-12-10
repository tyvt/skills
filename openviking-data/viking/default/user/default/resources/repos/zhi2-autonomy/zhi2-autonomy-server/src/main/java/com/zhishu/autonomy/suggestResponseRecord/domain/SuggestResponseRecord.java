package com.zhishu.autonomy.suggestResponseRecord.domain;


import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.autonomy.suggestResponse.domain.SuggestResponse;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import lombok.Data;

/**
 * 倡议响应记录对象 t_suggest_reponse_record
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("t_suggest_reponse_record")
@ApiModel(value = "倡议响应记录对象" , description = "")
public class SuggestResponseRecord extends BaseApprovalDO {

    private static final long serialVersionUID=1L;

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    @TableId(value = "id" , type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 倡议响应ID
     */
    @ApiModelProperty(value = "倡议响应ID")
    @TableField("suggest_response_id")
    private Long suggestResponseId;

    /**
     * 倡议ID
     */
    @ApiModelProperty(value = "倡议ID")
    @TableField("suggest_id")
    private Long suggestId;

    /**
     * 权利人ID
     */
    @ApiModelProperty(value = "权利人ID")
    @TableField("player_id")
    private Long playerId;

    /**
     * 响应人
     */
    @ApiModelProperty(value = "响应人")
    @TableField("responser_name")
    private String responserName;

    /**
     * 响应人证件类型
     */
    @ApiModelProperty(value = "响应人证件类型")
    @TableField("responser_id_type")
    private String responserIdType;

    /**
     * 响应人证件号码
     */
    @ApiModelProperty(value = "响应人证件号码")
    @TableField("responser_id_number")
    private String responserIdNumber;

    /**
     * 响应人手机号
     */
    @ApiModelProperty(value = "响应人手机号")
    @TableField("responser_phone")
    private String responserPhone;

    /**
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    @TableField("signature_url")
    private String signatureUrl;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @TableField("suggest_response_status")
    private String suggestResponseStatus;

    /**
     * 核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）
     */
    @ApiModelProperty(value = "核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）")
    @TableField("VERIFY_TYPE")
    private String verifyType;

    /**
     * 认证附件（多个）
     */
    @ApiModelProperty(value = "认证附件（多个）")
    @TableField("VERIFY_FILE_URL")
    private String verifyFileUrl;

    /**
     * 响应来源
     */
    @ApiModelProperty(value = "响应来源")
    @TableField("reponse_source")
    @Excel(name = "响应来源")
    private String reponseSource;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    private Long complexId;

    @ApiModelProperty(value = "认证使用的合同/产证等证书编号")
    @TableField("PAPER_CODE")
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份")
    @TableField("PAPER_YEAR")
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号")
    @TableField("PAPER_NUMBER")
    private String paperNumber;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    @TableField("IDENTITY_METHOD")
    private String identityMethod;


    public SuggestResponseRecord(Suggest suggest, SuggestResponse suggestResponse) {
        this.suggestResponseId = suggestResponse.getSuggestResponseId();
        this.suggestId = suggestResponse.getSuggestId();
        //this.playerId = playerId;
        this.responserName = suggest.getInitiatorName();
        this.responserIdType = suggest.getInitiatorIdType();
        this.responserIdNumber = suggest.getInitiatorIdNumber();
        this.responserPhone = suggest.getInitiatorPhone();
        this.suggestResponseStatus = suggestResponse.getSuggestResponseStatus();
        this.verifyType = suggestResponse.getVerifyType();
        this.verifyFileUrl = suggestResponse.getVerifyFileUrl();
        this.reponseSource = suggestResponse.getReponseSource();
        this.complexId = suggest.getComplexId();
    }
}
