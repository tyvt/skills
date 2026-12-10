package com.zhishu.autonomy.suggest.domain;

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
 * 倡议列表对象 t_suggest
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议列表对象" , description = "")
public class SuggestListVo {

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
     * 倡议议题编号
     */
    @ApiModelProperty(value = "倡议议题编号")
    @Excel(name = "倡议议题编号")
    private Long suggestTopicId;

    /**
     * 倡议No
     */
    @ApiModelProperty(value = "倡议No")
    @Excel(name = "倡议No")
    private String suggestCode;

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
     * 倡议发起人
     */
    @ApiModelProperty(value = "倡议发起人")
    @Excel(name = "倡议发起人")
    private String initiatorName;

    /**
     * 倡议发起人证件类型
     */
    @ApiModelProperty(value = "倡议发起人证件类型")
    @Excel(name = "倡议发起人证件类型")
    private String initiatorIdType;

    /**
     * 倡议发起人证件号码
     */
    @ApiModelProperty(value = "倡议发起人证件号码")
    @Excel(name = "倡议发起人证件号码")
    private String initiatorIdNumber;

    /**
     * 倡议发起人手机号
     */
    @ApiModelProperty(value = "倡议发起人手机号")
    @Excel(name = "倡议发起人手机号")
    private String initiatorPhone;

    /**
     * 倡议发起人所在房屋
     */
    @ApiModelProperty(value = "倡议发起人所在房屋")
    @Excel(name = "倡议发起人所在房屋")
    private String initiatorHouse;

    /**
     * 议题发起时间
     */
    @ApiModelProperty(value = "议题发起时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "议题发起时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestTopicInitTime;

    /**
     * 倡议状态
     */
    @ApiModelProperty(value = "倡议状态")
    @Excel(name = "倡议状态")
    private String suggestStatus;

    /**
     * 倡议来源
     */
    @ApiModelProperty(value = "倡议来源")
    @Excel(name = "倡议来源")
    private String suggestSourceType;

    /**
     * 倡议开始时间
     */
    @ApiModelProperty(value = "倡议开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议开始时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议结束时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date suggestEndDate;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @Excel(name = "议题名称")
    private String suggestTopicTitle;

    /**
     * 议题分项名称
     */
    @ApiModelProperty(value = "议题分项名称")
    @Excel(name = "议题分项名称")
    private String suggestTopicName;

    /**
     * 倡议说明
     */
    @ApiModelProperty(value = "倡议说明")
    @Excel(name = "倡议说明")
    private String suggestDescription;

    /**
     * 倡议撤销人
     */
    @ApiModelProperty(value = "倡议撤销人")
    @Excel(name = "倡议撤销人")
    private String revocationUser;

    /**
     * 倡议撤销原因
     */
    @ApiModelProperty(value = "倡议撤销原因")
    @Excel(name = "倡议撤销原因")
    private String revocationReason;

    /**
     * 倡议撤销时间
     */
    @ApiModelProperty(value = "倡议撤销时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "倡议撤销时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date revocationTime;

    /**
     * 附件地址（多个）
     */
    @ApiModelProperty(value = "附件地址（多个）")
    @Excel(name = "附件地址" , readConverterExp = "多=个")
    private String fileUrl;

    /**
     * 签名地址
     */
    @ApiModelProperty(value = "签名地址")
    @Excel(name = "签名地址")
    private String signatureUrl;

    /**
     * 总户数(房屋)
     */
    @ApiModelProperty(value = "总户数(房屋)")
    @Excel(name = "总户数(房屋)")
    private Long suggestHouse;

    /**
     * 总权数
     */
    @ApiModelProperty(value = "总权数")
    @Excel(name = "总权数")
    private Long suggestWeight;

    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    @Excel(name = "总面积")
    private BigDecimal suggestArea;

    /**
     * 响应总户数
     */
    @ApiModelProperty(value = "响应总户数")
    @Excel(name = "响应总户数")
    private Long responseHouse;

    /**
     * 响应总权数
     */
    @ApiModelProperty(value = "响应总权数")
    @Excel(name = "响应总权数")
    private Long responseWeight;

    /**
     * 响应总面积
     */
    @ApiModelProperty(value = "响应总面积")
    @Excel(name = "响应总面积")
    private BigDecimal responseArea;

    /**
     * 权数占比
     */
    @ApiModelProperty(value = "权数占比")
    @Excel(name = "权数占比")
    private BigDecimal weightProportion;

    /**
     * 面积占比
     */
    @ApiModelProperty(value = "面积占比")
    @Excel(name = "面积占比")
    private BigDecimal areaProportion;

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

    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "备案时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    @Excel(name = "备案人")
    private String recordUser;

    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    @Excel(name = "权限id")
    private Long deptId;

    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    @Excel(name = "逻辑状态")
    private String theState;

    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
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

}
