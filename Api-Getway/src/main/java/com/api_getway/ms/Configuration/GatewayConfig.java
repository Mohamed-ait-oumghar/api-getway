package com.api_getway.ms.Configuration;


import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class GatewayConfig {

    JwtAuthFilter jwtAuthFilter;

    public GatewayConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-login", r -> r
                        .path("/api/auth/login")
                        .uri("lb://wheelhouse"))

                .route("auth-register", r -> r
                        .path("/api/auth/register")
                        .uri("lb://wheelhouse"))


                .route("wheelhouse-secured", r -> r
                        .path("/api/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://wheelhouse"))
                .build();
    }

}