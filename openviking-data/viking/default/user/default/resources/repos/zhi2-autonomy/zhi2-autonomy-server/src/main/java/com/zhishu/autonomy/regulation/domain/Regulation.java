package com.zhishu.autonomy.regulation.domain;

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
 * 规则/规约对象 t_regulation
 *
 * @author zhishu
 * @date 2023-11-09
 */

@TableName("t_regulation")
@Data
@ApiModel(value = "规则/规约对象", description = "")
public class Regulation extends BaseApprovalDO {

    private static final long serialVersionUID = 1L;


    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @TableField("platform_tenant_id")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
     * 规约ID
     */
    @ApiModelProperty(value = "规约ID")
    @TableId(value = "regulation_id", type = IdType.ASSIGN_ID)
    @Excel(name = "规约ID")
    private Long regulationId;

    /**
     * 规约单号
     */
    @ApiModelProperty(value = "规约单号")
    @TableField("regulation_code")
    @Excel(name = "规约单号")
    private String regulationCode;

    /**
     * 变更前Id
     */
    @ApiModelProperty(value = "变更前Id")
    @TableField(value = "original_id")
    @Excel(name = "变更前Id")
    private Long originalId;

    /**
     * 规约类型（1:草稿,2:修订稿,3:正式)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    @TableField("regulation_type")
    @Excel(name = "规约类型", readConverterExp = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 版本类型（0:草稿,1:修订稿,2:正式)
     */
    @ApiModelProperty(value = "版本类型（0:草稿,1:修订稿,2:正式)")
    @TableField("version_type")
    @Excel(name = "版本类型", readConverterExp = "版本类型（1:草稿,2:修订稿,3:正式)")
    private Long versionType;

    /**
     * 修订版本（草稿:0,修订稿/正式稿每次修订依次+1）
     */
    @ApiModelProperty(value = "修订版本（草稿:0,修订稿/正式稿每次修订依次+1）")
    @TableField("version")
    @Excel(name = "修订版本", readConverterExp = "草=稿:0,修订稿/正式稿每次修订依次+1")
    private Long version;

    /**
     * 关联业务类型
     */
    @ApiModelProperty(value = "关联业务类型")
    @TableField("rel_business_type")
    @Excel(name = "关联业务类型")
    private String relBusinessType;

    /**
     * 关联业务单号
     */
    @ApiModelProperty(value = "关联业务单号")
    @TableField("rel_business_id")
    @Excel(name = "关联业务单号")
    private Long relBusinessId;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @TableField("rel_business_name")
    @Excel(name = "关联业务名称")
    private String relBusinessName;

    /**
     * 公示ID
     */
    @ApiModelProperty(value = "公示ID")
    @TableField("publicity_id")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
     * 表决ID
     */
    @ApiModelProperty(value = "表决ID")
    @TableField("decision_id")
    @Excel(name = "表决ID")
    private Long decisionId;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @TableField("decision_result")
    @Excel(name = "表决结果")
    private String decisionResult;

    /**
     * 筹建单号
     */
    @ApiModelProperty(value = "筹建单号")
    @TableField(value = "preparatory_apply_code")
    @Excel(name = "筹建单号")
    private String preparatoryApplyCode;

    /**
     * 筹备组ID
     */
    @ApiModelProperty(value = "筹备组ID")
    @TableField(value = "preparatory_group_id")
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    @TableField("preparatory_group_name")
    @Excel(name = "筹备组名称")
    private String preparatoryGroupName;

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
     * 文件类型
     */
    @ApiModelProperty(value = "文件类型")
    @TableField("file_type")
    @Excel(name = "文件类型")
    private String fileType;

    /**
     * 文件地址
     */
    @ApiModelProperty(value = "文件地址")
    @TableField("file_site")
    @Excel(name = "文件地址")
    private String fileSite;

    /**
     * 管理规约/议事规则/工作规则
     */
    @ApiModelProperty(value = "管理规约/议事规则/工作规则")
    @TableField("content")
    @Excel(name = "管理规约/议事规则/工作规则")
    private String content;

    /**
     * 工作规则
     */
    @ApiModelProperty(value = "工作规则")
    @TableField("content2")
    @Excel(name = "工作规则")
    private String content2;

    /**
     * 草拟时间
     */
    @ApiModelProperty(value = "草拟时间")
    @TableField("draft_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "草拟时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date draftTime;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    @TableField("revise_time")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修订时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reviseTime;

    /**
     * 版本状态（1.当前版本，2.历史版本)
     */
    @ApiModelProperty(value = "版本状态")
    @TableField("VERSION_STATUS")
    private Long versionStatus;

    /**
     * 是否使用富文本（0:否,1:是）
     */
    @ApiModelProperty(value = "是否使用富文本（0:否,1:是）")
    @TableField("use_rich_text")
    @Excel(name = "是否使用富文本", readConverterExp = "0:否,1:是")
    private Integer useRichText;

}
