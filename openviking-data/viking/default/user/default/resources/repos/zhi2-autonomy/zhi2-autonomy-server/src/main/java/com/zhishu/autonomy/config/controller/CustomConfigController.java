package com.zhishu.autonomy.config.controller;

import com.zhishu.autonomy.config.properties.CustomConfigProperties;
import com.zhishu.autonomy.config.vo.CustomConfigVo;
import com.zhishu.common.web.domain.JsonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 配置管理Controller
 * 提供对外接口读取配置信息
 */
@Api(tags = "自定义配置管理")
@RestController
@RequestMapping("/v2.0/autonomy/common")
public class CustomConfigController {

    @Autowired
    private CustomConfigProperties customConfigProperties;

    /**
     * 获取自治配置信息
     */
    @ApiOperation("获取配置信息")
    @GetMapping("/getCustomConfig")
    public JsonResult<CustomConfigVo> getConfig() {
        CustomConfigVo configVo = new CustomConfigVo();
        BeanUtils.copyProperties(customConfigProperties, configVo);
        return JsonResult.success(configVo);
    }
}
