package com.zhishu.autonomy.api.decision.domain;

import com.zhishu.common.core.annotation.Excel;
import com.zhishu.file.api.attachment.domain.AttachmentSimplifiedVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class DecisionOptionDto {

    /**
     * 表决项名称
     */
    @ApiModelProperty(value = "表决项名称")
    @Excel(name = "表决项名称")
    private String decisionOptionName;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 附件列表
     */
    @ApiModelProperty(value = "附件列表")
    private List<AttachmentSimplifiedVo> attachments;
}
