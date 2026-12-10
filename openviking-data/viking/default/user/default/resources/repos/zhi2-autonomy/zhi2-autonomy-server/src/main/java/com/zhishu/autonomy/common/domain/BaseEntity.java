package com.zhishu.autonomy.common.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.zhishu.mybatis.domain.BaseApprovalDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 维修资金基础类
 * <p>
 * (兼容老代码使用，后期可删除)
 */
@Data
public class BaseEntity extends BaseApprovalDO {
    private String remark;

    private String externalId;

    /**
     * 数据权限字段
     */
    @TableField(exist = false)
    private String dataScope;
}
