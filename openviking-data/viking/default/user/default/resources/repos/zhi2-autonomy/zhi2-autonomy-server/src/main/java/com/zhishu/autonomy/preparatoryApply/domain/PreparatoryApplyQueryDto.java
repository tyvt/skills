package com.zhishu.autonomy.preparatoryApply.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业主大会筹建申请查询对象
 *
 * @author zhishu
 * @date 2023-12-12
 */

@Data
@ApiModel(value = "业主大会筹建申请查询对象" , description = "")
public class PreparatoryApplyQueryDto{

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
    * 更新人
    */
    @ApiModelProperty(value = "更新人")
    private String updateUser;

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

    private String keyWord;

    /**
     * 开始日期（备案）
     */
    @ApiModelProperty(value = "开始日期（备案）")
    private Date recordTimeStart;


    /**
     * 结束日期（备案）
     */
    @ApiModelProperty(value = "结束日期（备案）")
    private Date recordTimeEnd;
}
