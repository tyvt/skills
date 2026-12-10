package com.zhishu.autonomy.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 自治配置属性类
 * 用于读取 bootstrap-config.yml 中的配置信息
 */
@Data
@Component
@ConfigurationProperties(prefix = "custom-config")
public class CustomConfigProperties {

    private PreparatoryGroupConfig preparatoryGroup = new PreparatoryGroupConfig();

}
