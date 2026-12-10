package com.zhishu.autonomy.app.domain.appDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponse;
import com.zhishu.autonomy.decisionOptionResponse.domain.DecisionOptionResponseVo;
import com.zhishu.autonomy.decisionResponse.domain.DecisionResponseVo;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.file.api.attachment.domain.AttachmentVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class DecisionView {

    /**
     * 决策ID 其他表决使用
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;

    /**
     * 决策ID 多议题时使用
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionManageId;

    /**
     * 决策编号
     */
    @ApiModelProperty(value = "决策编号")
    @Excel(name = "决策编号")
    private String decisionCode;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @Excel(name = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @Excel(name = "物业小区名称")
    private String complexName;

    /**
     * 决策主题
     */
    @ApiModelProperty(value = "决策主题")
    @Excel(name = "决策主题")
    private String decisionTitle;

    /**
     * 决策事项
     */
    @ApiModelProperty(value = "决策事项")
    @Excel(name = "决策事项")
    private String decisionMatter;

    /**
     * 关联业务ID
     */
    @ApiModelProperty(value = "关联业务ID")
    @Excel(name = "关联业务ID")
    private Long relBusiness;

    /**
     * 决策类型（NORMAL：一般表决，OPTION：选项表决，SORT：排序表决）
     */
    @ApiModelProperty(value = "决策类型")
    @Excel(name = "决策类型")
    private String decisionType;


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
     * 决策状态
     */
    @ApiModelProperty(value = "决策状态")
    @Excel(name = "决策状态")
    private String decisionState;

    /**
     * 决策参与人ID
     */
    @ApiModelProperty(value = "决策参与人ID")
    private Long decisionPlayerId;

    /**
     * 权利人证件号
     */
    @ApiModelProperty(value = "权利人证件号")
    @Excel(name = "权利人证件号")
    private String idNumber;

    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    @Excel(name = "决策范围ID", disable = true)
    private Long decisionRangeId;

    /**
     * 后端自查的登录人决策范围ID列表（仅内部流转，不信任前端传参）
     */
    private List<Long> decisionRangeIds;


    /**
     * 筛选已完成未完成列表（0-未参与 1-已参与 2-已完成）
     */
    private String filterChar;

    /**
     * 最少选择项数
     */
    @ApiModelProperty(value = "最少选择项数")
    @Excel(name = "最少选择项数")
    private Integer minOptionNum;

    /**
     * 最多选择项数
     */
    @ApiModelProperty(value = "最多选择项数")
    @Excel(name = "最多选择项数")
    private Integer mixOptionNum;

    /**
     * 选举方式(0-分组 1-非分组)
     */
    @ApiModelProperty(value = "选举方式")
    @Excel(name = "选举方式")
    private String decisionWay;

    /**
     * 过滤掉业委会选举的表决
     */
    private String filterDecisionType;

    /**
     * 选项分组List
     */
    private List<DecisionOptionGroup> optionGroupList;

    /**
     * 选项list（为选举结果返回参数）
     */
    private List<APPOptionResult> appOptionResults;

    /**
     * 成功选上的list
     */
    private List<DecisionOptionGroup> optionGroupResultList;

    /**
     * 我的选项(分组)
     */
    private List<DecisionOptionGroup> myOptionGroupList;

    /**
     * 我的选项
     */
    private List<DecisionOption> myOptionList;

    /**
     *
     */
    private List<DecisionOptionResponse> decisionOptionResponseList;

    /**
     * 所有决策记录
     */
    private List<DecisionOptionResponseVo> decisionOptionResponseAllList;


    /**
     * 选项表决决策记录
     */
    private List<DecisionResponseVo> decisionResponseList;

    /**
     * 总选项数
     */
    @ApiModelProperty(value = "总选项数")
    @Excel(name = "总选项数")
    private Integer optionNum;

    /**
     * 表决结果
     */
    @ApiModelProperty(value = "表决结果")
    @Excel(name = "表决结果")
    private String result;

    /**
     * 表决结果维护说明
     */
    @ApiModelProperty(value = "表决结果维护说明")
    @Excel(name = "表决结果维护说明")
    private String resultExplain;

    /**
     * 选举须知
     */
    @ApiModelProperty("选举须知")
    private String voteMsg;

    /**
     * 业务类型(0：维修资金预算，1：维修资金决算，2：业委会选举，3：监委会管理，4：物业公司更换)
     */
    @ApiModelProperty("业务类型(0：维修资金预算，1：维修资金决算，2：业委会选举，3：监委会管理，4：物业公司更换)")
    private String decisionBusinessType;

    /**
     * 决策类型 list（NORMAL：一般表决，OPTION：选项表决，SORT：排序表决）
     */
    @ApiModelProperty("决策类型 list（NORMAL：一般表决，OPTION：选项表决，SORT：排序表决）")
    private List<String> decisionTypeList;

    /**
     * 业务类型 list(0：维修资金预算，1：维修资金决算，2：业委会选举，3：监委会管理，4：物业公司更换)
     */
    @ApiModelProperty("业务类型 list(0：维修资金预算，1：维修资金决算，2：业委会选举，3：监委会管理，4：物业公司更换)")
    private List<String> businessTypeList;

    /**
     * 决策标识,过滤用
     */
    @ApiModelProperty("决策标识,过滤用")
    private String decisionTypeBS;

    private String filterJSCS;

    @ApiModelProperty("身份证拼接")
    private String pjIdNumber;

    /**
     * 排序对应分值
     */
    @ApiModelProperty("排序对应分值")
    private List<DecisionSortWeight> decisionSortWeightList;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 是都弃权（0-弃权 1-未弃权）
     */
    @ApiModelProperty("是都弃权（0-弃权 1-未弃权）")
    private String isWaiver;

    /**
     * 进行中/已结束条件筛选
     */
    @ApiModelProperty("进行中/已结束条件筛选")
    private Boolean isDoing;

    @ApiModelProperty("弃权选项")
    private DecisionOption waiverOption;

    /**
     * 关联业务类型
     */
    private String relBusinessType;

    /**
     * 房屋id
     */
    private Long houseId;

    /**
     * 附件 文件
     */
    private List<AttachmentVo> ownerFileList;

    @ApiModelProperty(value = "选项类型(0:单项选择 1:多项选择)")
    private String optionType;

    @ApiModelProperty(value = "排序")
    private Integer decisionSort;
    private String remark;
}
