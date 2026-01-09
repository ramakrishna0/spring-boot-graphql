package com.amigoscode.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Book(
    @JsonProperty("id") Integer id,
    @JsonProperty("name") String name,
    @JsonProperty("author") Author author) {}
