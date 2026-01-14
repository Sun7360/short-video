package com.example.shortmovies;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@MapperScan(basePackages = "com.example.shortmovies.mapper")
@EnableScheduling
@SpringBootApplication
public class ShortMoviesApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShortMoviesApplication.class, args);
    }

}
