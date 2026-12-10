package com.zhishu.autonomy.regulation.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 规则/规约对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "规则/规约对象" , description = "")
public class RegulationDto {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    private Long platformTenantId;

    /**
    * 规约ID
    */
    @ApiModelProperty(value = "规约ID")
    private Long regulationId;

    /**
     * 变更前Id
     */
    @ApiModelProperty(value = "变更前Id")
    private Long originalId;

    /**
    * 规约类型
    */
    @ApiModelProperty(value = "规约类型(1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 版本类型（1:草稿,2:修订稿,3:正式)
     */
    @ApiModelProperty(value = "版本类型（1:草稿,2:修订稿,3:正式)")
    @Excel(name = "版本类型" , readConverterExp = "版本类型（1:草稿,2:修订稿,3:正式)")
    private Long versionType;

    /**
    * 关联业务类型
    */
    @ApiModelProperty(value = "关联业务类型")
    private String relBusinessType;

    /**
    * 关联业务单号
    */
    @ApiModelProperty(value = "关联业务单号")
    private Long relBusinessId;

    /**
    * 关联业务名称
    */
    @ApiModelProperty(value = "关联业务名称")
    private String relBusinessName;

    /**
     * 筹建单号
     */
    @ApiModelProperty(value = "筹建单号")
    private String preparatoryApplyCode;

    /**
     * 筹备组ID
     */
    @ApiModelProperty(value = "筹备组ID")
    private Long preparatoryGroupId;

    /**
     * 筹备组名称
     */
    @ApiModelProperty(value = "筹备组名称")
    private String preparatoryGroupName;

    /**
    * 物业小区ID
    */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
    * 物业小区CODE
    */
    @ApiModelProperty(value = "物业小区CODE")
    private String complexCode;

    /**
    * 物业小区名称
    */
    @ApiModelProperty(value = "物业小区名称")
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
    * 文件类型
    */
    @ApiModelProperty(value = "文件类型")
    private String fileType;

    /**
    * 文件地址
    */
    @ApiModelProperty(value = "文件地址")
    private String fileSite;

    /**
    * 管理规约/议事规则/工作规则
    */
    @ApiModelProperty(value = "管理规约/议事规则/工作规则")
    private String content;

    /**
     * 工作规则（泰兴物管）
     */
    @ApiModelProperty(value = "工作规则（泰兴物管）")
    private String content2;

    /**
     * 草拟时间
     */
    @ApiModelProperty(value = "草拟时间")
    private Date draftTime;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    private Date reviseTime;

    /**
     * 是否使用富文本（0:否,1:是）
     */
    @ApiModelProperty(value = "是否使用富文本（0:否,1:是）")
    private Integer useRichText;
}
