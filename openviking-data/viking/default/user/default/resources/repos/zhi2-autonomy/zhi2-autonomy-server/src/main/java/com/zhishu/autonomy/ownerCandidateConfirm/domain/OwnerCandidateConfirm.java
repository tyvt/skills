package com.zhishu.autonomy.ownerCandidateConfirm.domain;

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
* 业主候选人征集确认对象 t_owner_candidate_confirm
*
* @author zhishu
* @date 2023-11-23
*/

@TableName("t_owner_candidate_confirm")
@Data
@ApiModel(value = "业主候选人征集确认对象" , description = "")
public class OwnerCandidateConfirm extends BaseApprovalDO {

    private static final long serialVersionUID=1L;


    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 征集确认id
    */
    @ApiModelProperty(value = "征集确认id")
    @TableId(value = "candidate_confirm_id" , type = IdType.ASSIGN_ID)
    @Excel(name = "征集确认id")
    private Long candidateConfirmId;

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
    * 小区Id
    */
    @ApiModelProperty(value = "小区Id")
    @TableField("complex_id")
    @Excel(name = "小区Id")
    private Long complexId;

    /**
    * 小区名称
    */
    @ApiModelProperty(value = "小区名称")
    @TableField("complex_name")
    @Excel(name = "小区名称")
    private String complexName;


    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @TableField("region_code")
    @Excel(name = "区域code")
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    @TableField("subdistrict_code")
    @Excel(name = "街道code")
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    @TableField("community_code")
    @Excel(name = "社区code")
    private String communityCode;

    /**
    * 标题
    */
    @ApiModelProperty(value = "标题")
    @TableField("title")
    @Excel(name = "标题")
    private String title;

    /**
    * 内容
    */
    @ApiModelProperty(value = "内容")
    @TableField("content")
    @Excel(name = "内容")
    private String content;

    /**
    * 开始日期
    */
    @ApiModelProperty(value = "开始日期")
    @TableField("start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /**
    * 结束日期
    */
    @ApiModelProperty(value = "结束日期")
    @TableField("end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    @ApiModelProperty(value = "业务类型")
    @TableField("business_type")
    @Excel(name = "业务类型")
    private String businessType;

    @ApiModelProperty(value = "业务Id")
    @TableField("business_id")
    @Excel(name = "业务Id")
    private Long businessId;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @TableField("publicity_id")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
     * 公示结论
     */
    @ApiModelProperty(value = "公示结论")
    @TableField("publicity_conclusion")
    @Excel(name = "公示结论")
    private String publicityConclusion;

    /**
    * 版本号
    */
    @ApiModelProperty(value = "版本号")
    @TableField("reversion")
    @Excel(name = "版本号")
    private Long reversion;

    /**
    * 外部主键-数据迁移使用
    */
    @ApiModelProperty(value = "外部主键-数据迁移使用")
    @TableField("external_id")
    @Excel(name = "外部主键-数据迁移使用")
    private String externalId;

}
