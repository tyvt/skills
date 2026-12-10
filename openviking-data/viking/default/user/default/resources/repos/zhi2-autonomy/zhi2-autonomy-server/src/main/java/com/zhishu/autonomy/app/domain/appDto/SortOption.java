package com.zhishu.autonomy.app.domain.appDto;

import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

public class SortOption {

    /**
     * 表决项id
     */
    @ApiModelProperty(value = "表决项id")
    @Excel(name = "表决项id")
    private Long decisionOptionId;

    /**
     * 表决项总分
     */
    @ApiModelProperty(value = "表决项总分")
    @Excel(name = "表决项总分")
    private String score;

    /**
     * 排序
     */
    private String sort;

    public Long getOptionId() {
        return decisionOptionId;
    }

    public void setOptionId(Long decisionOptionId) {
        this.decisionOptionId = decisionOptionId;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }
}
