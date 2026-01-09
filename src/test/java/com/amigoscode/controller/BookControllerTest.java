package com.amigoscode.controller;

import com.amigoscode.dto.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;

@GraphQlTest(BookController.class)
class BookControllerTest {

  @Autowired private GraphQlTester graphQlTester;

  @Test
  void canGetBooks() {
    graphQlTester
        .documentName("booksQuery")
        .execute()
        .path("books")
        .entityList(Book.class)
        .hasSize(4);
  }
}
