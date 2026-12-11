package com.bxom.pl41webapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {"com.bxom.pl41webapi", "com.bxom.pl41utils"})
@EnableFeignClients(basePackages = "com.bxom.pl41utils.feign")
public class Pl41WebapiApplication {

    public static void main(String[] args) {
        SpringApplication.run(Pl41WebapiApplication.class, args);
    }

}
