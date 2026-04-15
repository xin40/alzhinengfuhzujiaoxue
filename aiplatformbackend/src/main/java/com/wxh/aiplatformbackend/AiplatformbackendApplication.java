package com.wxh.aiplatformbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.wxh.aiplatformbackend.mapper")
public class AiplatformbackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiplatformbackendApplication.class, args);
    }

}
