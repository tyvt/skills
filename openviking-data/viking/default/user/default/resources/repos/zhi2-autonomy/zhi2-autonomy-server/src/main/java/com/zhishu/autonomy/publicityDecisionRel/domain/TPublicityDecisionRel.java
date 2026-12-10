package com.zhishu.autonomy.publicityDecisionRel.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.mybatis.domain.BaseDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 公示决关系对象 t_publicity_decision_rel
 *
 * @author zhishu
 * @date 2026-01-13
 */
@Data
@TableName("t_publicity_decision_rel")
@ApiModel(value = "公示决关系对象" , description = "")
public class TPublicityDecisionRel extends BaseDO {

    private static final long serialVersionUID=1L;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @TableField("rel_business_id")
    private Long relBusinessId;

    /**
     * 关联业务编号
     */
    @ApiModelProperty(value = "关联业务编号")
    @TableField("rel_business_type")
    private String relBusinessType;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @TableField("rel_business_code")
    private String relBusinessCode;

    /**
     * 公示/表决ID
     */
    @ApiModelProperty(value = "公示/表决ID")
    @TableField("publicity_decision_rel_id")
    private Long publicityDecisionRelId;

    /**
     * 公示/表决编码
     */
    @ApiModelProperty(value = "公示/表决编码")
    @TableField("publicity_decision_rel_code")
    private String publicityDecisionRelCode;

}
