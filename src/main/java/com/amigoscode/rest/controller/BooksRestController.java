package com.amigoscode.rest.controller;

import com.amigoscode.client.BookGraphQlClient;
import com.amigoscode.model.Book;
import java.util.List;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/books")
public class BooksRestController {

  private final BookGraphQlClient bookGraphQlClient;

  public BooksRestController(BookGraphQlClient bookGraphQlClient) {
    this.bookGraphQlClient = bookGraphQlClient;
  }

  @GetMapping
  public ResponseEntity<List<Book>> getAllBooks(
      @RequestHeader(value = "X-Correlation-ID", required = false) String correlationId) {

    String corrId = correlationId != null ? correlationId : UUID.randomUUID().toString();
    log.info("GET /api/v1/books - correlationId: {}", corrId);

    List<Book> books = bookGraphQlClient.getAllBooks(corrId);
    return ResponseEntity.ok(books);
  }
}
