package com.negotium.webmc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WebmcBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebmcBackendApplication.class, args);
    }

}
