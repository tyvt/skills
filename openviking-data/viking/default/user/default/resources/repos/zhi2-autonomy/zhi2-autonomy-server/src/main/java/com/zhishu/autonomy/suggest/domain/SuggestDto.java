package com.zhishu.autonomy.suggest.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议对象" , description = "")
public class SuggestDto {

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @NotNull(message = "倡议id不能为空" , groups = {Edit.class})
    private Long suggestId;

    /**
     * 倡议议题ID
     */
    @ApiModelProperty(value = "倡议议题ID")
    @NotNull(message = "倡议议题ID不能为空" , groups = {Insert.class, Edit.class})
    private Long suggestTopicId;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @NotBlank(message = "议题名称不能为空" , groups = {Insert.class, Edit.class})
    private String suggestTopicName;

    /**
     * 倡议议题事项ID
     */
    @ApiModelProperty(value = "倡议议题事项ID")
    @NotNull(message = "倡议议题事项ID不能为空" , groups = {Insert.class, Edit.class})
    private Long suggestTopicMatterId;

    /**
     * 倡议议题事项名称
     */
    @ApiModelProperty(value = "倡议议题事项名称")
    @NotBlank(message = "倡议议题事项名称不能为空" , groups = {Insert.class, Edit.class})
    private String suggestTopicMatterName;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空", groups = {Insert.class, Edit.class})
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
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @NotNull(message = "区域code不能为空", groups = {Insert.class, Edit.class})
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    @NotNull(message = "街道code不能为空", groups = {Insert.class, Edit.class})
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    @NotNull(message = "社区code不能为空", groups = {Insert.class, Edit.class})
    private String communityCode;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    @NotNull(message = "楼幢ID不能为空", groups = {Insert.class, Edit.class})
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
    @NotNull(message = "单元ID不能为空", groups = {Insert.class, Edit.class})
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
     * 房间ID
     */
    @ApiModelProperty(value = "房间ID")
    @NotNull(message = "房间ID不能为空", groups = {Insert.class, Edit.class})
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
     * 倡议发起人
     */
    @ApiModelProperty(value = "倡议发起人")
    @NotBlank(message = "倡议发起人不能为空", groups = {Insert.class, Edit.class})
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
     * 倡议发起人手机号
     */
    @ApiModelProperty(value = "倡议发起人手机号")
    @NotBlank(message = "倡议发起人手机号不能为空", groups = {Insert.class, Edit.class})
    private String initiatorPhone;

    /**
     * 倡议状态
     */
    @ApiModelProperty(value = "倡议状态")
    private String suggestStatus;

    /**
     * 倡议来源
     */
    @ApiModelProperty(value = "倡议来源")
    private String suggestSourceType;

    /**
     * 倡议开始时间
     */
    @ApiModelProperty(value = "倡议开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "倡议开始时间不能为空" , groups = {Insert.class, Edit.class})
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "倡议结束时间不能为空" , groups = {Insert.class, Edit.class})
    private Date suggestEndDate;

    /**
     * 倡议天数
     */
    @ApiModelProperty(value = "倡议天数")
    @NotNull(message = "倡议天数不能为空" , groups = {Insert.class, Edit.class})
    private Integer suggestDay;

    /**
     * 倡议说明
     */
    @ApiModelProperty(value = "倡议说明")
    private String suggestDescription;

    /**
     * 倡议撤销人
     */
    @ApiModelProperty(value = "倡议撤销人")
    private String revocationUser;

    /**
     * 倡议撤销原因
     */
    @ApiModelProperty(value = "倡议撤销原因")
    private String revocationReason;

    /**
     * 倡议撤销原因描述
     */
    @ApiModelProperty(value = "倡议撤销原因描述")
    private String revocationReasonDesc;

    /**
     * 倡议撤销时间
     */
    @ApiModelProperty(value = "倡议撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    private String fileUrl;

    /**
     * 认证附件（多个）
     */
    @ApiModelProperty(value = "认证附件（多个）")
    private String verifyFileUrl;


    /**
     * 核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）
     */
    @ApiModelProperty(value = "核验类型（0: 自动核验-证件号 1: 自动核验-产权证号  2:人工核验）")
    @NotBlank(message = "核验类型不能为空", groups = {Insert.class, Edit.class})
    private String verifyType;


    @ApiModelProperty(value = "认证使用的合同/产证等证书编号")
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份")
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号")
    private String paperNumber;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    private String identityMethod;

}
