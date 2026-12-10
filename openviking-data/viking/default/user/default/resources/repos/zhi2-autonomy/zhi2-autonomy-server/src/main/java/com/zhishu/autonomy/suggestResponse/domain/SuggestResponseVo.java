package com.zhishu.autonomy.suggestResponse.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.utils.CommonUtils;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 倡议响应VO对象 t_suggest_reponse
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议响应Vo对象" , description = "")
public class SuggestResponseVo {

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    private Long suggestResponseId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @Excel(name = "倡议id")
    private Long suggestId;

    /**
     * 议题分项名称
     */
    @ApiModelProperty(value = "议题分项名称")
    private String suggestTopicName;

    /**
     * 倡议开始时间
     */
    @ApiModelProperty(value = "倡议开始时间")
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    private Date suggestEndDate;


    /**
     * 倡议发起人所在房屋
     */
    @ApiModelProperty(value = "倡议发起人所在房屋")
    private String initiatorHouse;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    private String fileUrl;



    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @Excel(name = "倡议响应状态")
    private String suggestResponseStatus;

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
     * 响应人所在房屋
     */
    @ApiModelProperty(value = "响应人所在房屋")
    @Excel(name = "响应人所在房屋")
    private String responserHouse;

    /**
     * 响应时间
     */
    @ApiModelProperty(value = "响应时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "响应时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reponseTime;

    /**
     * 响应撤销人
     */
    @ApiModelProperty(value = "响应撤销人")
    @Excel(name = "响应撤销人")
    private String revocationUser;

    /**
     * 响应撤销原因
     */
    @ApiModelProperty(value = "响应撤销原因")
    @Excel(name = "响应撤销原因")
    private String revocationReason;

    /**
     * 响应撤销时间
     */
    @ApiModelProperty(value = "响应撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "响应撤销时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

    /**
     * 响应来源
     */
    @ApiModelProperty(value = "响应来源")
    @Excel(name = "响应来源")
    private String reponseSource;

    /**
     * 响应签名地址
     */
    @ApiModelProperty(value = "响应签名地址")
    @Excel(name = "响应签名地址")
    private String signatureUrl;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @Excel(name = "租户号")
    private Long platformTenantId;

    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    @Excel(name = "单据状态")
    private String bizState;

    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    @Excel(name = "审批状态")
    private String approveState;

    public String getResponserName() {
        responserName = CommonUtils.getName(responserName);
        return responserName;
    }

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

}
