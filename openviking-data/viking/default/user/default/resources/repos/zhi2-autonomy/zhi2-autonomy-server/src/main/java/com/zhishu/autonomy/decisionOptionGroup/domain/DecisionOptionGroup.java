package com.zhishu.autonomy.decisionOptionGroup.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 选项分组对象
 *
 * @author zhishu
 * @date 2022-06-24
 */
@Data
public class DecisionOptionGroup extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 选线分组ID
     */
    @ApiModelProperty(value = "选线分组ID")
    private Long decisionOptionGroupId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 选择项数
     */
    @ApiModelProperty(value = "选择项数")
    @Excel(name = "选择项数")
    private Long optionNum;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long revision;

    private List<DecisionOption> decisionOptionApplyList;

    /**
     * 总选项数
     */
    private Integer totalOptionNum;

    private String convert;

    /**
     * 最少选择项数
     */
    @ApiModelProperty(value = "最少选择项数")
    @Excel(name = "最少选择项数")
    private Integer minOptionNum;

    /**
     * 最多选择项数
     */
    @ApiModelProperty(value = "最多选择项数")
    @Excel(name = "最多选择项数")
    private Integer mixOptionNum;

    /**
     * 选线分组名称
     */
    @ApiModelProperty(value = "选线分组名称")
    private String decisionOptionGroupName;

}
