package com.zhishu.autonomy.publicityDecisionRel.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 公示决关系列表对象 t_publicity_decision_rel
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Data
@ApiModel(value = "公示决关系列表对象" , description = "")
public class TPublicityDecisionRelListDto {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    @Excel(name = "权限id")
    private Long deptId;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    @Excel(name = "关联业务编号")
    private String relBusinessType;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @Excel(name = "关联业务名称")
    private String relBusinessCode;

    /**
     * 公示/表决ID
     */
    @ApiModelProperty(value = "公示/表决ID")
    @Excel(name = "公示/表决ID")
    private Long publicityDecisionRelId;

    /**
     * 公示/表决编码
     */
    @ApiModelProperty(value = "公示/表决编码")
    @Excel(name = "公示/表决编码")
    private String publicityDecisionRelCode;

    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    @Excel(name = "逻辑状态")
    private String theState;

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

}
