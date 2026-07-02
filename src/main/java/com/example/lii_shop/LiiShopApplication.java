package com.example.lii_shop;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@MapperScan("com.example.lii_shop.mapper")
@EnableCaching   // 👈 开启缓存
public class LiiShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(LiiShopApplication.class, args);
    }
}