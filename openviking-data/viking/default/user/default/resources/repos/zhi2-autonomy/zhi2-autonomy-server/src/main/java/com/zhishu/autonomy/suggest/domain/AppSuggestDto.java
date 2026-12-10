package com.zhishu.autonomy.suggest.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * 倡议对象
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议对象" , description = "")
public class AppSuggestDto {

    /**
     * 倡议议题信息集合
     */
    @ApiModelProperty(value = "倡议议题信息集合")
    private List<AppSuggestTopicMatterDto> appSuggestTopicMatterList;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空" )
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
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    @Excel(name = "房屋ID")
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestStartDate;

    /**
     * 倡议结束时间
     */
    @ApiModelProperty(value = "倡议结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date suggestEndDate;


}
