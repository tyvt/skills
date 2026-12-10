package com.zhishu.autonomy.ownerCommitteeUser.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.zhishu.common.core.annotation.Excel;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 用户信息对象
 *
 * @author zhishu
 * @date 2022-03-16
 */
@Data
public class OwnerCommitteeUserDto extends BaseApprovalDO {

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    private Long committeeUserId;

    /**
     * 用户名称
     */
    @ApiModelProperty(value = "用户名称")
    private String committeeUserName;

    /**
     * 组织id
     */
    @ApiModelProperty(value = "组织id")
    private Long committeeVersionId;

    /**
     * 组织名称
     */
    @ApiModelProperty(value = "组织名称")
    private String committeeName;

    /**
     * 业务类型,1监委会2业委会3物管会
     */
    @ApiModelProperty(value = "业务类型,1监委会2业委会3物管会")
    private String businessType;

    /**
     * 物业小区ID
     */
    @ApiModelProperty(value = "物业小区ID")
    private Long complexId;

    /**
     * 物业小区名称
     */
    @ApiModelProperty(value = "物业小区名称")
    private String complexName;

    /**
     * 性别
     */
    @ApiModelProperty(value = "性别")
    private String sex;

    /**
     * 联系电话
     */
    @ApiModelProperty(value = "联系电话")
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
