package com.example.amweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.amweb", "com.example.api"})
public class AmWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(AmWebApplication.class, args);
    }
}
