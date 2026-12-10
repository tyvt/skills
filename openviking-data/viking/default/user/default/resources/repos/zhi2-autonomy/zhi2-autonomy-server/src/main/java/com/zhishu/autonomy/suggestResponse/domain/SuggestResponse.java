package com.zhishu.autonomy.suggestResponse.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.suggest.domain.Suggest;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
/**
 * 倡议响应对象 t_suggest_reponse
 *
 * @author zhishu
 * @date 2023-08-11
 */

@TableName("t_suggest_reponse")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "倡议响应对象" , description = "")
public class SuggestResponse extends BaseApprovalDO {

private static final long serialVersionUID=1L;

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    @TableId(value = "suggest_response_id" , type = IdType.ASSIGN_ID)
    private Long suggestResponseId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @TableField("suggest_id")
    @Excel(name = "倡议id")
    private Long suggestId;

    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @TableField("suggest_response_status")
    @Excel(name = "倡议响应状态")
    private String suggestResponseStatus;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    @Excel(name = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空" )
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
     * 响应人
     */
    @ApiModelProperty(value = "响应人")
    @TableField("responser_name")
    @Excel(name = "响应人")
    private String responserName;

    /**
     * 响应人证件类型
     */
    @ApiModelProperty(value = "响应人证件类型")
    @TableField("responser_id_type")
    @Excel(name = "响应人证件类型")
    private String responserIdType;

    /**
     * 响应人证件号码
     */
    @ApiModelProperty(value = "响应人证件号码")
    @TableField("responser_id_number")
    @Excel(name = "响应人证件号码")
    private String responserIdNumber;

    /**
     * 响应人手机号
     */
    @ApiModelProperty(value = "响应人手机号")
    @TableField("responser_phone")
    @Excel(name = "响应人手机号")
    private String responserPhone;

    /**
     * 响应人所在房屋
     */
    @ApiModelProperty(value = "响应人所在房屋")
    @TableField("responser_house")
    @Excel(name = "响应人所在房屋")
    private String responserHouse;

    /**
     * 响应时间
     */
    @ApiModelProperty(value = "响应时间")
    @TableField("reponse_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "响应时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reponseTime;

    /**
     * 响应撤销人
     */
    @ApiModelProperty(value = "响应撤销人")
    @TableField("revocation_user")
    @Excel(name = "响应撤销人")
    private String revocationUser;

    /**
     * 响应撤销原因
     */
    @ApiModelProperty(value = "响应撤销原因")
    @TableField("revocation_reason")
    @Excel(name = "响应撤销原因")
    private String revocationReason;

    /**
     * 响应撤销时间
     */
    @ApiModelProperty(value = "响应撤销时间")
    @TableField("revocation_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "响应撤销时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

    /**
     * 响应来源
     */
    @ApiModelProperty(value = "响应来源")
    @TableField("reponse_source")
    @Excel(name = "响应来源")
    private String reponseSource;

    /**
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    @TableField("signature_url")
    @Excel(name = "响应签名地址")
    private String signatureUrl;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @TableField("platform_tenant_id")
    @Excel(name = "租户号")
    private Long platformTenantId;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    @TableField("BUILDING_ID")
    private Long buildingId;

    /**
     * 楼幢编号
     */
    @ApiModelProperty(value = "楼幢编号")
    @TableField("BUILDING_NO")
    private String buildingNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    @TableField("UNIT_ID")
    private Long unitId;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    @TableField("UNIT_NAME")
    @Excel(name = "单元名称")
    private String unitName;

    /**
     * 单元编号
     */
    @ApiModelProperty(value = "单元编号")
    @TableField("UNIT_CODE")
    private String unitCode;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    @TableField("HOUSE_ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @TableField("HOUSE_NO")
    private String houseNo;

    /**
     * 户室编号
     */
    @ApiModelProperty(value = "户室编号")
    @TableField("HOUSE_CODE")
    private String houseCode;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @TableField("PURPOSE")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @TableField("POSITION")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @TableField("ACTUALAREA")
    private BigDecimal actualarea;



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


    public SuggestResponse(Suggest suggest) {
        this.suggestId = suggest.getSuggestId();
        this.complexId = suggest.getComplexId();
        this.complexCode = suggest.getComplexCode();
        this.complexName = suggest.getComplexName();
        this.responserName = suggest.getInitiatorName();
        this.responserIdType = suggest.getInitiatorIdType();
        this.responserIdNumber = suggest.getInitiatorIdNumber();
        this.responserPhone = suggest.getInitiatorPhone();
        //this.responserHouse = responserHouse;
        this.reponseTime = new Date();
        this.reponseSource = suggest.getSuggestSourceType();
        //this.signatureUrl = signatureUrl;
        this.buildingId = suggest.getBuildingId();
        this.buildingNo = suggest.getBuildingNo();
        this.unitId = suggest.getUnitId();
        this.unitName = suggest.getUnitName();
        this.unitCode = suggest.getUnitCode();
        this.houseId = suggest.getHouseId();
        this.houseNo = suggest.getHouseNo();
        this.houseCode = suggest.getHouseCode();
        this.purpose = suggest.getPurpose();
        this.position = suggest.getPosition();
        this.actualarea = suggest.getActualarea();
        this.verifyType = suggest.getVerifyType();
        this.verifyFileUrl = suggest.getVerifyFileUrl();
        this.paperCode = suggest.getPaperCode();
        this.paperYear = suggest.getPaperYear();
        this.paperNumber = suggest.getPaperNumber();
        this.identityMethod = suggest.getIdentityMethod();
    }
}
