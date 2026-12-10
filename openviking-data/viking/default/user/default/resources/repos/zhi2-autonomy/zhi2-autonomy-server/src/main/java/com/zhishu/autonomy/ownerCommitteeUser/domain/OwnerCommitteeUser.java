package com.zhishu.autonomy.ownerCommitteeUser.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户信息对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
@TableName("t_owner_committee_user")
public class OwnerCommitteeUser extends BaseDO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    @TableId("committee_user_id")
    private Long committeeUserId;

    /**
     * 用户名称
     */
    @ApiModelProperty(value = "用户名称")
    @TableField("committee_user_name")
    private String committeeUserName;

    /**
     * 组织id
     */
    @ApiModelProperty(value = "组织id")
    @TableField("committee_version_id")
    private Long committeeVersionId;

    /**
     * 组织名称
     */
    @ApiModelProperty(value = "组织名称")
    @TableField("committee_name")
    @Excel(name = "组织名称")
    private String committeeName;

    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    @TableField("business_type")
    private String businessType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    @TableField("complex_id")
    private Long complexId;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    @TableField("complex_name")
    private String complexName;

    /**
     * 房产号
     */
    @ApiModelProperty(value = "性别")
    @TableField("sex")
    private String sex;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
    @Excel(name = "联系电话")
    @TableField("phone")
    private String phone;

    /**
     * 状态
     */
    @ApiModelProperty(value = "状态")
    @TableField("status")
    private String status;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    @TableField("platform_tenant_id")
    private Long platformTenantId;

    /**
     * 用户密码
     */
    @ApiModelProperty(value = "用户密码")
    @TableField("password")
    private String password;

    /**
     * 系统用户id
     */
    @ApiModelProperty(value = "系统用户id")
    @TableField("sys_user_id")
    private Long sysUserId;

    /**
     * 系统用户登录名
     */
    @ApiModelProperty(value = "系统用户登录名")
    @TableField("sys_login_name")
    private String sysLoginName;

}
