package com.zhishu.autonomy.regulation.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 规则/规约VO对象 t_regulation
 *
 * @author zhishu
 * @date 2023-11-09
 */

@Data
@ApiModel(value = "规则/规约Vo对象" , description = "")
public class RegulationVo {

    /**
    * 平台租户ID
    */
    @ApiModelProperty(value = "平台租户ID")
    @Excel(name = "平台租户ID")
    private Long platformTenantId;

    /**
    * 权限ID
    */
    @ApiModelProperty(value = "权限ID")
    @Excel(name = "权限ID")
    private Long deptId;

    /**
    * 规约ID
    */
    @ApiModelProperty(value = "规约ID")
    @Excel(name = "规约ID")
    private Long regulationId;

    /**
     * 规约单号
     */
    @ApiModelProperty(value = "规约单号")
    @Excel(name = "规约单号")
    private String regulationCode;

    /**
     * 变更前Id
     */
    @ApiModelProperty(value = "变更前Id")
    @Excel(name = "变更前Id")
    private Long originalId;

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
    @Excel(name = "修订版本" , readConverterExp = "草=稿:0,修订稿/正式稿每次修订依次+1")
    private Long version;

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
    * 公示ID
    */
    @ApiModelProperty(value = "公示ID")
    @Excel(name = "公示ID")
    private Long publicityId;

    /**
     * 公示起始日期
     */
    @ApiModelProperty(value = "公示起始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示起始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityBeginDate;

    /**
     * 公示截止日期
     */
    @ApiModelProperty(value = "公示截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "公示截止日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publicityEndDate;

    /**
     * 公示编号
     */
    @ApiModelProperty(value = "公示编号")
    @Excel(name = "公示编号")
    private String publicityCode;

    /**
     * 表决ID
     */
    @ApiModelProperty(value = "表决ID")
    @Excel(name = "表决ID")
    private Long decisionId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    @Excel(name = "决策编号")
    private String decisionCode;

    /**
     * 决策开始时间（日期）
     */
    @ApiModelProperty(value = "决策开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策开始时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionStartTime;

    /**
     * 决策结束时间（日期）
     */
    @ApiModelProperty(value = "决策结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "决策结束时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date decisionEndTime;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @Excel(name = "表决结果")
    private String decisionResult;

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
    @Excel(name = "文件类型")
    private String fileType;

    /**
    * 文件地址
    */
    @ApiModelProperty(value = "文件地址")
    @Excel(name = "文件地址")
    private String fileSite;

    /**
    * 管理规约/议事规则/工作规则
    */
    @ApiModelProperty(value = "管理规约/议事规则/工作规则")
    @Excel(name = "管理规约/议事规则/工作规则")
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
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "草拟时间" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date draftTime;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修订时间" , width = 30, dateFormat = "yyyy-MM-dd")
    private Date reviseTime;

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
     * 筹备申请ID
     */
    @ApiModelProperty(value = "备案时间")
    private Long PreparatoryApplyId;


    /**
     * 版本状态（1.当前版本，2.历史版本)
     */
    @ApiModelProperty(value = "版本状态")
    private Long versionStatus;

    /**
     * 是否使用富文本（0:否,1:是）
     */
    @ApiModelProperty(value = "是否使用富文本（0:否,1:是）")
    private String useRichText;
}
