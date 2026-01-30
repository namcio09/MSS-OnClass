package com.example.orchidserviceproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.orchidserviceproject.repositories")
@EntityScan(basePackages = "com.example.orchidserviceproject.entity")
public class OrchidServiceProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrchidServiceProjectApplication.class, args);
    }

}
