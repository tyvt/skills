package com.zhishu.autonomy.suggest.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;
/**
 * 倡议对象 t_suggest
 *
 * @author zhishu
 * @date 2023-08-11
 */

@TableName("t_suggest")
@Data
@ApiModel(value = "倡议对象" , description = "")
public class Suggest extends BaseApprovalDO {

private static final long serialVersionUID=1L;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @TableId(value = "suggest_id" , type = IdType.ASSIGN_ID)
    private Long suggestId;

    /**
     * 倡议No
     */
    @ApiModelProperty(value = "倡议No")
    @TableField("suggest_code")
    @Excel(name = "倡议No")
    private String suggestCode;

    /**
     * 倡议议题id
     */
    @ApiModelProperty(value = "倡议议题id")
    @TableField("suggest_topic_id")
    @Excel(name = "倡议议题id")
    @NotNull(message = "倡议议题id不能为空", groups = Insert.class)
    private Long suggestTopicId;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    @Excel(name = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空", groups = Insert.class)
    private Long complexId;

    /**
     * 物业小区编号
     */
    @ApiModelProperty(value = "物业小区编号")
    @TableField("complex_code")
    @Excel(name = "物业小区编号")
    @NotNull(message = "物业小区编号不能为空", groups = Insert.class)
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    @Excel(name = "物业小区名称")
    @NotNull(message = "物业小区名称不能为空", groups = Insert.class)
    private String complexName;

    /**
     * 倡议发起人
     */
    @ApiModelProperty(value = "倡议发起人")
    @TableField("initiator_name")
    @Excel(name = "倡议发起人")
    @NotNull(message = "倡议发起人不能为空", groups = Insert.class)
    private String initiatorName;

    /**
     * 倡议发起人证件类型
     */
    @ApiModelProperty(value = "倡议发起人证件类型")
    @TableField("initiator_id_type")
    @Excel(name = "倡议发起人证件类型")
    private String initiatorIdType;

    /**
     * 倡议发起人证件号码
     */
    @ApiModelProperty(value = "倡议发起人证件号码")
    @TableField("initiator_id_number")
    @Excel(name = "倡议发起人证件号码")
    private String initiatorIdNumber;

    /**
     * 倡议发起人手机号
     */
    @ApiModelProperty(value = "倡议发起人手机号")
    @TableField("initiator_phone")
    @Excel(name = "倡议发起人手机号")
    @NotNull(message = "倡议发起人手机号不能为空", groups = Insert.class)
    private String initiatorPhone;

    /**
     * 倡议发起人所在房屋
     */
    @ApiModelProperty(value = "倡议发起人所在房屋")
    @TableField("initiator_house")
    @Excel(name = "倡议发起人所在房屋")
   // @NotNull(message = "倡议发起人所在房屋不能为空", groups = Insert.class)
    private String initiatorHouse;


    /**
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    @TableField("house_id")
    @Excel(name = "房屋ID")
    private Long houseId;

    /**
     * 议题发起时间
     */
    @ApiModelProperty(value = "议题发起时间")
    @TableField("suggest_topic_init_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "议题发起时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestTopicInitTime;

    /**
     * 倡议状态
     */
    @ApiModelProperty(value = "倡议状态")
    @TableField("suggest_status")
    @Excel(name = "倡议状态")
    private String suggestStatus;

    /**
     * 倡议来源
     */
    @ApiModelProperty(value = "倡议来源")
    @TableField("suggest_source_type")
    @Excel(name = "倡议来源")
    @NotNull(message = "倡议来源不能为空", groups = Insert.class)
    private String suggestSourceType;

    /**
     * 倡议开始时间
     */
    @ApiModelProperty(value = "倡议开始时间")
    @TableField("suggest_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议开始时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @TableField("suggest_end_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议结束时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestEndDate;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @TableField("suggest_topic_title")
    @Excel(name = "议题名称")
    //@NotNull(message = "议题名称不能为空", groups = Insert.class)
    private String suggestTopicTitle;

    /**
     * 议题分项名称
     */
    @ApiModelProperty(value = "议题分项名称")
    @TableField("suggest_topic_name")
    @Excel(name = "议题分项名称")
   // @NotNull(message = "倡议说明不能为空", groups = Insert.class)
    private String suggestTopicName;

    /**
     * 倡议说明
     */
    @ApiModelProperty(value = "倡议说明")
    @TableField("suggest_description")
    @Excel(name = "倡议说明")
  //  @NotNull(message = "倡议说明不能为空", groups = Insert.class)
    private String suggestDescription;

    /**
     * 倡议撤销人
     */
    @ApiModelProperty(value = "倡议撤销人")
    @TableField("revocation_user")
    @Excel(name = "倡议撤销人")
    private String revocationUser;

    /**
     * 倡议撤销原因
     */
    @ApiModelProperty(value = "倡议撤销原因")
    @TableField("revocation_reason")
    @Excel(name = "倡议撤销原因")
    private String revocationReason;

    /**
     * 倡议撤销时间
     */
    @ApiModelProperty(value = "倡议撤销时间")
    @TableField("revocation_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议撤销时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    @TableField("file_url")
    @Excel(name = "附件地址" , readConverterExp = "多=个")
    private String fileUrl;

    /**
     * 签名地址
     */
    @ApiModelProperty(value = "签名地址")
    @TableField("signature_url")
    @Excel(name = "签名地址")
    private String signatureUrl;

    /**
     * 总户数(房屋)
     */
    @ApiModelProperty(value = "总户数(房屋)")
    @TableField("suggest_house")
    @Excel(name = "总户数(房屋)")
    private Long suggestHouse;

    /**
     * 总权数
     */
    @ApiModelProperty(value = "总权数")
    @TableField("suggest_weight")
    @Excel(name = "总权数")
    private Long suggestWeight;

    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    @TableField("suggest_area")
    @Excel(name = "总面积")
    private BigDecimal suggestArea;

    /**
     * 响应总户数
     */
    @ApiModelProperty(value = "响应总户数")
    @TableField("response_house")
    @Excel(name = "响应总户数")
    private Long responseHouse;

    /**
     * 响应总权数
     */
    @ApiModelProperty(value = "响应总权数")
    @TableField("response_weight")
    @Excel(name = "响应总权数")
    private Long responseWeight;

    /**
     * 响应总面积
     */
    @ApiModelProperty(value = "响应总面积")
    @TableField("response_area")
    @Excel(name = "响应总面积")
    private BigDecimal responseArea;

    /**
     * 权数占比
     */
    @ApiModelProperty(value = "权数占比")
    @TableField("weight_proportion")
    @Excel(name = "权数占比")
    private BigDecimal weightProportion;

    /**
     * 面积占比
     */
    @ApiModelProperty(value = "面积占比")
    @TableField("area_proportion")
    @Excel(name = "面积占比")
    private BigDecimal areaProportion;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    @TableField("platform_tenant_id")
    @Excel(name = "租户号")
    private Long platformTenantId;

    /**
     * 倡议议题事项ID
     */
    @ApiModelProperty(value = "倡议议题事项ID")
    @TableField("SUGGEST_TOPIC_MATTER_ID")
    @Excel(name = "倡议议题事项ID")
    private Long suggestTopicMatterId;

    /**
     * 倡议议题事项名称
     */
    @ApiModelProperty(value = "倡议议题事项名称")
    @TableField("SUGGEST_TOPIC_MATTER_NAME")
    @Excel(name = "倡议议题事项名称")
    private String suggestTopicMatterName;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @TableField("region_code")
    @Excel(name = "区域code")
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    @TableField("subdistrict_code")
    @Excel(name = "街道code")
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    @TableField("community_code")
    @Excel(name = "社区code")
    private String communityCode;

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
     * 倡议天数
     */
    @ApiModelProperty(value = "倡议天数")
    @TableField("suggest_day")
    private Integer suggestDay;

    /**
     * 认证附件（多个）
     */
    @ApiModelProperty(value = "认证附件（多个）")
    @TableField("VERIFY_FILE_URL")
    private String verifyFileUrl;

    @ApiModelProperty(value = "证件类型，1：业主合同认证，2：业主房屋所有权证认证，3：业主不动产权证认证")
    @TableField("IDENTITY_METHOD")
    private String identityMethod;

    @ApiModelProperty(value = "认证使用的合同/产证等证书编号")
    @TableField("PAPER_CODE")
    private String paperCode;

    @ApiModelProperty(value = "不动产权证书年份")
    @TableField("PAPER_YEAR")
    private String paperYear;

    @ApiModelProperty(value = "不动产权证书序号")
    @TableField("PAPER_NUMBER")
    private String paperNumber;
}
