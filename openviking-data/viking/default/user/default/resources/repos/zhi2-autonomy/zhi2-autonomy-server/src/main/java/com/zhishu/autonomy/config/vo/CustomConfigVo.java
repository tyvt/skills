package com.zhishu.autonomy.config.vo;

import com.zhishu.autonomy.config.properties.CustomConfigProperties;
import com.zhishu.autonomy.config.properties.PreparatoryGroupConfig;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 自定义配置信息VO
 */
@Data
@ApiModel("自定义配置信息")
public class CustomConfigVo {

    private PreparatoryGroupConfig preparatoryGroup;
}
