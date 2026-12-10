package com.zhishu.autonomy.suggestTopicMatter.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import lombok.Data;
import java.util.List;

/**
 * 倡议议题事项DTO对象 t_suggest_topic_matter
 *
 * @author zhishu
 * @date 2026-05-18
 */
@Data
@ApiModel(value = "倡议议题事项DeleteDto对象" , description = "")
public class SuggestTopicMatterDeleteDto {
    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    private List<Long> ids;
}
