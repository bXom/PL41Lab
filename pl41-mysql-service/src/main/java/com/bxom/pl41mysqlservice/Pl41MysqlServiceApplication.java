package com.bxom.pl41mysqlservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.bxom.pl41mysqlservice", "com.bxom.pl41utils"})
@EnableFeignClients(basePackages = "com.bxom.pl41utils.feign")
@MapperScan({"com.bxom.pl41mysqlservice.mapper","com.bxom.pl41mysqlservice.dao"})
public class Pl41MysqlServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(Pl41MysqlServiceApplication.class, args);
    }

}
