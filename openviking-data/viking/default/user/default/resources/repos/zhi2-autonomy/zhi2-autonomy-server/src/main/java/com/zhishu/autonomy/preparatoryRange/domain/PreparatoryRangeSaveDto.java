package com.zhishu.autonomy.preparatoryRange.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 筹建范围;
 * @author : zhishu
 * @date : 2025-1-15
 */
@Data
@ApiModel(value = "筹建范围",description = "")
public class PreparatoryRangeSaveDto {

    /** 主键id */
    @ApiModelProperty(name = "主键id",notes = "")
    private Long preparatoryRangeId; 
    
    /** 筹建申请id */
    @ApiModelProperty(name = "筹建申请id",notes = "")
    private Long preparatoryApplyId; 
    
    /** 小区id */
    @ApiModelProperty(name = "小区id",notes = "")
    private Long complexId; 
    
    /** 小区code */
    @ApiModelProperty(name = "小区code",notes = "")
    private String complexCode; 
    
    /** 小区名称 */
    @ApiModelProperty(name = "小区名称",notes = "")
    private String complexName; 
    
    /** 楼幢id */
    @ApiModelProperty(name = "楼幢id",notes = "")
    private Long buildingId; 
    
    /** 楼幢号 */
    @ApiModelProperty(name = "楼幢号",notes = "")
    private String buildingNo; 
    
    /** 单元id */
    @ApiModelProperty(name = "单元id",notes = "")
    private Long unitId; 
    
    /** 单元名 */
    @ApiModelProperty(name = "单元名",notes = "")
    private String unitName; 
    
    /** 户室id */
    @ApiModelProperty(name = "户室id",notes = "")
    private Long houseId; 
    
    /** 户室code */
    @ApiModelProperty(name = "户室code",notes = "")
    private String houseCode; 
    
    /** 户室号 */
    @ApiModelProperty(name = "户室号",notes = "")
    private String houseNo; 
    
    /** 坐落 */
    @ApiModelProperty(name = "坐落",notes = "")
    private String position; 
    
    /** 房屋用途 */
    @ApiModelProperty(name = "房屋用途",notes = "")
    private String purpose; 
    
    /** 建筑面积 */
    @ApiModelProperty(name = "建筑面积",notes = "")
    private BigDecimal actualArea;
}