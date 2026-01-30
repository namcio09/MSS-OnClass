package com.example.springcloudgateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class SwaggerConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // Account Service
                .route("account_route", r -> r
                        .path("/api/accounts/**")
                        .filters(f -> f.addRequestHeader("X-Service1", "Service1HeaderValue"))
                        .uri("http://localhost:8081")
                )

                // Orchid Service
                .route("orchid_route", r -> r
                        .path("/api/orchids/**")
                        .filters(f -> f.addRequestParameter("param", "value"))
                        .uri("http://localhost:8082")
                )

                // Order Service
                .route("order_route", r -> r
                        .path("/api/orders/**")
                        .filters(f -> f.rewritePath(
                                "/api/orders/(?<segment>.*)",
                                "/${segment}"
                        ))
                        .uri("http://localhost:8083")
                )

                .build();
    }
}
