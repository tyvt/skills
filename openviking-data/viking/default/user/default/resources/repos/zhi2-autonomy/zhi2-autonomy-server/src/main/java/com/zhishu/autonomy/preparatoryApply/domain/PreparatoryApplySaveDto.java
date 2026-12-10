package com.zhishu.autonomy.preparatoryApply.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 业主大会筹建申请对象
 *
 * @author zhishu
 * @date 2023-12-12
 */

@Data
@ApiModel(value = "业主大会筹建申请对象", description = "")
public class PreparatoryApplySaveDto {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
     * 权限ID
     */
    @ApiModelProperty(value = "权限ID")
    private Long deptId;

    /**
     * 主键
     */
    @ApiModelProperty(value = "主键")
    private Long preparatoryApplyId;

    /**
     * code
     */
    @ApiModelProperty(value = "code")
    private String preparatoryApplyCode;

    /**
     * 流程状态
     */
    @ApiModelProperty(value = "流程状态")
    private String processState;

    /**
     * 小区Id
     */
    @ApiModelProperty(value = "小区Id")
    @NotNull(message = "小区id不能为空")
    private Long complexId;

    /**
     * 小区名称
     */
    @ApiModelProperty(value = "小区名称")
    @NotNull(message = "小区名称不能为空")
    private String complexName;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    private String regionCode;

    /**
     * 区域名称
     */
    @ApiModelProperty(value = "区域名称")
    private String regionName;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    private String subdistrictCode;

    /**
     * 街道名称
     */
    @ApiModelProperty(value = "街道名称")
    private String subdistrictName;

    /**
     * 社区id
     */
    @ApiModelProperty(value = "社区id")
    private Long communityId;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    private String communityCode;

    /**
     * 社区名称
     */
    @ApiModelProperty(value = "社区名称")
    private String communityName;

    /**
     * 坐落
     */
    @ApiModelProperty(value = "坐落")
    private String address;

    /**
     * 总建筑面积（㎡）
     */
    @ApiModelProperty(value = "总建筑面积（㎡）")
    private BigDecimal totalFloorArea;

    /**
     * 建成年份
     */
    @ApiModelProperty(value = "建成年份")
    private String buildYear;

    /**
     * 建设单位
     */
    @ApiModelProperty(value = "建设单位")
    private String constructionUnit;

    /**
     * 入住户数
     */
    @ApiModelProperty(value = "入住户数")
    private Long occupancyHouse;

    /**
     * 入住率
     */
    @ApiModelProperty(value = "入住率")
    private BigDecimal occupancyRate;


    /**
     * 总户数
     */
    @ApiModelProperty(value = "总户数")
    private Long totalHouse;

    /**
     * 申请说明
     */
    @ApiModelProperty(value = "申请说明")
    private String remark;

    /**
     * 申请时间
     */
    @ApiModelProperty(value = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    /**
     * 审批状态
     */
    @ApiModelProperty(value = "审批状态")
    private String approveState;

    /**
     * 单据状态
     */
    @ApiModelProperty(value = "单据状态")
    private String bizState;

    /**
     * 备案时间
     */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

    /**
     * 备案人
     */
    @ApiModelProperty(value = "备案人")
    private String recordUser;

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

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    private String updateUser;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    private Long reversion;

    /**
     * 外部主键-数据迁移使用
     */
    @ApiModelProperty(value = "外部主键-数据迁移使用")
    private String externalId;


}
