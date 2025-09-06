package com.karson.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ServletComponentScan
@MapperScan(basePackages ={ "com.karson.**.dao"})
@ComponentScan(basePackages = {"com.karson","com.karson.admin"})
public class AsmrAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(AsmrAdminApplication.class, args);
    }
}