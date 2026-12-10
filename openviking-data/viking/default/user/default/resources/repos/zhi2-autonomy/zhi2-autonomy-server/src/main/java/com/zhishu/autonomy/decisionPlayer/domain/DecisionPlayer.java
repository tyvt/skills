package com.zhishu.autonomy.decisionPlayer.domain;

import com.zhishu.autonomy.common.domain.BaseEntity;
import com.zhishu.common.core.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 决策需参与人对象
 *
 * @author zhishu
 * @date 2022-06-24
 */
public class DecisionPlayer extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 权利人ID
     */
    @ApiModelProperty(value = "权利人ID")
    private Long decisionPlayerId;

    /**
     * 决策范围ID
     */
    @ApiModelProperty(value = "决策范围ID")
    @Excel(name = "决策范围ID")
    private Long decisionRangeId;

    /**
     * 权利人名称
     */
    @ApiModelProperty(value = "权利人名称")
    @Excel(name = "权利人名称")
    private String decisionPlayerName;

    /**
     * 权利人证件号
     */
    @ApiModelProperty(value = "权利人证件号")
    @Excel(name = "权利人证件号")
    private String idNumber;

    /**
     * 权利人手机号
     */
    @ApiModelProperty(value = "权利人手机号")
    @Excel(name = "权利人手机号")
    private String phone;

    /**
     * 租户ID
     */
    @ApiModelProperty(value = "租户ID")
    @Excel(name = "租户ID")
    private Long platformTenantId;

    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    @Excel(name = "版本号")
    private Long revision;

    /**
     * 决策ID
     */
    @ApiModelProperty(value = "决策ID")
    private Long decisionId;
    /**
     * 权利人ID 数组
     */
    private List<Long> decisionPlayerIdList;

    private List<Long> decisionRangeIdList;

    public List<Long> getDecisionRangeIdList() {
        return decisionRangeIdList;
    }

    public void setDecisionRangeIdList(List<Long> decisionRangeIdList) {
        this.decisionRangeIdList = decisionRangeIdList;
    }

    public List<Long> getDecisionPlayerIdList() {
        return decisionPlayerIdList;
    }

    public void setDecisionPlayerIdList(List<Long> decisionPlayerIdList) {
        this.decisionPlayerIdList = decisionPlayerIdList;
    }

    public Long getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(Long decisionId) {
        this.decisionId = decisionId;
    }

    public void setDecisionPlayerId(Long decisionPlayerId) {
        this.decisionPlayerId = decisionPlayerId;
    }

    public Long getDecisionPlayerId() {
        return decisionPlayerId;
    }

    public void setDecisionRangeId(Long decisionRangeId) {
        this.decisionRangeId = decisionRangeId;
    }

    public Long getDecisionRangeId() {
        return decisionRangeId;
    }

    public void setDecisionPlayerName(String decisionPlayerName) {
        this.decisionPlayerName = decisionPlayerName;
    }

    public String getDecisionPlayerName() {
        return decisionPlayerName;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPlatformTenantId(Long platformTenantId) {
        this.platformTenantId = platformTenantId;
    }

    public Long getPlatformTenantId() {
        return platformTenantId;
    }

    public void setVersion(Long revision) {
        this.revision = revision;
    }

    public Long getVersion() {
        return revision;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("decisionPlayerId", getDecisionPlayerId())
                .append("decisionRangeId", getDecisionRangeId())
                .append("decisionPlayerName", getDecisionPlayerName())
                .append("idNumber", getIdNumber())
                .append("phone", getPhone())
                .append("remark", getRemark())
                .append("theState", getTheState())
                .append("createUser", getCreateUser())
                .append("createTime", getCreateTime())
                .append("recordUser", getRecordUser())
                .append("recordTime", getRecordTime())
                .append("deptId", getDeptId())
                .append("platformTenantId", getPlatformTenantId())
                .append("bizState", getBizState())
                .append("approveState", getApproveState())
                .append("updateUser", getUpdateUser())
                .append("updateTime", getUpdateTime())
                .append("externalId", getExternalId())
                .append("revision", getVersion())
                .toString();
    }
}
