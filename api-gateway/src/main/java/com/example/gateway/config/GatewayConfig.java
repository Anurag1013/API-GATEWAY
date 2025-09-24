package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder, JwtAuthenticationFilter authFilter) {
        return builder.routes()
                .route("product-service", r -> r.path("/products/**")
                        .filters(f -> f.filter(authFilter)) // secure with JWT
                        .uri("http://localhost:8081"))
                .route("order-service", r -> r.path("/orders/**")
                        .filters(f -> f.filter(authFilter))
                        .uri("http://localhost:8082"))
                .route("user-service", r -> r.path("/users/**")
                        .uri("http://localhost:8083")) // no auth needed
                .build();
    }
}
