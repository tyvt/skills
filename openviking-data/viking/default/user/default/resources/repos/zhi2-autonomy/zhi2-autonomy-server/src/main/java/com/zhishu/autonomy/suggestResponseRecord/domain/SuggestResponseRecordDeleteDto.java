package com.zhishu.autonomy.suggestResponseRecord.domain;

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
 * 倡议响应记录DTO对象 t_suggest_reponse_record
 *
 * @author zhishu
 * @date 2026-05-21
 */
@Data
@ApiModel(value = "倡议响应记录DeleteDto对象" , description = "")
public class SuggestResponseRecordDeleteDto {

    /**
     * ID
     */
    @ApiModelProperty(value = "ID")
    private List<Long> ids;

}
