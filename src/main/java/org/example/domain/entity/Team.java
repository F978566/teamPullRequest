package org.example.domain.entity;

public record Team(
    String teamName,
    User[] members
) {}