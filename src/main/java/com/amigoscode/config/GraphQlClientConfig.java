package com.amigoscode.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GraphQlClientConfig {

  @Value("${graphql.client.url:http://localhost:8080/graphql}")
  private String graphqlUrl;

  @Value("${graphql.client.timeout:30}")
  private int timeoutSeconds;

  @Bean
  public WebClient graphQlWebClient() {
    // Increase buffer size for large responses
    ExchangeStrategies strategies =
        ExchangeStrategies.builder()
            .codecs(
                configurer -> configurer.defaultCodecs().maxInMemorySize(16 * 1024 * 1024)) // 16MB
            .build();

    return WebClient.builder()
        .baseUrl(graphqlUrl)
        .exchangeStrategies(strategies)
        .defaultHeader("Content-Type", "application/json")
        .build();
  }

  @Bean
  public HttpGraphQlClient httpGraphQlClient(WebClient graphQlWebClient) {
    return HttpGraphQlClient.builder(graphQlWebClient).build();
  }

  @Bean
  public HttpGraphQlClient httpGraphQlClient2(WebClient graphQlWebClient) {
    return HttpGraphQlClient.builder(graphQlWebClient).build();
  }
}
