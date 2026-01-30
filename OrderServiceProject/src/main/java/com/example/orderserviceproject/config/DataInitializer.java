package com.example.orderserviceproject.config;

import com.example.orderserviceproject.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;

public class DataInitializer implements CommandLineRunner {
    @Autowired
    private OrderService orderService;

    @Override
    public void run(String... args) throws Exception {
        // No data to initialize for Order Service at this time.

    }
}
