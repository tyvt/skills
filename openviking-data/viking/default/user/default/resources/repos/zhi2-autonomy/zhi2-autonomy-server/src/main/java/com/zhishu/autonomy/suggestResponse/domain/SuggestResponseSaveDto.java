package com.zhishu.autonomy.suggestResponse.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 倡议响应对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "倡议响应对象" , description = "")
public class SuggestResponseSaveDto {

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    @NotNull(message = "倡议响应id不能为空", groups = {Edit.class})
    private Long suggestResponseId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @NotNull(message = "倡议响应id不能为空", groups = {Insert.class, Edit.class})
    private Long suggestId;


    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空" , groups = {Insert.class, Edit.class})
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
    @NotNull(message = "响应人不能为空" , groups = {Insert.class, Edit.class})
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
    @NotNull(message = "响应人手机号不能为空" , groups = {Insert.class, Edit.class})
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
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    @NotNull(message = "楼幢ID不能为空" , groups = {Insert.class, Edit.class})
    private Long buildingId;

    /**
     * 楼幢编号
     */
    @ApiModelProperty(value = "楼幢编号")
    private String buildingNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    @NotNull(message = "单元ID不能为空" , groups = {Insert.class, Edit.class})
    private Long unitId;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    private String unitName;

    /**
     * 单元编号
     */
    @ApiModelProperty(value = "单元编号")
    private String unitCode;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    @NotNull(message = "户室ID不能为空" , groups = {Insert.class, Edit.class})
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    private String houseNo;

    /**
     * 户室编号
     */
    @ApiModelProperty(value = "户室编号")
    private String houseCode;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    private BigDecimal actualarea;

    /**
     * 核验类型（0自动核验 1.人工审核）
     */
    @ApiModelProperty(value = "核验类型（0自动核验 1.人工审核）")
    @NotNull(message = "核验类型不能为空", groups = {Insert.class, Edit.class})
    private String verifyType;

    /**
     * 附件地址
     */
    @ApiModelProperty(value = "附件地址")
    private String verifyFileUrl;

    @ApiModelProperty(value = "认证使用的合同/产证等证书编号")
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份")
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号")
    private String paperNumber;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    private String identityMethod;

}
