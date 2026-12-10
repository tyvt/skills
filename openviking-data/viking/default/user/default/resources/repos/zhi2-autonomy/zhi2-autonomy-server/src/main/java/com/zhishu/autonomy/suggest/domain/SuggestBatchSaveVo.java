package com.zhishu.autonomy.suggest.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议VO对象 t_suggest
 *
 * @author zhishu
 * @date 2023-08-11
 */

@Data
@ApiModel(value = "倡议Vo对象" , description = "")
public class SuggestBatchSaveVo {

    /**
     * 议题id
     */
    @ApiModelProperty(value = "议题id")
    private Long suggestTopicId;

    /**
     * 议题名称
     */
    @ApiModelProperty(value = "议题名称")
    @Excel(name = "议题名称")
    private String suggestTopicName;


    /**
     * 倡议发起人证件号码
     */
    @ApiModelProperty(value = "倡议发起人证件号码")
    @Excel(name = "倡议发起人证件号码")
    private String initiatorIdNumber;


    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 房屋ID
     */
    @ApiModelProperty(value = "房屋ID")
    @Excel(name = "房屋ID")
    private Long houseId;

    @JsonProperty("topic")
    private SuggestBatchSaveTopicVo topic;

    @Data
    public class SuggestBatchSaveTopicVo {


        /**
         * 议题id
         */
        @ApiModelProperty(value = "议题id")
        private Long suggestTopicId;

        /**
         * 倡议议题编号
         */
        @ApiModelProperty(value = "倡议议题编号")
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
         * 倡议说明
         */
        @ApiModelProperty(value = "倡议说明")
        @Excel(name = "倡议说明")
        private String suggestDescription;

        /**
         * 附件地址（多个）
         */
        @ApiModelProperty(value = "附件地址（多个）")
        @Excel(name = "附件地址", readConverterExp = "多=个")
        private String fileUrl;


    }
}
