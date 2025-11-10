package com.lowkey.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.lowkey")
public class WebExampleApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebExampleApplication.class, args);
    }
}
