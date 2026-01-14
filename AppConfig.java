package com.gt.cfgs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.gt.sbeans")
public class AppConfig {

    public AppConfig() {
        System.out.println("AppConfig.AppConfig()");
    }
    @Bean
    public int  bat() {
        System.out.println("AppConfig.bat()");
        return 1;

    }

}
