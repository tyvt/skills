package com.zhishu.autonomy;

import com.zhishu.common.feign.annotation.EnableRyFeignClients;
import com.zhishu.common.swagger.annotation.EnableCustomSwagger2;
import com.zhishu.common.web.annotation.EnableCustomConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@EnableCustomConfig
@EnableCustomSwagger2
@EnableRyFeignClients
@SpringBootApplication(scanBasePackages = "com.zhishu")
@PropertySource(value = "classpath:git.properties", ignoreResourceNotFound = true)
public class ZhishuAutonomyApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhishuAutonomyApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  业主自治模块  启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
                " ''-'   `'-'    `-..-'              ");
    }
}
