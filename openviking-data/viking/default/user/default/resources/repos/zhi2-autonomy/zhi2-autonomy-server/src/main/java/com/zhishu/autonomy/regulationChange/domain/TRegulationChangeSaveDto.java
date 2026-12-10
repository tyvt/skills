package com.zhishu.autonomy.regulationChange.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.zhishu.common.core.validate.group.Edit;
import com.zhishu.common.core.validate.group.Insert;
import lombok.Data;

/**
 * 规则/规约变更对象
 *
 * @author zhishu
 * @date 2026-05-07
 */
@Data
@ApiModel(value = "规则/规约变更对象" , description = "")
public class TRegulationChangeSaveDto {

    /**
     * 规约变更ID
     */
    @ApiModelProperty(value = "规约变更ID")
    @NotNull(message = "规约变更ID不能为空" , groups = {Edit.class})
    private Long regulationChangeId;

    /**
     * 规约ID
     */
    @ApiModelProperty(value = "规约ID")
    @NotNull(message = "规约ID不能为空" , groups = {Insert.class,Edit.class})
    private Long regulationId;

    /**
     * 规约类型（1:管理规约,2:议事规则,3:工作规则)
     */
    @ApiModelProperty(value = "规约类型（1:管理规约,2:议事规则,3:工作规则)")
    @NotNull(message = "规约类型不能为空" , groups = {Insert.class,Edit.class})
    private Long regulationType;

    /**
     * 管理规约
     */
    @ApiModelProperty(value = "管理规约")
    private String content;

    /**
     * 修订时间
     */
    @ApiModelProperty(value = "修订时间")
    private Date reviseTime;

    /**
     * 规约单号
     */
    @ApiModelProperty(value = "规约单号")
    private String regulationCode;

    /**
     * 草拟时间
     */
    @ApiModelProperty(value = "草拟时间")
    private Date draftTime;

    /**
     * 变更规约内容
     */
    @ApiModelProperty(value = "变更规约内容")
    private String changeContent;


    /**
     * 接管管理主体
     */
    @ApiModelProperty(value = "接管管理主体")
    @NotBlank(message = "接管管理主体不能为空" , groups = {Insert.class,Edit.class})
    private String managementSubject;

}
