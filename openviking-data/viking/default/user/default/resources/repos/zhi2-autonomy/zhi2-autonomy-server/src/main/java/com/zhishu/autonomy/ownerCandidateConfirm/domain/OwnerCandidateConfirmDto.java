package com.zhishu.autonomy.ownerCandidateConfirm.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
/**
 * 业主候选人征集确认对象
 *
 * @author zhishu
 * @date 2023-11-23
 */

@Data
@ApiModel(value = "业主候选人征集确认对象" , description = "")
public class OwnerCandidateConfirmDto {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
    * 征集确认id
    */
    @ApiModelProperty(value = "征集确认id")
    private Long candidateConfirmId;

    @ApiModelProperty(value = "业务类型")
    private String businessType;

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
    * 小区Id
    */
    @ApiModelProperty(value = "小区Id")
    private Long complexId;

    /**
    * 小区名称
    */
    @ApiModelProperty(value = "小区名称")
    private String complexName;

    /**
     * 区域code
     */
    @ApiModelProperty(value = "区域code")
    private String regionCode;

    /**
     * 街道code
     */
    @ApiModelProperty(value = "街道code")
    private String subdistrictCode;

    /**
     * 社区code
     */
    @ApiModelProperty(value = "社区code")
    private String communityCode;

    /**
    * 标题
    */
    @ApiModelProperty(value = "标题")
    private String title;

    /**
    * 内容
    */
    @ApiModelProperty(value = "内容")
    private String content;

    /**
    * 开始日期
    */
    @ApiModelProperty(value = "开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /**
    * 结束日期
    */
    @ApiModelProperty(value = "结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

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
