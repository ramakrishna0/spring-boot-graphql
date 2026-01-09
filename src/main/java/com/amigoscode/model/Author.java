package com.amigoscode.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Author(@JsonProperty("id") Integer id, @JsonProperty("firstName") String firstName) {}
