package com.zhishu.autonomy.ownerCandidateCollect.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
* 业主候选人征集对象 t_owner_candidate_collect
*
* @author zhishu
* @date 2023-11-21
*/

@TableName("t_owner_candidate_collect")
@Data
@ApiModel(value = "业主候选人征集对象" , description = "")
public class OwnerCandidateCollect extends BaseApprovalDO {

    private static final long serialVersionUID=1L;


    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 主键
    */
    @ApiModelProperty(value = "主键")
    @TableId(value = "candidate_collect_id" , type = IdType.ASSIGN_ID)
    @Excel(name = "主键")
    private Long candidateCollectId;

    /**
     * 征集单号
     */
    @ApiModelProperty(value = "征集单号")
    @TableField("candidate_collect_code")
    @Excel(name = "征集单号")
    private String candidateCollectCode;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @TableField("business_type")
    @Excel(name = "业务类型")
    private String businessType;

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
     * 区域编码
     */
    @ApiModelProperty(value = "区域编码")
    @TableField("region_code")
    @Excel(name = "区域编码")
    private String regionCode;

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
     * 公告Id
     */
    @ApiModelProperty(value = "公告Id")
    @TableField("msg_id")
    @Excel(name = "公告Id")
    private Long msgId;

    /**
    * 开始日期
    */
    @ApiModelProperty(value = "开始日期")
    @TableField("start_date")
    @Excel(name = "开始日期")
    private Date startDate;

    /**
    * 结束日期
    */
    @ApiModelProperty(value = "结束日期")
    @TableField("end_date")
    @Excel(name = "结束日期")
    private Date endDate;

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
