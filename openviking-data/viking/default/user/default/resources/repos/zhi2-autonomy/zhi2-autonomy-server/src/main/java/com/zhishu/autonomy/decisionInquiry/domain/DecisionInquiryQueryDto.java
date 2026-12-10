package com.zhishu.autonomy.decisionInquiry.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(value = "意愿征询查询对象", description = "")
public class DecisionInquiryQueryDto {
    @ApiModelProperty(value = "分页数")
    @NotNull(message = "分页数不能为空")
    private Integer pageNum;

    @ApiModelProperty(value = "分页大小")
    @NotNull(message = "分页大小不能为空")
    private Integer pageSize;

    @ApiModelProperty(value = "决策类型")
    private String decisionType;

    @ApiModelProperty(value = "所属区域")
    private String regionCode;

    @ApiModelProperty(value = "小区名称")
    private String complexName;

    @ApiModelProperty(value = "业务类型")
    private String bizState;
    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    private List<String> resultList;

    /**
     * 表决状态
     */
    @ApiModelProperty(value = "表决状态")
    private List<String> decisionStateList;

}
