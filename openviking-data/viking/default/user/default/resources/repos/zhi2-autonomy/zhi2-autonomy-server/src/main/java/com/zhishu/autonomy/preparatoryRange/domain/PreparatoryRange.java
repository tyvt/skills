package com.zhishu.autonomy.preparatoryRange.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.mybatis.domain.BaseApprovalDO;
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
@TableName("t_preparatory_range")
public class PreparatoryRange extends BaseApprovalDO {

    /** 主键id */
    @TableId(value = "preparatory_range_id", type = IdType.ASSIGN_ID) 
    @ApiModelProperty(name = "主键id",notes = "")
    private Long preparatoryRangeId; 
    
    /** 筹建申请id */
    @TableField("preparatory_apply_id")
    @ApiModelProperty(name = "筹建申请id",notes = "")
    private Long preparatoryApplyId; 
    
    /** 小区id */
    @TableField("complex_id")
    @ApiModelProperty(name = "小区id",notes = "")
    private Long complexId; 
    
    /** 小区code */
    @TableField("complex_code")
    @ApiModelProperty(name = "小区code",notes = "")
    private String complexCode; 
    
    /** 小区名称 */
    @TableField("complex_name")
    @ApiModelProperty(name = "小区名称",notes = "")
    private String complexName; 
    
    /** 楼幢id */
    @TableField("building_id")
    @ApiModelProperty(name = "楼幢id",notes = "")
    private Long buildingId; 
    
    /** 楼幢号 */
    @TableField("building_no")
    @ApiModelProperty(name = "楼幢号",notes = "")
    private String buildingNo; 
    
    /** 单元id */
    @TableField("unit_id")
    @ApiModelProperty(name = "单元id",notes = "")
    private Long unitId; 
    
    /** 单元名 */
    @TableField("unit_name")
    @ApiModelProperty(name = "单元名",notes = "")
    private String unitName; 
    
    /** 户室id */
    @TableField("house_id")
    @ApiModelProperty(name = "户室id",notes = "")
    private Long houseId; 
    
    /** 户室code */
    @TableField("house_code")
    @ApiModelProperty(name = "户室code",notes = "")
    private String houseCode; 
    
    /** 户室号 */
    @TableField("house_no")
    @ApiModelProperty(name = "户室号",notes = "")
    private String houseNo; 
    
    /** 坐落 */
    @TableField("position")
    @ApiModelProperty(name = "坐落",notes = "")
    private String position; 
    
    /** 房屋用途 */
    @TableField("purpose")
    @ApiModelProperty(name = "房屋用途",notes = "")
    private String purpose; 
    
    /** 建筑面积 */
    @TableField("actual_area")
    @ApiModelProperty(name = "建筑面积",notes = "")
    private BigDecimal actualArea;
}