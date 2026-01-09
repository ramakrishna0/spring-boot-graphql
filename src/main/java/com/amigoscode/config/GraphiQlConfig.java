package com.amigoscode.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GraphiQlConfig {

  @Bean
  @Order(0) // Important: Ensures this takes precedence over default
  public RouterFunction<ServerResponse> graphiQlRouter() {
    ClassPathResource indexHtml = new ClassPathResource("graphql/index.html");

    return RouterFunctions.route()
        .GET("/graphiql", request -> ServerResponse.ok().body(indexHtml))
        .build();
  }
}
