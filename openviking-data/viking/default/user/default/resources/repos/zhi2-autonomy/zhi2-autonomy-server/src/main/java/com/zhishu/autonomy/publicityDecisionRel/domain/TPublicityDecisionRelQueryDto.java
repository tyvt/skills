package com.zhishu.autonomy.publicityDecisionRel.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 公示决关系查询对象
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Data
@ApiModel(value = "公示决关系查询对象" , description = "")
public class TPublicityDecisionRelQueryDto{

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * 权限id
     */
    @ApiModelProperty(value = "权限id")
    private Long deptId;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    private String relBusinessType;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessCode;

    /**
     * 公示/表决ID
     */
    @ApiModelProperty(value = "公示/表决ID")
    private Long publicityDecisionRelId;

    /**
     * 公示/表决编码
     */
    @ApiModelProperty(value = "公示/表决编码")
    private String publicityDecisionRelCode;

    /**
     * 逻辑状态
     */
    @ApiModelProperty(value = "逻辑状态")
    private String theState;

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;

}
