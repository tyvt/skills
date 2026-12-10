package com.zhishu.autonomy.regulation.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 规则/规约查询对象
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "规则/规约查询对象" , description = "")
public class RegulationQueryDto{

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
     * 规约类型（1:草稿,2:修订稿,3:正式)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    @Excel(name = "规约类型" , readConverterExp = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    private Long regulationType;

    /**
     * 版本类型（1:草稿,2:修订稿,3:正式)
     */
    @ApiModelProperty(value = "版本类型（1:草稿,2:修订稿,3:正式)")
    @Excel(name = "版本类型" , readConverterExp = "版本类型（1:草稿,2:修订稿,3:正式)")
    private Long versionType;

    /**
    * 修订版本（草稿:0,修订稿/正式稿每次修订依次+1）
    */
    @ApiModelProperty(value = "修订版本（草稿:0,修订稿/正式稿每次修订依次+1）")
    private Long version;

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
    * 公示ID
    */
    @ApiModelProperty(value = "公示ID")
    private Long publicityId;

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
    * 管理规约
    */
    @ApiModelProperty(value = "管理规约")
    private String content;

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
    * 备案人
    */
    @ApiModelProperty(value = "备案人")
    private String recordUser;

    /**
    * 备案时间
    */
    @ApiModelProperty(value = "备案时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date recordTime;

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

}
