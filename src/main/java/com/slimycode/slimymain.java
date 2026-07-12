package com.slimycode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class slimymain {
    public static void main(String[] args) {
        SpringApplication.run(slimymain.class, args);
    }
}