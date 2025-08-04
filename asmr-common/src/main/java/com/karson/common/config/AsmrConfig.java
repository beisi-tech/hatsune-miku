package com.karson.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Setter
@Getter
@Configuration
@ConfigurationProperties(prefix = "asmr")
public class AsmrConfig {
    // 当前代码版本
    private String version;
    // 待部署域名
    private String  domain;
    // #是否同步config表数据到redis
    private boolean asyncConfig;
    // 本地图片路径配置
    private String imagePath;

}