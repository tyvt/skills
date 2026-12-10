package com.zhishu.autonomy.ownerCandidateCollect.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 业主候选人征集查询对象
 *
 * @author zhishu
 * @date 2023-11-21
 */

@Data
@ApiModel(value = "业主候选人征集查询对象" , description = "")
public class OwnerCandidateCollectQueryDto {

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
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    private String businessType;

    /**
     * 业务编号
     */
    @ApiModelProperty(value = "业务编号")
    private String candidateCollectCode;

    /**
     * 筹建Id
     */
    @ApiModelProperty(value = "筹建Id")
    private Long preparatoryApplyId;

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
    * 区域编码
    */
    @ApiModelProperty(value = "区域编码")
    private String regionCode;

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
    private Date startDate;

    /**
     * 结束日期
     */
    @ApiModelProperty(value = "结束日期")
    private Date endDate;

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

    /**
    * 关键字
    */
    @ApiModelProperty(value = "关键字")
    private String keyWord;


}
