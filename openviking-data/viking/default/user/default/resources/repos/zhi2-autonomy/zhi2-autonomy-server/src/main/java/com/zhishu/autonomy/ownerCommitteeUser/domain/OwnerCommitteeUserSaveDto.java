package com.zhishu.autonomy.ownerCommitteeUser.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 用户信息对象
 *
 * @author zs
 */
@Data
public class OwnerCommitteeUserSaveDto {

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    private Long committeeUserId;

    /**
     * 用户名称
     */
    @ApiModelProperty(value = "用户名称")
    @NotBlank(message = "用户名称不能为空")
    private String committeeUserName;

    /**
     * 组织id
     */
    @ApiModelProperty(value = "组织id")
    @NotNull(message = "组织id不能为空")
    private Long committeeVersionId;

    /**
     * 组织名称
     */
    @ApiModelProperty(value = "组织名称")
    @NotBlank(message = "组织名称不能为空")
    private String committeeName;

    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @NotNull(message = "物业小区ID不能为空")
    private Long complexId;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @NotBlank(message = "物业小区名称不能为空")
    private String complexName;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    @NotBlank(message = "性别不能为空")
    private String sex;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    @NotBlank(message = "联系电话不能为空")
    private String phone;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    @NotBlank(message = "状态不能为空")
    private String status;


    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    private Long platformTenantId;

    /**
     * 系统用户id
     */
    @ApiModelProperty(value = "系统用户id")
    private Long sysUserId;

    /**
     * 系统用户登录名
     */
    @ApiModelProperty(value = "系统用户登录名")
    private String sysLoginName;
}
