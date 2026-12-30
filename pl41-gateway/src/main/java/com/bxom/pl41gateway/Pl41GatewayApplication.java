package com.bxom.pl41gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.bxom.pl41gateway", "com.bxom.pl41utils"})
@EnableFeignClients(basePackages = "com.bxom.pl41utils.feign")
public class Pl41GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(Pl41GatewayApplication.class, args);
    }

}
