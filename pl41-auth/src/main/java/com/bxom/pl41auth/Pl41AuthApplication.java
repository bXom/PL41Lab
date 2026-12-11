package com.bxom.pl41auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.bxom.pl41auth", "com.bxom.pl41utils"})
@EnableFeignClients(basePackages = "com.bxom.pl41utils.feign")
public class Pl41AuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(Pl41AuthApplication.class, args);
    }

}
