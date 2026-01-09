package com.amigoscode.client;

import com.amigoscode.model.Book;
import java.time.Duration;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.client.GraphQlClientException;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class BookGraphQlClient {

  private final HttpGraphQlClient graphQlClient;
  private static final String CORRELATION_ID_HEADER = "X-Correlation-ID";

  public BookGraphQlClient(HttpGraphQlClient httpGraphQlClient) {
    this.graphQlClient = httpGraphQlClient;
  }

  public List<Book> getAllBooks(String correlationId) {
    String query =
        """
            {
              books {
                id
                name
                author {
                  id
                }
              }
            }
            """;

    log.info("Fetching all books - correlationId: {}", correlationId);
    try {
      List<Book> response =
          graphQlClient
              .document(query)
              //          ..httpHeaders(headers -> headers.add(CORRELATION_ID_HEADER,
              // correlationId))
              .retrieve("books")
              .toEntityList(Book.class)
              .timeout(Duration.ofSeconds(30))
              .blockOptional()
              .orElseThrow(() -> new GraphQlClientException("No data returned", null, null));

      log.info("Successfully fetched {} books - correlationId: {}", response.size(), correlationId);
      return response;

    } catch (GraphQlClientException e) {
      log.error(
          "GraphQL client error while fetching books - correlationId: {}, error: {}",
          correlationId,
          e.getMessage(),
          e);
      throw new RuntimeException("Failed to fetch books from GraphQL API", e);
    } catch (Exception e) {
      log.error("Unexpected error while fetching books - correlationId: {}", correlationId, e);
      throw new RuntimeException("Unexpected error occurred", e);
    }
  }
}
