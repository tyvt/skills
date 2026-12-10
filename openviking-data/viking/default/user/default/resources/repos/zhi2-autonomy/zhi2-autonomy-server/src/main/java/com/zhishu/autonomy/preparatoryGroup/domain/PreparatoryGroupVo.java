package com.zhishu.autonomy.preparatoryGroup.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 筹备组VO对象 t_preparatory_group
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "筹备组Vo对象" , description = "")
public class PreparatoryGroupVo {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 权限ID
    */
    @ApiModelProperty(value = "权限ID")
    @Excel(name = "权限ID")
    private Long deptId;

    /**
    * 筹备组ID
    */
    @ApiModelProperty(value = "筹备组ID")
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @Excel(name = "筹建申请Id")
    private Long preparatoryApplyId;

    /**
     * 筹建申请code
     */
    @ApiModelProperty(value = "筹建申请code")
    @Excel(name = "筹建申请code")
    private String preparatoryApplyCode;

    /**
     * 征集确认ID
     */
    @ApiModelProperty(value = "征集确认ID")
    @Excel(name = "征集确认ID")
    private Long candidateConfirmId;

    /**
    * 筹备组名称
    */
    @ApiModelProperty(value = "筹备组名称")
    @Excel(name = "筹备组名称")
    private String preparatoryGroupName;

    /**
     * 筹备组类型
     */
    @ApiModelProperty(value = "筹备组类型")
    @Excel(name = "筹备组类型")
    private String preparatoryGroupType;

    /**
     * 筹备组状态
     */
    @ApiModelProperty(value = "筹备组状态")
    @Excel(name = "筹备组状态")
    private String preparatoryGroupState;

    /**
    * 成立日期
    */
    @ApiModelProperty(value = "成立日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "成立日期" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date establishmentDate;

    /**
    * 物业小区ID
    */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
    * 物业小区CODE
    */
    @ApiModelProperty(value = "物业小区CODE")
    @Excel(name = "物业小区CODE")
    private String complexCode;

    /**
    * 物业小区名称
    */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
    * 建成年份
    */
    @ApiModelProperty(value = "建成年份")
    @Excel(name = "建成年份")
    private String complexBuildYear;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    private String regionCode;

    /**
    * 社区CODE
    */
    @ApiModelProperty(value = "社区CODE")
    @Excel(name = "社区CODE")
    private String communityCode;

    /**
    * 社区名称
    */
    @ApiModelProperty(value = "社区名称")
    @Excel(name = "社区名称")
    private String communityName;

    /**
    * 街道CODE
    */
    @ApiModelProperty(value = "街道CODE")
    @Excel(name = "街道CODE")
    private String subdistrictCode;

    /**
    * 街道名称
    */
    @ApiModelProperty(value = "街道名称")
    @Excel(name = "街道名称")
    private String subdistrictName;

    /**
    * 业主数量
    */
    @ApiModelProperty(value = "业主数量")
    @Excel(name = "业主数量")
    private Long ownerNumber;

    /**
     * 说明
     */
    @ApiModelProperty(value = "说明")
    @Excel(name = "说明")
    private String remark;

    /**
    * 申请时间
    */
    @ApiModelProperty(value = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date applyTime;

    /**
    * 审批状态
    */
    @ApiModelProperty(value = "审批状态")
    @Excel(name = "审批状态")
    private String approveState;

    /**
    * 单据状态
    */
    @ApiModelProperty(value = "单据状态")
    @Excel(name = "单据状态")
    private String bizState;

    /**
    * 逻辑状态
    */
    @ApiModelProperty(value = "逻辑状态")
    @Excel(name = "逻辑状态")
    private String theState;

    /**
    * 创建人
    */
    @ApiModelProperty(value = "创建人")
    @Excel(name = "创建人")
    private String createUser;

    /**
    * 创建时间
    */
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
    * 更新人
    */
    @ApiModelProperty(value = "更新人")
    @Excel(name = "更新人")
    private String updateUser;

    /**
    * 更新时间
    */
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    /**
    * 备案人
    */
    @ApiModelProperty(value = "备案人")
    @Excel(name = "备案人")
    private String recordUser;

    /**
    * 备案时间
    */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "备案时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

}
