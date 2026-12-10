package com.zhishu.autonomy.app.domain.appDto;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class APPOptionResult {

    /**
     * 表决项id
     */
    @ApiModelProperty(value = "表决项id")
    private Long decisionOptionId;

    /**
     * 表决项名称
     */
    @ApiModelProperty(value = "表决项名称")
    @Excel(name = "表决项名称")
    private String decisionOptionName;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "房产号")
    private String houseNo;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
     * 表决项得分（按面积）占比
     */
    @ApiModelProperty(value = "表决项得分（按面积）")
    @Excel(name = "表决项得分", readConverterExp = "按=面积")
    private String areaSocreRatio;

    /**
     * 表决项得分（按权数）占比
     */
    @ApiModelProperty(value = "表决项得分（按权数）")
    @Excel(name = "表决项得分", readConverterExp = "按=权数")
    private String weightSocreRatio;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicsStatus;

    /**
     * 头像
     */
    private String photo;

}
