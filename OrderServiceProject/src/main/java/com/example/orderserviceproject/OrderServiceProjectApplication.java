package com.example.orderserviceproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.orderserviceproject.service")
@EnableJpaRepositories(basePackages = "com.example.orderserviceproject.repository")
@EntityScan(basePackages = "com.example.orderserviceproject.entity")
public class OrderServiceProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceProjectApplication.class, args);
    }

}
