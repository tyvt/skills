package com.zhishu.autonomy.suggest.domain;

import com.zhishu.autonomy.suggestResponse.domain.SuggestResponseSaveDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "倡议对象" , description = "")
public class SuggestResponseIsOwnerDto {

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
     * 房间ID
     */
    @ApiModelProperty(value = "房间ID")
    private Long houseId;

    /**
     * 倡议发起人
     */
    @ApiModelProperty(value = "倡议发起人")
    private String initiatorName;

    /**
     * 倡议发起人证件类型
     */
    @ApiModelProperty(value = "倡议发起人证件类型")
    private String initiatorIdType;

    /**
     * 倡议发起人证件号码
     */
    @ApiModelProperty(value = "倡议发起人证件号码")
    private String initiatorIdNumber;

    /**
     * 认证附件（多个）
     */
    @ApiModelProperty(value = "认证附件（多个）")
    private String verifyFileUrl;


    /**
     * 核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）
     */
    @ApiModelProperty(value = "核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）")
    private String verifyType;

    @ApiModelProperty(value = "认证使用的合同/产证等证书编号")
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份")
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号")
    private String paperNumber;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    private String identityMethod;


    public SuggestResponseIsOwnerDto(SuggestResponseSaveDto suggestReponseDto) {
        this.complexId = suggestReponseDto.getComplexId();
        this.houseId = suggestReponseDto.getHouseId();
        this.initiatorName = suggestReponseDto.getResponserName();
        this.initiatorIdType = suggestReponseDto.getResponserIdType();
        this.initiatorIdNumber = suggestReponseDto.getResponserIdNumber();
        this.verifyFileUrl = suggestReponseDto.getVerifyFileUrl();
        this.verifyType = suggestReponseDto.getVerifyType();
        this.paperCode = suggestReponseDto.getPaperCode();
        this.paperYear = suggestReponseDto.getPaperYear();
        this.paperNumber = suggestReponseDto.getPaperNumber();
        this.identityMethod = suggestReponseDto.getIdentityMethod();
    }
}
