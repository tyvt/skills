package com.zhishu.autonomy.regulationChange.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.zhishu.common.core.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 规则/规约变更DTO对象 t_regulation_change
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Data
@ApiModel(value = "规则/规约变更DeleteDto对象" , description = "")
public class TRegulationChangeDeleteDto {

    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    @NotEmpty(message = "主键ID不能为空")
    private List<Long> ids;

}
