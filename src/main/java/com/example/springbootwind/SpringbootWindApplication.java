package com.example.springbootwind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringbootWindApplication {

//    public static void main(String[] args) {
//        ConfigurableApplicationContext context = SpringApplication.run(SpringbootWindApplication.class, args);
//        //获取Bean，redisTemplate
//        Object redisTemplate = context.getBean("redisTemplate");
//        System.out.println(redisTemplate);
//    }
    public static void main(String[] args) {
        SpringApplication.run(SpringbootWindApplication.class, args);
    }


}
