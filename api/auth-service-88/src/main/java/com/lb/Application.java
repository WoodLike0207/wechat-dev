package com.lb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @Title: Application
 * @Author Wood
 * @Package com.lb
 * @Date 2025/8/23 13:45
 * @description:
 */
@SpringBootApplication
@EnableDiscoveryClient // 开启服务的注册和发现功能
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class,args);
    }
}
