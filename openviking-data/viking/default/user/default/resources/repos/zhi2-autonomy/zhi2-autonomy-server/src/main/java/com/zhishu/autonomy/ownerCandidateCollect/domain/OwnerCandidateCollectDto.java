package com.zhishu.autonomy.ownerCandidateCollect.domain;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 业主候选人征集对象
 *
 * @author zhishu
 * @date 2023-11-21
 */

@Data
@ApiModel(value = "业主候选人征集对象" , description = "")
public class OwnerCandidateCollectDto {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
    * 主键
    */
    @ApiModelProperty(value = "主键")
    @NotNull(message = "征集id不为空", groups = {Edit.class})
    private Long candidateCollectId;

    /**
     * 业务类型
     */
    @ApiModelProperty(value = "业务类型")
    @NotNull(message = "业务类型不为空", groups = {Insert.class, Edit.class})
    private String businessType;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请Id")
    @NotNull(message = "筹建申请Id不为空", groups = {Insert.class, Edit.class})
    private Long preparatoryApplyId;

    /**
     * 筹建申请Id
     */
    @ApiModelProperty(value = "筹建申请单号")
    @NotNull(message = "筹建申请单号不为空", groups = {Insert.class, Edit.class})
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
