package com.mashang.starmate;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;

/**
 * StarMate驾校管理系统启动类
 *
 * @author StarMate
 */
@EnableCaching
@SpringBootApplication
@ComponentScan({"com.mashang", "com.ruoyi"})
@MapperScan({"com.mashang.starmate.mapper", "com.ruoyi.**.mapper"})
public class StarMateApplication {

    public static void main(String[] args) {
        SpringApplication.run(StarMateApplication.class, args);
    }

}
