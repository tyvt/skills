package com.zhishu.autonomy.suggest.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 倡议VO对象 t_suggest
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议Vo对象" , description = "")
public class SuggestAppVo {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    private Long suggestResponseId;

    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @Excel(name = "倡议响应状态")
    private String suggestResponseStatus;

    /**
     * 倡议议题编号
     */
    @ApiModelProperty(value = "倡议议题编号")
    @TableField("suggest_topic_no")
    @Excel(name = "倡议议题编号")
    private String suggestTopicNo;

    /**
     * 倡议议题
     */
    @ApiModelProperty(value = "倡议议题")
    @Excel(name = "倡议议题")
    private String suggestTopicTitle;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @Excel(name = "议题名称")
    private String suggestTopicName;

    /**
     * 议题父级id
     */
    @ApiModelProperty(value = "议题父级id")
    @Excel(name = "议题父级id")
    private Long suggestTopicParentId;

    /**
     * 启用状态0：禁用,1：启用
     */
    @ApiModelProperty(value = "启用状态0：禁用,1：启用")
    @Excel(name = "启用状态0：禁用,1：启用")
    private String isEnable;


    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    private Long suggestId;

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
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    @Excel(name = "房屋ID")
    private Long houseId;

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
    private String suggestSourceType;

    /**
     * 倡议开始时间
     */
    @ApiModelProperty(value = "倡议开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestEndDate;

    /**
     * 倡议审核结束的最大时间
     */
    @ApiModelProperty(value = "倡议审核结束的最大时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestAuditMaxDate;
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 倡议响应结束的最大时间
     */
    @ApiModelProperty(value = "倡议响应结束的最大时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestResponseMaxDate;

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
     * 是否有子级 0 否 1 是
     */

    @ApiModelProperty(value = "是否有子级")
    @Excel(name = "是否有子级 0 否 1 是")
    private String isChild;

    /**
     * 是否由我发起倡议  1 我的倡议  0他人倡议
     */

    @ApiModelProperty("是否由我发起倡议  1 我的倡议  0他人倡议 ")
    private String isIssueByMe;

    /**
     * 响应票数
     */
    @ApiModelProperty(value = "响应票数")
    @Excel(name = "响应票数")
    private Long responseHouse;

    //private SuggestTopicVo tSuggestTopicVo;


    /**
     * 照片
     */
    @ApiModelProperty(value = "照片")
    private String complexPhoto;

    /**
     * 倡议议题事项ID
     */
    @ApiModelProperty(value = "倡议议题事项ID")
    private Long suggestTopicMatterId;

    /**
     * 倡议议题事项名称
     */
    @ApiModelProperty(value = "倡议议题事项名称")
    private String suggestTopicMatterName;


}
