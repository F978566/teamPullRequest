package org.example.domain.entity;

public record TeamMember(
    String userId,
    String username,
    Boolean isActive
) {}