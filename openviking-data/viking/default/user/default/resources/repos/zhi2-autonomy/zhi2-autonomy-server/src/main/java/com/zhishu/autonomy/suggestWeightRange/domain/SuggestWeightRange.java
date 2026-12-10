package com.zhishu.autonomy.suggestWeightRange.domain;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 倡议权数范围对象 t_suggest_weight_range
 *
 * @author zhishu
 * @date 2023-09-08
 */

@TableName("t_suggest_weight_range")
@Data
@ApiModel(value = "倡议权数范围对象", description = "")
public class SuggestWeightRange extends BaseApprovalDO {

    private static final long serialVersionUID = 1L;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 倡议权数范围id
     */
    @ApiModelProperty(value = "倡议权数范围id")
    @TableId(value = "suggest_weight_range_id", type = IdType.ASSIGN_ID)
    @Excel(name = "倡议权数范围id")
    private Long suggestWeightRangeId;

    /**
     * 倡议id
     */
    @ApiModelProperty(value = "倡议id")
    @TableField("suggest_id")
    @Excel(name = "倡议id")
    private Long suggestId;

    /**
     * 倡议响应id
     */
    @ApiModelProperty(value = "倡议响应id")
    @TableField("suggest_response_id")
    @Excel(name = "倡议响应id")
    private Long suggestResponseId;

    /**
     * 倡议响应状态
     */
    @ApiModelProperty(value = "倡议响应状态")
    @TableField("suggest_response_status")
    @Excel(name = "倡议响应状态")
    private String suggestResponseStatus;

    /**
     * 权利人证件号码(拼接)
     */
    @ApiModelProperty(value = "权利人证件号码(拼接)")
    @TableField("obligee_ids")
    @Excel(name = "权利人证件号码(拼接)")
    private String obligeeIds;

    /**
     * 乐观锁
     */
    @ApiModelProperty(value = "乐观锁")
    @TableField("revision")
    private Long revision;


}
