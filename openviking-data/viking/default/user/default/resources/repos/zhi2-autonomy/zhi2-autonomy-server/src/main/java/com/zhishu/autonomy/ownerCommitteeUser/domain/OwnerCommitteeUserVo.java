package com.zhishu.autonomy.ownerCommitteeUser.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 用户信息对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
public class OwnerCommitteeUserVo {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    private Long committeeUserId;

    /**
     * 用户名称
     */
    @ApiModelProperty(value = "用户名称")
    @Excel(name = "用户名称")
    private String committeeUserName;

    /**
     * 组织id
     */
    @ApiModelProperty(value = "组织id")
    @Excel(name = "组织id")
    private Long committeeVersionId;

    /**
     * 组织名称
     */
    @ApiModelProperty(value = "组织名称")
    @Excel(name = "组织名称")
    private String committeeName;

    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    @Excel(name = "业务类型")
    private String businessType;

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
     * 状态
     */
    @ApiModelProperty(value = "状态")
    private String status;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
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

    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    @Excel(name = "创建人")
    private String createUser;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    @Excel(name = "更新人")
    private String updateUser;

    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
