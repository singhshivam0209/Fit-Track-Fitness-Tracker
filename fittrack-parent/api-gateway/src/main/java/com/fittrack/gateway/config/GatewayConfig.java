package com.fittrack.gateway.config;

import com.fittrack.gateway.filter.JwtAuthenticationFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter filter;

    public GatewayConfig(JwtAuthenticationFilter filter) {
        this.filter = filter;
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("user-service", r -> r.path("/api/users/**")
                        .filters(f -> f.filter(filter))
                        .uri("http://localhost:8081"))
                .route("activity-service", r -> r.path("/api/activities/**")
                        .filters(f -> f.filter(filter))
                        .uri("http://localhost:8082"))
                .route("journal-service", r -> r.path("/api/nutrition/**")
                        .filters(f -> f.filter(filter))
                        .uri("http://localhost:8083"))
                .route("auth-service", r -> r.path("/api/auth/**") // No JWT filter for login/register
                        .uri("http://localhost:8081"))
                .build();
    }
}