package com.zhishu.autonomy.regulationChange.domain;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import lombok.Data;

/**
 * 规则/规约变更DTO对象 t_regulation_change
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Data
@ApiModel(value = "规则/规约变更Dto对象" , description = "")
public class TRegulationChangeDto {

    /**
     * 平台租户ID
     */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
     * 规约变更ID
     */
    @ApiModelProperty(value = "规约变更ID")
    @Excel(name = "规约变更ID")
    private Long regulationChangeId;

    /**
     * 规约类型（1:管理规约,2:议事规则,3:工作规则)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    @Excel(name = "规约类型" , readConverterExp = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 关联业务类型
     */
    @ApiModelProperty(value = "关联业务类型")
    @Excel(name = "关联业务类型")
    private String relBusinessType;

    /**
     * 关联业务单号
     */
    @ApiModelProperty(value = "关联业务单号")
    @Excel(name = "关联业务单号")
    private Long relBusinessId;

    /**
     * 关联业务名称
     */
    @ApiModelProperty(value = "关联业务名称")
    @Excel(name = "关联业务名称")
    private String relBusinessName;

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
     * 文件类型
     */
    @ApiModelProperty(value = "文件类型")
    @Excel(name = "文件类型")
    private String fileType;

    /**
     * 文件地址
     */
    @ApiModelProperty(value = "文件地址")
    @Excel(name = "文件地址")
    private String fileSite;

    /**
     * 管理规约
     */
    @ApiModelProperty(value = "管理规约")
    @Excel(name = "管理规约")
    private String content;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修订时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date reviseTime;

    /**
     * 规约单号
     */
    @ApiModelProperty(value = "规约单号")
    @Excel(name = "规约单号")
    private String regulationCode;

    /**
     * 筹建单号
     */
    @ApiModelProperty(value = "筹建单号")
    @Excel(name = "筹建单号")
    private String preparatoryApplyCode;

    /**
     * 筹备组ID
     */
    @ApiModelProperty(value = "筹备组ID")
    @Excel(name = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    @Excel(name = "筹备组名称")
    private String preparatoryGroupName;

    /**
     * 草拟时间
     */
    @ApiModelProperty(value = "草拟时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "草拟时间" , width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date draftTime;

    /**
     * 变更规约内容
     */
    @ApiModelProperty(value = "变更规约内容")
    @Excel(name = "变更规约内容")
    private String changeContent;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    @Excel(name = "区域code")
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    @Excel(name = "街道code")
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    @Excel(name = "社区code")
    private String communityCode;

    /**
     * 接管管理主体
     */
    @ApiModelProperty(value = "接管管理主体")
    @Excel(name = "接管管理主体")
    private String managementSubject;

    /**
     * 规约ID
     */
    @ApiModelProperty(value = "规约ID")
    @Excel(name = "规约ID")
    private Long regulationId;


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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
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

    /**
     * 版本状态（1.当前版本，2.历史版本)
     */
    @ApiModelProperty(value = "版本状态")
    private Long versionStatus;

}
