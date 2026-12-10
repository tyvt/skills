package com.zhishu.autonomy.decision.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.autonomy.decisionOption.domain.DecisionOption;
import com.zhishu.autonomy.decisionOptionGroup.domain.DecisionOptionGroup;
import com.zhishu.autonomy.decisionSortWeight.domain.DecisionSortWeight;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 表决统计图表
 */
@Data
public class DecisionChartVo {
    public DecisionChartVo() {
        this.setDecisionEndTime(null);
        this.setTotalWeight(0L);
        this.setAgreeWeight(0L);
        this.setAgreeWeightRate(BigDecimal.ZERO);
        this.setDisagreeWeight(0L);
        this.setWaiverWeight(0L);
        this.setVoteWeight(0L);
        this.setVoteWeightRate(BigDecimal.ZERO);
        this.setNotVoteWeight(0L);
        // V2-BEGIN
        this.setTotalWeightV2(0L);
        this.setAgreeWeightV2(0L);
        this.setAgreeWeightRateV2(BigDecimal.ZERO);
        this.setDisagreeWeightV2(0L);
        this.setWaiverWeightV2(0L);
        this.setVoteWeightV2(0L);
        this.setVoteWeightRateV2(BigDecimal.ZERO);
        this.setNotVoteWeightV2(0L);
        // V2-END
        this.setTotalHouseNum(0);
        this.setOnlineHouseNum(0);
        this.setOfflineHouseNum(0);
        this.setAgreeHouseNum(0);
        this.setDisagreeHouseNum(0);
        this.setWaiverHouseNum(0);
        this.setNotVoteHouseNum(0);
        this.setVoteHouseNum(0);
        this.setHaveSentHouseNum(0);
        this.setTotalArea(BigDecimal.ZERO);
        this.setAgreeArea(BigDecimal.ZERO);
        this.setAgreeAreaRate(BigDecimal.ZERO);
        this.setDisagreeArea(BigDecimal.ZERO);
        this.setWaiverArea(BigDecimal.ZERO);
        this.setVoteArea(BigDecimal.ZERO);
        this.setVoteAreaRate(BigDecimal.ZERO);
        this.setNotVoteArea(BigDecimal.ZERO);
    }

    @ApiModelProperty(value = "表决截止日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date decisionEndTime;

    /**
     * 表决截止日期 //TODO 已替换待删除
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Deprecated
    private Date voteEndDate;

    /**
     * 已送达未表决数 //TODO 已替换待删除
     */
    @Deprecated
    private Long deliveredNotvoteNum;


    /**
     * 已送达未表决面积 //TODO 已替换待删除
     */
    @Deprecated
    private BigDecimal deliveredNotvoteArea;

    /**
     * 线上 //TODO 已替换待删除
     */
    @Deprecated
    private Long onlineNum;

    /**
     * 线下 //TODO 已替换待删除
     */
    @Deprecated
    private Long offlineNum;

    @ApiModelProperty(value = "线上户数")
    private Integer onlineHouseNum;

    @ApiModelProperty(value = "线下户数")
    private Integer offlineHouseNum;

    /**
     * 总面积
     */
    private BigDecimal totalAreaAll;

    /**
     * 涉及总户数 //TODO 已替换待删除
     */
    @Deprecated
    private Long total;

    /**
     * 涉及总户数
     */
    @ApiModelProperty(value = "涉及总户数")
    private Integer totalHouseNum;

    /**
     * 涉及总面积
     */
    private BigDecimal totalArea;

    /**
     * 实际总票数
     */
    private Long actualTotalVote;

    /**
     * 同意票数
     */
    private Long agreeNum;

    /**
     * 同意面积
     */
    private BigDecimal agreeArea;

    /**
     * 不同意票数
     */
    private Long disagreeNum;

    /**
     * 不同意面积
     */
    private BigDecimal disagreeArea;

    /**
     * 弃权票数
     */
    private Long waiverNum;

    /**
     * 弃权面积
     */
    private BigDecimal waiverArea;

    /**
     * 未投票票数
     */
    private Long notvoteNum;

    /**
     * 未投票面积
     */
    private BigDecimal notVoteArea;

    /**
     * 投票票数
     */
    private Long vote;

    /**
     * 投票面积
     */
    private BigDecimal voteArea;

    private List<DecisionOptionGroup> decisionOptionGroupList;

    /**
     * 排序权重对象List
     */
    private List<DecisionSortWeight> decisionSortWeightList;

    /**
     * 选项的List
     */
    private List<DecisionOption> decisionOptionList;

    @ApiModelProperty(value = "结束决策不存在：同意/通过户数")
    private transient Integer agreeHouseNum;

    @ApiModelProperty(value = "结束决策不存在：不同意/不通过户数")
    private transient Integer disagreeHouseNum;

    @ApiModelProperty(value = "结束决策不存在：弃权户数")
    private transient Integer waiverHouseNum;

    @ApiModelProperty(value = "已投票户数")
    private Integer voteHouseNum;

    @ApiModelProperty(value = "未投票户数")
    private Integer notVoteHouseNum;

    /**
     * 已送达未投票户数//TODO 已替换待删除
     */
    @ApiModelProperty(value = "已送达未投票户数")
    @Deprecated
    private Integer deliveredNotvoteHouseNum;

    @ApiModelProperty(value = "已送达未投票户数")
    private Integer haveSentHouseNum;

    @ApiModelProperty(value = "实际总权数")
    private Long totalWeight;

    @ApiModelProperty(value = "同意/通过权数")
    private Long agreeWeight;

    @ApiModelProperty(value = "权数通过率(%)")
    private BigDecimal agreeWeightRate;

    @ApiModelProperty(value = "不同意/不通过权数")
    private Long disagreeWeight;

    @ApiModelProperty(value = "弃权权数")
    private Long waiverWeight;

    @ApiModelProperty(value = "投票/参与权数")
    private Long voteWeight;

    @ApiModelProperty(value = "投票/参与权数占比")
    private BigDecimal voteWeightRate;

    @ApiModelProperty(value = "未投票/未参与权数")
    private Long notVoteWeight;

    @ApiModelProperty(value = "实际总权数")
    private Long totalWeightV2;

    @ApiModelProperty(value = "同意/通过权数")
    private Long agreeWeightV2;

    @ApiModelProperty(value = "权数通过率(%)")
    private BigDecimal agreeWeightRateV2;

    @ApiModelProperty(value = "不同意/不通过权数")
    private Long disagreeWeightV2;

    @ApiModelProperty(value = "弃权权数")
    private Long waiverWeightV2;

    @ApiModelProperty(value = "投票/参与权数")
    private Long voteWeightV2;

    @ApiModelProperty(value = "投票/参与权数占比")
    private BigDecimal voteWeightRateV2;

    @ApiModelProperty(value = "未投票/未参与权数")
    private Long notVoteWeightV2;

    @ApiModelProperty(value = "面积通过率(%)")
    private BigDecimal agreeAreaRate;

    @ApiModelProperty(value = "投票/参与面积占比")
    private BigDecimal voteAreaRate;

}
