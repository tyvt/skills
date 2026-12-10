package com.zhishu.autonomy.regulationChange.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import lombok.Data;

/**
 * 规则/规约变更查询对象
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Data
@ApiModel(value = "规则/规约变更查询对象" , description = "")
public class TRegulationChangeQueryDto{

    /**
     * 规约类型（1:管理规约,2:议事规则,3:工作规则)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    private String complexName;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    private String preparatoryGroupName;


    @ApiModelProperty(value = "区域代码")
    private String regionCode;

    @ApiModelProperty(value = "筹备组申请代码")
    private String preparatoryApplyCode;

    /**
     * 草拟开始时间
     */
    @ApiModelProperty(value = "草拟时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date draftStartTime;

    /**
     * 草拟结束时间
     */
    @ApiModelProperty(value = "草拟时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date draftEndTime;

    /**
     * 表单状态（0 待提交，1 审核中， 2 已备案）
     */
    @ApiModelProperty(value = "表单状态（0 待提交，1 审核中， 2 已备案）")
    private String bizState;



}
