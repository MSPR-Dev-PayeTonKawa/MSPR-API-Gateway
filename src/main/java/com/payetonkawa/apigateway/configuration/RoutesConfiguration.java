package com.payetonkawa.apigateway.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoutesConfiguration {
    @Value("${client.url}")
    private String clientUrl;
    @Value("${product.url}")
    private String productUrl;
    @Value("${order.url}")
    private String orderUrl;

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("client-service", r -> r.path("/client/**")
                        .uri(clientUrl))
                .route("product-service", r -> r.path("/product/**")
                        .uri(productUrl))
                .route("order-service", r -> r.path("/order/**", "/order-detail/**")
                        .uri(orderUrl))
                .build();
    }
}
