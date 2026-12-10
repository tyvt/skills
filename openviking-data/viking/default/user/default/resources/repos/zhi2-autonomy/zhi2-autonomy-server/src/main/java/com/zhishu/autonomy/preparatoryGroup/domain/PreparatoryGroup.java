package com.zhishu.autonomy.preparatoryGroup.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 筹备组对象 t_preparatory_group
 *
 * @author zhishu
 * @date 2023-11-09
 */

@TableName("t_preparatory_group")
@Data
@ApiModel(value = "筹备组对象", description = "")
public class PreparatoryGroup extends BaseApprovalDO {

    private static final long serialVersionUID = 1L;


    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
     * 筹备组ID
     */
    @ApiModelProperty(value = "筹备组ID")
    @TableId(value = "preparatory_group_id", type = IdType.ASSIGN_ID)
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @TableField("preparatory_apply_id")
    @Excel(name = "筹建申请Id")
    private Long preparatoryApplyId;

    /**
     * 筹建申请code
     */
    @ApiModelProperty(value = "筹建申请code")
    @TableField("preparatory_apply_code")
    @Excel(name = "筹建申请code")
    private String preparatoryApplyCode;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    @TableField("preparatory_group_name")
    @Excel(name = "筹备组名称")
    private String preparatoryGroupName;

    /**
     * 筹备组类型
     */
    @ApiModelProperty(value = "筹备组类型")
    @TableField("preparatory_group_type")
    @Excel(name = "筹备组类型")
    private String preparatoryGroupType;

//    /**
//     * 筹备组状态
//     */
//    @ApiModelProperty(value = "筹备组状态")
//    @TableField("preparatory_group_state")
//    @Excel(name = "筹备组状态")
//    private String preparatoryMemb;

    /**
     * 征集确认ID
     */
    @ApiModelProperty(value = "征集确认ID")
    @TableField(value = "candidate_confirm_id")
    @Excel(name = "征集确认ID")
    private Long candidateConfirmId;

    /**
     * 筹备组状态
     */
    @ApiModelProperty(value = "筹备组状态")
    @TableField("preparatory_group_state")
    @Excel(name = "筹备组状态")
    private String preparatoryGroupState;

    /**
     * 成立日期
     */
    @ApiModelProperty(value = "成立日期")
    @TableField("establishment_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "成立日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date establishmentDate;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区CODE
     */
    @ApiModelProperty(value = "物业小区CODE")
    @TableField("complex_code")
    @Excel(name = "物业小区CODE")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 建成年份
     */
    @ApiModelProperty(value = "建成年份")
    @TableField("complex_build_year")
    @Excel(name = "建成年份")
    private String complexBuildYear;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @TableField("region_code")
    @Excel(name = "区域code")
    private String regionCode;

    /**
     * 社区CODE
     */
    @ApiModelProperty(value = "社区CODE")
    @TableField("community_code")
    @Excel(name = "社区CODE")
    private String communityCode;

    /**
     * 社区名称
     */
    @ApiModelProperty(value = "社区名称")
    @TableField("community_name")
    @Excel(name = "社区名称")
    private String communityName;

    /**
     * 街道CODE
     */
    @ApiModelProperty(value = "街道CODE")
    @TableField("subdistrict_code")
    @Excel(name = "街道CODE")
    private String subdistrictCode;

    /**
     * 街道名称
     */
    @ApiModelProperty(value = "街道名称")
    @TableField("subdistrict_name")
    @Excel(name = "街道名称")
    private String subdistrictName;

    /**
     * 业主数量
     */
    @ApiModelProperty(value = "业主数量")
    @TableField("owner_number")
    @Excel(name = "业主数量")
    private Long ownerNumber;

    /**
     * 说明
     */
    @ApiModelProperty(value = "说明")
    @TableField("remark")
    @Excel(name = "说明")
    private String remark;

    /**
     * 申请时间
     */
    @ApiModelProperty(value = "申请时间")
    @TableField("apply_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

}
