package com.example.accountserviceproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.example.accountserviceproject.repositories")
@EntityScan("com.example.accountserviceproject.entity")
@ComponentScan({"com.example.accountserviceproject.controller", "com.example.accountserviceproject.services", "com.example.accountserviceproject.config", "com.example.accountserviceproject.repositories"})

public class AccountServiceProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceProjectApplication.class, args);
    }

}
