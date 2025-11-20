package org.example.domain.entity;

public record User(
    String userId,
    String username,
    Boolean isActive,
    String teamName
) {}
