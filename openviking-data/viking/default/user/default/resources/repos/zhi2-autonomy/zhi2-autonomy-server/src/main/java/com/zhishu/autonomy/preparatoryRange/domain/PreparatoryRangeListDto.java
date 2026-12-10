package com.zhishu.autonomy.preparatoryRange.domain;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

 /**
 * 筹建范围;
 * @author : zhishu
 * @date : 2025-1-15
 */
@Data
@ApiModel(value = "筹建范围",description = "")
public class PreparatoryRangeListDto {

    /** 主键id */
    @ApiModelProperty(name = "主键id",notes = "")
    @Excel(name = "主键id")
    private Long preparatoryRangeId; 
    
    /** 筹建申请id */
    @ApiModelProperty(name = "筹建申请id",notes = "")
    @Excel(name = "筹建申请id")
    private Long preparatoryApplyId; 
    
    /** 小区id */
    @ApiModelProperty(name = "小区id",notes = "")
    @Excel(name = "小区id")
    private Long complexId; 
    
    /** 小区code */
    @ApiModelProperty(name = "小区code",notes = "")
    @Excel(name = "小区code")
    private String complexCode; 
    
    /** 小区名称 */
    @ApiModelProperty(name = "小区名称",notes = "")
    @Excel(name = "小区名称")
    private String complexName; 
    
    /** 楼幢id */
    @ApiModelProperty(name = "楼幢id",notes = "")
    @Excel(name = "楼幢id")
    private Long buildingId; 
    
    /** 楼幢号 */
    @ApiModelProperty(name = "楼幢号",notes = "")
    @Excel(name = "楼幢号")
    private String buildingNo; 
    
    /** 单元id */
    @ApiModelProperty(name = "单元id",notes = "")
    @Excel(name = "单元id")
    private Long unitId; 
    
    /** 单元名 */
    @ApiModelProperty(name = "单元名",notes = "")
    @Excel(name = "单元名")
    private String unitName; 
    
    /** 户室id */
    @ApiModelProperty(name = "户室id",notes = "")
    @Excel(name = "户室id")
    private Long houseId; 
    
    /** 户室code */
    @ApiModelProperty(name = "户室code",notes = "")
    @Excel(name = "户室code")
    private String houseCode; 
    
    /** 户室号 */
    @ApiModelProperty(name = "户室号",notes = "")
    @Excel(name = "户室号")
    private String houseNo; 
    
    /** 坐落 */
    @ApiModelProperty(name = "坐落",notes = "")
    @Excel(name = "坐落")
    private String position; 
    
    /** 房屋用途 */
    @ApiModelProperty(name = "房屋用途",notes = "")
    @Excel(name = "房屋用途")
    private String purpose; 
    
    /** 建筑面积 */
    @ApiModelProperty(name = "建筑面积",notes = "")
    @Excel(name = "建筑面积")
    private BigDecimal actualArea;
    
    /** 审批状态 */
    @ApiModelProperty(name = "审批状态",notes = "")
    @Excel(name = "审批状态")
    private String approveState; 
    
    /** 单据状态 */
    @ApiModelProperty(name = "单据状态",notes = "")
    @Excel(name = "单据状态")
    private String bizState; 
    
    /** 备案人 */
    @ApiModelProperty(name = "备案人",notes = "")
    @Excel(name = "备案人")
    private String recordUser; 
    
    /** 备案时间 */
    @ApiModelProperty(name = "备案时间",notes = "")
    @Excel(name = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") 
    private Date recordTime; 
    
    /** 部门id */
    @ApiModelProperty(name = "部门id",notes = "")
    @Excel(name = "部门id")
    private Long deptId; 
    
    /** 是否删除 */
    @ApiModelProperty(name = "是否删除",notes = "")
    @Excel(name = "是否删除")
    private String theState; 
    
    /** 创建人 */
    @ApiModelProperty(name = "创建人",notes = "")
    @Excel(name = "创建人")
    private String createUser; 
    
    /** 创建时间 */
    @ApiModelProperty(name = "创建时间",notes = "")
    @Excel(name = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") 
    private Date createTime; 
    
    /** 更新人 */
    @ApiModelProperty(name = "更新人",notes = "")
    @Excel(name = "更新人")
    private String updateUser; 
    
    /** 更新时间 */
    @ApiModelProperty(name = "更新时间",notes = "")
    @Excel(name = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") 
    private Date updateTime; 
    
}