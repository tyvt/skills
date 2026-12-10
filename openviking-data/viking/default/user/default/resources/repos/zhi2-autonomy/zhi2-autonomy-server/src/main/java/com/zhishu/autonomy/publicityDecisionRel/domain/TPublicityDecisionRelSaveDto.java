package com.zhishu.autonomy.publicityDecisionRel.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 公示决关系对象
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Data
@ApiModel(value = "公示决关系对象" , description = "")
public class TPublicityDecisionRelSaveDto {

    /**
     * 权限ID
     */
    @ApiModelProperty(value = "权限ID")
    private Long deptId;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    private Long relBusinessId;

    /**
     * 关联业务编号
     * {@link com.zhishu.autonomy.publicityDecisionRel.constant.PublicityDecisionTypeEnum}
     */
    @ApiModelProperty(value = "关联业务编号")
    private String relBusinessType;

    /**
     * 关联业务编码
     */
    @ApiModelProperty(value = "关联业务编码")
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

}
