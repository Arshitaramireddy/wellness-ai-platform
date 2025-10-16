package com.wellness.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

  @Bean
  public RouteLocator routes(RouteLocatorBuilder b) {
    return b.routes()
      .route("graphql", r -> r.path("/graphql/**").uri("http://localhost:8085"))
      .route("profiles", r -> r.path("/profiles/**").uri("http://localhost:8081"))
      .build();
  }
}
