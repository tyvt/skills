package com.zhishu.autonomy.decisionOption.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 表决项对象
 *
 * @author zhishu
 * @date 2022-06-23
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DecisionOption extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 表决项id
     */
    @ApiModelProperty(value = "表决项id")
    private Long decisionOptionId;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    @Excel(name = "决策ID")
    private Long decisionId;

    /**
     * 选线分组ID
     */
    @ApiModelProperty(value = "选线分组ID")
    @Excel(name = "选线分组ID")
    private Long decisionOptionGroupId;

    /**
     * 表决项名称
     */
    @Length(max = 100, message = "表决项名称长度不能超过100个字符", groups = {Insert.class, Edit.class})
    @ApiModelProperty(value = "表决项名称")
    @Excel(name = "表决项名称")
    private String decisionOptionName;

    /**
     * 标准分值
     */
    @ApiModelProperty(value = "标准分值")
    @Excel(name = "标准分值")
    private String score;

    /**
     * 表决项得分（按面积）
     */
    @ApiModelProperty(value = "表决项得分（按面积）")
    @Excel(name = "表决项得分", readConverterExp = "按=面积")
    private String areaSocre;

    /**
     * 表决项得分（按面积）
     */
    @ApiModelProperty(value = "表决项得分（按面积）")
    @Excel(name = "表决项得分", readConverterExp = "按=面积")
    private String areaSocreV2;

    /**
     * 表决项得分（按权数）
     */
    @ApiModelProperty(value = "表决项得分（按权数）")
    @Excel(name = "表决项得分", readConverterExp = "按=权数")
    private String weightSocre;

    /**
     * 表决项得分（按权数）
     */
    @ApiModelProperty(value = "表决项得分（按权数）")
    @Excel(name = "表决项得分", readConverterExp = "按=权数")
    private String weightSocreV2;


    /**
     * 表决项得分（按面积）占比
     */
    @ApiModelProperty(value = "表决项得分（按面积）")
    @Excel(name = "表决项得分", readConverterExp = "按=面积")
    private String areaSocreRatio;

    /**
     * 表决项得分（按权数）占比
     */
    @ApiModelProperty(value = "表决项得分（按权数）")
    @Excel(name = "表决项得分", readConverterExp = "按=权数")
    private String weightSocreRatio;


    /**
     * 表决项得分（按面积）占比
     */
    @ApiModelProperty(value = "表决项得分（按面积）")
    @Excel(name = "表决项得分", readConverterExp = "按=面积")
    private String areaSocreRatioV2;

    /**
     * 表决项得分（按权数）占比
     */
    @ApiModelProperty(value = "表决项得分（按权数）")
    @Excel(name = "表决项得分", readConverterExp = "按=权数")
    private String weightSocreRatioV2;

    /**
     * 面积参与占比
     */
    private String areaActorRatio;

    /**
     * 票数参与占比
     */
    private String weightActorRatio;

    /**
     * 面积参与占比
     */
    private String areaActorRatioV2;

    /**
     * 票数参与占比
     */
    private String weightActorRatioV2;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long revision;

    /**
     * 楼幢ID
     */
    @ApiModelProperty(value = "楼幢ID")
    @Excel(name = "楼幢ID")
    private Long buildingId;

    /**
     * 幢号（施工）
     */
    @ApiModelProperty(value = "幢号（施工）")
    @Excel(name = "幢号", readConverterExp = "施=工")
    private String constructionNo;

    /**
     * 单元ID
     */
    @ApiModelProperty(value = "单元ID")
    @Excel(name = "单元ID")
    private Long unitId;

    /**
     * 单元名称
     */
    @ApiModelProperty(value = "单元名称")
    @Excel(name = "单元名称")
    private String unitName;

    /**
     * 户室ID
     */
    @ApiModelProperty(value = "户室ID")
    @Excel(name = "户室ID")
    private Long houseId;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "房产号")
    @Excel(name = "房产号")
    private String houseNo;

    /**
     * 房屋用途
     */
    @ApiModelProperty(value = "房屋用途")
    @Excel(name = "房屋用途")
    private String purpose;

    /**
     * 房屋坐落
     */
    @ApiModelProperty(value = "房屋坐落")
    @Excel(name = "房屋坐落")
    private String position;

    /**
     * 建筑面积（㎡）
     */
    @ApiModelProperty(value = "建筑面积（㎡）")
    @Excel(name = "建筑面积", readConverterExp = "㎡=")
    private BigDecimal actualarea;

    /**
     * 证件类型
     */
    @ApiModelProperty(value = "证件类型")
    @Excel(name = "证件类型")
    private String idType;

    /**
     * 证件号码
     */
    @ApiModelProperty(value = "证件号码")
    @Excel(name = "证件号码")
    private String idNumber;

    /**
     * 国籍
     */
    @ApiModelProperty(value = "国籍")
    @Excel(name = "国籍")
    private String nationality;

    /**
     * 政治面貌
     */
    @ApiModelProperty(value = "政治面貌")
    @Excel(name = "政治面貌")
    private String politicsStatus;

    /**
     * 所属党组织
     */
    @ApiModelProperty(value = "所属党组织")
    @Excel(name = "所属党组织")
    private String partyOrganization;

    /**
     * 工作单位
     */
    @ApiModelProperty(value = "工作单位")
    @Excel(name = "工作单位")
    private String workCompany;

    /**
     * 职务
     */
    @ApiModelProperty(value = "职务")
    @Excel(name = "职务")
    private String job;

    /**
     * 候选人出生年份
     */
    @ApiModelProperty(value = "候选人出生年份")
    @JsonFormat(pattern = "yyyy-MM")
    @Excel(name = "候选人出生年份", width = 30, dateFormat = "yyyy-MM")
    private Date yearOfBirth;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @Excel(name = "性别")
    private String sex;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    @Excel(name = "联系电话")
    private String phone;

    /**
     * 自我介绍
     */
    @ApiModelProperty(value = "自我介绍")
    @Excel(name = "自我介绍")
    private String introduction;

    /**
     * 人员类型
     */
    @ApiModelProperty(value = "人员类型")
    @Excel(name = "人员类型")
    private String personnelType;

    /**
     * 头像
     */
    private String photo;


    private List<Long> optionIds;

    /**
     * 参选方式
     */
    private String electionMethod;

    /**
     * 申请选项Id
     */
    @ApiModelProperty(value = "申请选项Id")
    @Excel(name = "申请选项Id")
    private Long decisionOptionApplyId;

    private List<AttachmentVo> ownerFileList;

    private String otherMaterialsName;

    private String otherMaterialUrl;

    private Integer optionSort;

}
