package com.zhishu.autonomy.suggest.domain;

import cn.hutool.core.date.DateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 倡议查询对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议查询对象" , description = "")
public class SuggestQueryDto {
    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;


    /**
     * 倡议议题编号
     */
    @ApiModelProperty(value = "倡议议题编号")
    private Long suggestTopicId;
    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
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
     * 倡议发起人手机号
     */
    @ApiModelProperty(value = "倡议发起人手机号")
    private String initiatorPhone;
    /**
     * 倡议发起人所在房屋
     */
    @ApiModelProperty(value = "倡议发起人所在房屋")
    private String initiatorHouse;
    /**
     * 议题发起时间
     */
    @ApiModelProperty(value = "议题发起时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestTopicInitTime;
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
    @JsonFormat(pattern = "yyyy-MM-dd 00:00:00")
    private Date suggestStartDate;
    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd 23:59:59")
    private Date suggestEndDate;
    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    private String suggestTopicTitle;
    /**
     * 议题分项名称
     */
    @ApiModelProperty(value = "议题分项名称")
    private String suggestTopicName;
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
     * 签名地址
     */
    @ApiModelProperty(value = "签名地址")
    private String signatureUrl;
    /**
     * 总户数(房屋)
     */
    @ApiModelProperty(value = "总户数(房屋)")
    private Long suggestHouse;
    /**
     * 总权数
     */
    @ApiModelProperty(value = "总权数")
    private Long suggestWeight;
    /**
     * 总面积
     */
    @ApiModelProperty(value = "总面积")
    private BigDecimal suggestArea;
    /**
     * 响应总户数
     */
    @ApiModelProperty(value = "响应总户数")
    private Long responseHouse;
    /**
     * 响应总权数
     */
    @ApiModelProperty(value = "响应总权数")
    private Long responseWeight;
    /**
     * 响应总面积
     */
    @ApiModelProperty(value = "响应总面积")
    private BigDecimal responseArea;
    /**
     * 权数占比
     */
    @ApiModelProperty(value = "权数占比")
    private BigDecimal weightProportion;
    /**
     * 面积占比
     */
    @ApiModelProperty(value = "面积占比")
    private BigDecimal areaProportion;
    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;
    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    private String updateUser;
    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    private String bizState;
    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    private String approveState;
    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;
    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    private String recordUser;
    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    private Long deptId;
    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;
    /**
     * 租户号
     */
    @ApiModelProperty(value = "租户号")
    private Long platformTenantId;

    /**
     * 关键字
     */
    @ApiModelProperty(value = "关键字")
    private String keyWord;
    /**
     * 倡议ids
     */
    @ApiModelProperty(value = "倡议ids")
    private List<Long> suggestIds;


    public void setSuggestEndDate(Date suggestEndDate ){
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(suggestEndDate);
//        calendar.setTimeInMillis(calendar.getTimeInMillis()+ 86400000 - 1000);
        if(null != suggestEndDate ){
            DateTime dateTime = new DateTime();
            dateTime.setTime(suggestEndDate.getTime()+86400000 - 1000);
            this.suggestEndDate = dateTime;
        }

    }
}
