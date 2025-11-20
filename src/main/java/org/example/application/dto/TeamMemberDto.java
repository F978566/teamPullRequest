package org.example.application.dto;

public record TeamMemberDto(
    String user_id,
    String username,
    boolean is_active
) {}
