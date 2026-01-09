package com.amigoscode.dto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public record Author(Integer id, String firstName, String lastName) {
  public static List<Author> authors =
      Arrays.asList(new Author(1, "Author1", "Author1"), new Author(2, "Author2", "Author2"));

  public static Optional<Author> getAuthorById(Integer id) {
    return authors.stream().filter(author -> author.id().equals(id)).findFirst();
  }
}
