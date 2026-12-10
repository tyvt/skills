package com.zhishu.autonomy.preparatoryApply.domain;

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

import java.math.BigDecimal;
import java.util.Date;

/**
* 业主大会筹建申请对象 t_preparatory_apply
*
* @author zhishu
* @date 2023-12-12
*/

@TableName("t_preparatory_apply")
@Data
@ApiModel(value = "业主大会筹建申请对象" , description = "")
public class PreparatoryApply extends BaseApprovalDO {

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
    @TableId(value = "preparatory_apply_id" , type = IdType.ASSIGN_ID)
    @Excel(name = "主键")
    private Long preparatoryApplyId;

    /**
    * code
    */
    @ApiModelProperty(value = "code")
    @TableField("preparatory_apply_code")
    @Excel(name = "code")
    private String preparatoryApplyCode;

    /**
     * 流程状态
     */
    @ApiModelProperty(value = "流程状态")
    @TableField("process_state")
    @Excel(name = "流程状态")
    private String processState;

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
    * 区域名称
    */
    @ApiModelProperty(value = "区域名称")
    @TableField("region_name")
    @Excel(name = "区域名称")
    private String regionName;

    /**
    * 街道code
    */
    @ApiModelProperty(value = "街道code")
    @TableField("subdistrict_code")
    @Excel(name = "街道code")
    private String subdistrictCode;

    /**
    * 街道名称
    */
    @ApiModelProperty(value = "街道名称")
    @TableField("subdistrict_name")
    @Excel(name = "街道名称")
    private String subdistrictName;

    /**
    * 社区id
    */
    @ApiModelProperty(value = "社区id")
    @TableField("community_id")
    @Excel(name = "社区id")
    private Long communityId;

    /**
    * 社区code
    */
    @ApiModelProperty(value = "社区code")
    @TableField("community_code")
    @Excel(name = "社区code")
    private String communityCode;

    /**
    * 社区名称
    */
    @ApiModelProperty(value = "社区名称")
    @TableField("community_name")
    @Excel(name = "社区名称")
    private String communityName;

    /**
    * 坐落
    */
    @ApiModelProperty(value = "坐落")
    @TableField("address")
    @Excel(name = "坐落")
    private String address;

    /**
     * 总建筑面积（㎡）
     */
    @ApiModelProperty(value = "总建筑面积（㎡）")
    @TableField("total_floor_area")
    @Excel(name = "总建筑面积", readConverterExp = "㎡=")
    private BigDecimal totalFloorArea;

    /**
     * 建成年份
     */
    @ApiModelProperty(value = "建成年份")
    @TableField("build_year")
    @Excel(name = "建成年份")
    private String buildYear;

    /**
     * 建设单位
     */
    @ApiModelProperty(value = "建设单位")
    @TableField("construction_unit")
    @Excel(name = "建设单位")
    private String constructionUnit;

    /**
     * 入住户数
     */
    @ApiModelProperty(value = "入住户数")
    @TableField("occupancy_house")
    @Excel(name = "入住户数")
    private Long occupancyHouse;

    /**
     * 入住率
     */
    @ApiModelProperty(value = "入住率")
    @TableField("occupancy_rate")
    @Excel(name = "入住率")
    private BigDecimal occupancyRate;


    /**
     * 总户数
     */
    @ApiModelProperty(value = "总户数")
    @TableField("total_house")
    @Excel(name = "总户数")
    private Long totalHouse;

    /**
    * 申请说明
    */
    @ApiModelProperty(value = "申请说明")
    @TableField("remark")
    @Excel(name = "申请说明")
    private String remark;

    /**
     * 申请时间
     */
    @ApiModelProperty(value = "申请时间")
    @TableField("apply_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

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
