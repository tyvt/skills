package com.zhishu.autonomy.regulationChange.domain;


import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import lombok.Data;

/**
 * 规则/规约变更对象 t_regulation_change
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Data
@TableName("t_regulation_change")
@ApiModel(value = "规则/规约变更对象" , description = "")
public class TRegulationChange extends BaseApprovalDO {

    private static final long serialVersionUID=1L;

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 规约变更ID
     */
    @ApiModelProperty(value = "规约变更ID")
    @TableId(value = "regulation_change_id", type = IdType.ASSIGN_ID)
    private Long regulationChangeId;

    /**
     * 规约类型（1:管理规约,2:议事规则,3:工作规则)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    @TableField("regulation_type")
    private Long regulationType;

    /**
     * 关联业务类型
     */
    @ApiModelProperty(value = "关联业务类型")
    @TableField("rel_business_type")
    private String relBusinessType;

    /**
     * 关联业务单号
     */
    @ApiModelProperty(value = "关联业务单号")
    @TableField("rel_business_id")
    private Long relBusinessId;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @TableField("rel_business_name")
    private String relBusinessName;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    private Long complexId;

    /**
     * 物业小区CODE
     */
    @ApiModelProperty(value = "物业小区CODE")
    @TableField("complex_code")
    private String complexCode;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    private String complexName;

    /**
     * 文件类型
     */
    @ApiModelProperty(value = "文件类型")
    @TableField("file_type")
    private String fileType;

    /**
     * 文件地址
     */
    @ApiModelProperty(value = "文件地址")
    @TableField("file_site")
    private String fileSite;

    /**
     * 管理规约
     */
    @ApiModelProperty(value = "管理规约")
    @TableField("content")
    private String content;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    @TableField("revise_time")
    private Date reviseTime;

    /**
     * 规约单号
     */
    @ApiModelProperty(value = "规约单号")
    @TableField("regulation_code")
    private String regulationCode;

    /**
     * 筹建单号
     */
    @ApiModelProperty(value = "筹建单号")
    @TableField("preparatory_apply_code")
    private String preparatoryApplyCode;

    /**
     * 筹备组ID
     */
    @ApiModelProperty(value = "筹备组ID")
    @TableField("preparatory_group_id")
    private Long preparatoryGroupId;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    @TableField("preparatory_group_name")
    private String preparatoryGroupName;

    /**
     * 草拟时间
     */
    @ApiModelProperty(value = "草拟时间")
    @TableField("draft_time")
    private Date draftTime;

    /**
     * 变更规约内容
     */
    @ApiModelProperty(value = "变更规约内容")
    @TableField("change_content")
    private String changeContent;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @TableField("region_code")
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    @TableField("subdistrict_code")
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    @TableField("community_code")
    private String communityCode;

    /**
     * 接管管理主体
     */
    @ApiModelProperty(value = "接管管理主体")
    @TableField("management_subject")
    private String managementSubject;

    /**
     * 规约ID
     */
    @ApiModelProperty(value = "规约ID")
    @TableField("regulation_id")
    private Long regulationId;

    /**
     * 版本状态（1.当前版本，2.历史版本)
     */
    @ApiModelProperty(value = "版本状态")
    @TableField("VERSION_STATUS")
    private Long versionStatus;

}
